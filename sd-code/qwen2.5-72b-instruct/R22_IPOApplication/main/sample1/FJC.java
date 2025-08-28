import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer applying for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private List<IPOApplication> applications;
    private int failedAttempts;

public Customer() {
        this.applications = new ArrayList<>();
        this.failedAttempts = 0;
    }
    public Customer(String name, String surname, String email, String telephoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
        this.applications = new ArrayList<>();
        this.failedAttempts = 0;
    }

    /**
     * Creates an IPO application if the customer is eligible.
     * @param companyName The name of the company for which the IPO is applied.
     * @param numberOfShares The number of shares to purchase (>0).
     * @param amount The amount of money to invest.
     * @param document The legal allowance document (non-null).
     * @return True if the application is created successfully, false otherwise.
     * @throws IllegalArgumentException If the input parameters are invalid.
     */
    public boolean createIPOApplication(String companyName, int numberOfShares, double amount, String document) {
        if (failedAttempts >= 3) {
            throw new IllegalStateException("Customer is restricted from applying. Please contact the call center.");
        }
        if (numberOfShares <= 0 || document == null || document.isEmpty()) {
            failedAttempts++;
            return false;
        }
        for (IPOApplication app : applications) {
            if (app.getCompanyName().equals(companyName) && app.getStatus() == IPOApplication.Status.APPROVED) {
                return false; // Already has an approved application for this company
            }
        }
        IPOApplication application = new IPOApplication(companyName, numberOfShares, amount, document);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the total number of IPO applications filed by the customer.
     * @return The total number of applications (approved + rejected). Returns 0 if no applications exist.
     */
    public int getApplicationCountSummary() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() != IPOApplication.Status.PENDING) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the total amount of approved IPO applications for the customer.
     * @return The sum of all approved application amounts. Returns 0 if no approved applications exist.
     */
    public double getTotalApprovedAmount() {
        double total = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() == IPOApplication.Status.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending IPO application for a specific company.
     * @param companyName The name of the company for which the application is canceled.
     * @return True if the cancellation succeeds, false otherwise.
     */
    public boolean cancelPendingApplication(String companyName) {
        for (IPOApplication app : applications) {
            if (app.getCompanyName().equals(companyName) && app.getStatus() == IPOApplication.Status.PENDING) {
                applications.remove(app);
                return true;
            }
        }
        return false;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelephoneNumber() { return telephoneNumber; }
    public void setTelephoneNumber(String telephoneNumber) { this.telephoneNumber = telephoneNumber; }
    public List<IPOApplication> getApplications() { return applications; }
}

/**
 * Represents an IPO application.
 */
class IPOApplication {
 enum Status { PENDING, APPROVED, REJECTED }

    private String companyName;
    private int numberOfShares;
    private double amount;
    private String document;
    private Status status;

public IPOApplication() {
        this.status = Status.PENDING;
    }
    public IPOApplication(String companyName, int numberOfShares, double amount, String document) {
        this.companyName = companyName;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.document = document;
        this.status = Status.PENDING;
    }

    // Getters and Setters
    public String getCompanyName() { return companyName; }
    public int getNumberOfShares() { return numberOfShares; }
    public double getAmount() { return amount; }
    public String getDocument() { return document; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}

/**
 * Represents the bank managing IPO applications.
 */
class Bank {
    private EmailService emailService;

public Bank() {
    }
    public Bank(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Approves or rejects an IPO application and sends emails accordingly.
     * @param application The IPO application to be approved or rejected.
     * @param approve True to approve, false to reject.
     * @return True if the operation succeeds, false otherwise.
     */
    public boolean approveOrRejectApplication(IPOApplication application, boolean approve) {
        if (application.getStatus() != IPOApplication.Status.PENDING) {
            return false; // Application is not pending
        }
        if (approve) {
            application.setStatus(IPOApplication.Status.APPROVED);
            sendApprovalEmails(application);
        } else {
            application.setStatus(IPOApplication.Status.REJECTED);
            sendRejectionEmail(application);
        }
        return true;
    }

    private void sendApprovalEmails(IPOApplication application) {
        String customerEmailContent = emailService.generateEmailContent(application, true);
        String companyEmailContent = emailService.generateEmailContent(application, false);
        emailService.sendEmail("customer@example.com", "IPO Application Approved", customerEmailContent);
        emailService.sendEmail("company@example.com", "IPO Application Approved", companyEmailContent);
    }

    private void sendRejectionEmail(IPOApplication application) {
        String rejectionEmailContent = emailService.generateEmailContent(application, true);
        emailService.sendEmail("customer@example.com", "IPO Application Rejected", rejectionEmailContent);
    }
}

/**
 * Handles email generation and sending.
 */
class EmailService {
    /**
     * Generates email content for an IPO application.
     * @param application The IPO application.
     * @param isForCustomer True if the email is for the customer, false if for the company.
     * @return The generated email content.
     */
public EmailService() {
    }
    public String generateEmailContent(IPOApplication application, boolean isForCustomer) {
        StringBuilder content = new StringBuilder();
        if (isForCustomer) {
            content.append("Dear Customer,\n");
            content.append("Your IPO application details:\n");
            content.append("Company Name: ").append(application.getCompanyName()).append("\n");
            content.append("Number of Shares: ").append(application.getNumberOfShares()).append("\n");
            content.append("Amount Paid: ").append(application.getAmount()).append("\n");
        } else {
            content.append("Dear Company,\n");
            content.append("A customer has applied for your IPO.\n");
            content.append("Number of Shares: ").append(application.getNumberOfShares()).append("\n");
            content.append("Amount Paid: ").append(application.getAmount()).append("\n");
        }
        return content.toString();
    }

    /**
     * Sends an email to the specified recipient.
     * @param recipientEmail The recipient's email address.
     * @param subject The email subject.
     * @param body The email body.
     */
    public void sendEmail(String recipientEmail, String subject, String body) {
        // Simulate email sending
        System.out.println("Email sent to: " + recipientEmail);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:11:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
