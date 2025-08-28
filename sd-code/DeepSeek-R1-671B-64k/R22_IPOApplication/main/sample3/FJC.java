import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

enum ApplicationStatus {
    PENDING,
    APPROVED,
    REJECTED,
    REJECTED_BY_COMPANY
}

class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean isRetail;
    private int failedAttempts;
    private List<IPOApplication> applications = new ArrayList<>();

    // Getters and setters
public Customer() {
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    
    public boolean isRetail() { return isRetail; }
    public void setRetail(boolean retail) { isRetail = retail; }
    
    public int getFailedAttempts() { return failedAttempts; }
    public void setFailedAttempts(int failedAttempts) { this.failedAttempts = failedAttempts; }
    
    public List<IPOApplication> getApplications() { return applications; }
    public void setApplications(List<IPOApplication> applications) { this.applications = applications; }

    /**
     * Checks if customer is eligible for IPO application.
     * Eligibility requires retail status, not being restricted, and having required info.
     * @return true if eligible, otherwise false.
     */
    public boolean isEligibleForIPO() {
        return isRetail && !isRestricted() && hasRequiredInfo();
    }

    /**
     * Checks if customer is restricted due to too many failed attempts.
     * @return true if restricted, otherwise false.
     */
    public boolean isRestricted() {
        final int MAX_FAILED_ATTEMPTS = 3;
        return failedAttempts >= MAX_FAILED_ATTEMPTS;
    }

    /**
     * Checks if customer has provided required information.
     * @return true if all required fields are non-null and non-empty, otherwise false.
     */
    private boolean hasRequiredInfo() {
        return name != null && !name.isEmpty() &&
               surname != null && !surname.isEmpty() &&
               email != null && !email.isEmpty() &&
               telephone != null && !telephone.isEmpty();
    }

    /**
     * Checks if customer has an approved application for a specific company.
     * @param company Company to check for approved application.
     * @return true if approved application exists, otherwise false.
     */
    public boolean hasApprovedApplicationFor(Company company) {
        return applications.stream()
                .anyMatch(app -> app.getCompany().equals(company) && 
                                 app.getStatus() == ApplicationStatus.APPROVED);
    }

    /**
     * Adds an IPO application to customer's list and sets back-reference.
     * @param application The IPOApplication to add.
     */
    public void addApplication(IPOApplication application) {
        applications.add(application);
        application.setCustomer(this);
    }

    /**
     * Removes an IPO application from customer's list and clears back-reference.
     * @param application The IPOApplication to remove.
     */
    public void removeApplication(IPOApplication application) {
        applications.remove(application);
        application.setCustomer(null);
    }
}

class Company {
    private String name;
    private List<IPOApplication> applications = new ArrayList<>();

    // Getters and setters
public Company() {
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public List<IPOApplication> getApplications() { return applications; }
    public void setApplications(List<IPOApplication> applications) { this.applications = applications; }

    /**
     * Adds an IPO application to company's list and sets back-reference.
     * @param application The IPOApplication to add.
     */
    public void addApplication(IPOApplication application) {
        applications.add(application);
        application.setCompany(this);
    }

    /**
     * Removes an IPO application from company's list and clears back-reference.
     * @param application The IPOApplication to remove.
     */
    public void removeApplication(IPOApplication application) {
        applications.remove(application);
        application.setCompany(null);
    }
}

class IPOApplication {
    private Customer customer;
    private Company company;
    private int numberOfShares;
    private double amount;
    private String document;
    private ApplicationStatus status = ApplicationStatus.PENDING;

    // Getters and setters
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
    
    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
}

class EmailService {
    /**
     * Simulates sending an email (implementation not shown per requirements).
     * @param to Email recipient
     * @param subject Email subject
     * @param body Email body
     */
public EmailService() {
    }
    public void sendEmail(String to, String subject, String body) {
        // Email sending logic would be here
    }
}

class Bank {
    private List<IPOApplication> applications = new ArrayList<>();
    private EmailService emailService = new EmailService();

    /**
     * Creates a new IPO application for a customer.
     * @param customer Customer applying for IPO
     * @param company Target company for IPO
     * @param numberOfShares Number of shares (>0)
     * @param amount Amount of money
     * @param document Legal document reference (non-null)
     * @return true if application created successfully, otherwise false.
     */
public Bank() {
    }
    public boolean createIPOApplication(Customer customer, Company company, int numberOfShares, double amount, String document) {
        if (!customer.isEligibleForIPO() || 
            customer.hasApprovedApplicationFor(company) || 
            numberOfShares <= 0 || 
            document == null) {
            
            customer.setFailedAttempts(customer.getFailedAttempts() + 1);
            return false;
        }

        IPOApplication application = new IPOApplication();
        application.setCustomer(customer);
        application.setCompany(company);
        application.setNumberOfShares(numberOfShares);
        application.setAmount(amount);
        application.setDocument(document);
        application.setStatus(ApplicationStatus.PENDING);

        customer.addApplication(application);
        company.addApplication(application);
        applications.add(application);
        return true;
    }

    /**
     * Approves or rejects an IPO application.
     * @param application Application to process
     * @param approval true for approval, false for rejection
     * @return true if operation succeeded, otherwise false.
     */
    public boolean approveOrRejectApplication(IPOApplication application, boolean approval) {
        if (application.getStatus() != ApplicationStatus.PENDING) {
            return false;
        }

        if (approval) {
            Customer customer = application.getCustomer();
            if (!customer.isEligibleForIPO() || customer.hasApprovedApplicationFor(application.getCompany())) {
                return false;
            }
            application.setStatus(ApplicationStatus.APPROVED);
            sendApprovalEmails(application);
        } else {
            application.setStatus(ApplicationStatus.REJECTED);
            sendRejectionEmail(application);
        }
        return true;
    }

    /**
     * Rejects an approved application by the company.
     * @param application Application to reject
     * @return true if rejection succeeded, otherwise false.
     */
    public boolean rejectByCompany(IPOApplication application) {
        if (application.getStatus() != ApplicationStatus.APPROVED) {
            return false;
        }
        application.setStatus(ApplicationStatus.REJECTED_BY_COMPANY);
        sendRejectionEmail(application);
        return true;
    }

    /**
     * Retrieves count of non-pending applications for a customer.
     * @param customer Customer to check
     * @return Count of non-pending applications.
     */
    public int retrieveApplicationCountSummary(Customer customer) {
        return (int) customer.getApplications().stream()
                .filter(app -> app.getStatus() != ApplicationStatus.PENDING)
                .count();
    }

    /**
     * Calculates total amount of approved applications for a customer.
     * @param customer Customer to check
     * @return Sum of approved application amounts.
     */
    public double queryTotalApprovalAmount(Customer customer) {
        return customer.getApplications().stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVED)
                .mapToDouble(IPOApplication::getAmount)
                .sum();
    }

    /**
     * Cancels a pending application for a specific company.
     * @param customer Customer canceling application
     * @param companyName Company name for application
     * @return true if cancellation succeeded, otherwise false.
     */
    public boolean cancelPendingApplication(Customer customer, String companyName) {
        List<IPOApplication> pendingApps = customer.getApplications().stream()
                .filter(app -> app.getStatus() == ApplicationStatus.PENDING && 
                               app.getCompany().getName().equals(companyName))
                .collect(Collectors.toList());

        if (pendingApps.isEmpty()) return false;

        IPOApplication application = pendingApps.get(0);
        application.setStatus(null); // Break status before removal
        Customer appCustomer = application.getCustomer();
        Company appCompany = application.getCompany();
        applications.remove(application);
        if (appCustomer != null) appCustomer.removeApplication(application);
        if (appCompany != null) appCompany.removeApplication(application);
        return true;
    }

    // Helper methods for email composition and sending
    private void sendApprovalEmails(IPOApplication application) {
        String customerEmail = composeCustomerEmail(application);
        String companyEmail = composeCompanyEmail(application);
        emailService.sendEmail(application.getCustomer().getEmail(), "IPO Application Approved", customerEmail);
        emailService.sendEmail("company@contact.com", "New IPO Application", companyEmail);
    }

    private void sendRejectionEmail(IPOApplication application) {
        String content = composeRejectionEmail(application);
        emailService.sendEmail(application.getCustomer().getEmail(), "IPO Application Rejected", content);
    }

    private String composeCustomerEmail(IPOApplication application) {
        return "Dear " + application.getCustomer().getName() + ",\n\n" +
               "Your IPO application for " + application.getCompany().getName() + " has been approved.\n" +
               "Details:\n" +
               "  Shares: " + application.getNumberOfShares() + "\n" +
               "  Amount: " + application.getAmount() + "\n\n" +
               "Thank you.";
    }

    private String composeCompanyEmail(IPOApplication application) {
        Customer cust = application.getCustomer();
        return "New IPO Application Received:\n\n" +
               "Customer: " + cust.getName() + " " + cust.getSurname() + "\n" +
               "Email: " + cust.getEmail() + "\n" +
               "Phone: " + cust.getTelephone() + "\n" +
               "Shares: " + application.getNumberOfShares() + "\n" +
               "Amount: " + application.getAmount();
    }

    private String composeRejectionEmail(IPOApplication application) {
        return "Dear " + application.getCustomer().getName() + ",\n\n" +
               "Your IPO application for " + application.getCompany().getName() + " has been rejected.\n" +
               "Applied shares: " + application.getNumberOfShares() + "\n" +
               "Amount: " + application.getAmount() + "\n\n" +
               "Contact support for more information.";
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:42:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
