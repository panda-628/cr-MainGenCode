import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the system.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean isRetail;
    private int failedAttempts;
    private boolean restricted;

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
    
    public boolean isRestricted() { return restricted; }
    public void setRestricted(boolean restricted) { this.restricted = restricted; }

    /**
     * Checks if the customer is eligible to apply for an IPO.
     * Eligibility requires the customer to be a retail customer and not restricted.
     * @return true if eligible, false otherwise
     */
    public boolean isEligibleForIpo() {
        return isRetail && !restricted;
    }

    /**
     * Records a failed application attempt and restricts the customer if attempts exceed threshold.
     */
    public void recordFailedAttempt() {
        failedAttempts++;
        if (failedAttempts >= 3) {
            restricted = true;
        }
    }

    /**
     * Resets restriction status and failed attempts counter.
     */
    public void resetRestriction() {
        restricted = false;
        failedAttempts = 0;
    }
}

/**
 * Represents the status of an IPO application.
 */
enum ApplicationStatus {
    PENDING, APPROVED, REJECTED, CANCELLED
}

/**
 * Represents an IPO application.
 */
 class IPOApplication {
    private Customer customer;
    private String companyName;
    private int numberOfShares;
    private double amount;
    private String document;
    private ApplicationStatus status;

public IPOApplication() {
    }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    
    public int getNumberOfShares() { return numberOfShares; }
    public void setNumberOfShares(int numberOfShares) { this.numberOfShares = numberOfShares; }
    
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    
    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }
    
    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
}

/**
 * Represents an email message.
 */
class Email {
    private String recipient;
    private String subject;
    private String content;

public Email() {
    }
    public Email(String recipient, String subject, String content) {
        this.recipient = recipient;
        this.subject = subject;
        this.content = content;
    }

    public String getRecipient() { return recipient; }
    public String getSubject() { return subject; }
    public String getContent() { return content; }
}

/**
 * Service for sending emails (simulated for testing).
 */
class EmailService {
    private List<Email> sentEmails = new ArrayList<>();

    /**
     * Simulates sending an email by storing it in the sent emails list.
     * @param recipient Email recipient
     * @param subject Email subject
     * @param content Email content
     */
public EmailService() {
    }
    public void sendEmail(String recipient, String subject, String content) {
        sentEmails.add(new Email(recipient, subject, content));
    }

    public List<Email> getSentEmails() { return sentEmails; }
    public void clearSentEmails() { sentEmails.clear(); }
}

/**
 * Main system for managing IPO applications.
 */
 class BankSystem {
    private List<IPOApplication> applications = new ArrayList<>();
    private EmailService emailService = new EmailService();

    /**
     * Creates a new IPO application.
     * @param customer The customer applying for the IPO
     * @param companyName The target company name
     * @param numberOfShares Number of shares to purchase (must be >0)
     * @param amount The amount of money to be paid
     * @param document Legal allowance documentation (non-null)
     * @return true if application was created successfully, false otherwise
     */
    public boolean createIpoApplication(Customer customer, String companyName, 
                                      int numberOfShares, double amount, String document) {
        // Validate inputs
        if (customer == null || companyName == null || document == null || 
            numberOfShares <= 0 || amount <= 0) {
            return false;
        }

        // Check eligibility and existing approved application
public BankSystem() {
        }
        if (!customer.isEligibleForIpo() || hasApprovedApplication(customer, companyName)) {
            customer.recordFailedAttempt();
            return false;
        }

        // Create and store new application
        IPOApplication app = new IPOApplication();
        app.setCustomer(customer);
        app.setCompanyName(companyName);
        app.setNumberOfShares(numberOfShares);
        app.setAmount(amount);
        app.setDocument(document);
        app.setStatus(ApplicationStatus.PENDING);
        applications.add(app);
        return true;
    }

    /**
     * Approves or rejects an application.
     * @param application The application to process
     * @param approval true to approve, false to reject
     * @return true if operation succeeded, false otherwise
     */
    public boolean approveOrRejectApplication(IPOApplication application, boolean approval) {
        if (application == null || application.getStatus() != ApplicationStatus.PENDING) {
            return false;
        }

        if (approval) {
            if (!application.getCustomer().isEligibleForIpo()) {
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
     * Retrieves the count of processed applications for a customer.
     * @param customer The customer to query
     * @return Number of APPROVED or REJECTED applications
     */
    public int retrieveApplicationCountSummary(Customer customer) {
        return (int) applications.stream()
            .filter(app -> app.getCustomer().equals(customer))
            .filter(app -> app.getStatus() == ApplicationStatus.APPROVED || 
                          app.getStatus() == ApplicationStatus.REJECTED)
            .count();
    }

    /**
     * Calculates the total amount from approved applications.
     * @param customer The customer to query
     * @return Sum of amounts from approved applications
     */
    public double queryTotalApprovedAmount(Customer customer) {
        return applications.stream()
            .filter(app -> app.getCustomer().equals(customer))
            .filter(app -> app.getStatus() == ApplicationStatus.APPROVED)
            .mapToDouble(IPOApplication::getAmount)
            .sum();
    }

    /**
     * Cancels a pending application.
     * @param customer The customer requesting cancellation
     * @param companyName The company name for the application
     * @return true if cancellation succeeded, false otherwise
     */
    public boolean cancelPendingApplication(Customer customer, String companyName) {
        return applications.stream()
            .filter(app -> app.getCustomer().equals(customer))
            .filter(app -> app.getCompanyName().equals(companyName))
            .filter(app -> app.getStatus() == ApplicationStatus.PENDING)
            .findFirst()
            .map(app -> {
                app.setStatus(ApplicationStatus.CANCELLED);
                return true;
            })
            .orElse(false);
    }

    /* Helper Methods */
    private boolean hasApprovedApplication(Customer customer, String companyName) {
        return applications.stream()
            .anyMatch(app -> app.getCustomer().equals(customer) && 
                             app.getCompanyName().equals(companyName) && 
                             app.getStatus() == ApplicationStatus.APPROVED);
    }

    private void sendApprovalEmails(IPOApplication application) {
        String customerEmail = generateCustomerApprovalEmail(application);
        String companyEmail = generateCompanyApprovalEmail(application);
        emailService.sendEmail(application.getCustomer().getEmail(), 
                              "IPO Application Approved", customerEmail);
        emailService.sendEmail("compliance@" + application.getCompanyName().toLowerCase() + ".com", 
                              "New Shareholder Notification", companyEmail);
    }

    private void sendRejectionEmail(IPOApplication application) {
        String content = generateRejectionEmail(application);
        emailService.sendEmail(application.getCustomer().getEmail(), 
                              "IPO Application Rejected", content);
    }

    private String generateCustomerApprovalEmail(IPOApplication app) {
        return String.format(
            "Dear %s %s,\n\n" +
            "Your IPO application for %s has been approved.\n" +
            "Shares Purchased: %,d\n" +
            "Amount Paid: $%,.2f\n\n" +
            "Regards,\nBanking Team",
            app.getCustomer().getName(), app.getCustomer().getSurname(),
            app.getCompanyName(), app.getNumberOfShares(), app.getAmount()
        );
    }

    private String generateCompanyApprovalEmail(IPOApplication app) {
        return String.format(
            "To %s Compliance Department,\n\n" +
            "A new shareholder has been approved:\n\n" +
            "Name: %s %s\n" +
            "Email: %s\n" +
            "Phone: %s\n" +
            "Shares: %,d\n" +
            "Investment: $%,.2f\n\n" +
            "Regards,\nBanking Team",
            app.getCompanyName(), app.getCustomer().getName(), 
            app.getCustomer().getSurname(), app.getCustomer().getEmail(),
            app.getCustomer().getTelephone(), app.getNumberOfShares(), app.getAmount()
        );
    }

    private String generateRejectionEmail(IPOApplication app) {
        return String.format(
            "Dear %s %s,\n\n" +
            "We regret to inform you that your IPO application for %s " +
            "has been rejected by the company.\n\n" +
            "Regards,\nBanking Team",
            app.getCustomer().getName(), app.getCustomer().getSurname(),
            app.getCompanyName()
        );
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:47:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
