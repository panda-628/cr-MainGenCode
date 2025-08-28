import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPO applications.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private CustomerType type;
    private List<IPOApplication> applications = new ArrayList<>();
    private int failedAttempts;
    private boolean isRestricted;

 enum CustomerType {
        RETAIL, OTHER
    }

    public Customer() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public CustomerType getType() {
        return type;
    }

    public void setType(CustomerType type) {
        this.type = type;
    }

    public List<IPOApplication> getApplications() {
        return applications;
    }

    public void setApplications(List<IPOApplication> applications) {
        this.applications = applications;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }

    public boolean isRestricted() {
        return isRestricted;
    }

    public void setRestricted(boolean restricted) {
        isRestricted = restricted;
    }

    /**
     * Adds an application to the customer's list and sets the back-reference.
     * @param application The application to add
     */
    public void addApplication(IPOApplication application) {
        this.applications.add(application);
        application.setCustomer(this);
    }

    /**
     * Removes an application from the customer's list and clears the back-reference.
     * @param application The application to remove
     */
    public void removeApplication(IPOApplication application) {
        this.applications.remove(application);
        application.setCustomer(null);
    }
}

/**
 * Represents an IPO application with its current status and details.
 */
 class IPOApplication {
    private Customer customer;
    private String company;
    private int numberOfShares;
    private double amount;
    private String document;
    private ApplicationStatus status;

 enum ApplicationStatus {
        PENDING, APPROVED, REJECTED, CANCELED
    }

public IPOApplication() {
    }
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public int getNumberOfShares() {
        return numberOfShares;
    }

    public void setNumberOfShares(int numberOfShares) {
        this.numberOfShares = numberOfShares;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }
}

/**
 * Service for sending emails.
 */
 interface EmailService {
    /**
     * Sends an email to the specified recipient.
     * @param to Email address of the recipient
     * @param subject Subject of the email
     * @param body Content of the email
     */
    void sendEmail(String to, String subject, String body);
}

/**
 * Service for retrieving company information.
 */
 interface CompanyService {
    /**
     * Retrieves the email address associated with a company.
     * @param companyName Name of the company
     * @return Email address of the company
     */
    String getCompanyEmail(String companyName);
}

/**
 * Manages IPO application processes and business logic.
 */
 class Bank {
    private static final int MAX_FAILED_ATTEMPTS = 3;
    private EmailService emailService;
    private CompanyService companyService;

public Bank() {
    }
    public Bank(EmailService emailService, CompanyService companyService) {
        this.emailService = emailService;
        this.companyService = companyService;
    }

    /**
     * Creates an IPO application after validating eligibility and constraints.
     * @param customer The customer applying for the IPO
     * @param company The company name for the IPO
     * @param numberOfShares Number of shares to purchase (must be >0)
     * @param amount Amount of money for the purchase
     * @param document Legal allowance document reference (must be non-null)
     * @return true if the application was created successfully, false otherwise
     */
    public boolean createApplication(Customer customer, String company, int numberOfShares, double amount, String document) {
        if (customer.getType() != Customer.CustomerType.RETAIL) {
            return false;
        }
        if (customer.isRestricted()) {
            return false;
        }
        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompany().equals(company) && app.getStatus() == IPOApplication.ApplicationStatus.APPROVED) {
                incrementFailedAttempts(customer);
                return false;
            }
        }
        if (numberOfShares <= 0 || document == null) {
            incrementFailedAttempts(customer);
            return false;
        }
        IPOApplication newApp = new IPOApplication();
        newApp.setCompany(company);
        newApp.setNumberOfShares(numberOfShares);
        newApp.setAmount(amount);
        newApp.setDocument(document);
        newApp.setStatus(IPOApplication.ApplicationStatus.PENDING);
        customer.addApplication(newApp);
        customer.setFailedAttempts(0);
        return true;
    }

    private void incrementFailedAttempts(Customer customer) {
        customer.setFailedAttempts(customer.getFailedAttempts() + 1);
        if (customer.getFailedAttempts() >= MAX_FAILED_ATTEMPTS) {
            customer.setRestricted(true);
        }
    }

    /**
     * Approves or rejects an IPO application and sends relevant emails.
     * @param application The application to process
     * @param approve true to approve, false to reject
     * @return true if the operation succeeded, false otherwise
     */
    public boolean approveOrRejectApplication(IPOApplication application, boolean approve) {
        if (application.getStatus() != IPOApplication.ApplicationStatus.PENDING) {
            return false;
        }
        if (approve) {
            Customer customer = application.getCustomer();
            if (customer.getType() != Customer.CustomerType.RETAIL || customer.isRestricted()) {
                return false;
            }
            for (IPOApplication app : customer.getApplications()) {
                if (app != application && app.getCompany().equals(application.getCompany()) 
                        && app.getStatus() == IPOApplication.ApplicationStatus.APPROVED) {
                    return false;
                }
            }
            application.setStatus(IPOApplication.ApplicationStatus.APPROVED);
            sendApprovalEmails(application);
        } else {
            application.setStatus(IPOApplication.ApplicationStatus.REJECTED);
            sendRejectionEmail(application);
        }
        return true;
    }

    private void sendApprovalEmails(IPOApplication application) {
        Customer customer = application.getCustomer();
        String content = generateApprovalEmailContent(application);
        emailService.sendEmail(customer.getEmail(), "IPO Application Approved", content);
        String companyEmail = companyService.getCompanyEmail(application.getCompany());
        if (companyEmail != null) {
            emailService.sendEmail(companyEmail, "New Approved IPO Application", content);
        }
    }

    private void sendRejectionEmail(IPOApplication application) {
        Customer customer = application.getCustomer();
        String content = "Dear " + customer.getName() + ",\n\n"
                + "Your IPO application for " + application.getCompany() + " has been rejected.";
        emailService.sendEmail(customer.getEmail(), "IPO Application Rejected", content);
    }

    private String generateApprovalEmailContent(IPOApplication application) {
        Customer customer = application.getCustomer();
        return "Customer Details:\n"
                + "Name: " + customer.getName() + " " + customer.getSurname() + "\n"
                + "Email: " + customer.getEmail() + "\n"
                + "Telephone: " + customer.getTelephone() + "\n"
                + "Company: " + application.getCompany() + "\n"
                + "Shares Purchased: " + application.getNumberOfShares() + "\n"
                + "Amount Paid: " + application.getAmount();
    }

    /**
     * Retrieves the count of processed (approved/rejected) applications for a customer.
     * @param customer The customer to query
     * @return Number of processed applications
     */
    public int getApplicationCountSummary(Customer customer) {
        int count = 0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus() == IPOApplication.ApplicationStatus.APPROVED 
                    || app.getStatus() == IPOApplication.ApplicationStatus.REJECTED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total amount from all approved applications for a customer.
     * @param customer The customer to query
     * @return Sum of approved application amounts
     */
    public double getTotalApprovedAmount(Customer customer) {
        double total = 0.0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus() == IPOApplication.ApplicationStatus.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending application for a specific company.
     * @param customer The customer requesting cancellation
     * @param company The company name for the application
     * @return true if cancellation succeeded, false otherwise
     */
    public boolean cancelApplication(Customer customer, String company) {
        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompany().equals(company) 
                    && app.getStatus() == IPOApplication.ApplicationStatus.PENDING) {
                app.setStatus(IPOApplication.ApplicationStatus.CANCELED);
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:44:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
