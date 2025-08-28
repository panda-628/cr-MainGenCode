import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private int failedAttempts;
    private boolean retail;
    private List<IPOApplication> applications = new ArrayList<>();

    public Customer() {}

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public int getFailedAttempts() { return failedAttempts; }
    public void setFailedAttempts(int failedAttempts) { this.failedAttempts = failedAttempts; }
    public boolean isRetail() { return retail; }
    public void setRetail(boolean retail) { this.retail = retail; }
    public List<IPOApplication> getApplications() { return applications; }
    public void setApplications(List<IPOApplication> applications) { this.applications = applications; }

    /**
     * Adds an application to the customer's list and sets the back-reference.
     * @param app The IPO application to add.
     */
    public void addApplication(IPOApplication app) {
        if (app != null && !applications.contains(app)) {
            applications.add(app);
            app.setCustomer(this);
        }
    }

    /**
     * Removes an application from the customer's list and clears the back-reference.
     * @param app The IPO application to remove.
     */
    public void removeApplication(IPOApplication app) {
        if (applications.remove(app)) {
            app.setCustomer(null);
        }
    }
}

/**
 * Represents a company that offers IPOs.
 */
 class Company {
    private String name;
    private List<IPOApplication> applications = new ArrayList<>();

    public Company() {}

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<IPOApplication> getApplications() { return applications; }
    public void setApplications(List<IPOApplication> applications) { this.applications = applications; }

    /**
     * Adds an application to the company's list and sets the back-reference.
     * @param app The IPO application to add.
     */
    public void addApplication(IPOApplication app) {
        if (app != null && !applications.contains(app)) {
            applications.add(app);
            app.setCompany(this);
        }
    }

    /**
     * Removes an application from the company's list and clears the back-reference.
     * @param app The IPO application to remove.
     */
    public void removeApplication(IPOApplication app) {
        if (applications.remove(app)) {
            app.setCompany(null);
        }
    }
}

/**
 * Represents the status of an IPO application.
 */
 enum IPOApplicationStatus {
    PENDING, APPROVED, REJECTED, CANCELLED
}

/**
 * Represents an IPO application submitted by a customer.
 */
 class IPOApplication {
    private Customer customer;
    private Company company;
    private int numberOfShares;
    private double amount;
    private String document;
    private IPOApplicationStatus status;

    // Getters and Setters
public IPOApplication() {
    }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public int getNumberOfShares() { return numberOfShares; }
    public void setNumberOfShares(int numberOfShares) { this.numberOfShares = numberOfShares; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }
    public IPOApplicationStatus getStatus() { return status; }
    public void setStatus(IPOApplicationStatus status) { this.status = status; }
}

/**
 * Service interface for sending emails.
 */
 interface EmailService {
    void sendEmail(String to, String subject, String content);
}

/**
 * Manages IPO application processes and business logic.
 */
 class Bank {
    public static final int MAX_FAILED_ATTEMPTS = 3;
    private EmailService emailService;

public Bank() {
    }
    public Bank(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Creates a new IPO application for a retail customer after validating eligibility and no duplicate approved applications.
     * @param customer The customer applying for the IPO.
     * @param company The company for which the IPO is applied.
     * @param shares The number of shares requested (must be > 0).
     * @param amount The total amount to be paid.
     * @param document The legal allowance documentation (must not be null).
     * @return true if the application is created successfully, false otherwise.
     * @throws IllegalArgumentException if shares <= 0 or document is null.
     */
    public boolean createIPOApplication(Customer customer, Company company, int shares, double amount, String document) {
        if (shares <= 0) {
            throw new IllegalArgumentException("Number of shares must be greater than 0");
        }
        if (document == null) {
            throw new IllegalArgumentException("Document must not be null");
        }

        // Check if customer is eligible (retail and not restricted)
        if (!customer.isRetail() || customer.getFailedAttempts() >= MAX_FAILED_ATTEMPTS) {
            customer.setFailedAttempts(customer.getFailedAttempts() + 1);
            return false;
        }

        // Check for existing approved application for the same company
        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompany().equals(company) && app.getStatus() == IPOApplicationStatus.APPROVED) {
                customer.setFailedAttempts(customer.getFailedAttempts() + 1);
                return false;
            }
        }

        // Create and set up the new application
        IPOApplication newApp = new IPOApplication();
        newApp.setCustomer(customer);
        newApp.setCompany(company);
        newApp.setNumberOfShares(shares);
        newApp.setAmount(amount);
        newApp.setDocument(document);
        newApp.setStatus(IPOApplicationStatus.PENDING);

        // Add to customer and company
        customer.addApplication(newApp);
        company.addApplication(newApp);

        // Reset failed attempts on successful application
        customer.setFailedAttempts(0);
        return true;
    }

    /**
     * Approves or rejects an IPO application, sending appropriate emails.
     * @param application The application to process.
     * @param approve true to approve, false to reject.
     * @return true if processed successfully, false if application is not pending.
     */
    public boolean approveOrRejectApplication(IPOApplication application, boolean approve) {
        if (application.getStatus() != IPOApplicationStatus.PENDING) {
            return false;
        }

        if (approve) {
            application.setStatus(IPOApplicationStatus.APPROVED);
            sendCustomerEmail(application);
            sendCompanyEmail(application);
        } else {
            application.setStatus(IPOApplicationStatus.REJECTED);
            sendRejectionEmail(application);
        }
        return true;
    }

    /**
     * Retrieves the count of approved or rejected IPO applications for a customer.
     * @param customer The customer to query.
     * @return The number of approved or rejected applications.
     */
    public int retrieveApplicationCountSummary(Customer customer) {
        int count = 0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus() == IPOApplicationStatus.APPROVED || app.getStatus() == IPOApplicationStatus.REJECTED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total amount from approved IPO applications for a customer.
     * @param customer The customer to query.
     * @return The sum of amounts from approved applications.
     */
    public double queryTotalApprovalAmount(Customer customer) {
        double total = 0.0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus() == IPOApplicationStatus.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending IPO application for a specific company.
     * @param customer The customer requesting cancellation.
     * @param companyName The name of the company for the application.
     * @return true if cancellation is successful, false if no pending application is found.
     */
    public boolean cancelPendingApplication(Customer customer, String companyName) {
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus() == IPOApplicationStatus.PENDING && 
                app.getCompany().getName().equals(companyName)) {
                app.setStatus(IPOApplicationStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }

    // Helper methods for sending emails
    private void sendCustomerEmail(IPOApplication application) {
        String content = buildEmailContent(application);
        emailService.sendEmail(application.getCustomer().getEmail(), "IPO Application Approved", content);
    }

    private void sendCompanyEmail(IPOApplication application) {
        String content = buildEmailContent(application);
        emailService.sendEmail(application.getCompany().getName() + "@company.com", "New IPO Purchase", content);
    }

    private void sendRejectionEmail(IPOApplication application) {
        String content = "Dear " + application.getCustomer().getName() + ",\n\n" +
                         "We regret to inform you that your IPO application for " + 
                         application.getCompany().getName() + " has been rejected.\n\n" +
                         buildEmailContent(application);
        emailService.sendEmail(application.getCustomer().getEmail(), "IPO Application Rejected", content);
    }

    private String buildEmailContent(IPOApplication application) {
        Customer c = application.getCustomer();
        return "Customer Details:\n" +
               "Name: " + c.getName() + " " + c.getSurname() + "\n" +
               "Email: " + c.getEmail() + "\n" +
               "Telephone: " + c.getTelephone() + "\n" +
               "Company: " + application.getCompany().getName() + "\n" +
               "Number of Shares: " + application.getNumberOfShares() + "\n" +
               "Amount: " + application.getAmount();
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:46:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
