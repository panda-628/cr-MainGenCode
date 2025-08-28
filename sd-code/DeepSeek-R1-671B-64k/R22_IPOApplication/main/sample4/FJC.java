import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company for which customers can apply for an IPO.
 */
class Company {
    private String name;
    private String email;

public Company() {
    }
    public Company(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

/**
 * Represents the status of an IPO application.
 */
enum ApplicationStatus {
    PENDING, APPROVED, REJECTED, CANCELLED
}

/**
 * Represents a retail customer who can apply for IPOs.
 */
class Customer {
    private static final int MAX_FAILED_ATTEMPTS = 3;
    
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private int failedAttempts;
    private List<IPOApplication> applications = new ArrayList<>();

    // Getters and setters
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

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }

    public List<IPOApplication> getApplications() {
        return applications;
    }

    public void setApplications(List<IPOApplication> applications) {
        this.applications = applications;
    }

    /**
     * Checks if the customer is eligible to apply for IPOs.
     * Eligibility requires failed attempts to be below threshold.
     * 
     * @return true if eligible, false otherwise
     */
    public boolean isEligibleForIPO() {
        return failedAttempts < MAX_FAILED_ATTEMPTS;
    }

    /**
     * Checks if the customer has an approved application for a specific company.
     * 
     * @param company The company to check for approved applications
     * @return true if an approved application exists, false otherwise
     */
    public boolean hasApprovedApplicationFor(Company company) {
        for (IPOApplication app : applications) {
            if (app.getCompany().equals(company) && 
                app.getStatus() == ApplicationStatus.APPROVED) {
                return true;
            }
        }
        return false;
    }

    /**
     * Increments the customer's failed attempt count.
     * Called when application creation fails due to validation.
     */
    public void incrementFailedAttempts() {
        failedAttempts++;
    }

    /**
     * Adds an application to the customer's list and sets back-reference.
     * 
     * @param application The application to add
     */
    public void addApplication(IPOApplication application) {
        if (!applications.contains(application)) {
            applications.add(application);
            application.setCustomer(this);
        }
    }

    /**
     * Removes an application from the customer's list and clears back-reference.
     * 
     * @param application The application to remove
     */
    public void removeApplication(IPOApplication application) {
        if (applications.remove(application)) {
            application.setCustomer(null);
        }
    }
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
    private ApplicationStatus status = ApplicationStatus.PENDING;

    // Getters and setters
public IPOApplication() {
    }
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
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
 * Service for sending emails to customers and companies.
 */
class EmailService {
    /**
     * Sends an email with the specified content.
     * 
     * @param to Recipient email address
     * @param subject Email subject
     * @param body Email body content
     */
public EmailService() {
    }
    public void sendEmail(String to, String subject, String body) {
        // Actual email sending implementation would go here
    }
}

/**
 * Manages the IPO application process and business logic.
 */
class Bank {
    private EmailService emailService;

public Bank() {
    }
    public Bank(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Creates an IPO application after validating constraints.
     * <p>
     * Validates:
     * 1. Customer eligibility for IPO
     * 2. No existing approved application for same company
     * 3. Positive number of shares
     * 4. Non-null document
     * </p>
     * 
     * @param customer The customer applying for IPO
     * @param company The target company
     * @param numberOfShares Number of shares (>0)
     * @param amount The amount of money
     * @param document Legal allowance documentation (non-null)
     * @return true if application created successfully, false otherwise
     */
    public boolean createIPOApplication(Customer customer, Company company, 
                                       int numberOfShares, double amount, 
                                       String document) {
        // Validate constraints
        if (!customer.isEligibleForIPO() || 
            customer.hasApprovedApplicationFor(company) || 
            numberOfShares <= 0 || 
            document == null) {
            customer.incrementFailedAttempts();
            return false;
        }
        
        // Create new application
        IPOApplication application = new IPOApplication();
        application.setCompany(company);
        application.setNumberOfShares(numberOfShares);
        application.setAmount(amount);
        application.setDocument(document);
        
        // Maintain bidirectional relationship
        customer.addApplication(application);
        return true;
    }

    /**
     * Approves or rejects an application after verification.
     * <p>
     * For rejected applications: Sends rejection email to customer.
     * For approved applications: Sends confirmation emails to both customer and company.
     * </p>
     * 
     * @param application The application to process
     * @param isApproved true to approve, false to reject
     * @return true if operation succeeded, false otherwise
     */
    public boolean approveOrRejectApplication(IPOApplication application, boolean isApproved) {
        // Verify application is pending
        if (application.getStatus() != ApplicationStatus.PENDING) {
            return false;
        }
        
        if (isApproved) {
            // Verify customer eligibility at time of approval
            if (!application.getCustomer().isEligibleForIPO()) {
                return false;
            }
            application.setStatus(ApplicationStatus.APPROVED);
            sendApprovalEmailToCustomer(application);
            sendApprovalEmailToCompany(application);
        } else {
            application.setStatus(ApplicationStatus.REJECTED);
            sendRejectionEmailToCustomer(application);
        }
        return true;
    }

    /**
     * Retrieves count of processed (approved/rejected) applications for a customer.
     * 
     * @param customer The customer to report on
     * @return Total count of approved and rejected applications
     */
    public int retrieveApplicationCountSummary(Customer customer) {
        int count = 0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus() == ApplicationStatus.APPROVED || 
                app.getStatus() == ApplicationStatus.REJECTED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates total amount of approved applications for a customer.
     * 
     * @param customer The customer to report on
     * @return Sum of amounts from approved applications
     */
    public double queryTotalApprovedAmount(Customer customer) {
        double total = 0.0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending application for specific company.
     * 
     * @param customer The customer requesting cancellation
     * @param company The company whose application should be canceled
     * @return true if cancellation succeeded, false otherwise
     */
    public boolean cancelPendingApplication(Customer customer, Company company) {
        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompany().equals(company) && 
                app.getStatus() == ApplicationStatus.PENDING) {
                app.setStatus(ApplicationStatus.CANCELLED);
                customer.removeApplication(app);
                return true;
            }
        }
        return false;
    }

    // Email composition helpers
    private void sendRejectionEmailToCustomer(IPOApplication application) {
        Customer c = application.getCustomer();
        String subject = "IPO Application Rejected";
        String body = String.format(
            "Dear %s %s,\n\n" +
            "We regret to inform you that your IPO application for %s has been rejected.\n\n" +
            "Customer details:\nName: %s %s\nEmail: %s\nPhone: %s\n\n" +
            "Applied company: %s\nShares requested: %d\nAmount: %.2f",
            c.getName(), c.getSurname(), application.getCompany().getName(),
            c.getName(), c.getSurname(), c.getEmail(), c.getTelephone(),
            application.getCompany().getName(), application.getNumberOfShares(), application.getAmount()
        );
        emailService.sendEmail(c.getEmail(), subject, body);
    }

    private void sendApprovalEmailToCustomer(IPOApplication application) {
        Customer c = application.getCustomer();
        String subject = "IPO Application Approved";
        String body = String.format(
            "Dear %s %s,\n\n" +
            "Congratulations! Your IPO application for %s has been approved.\n\n" +
            "Transaction details:\nShares purchased: %d\nTotal amount: %.2f\n\n" +
            "Customer details:\nName: %s %s\nEmail: %s\nPhone: %s",
            c.getName(), c.getSurname(), application.getCompany().getName(),
            application.getNumberOfShares(), application.getAmount(),
            c.getName(), c.getSurname(), c.getEmail(), c.getTelephone()
        );
        emailService.sendEmail(c.getEmail(), subject, body);
    }

    private void sendApprovalEmailToCompany(IPOApplication application) {
        Customer c = application.getCustomer();
        Company comp = application.getCompany();
        String subject = "New IPO Application - " + c.getName() + " " + c.getSurname();
        String body = String.format(
            "New approved IPO application:\n\n" +
            "Customer details:\nName: %s %s\nEmail: %s\nPhone: %s\n\n" +
            "Company: %s\nShares purchased: %d\nTotal amount: %.2f",
            c.getName(), c.getSurname(), c.getEmail(), c.getTelephone(),
            comp.getName(), application.getNumberOfShares(), application.getAmount()
        );
        emailService.sendEmail(comp.getEmail(), subject, body);
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:39:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
