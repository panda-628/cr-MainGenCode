import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer applying for IPOs.
 */
class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private List<IpoApplication> applications;
    private int failedAttempts;

public Customer() {
        this.applications = new ArrayList<>();
        this.failedAttempts = 0;
    }
    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.applications = new ArrayList<>();
        this.failedAttempts = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public List<IpoApplication> getApplications() { return applications; }
    public int getFailedAttempts() { return failedAttempts; }
    public void incrementFailedAttempts() { this.failedAttempts++; }

    /**
     * Adds an IPO application to the customer's list.
     * @param application The IPO application to add.
     */
    public void addApplication(IpoApplication application) {
        this.applications.add(application);
    }
}

/**
 * Represents an IPO application.
 */
class IpoApplication {
    private Customer customer;
    private String companyName;
    private int numberOfShares;
    private double amount;
    private String document;
    private String status; // "pending", "approved", "rejected"

public IpoApplication() {
        this.status = "pending";
    }
    public IpoApplication(Customer customer, String companyName, int numberOfShares, double amount, String document) {
        this.customer = customer;
        this.companyName = companyName;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.document = document;
        this.status = "pending";
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public String getCompanyName() { return companyName; }
    public int getNumberOfShares() { return numberOfShares; }
    public double getAmount() { return amount; }
    public String getDocument() { return document; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

/**
 * Manages IPO applications and related operations.
 */
class BankSystem {
    private EmailService emailService;

    public BankSystem() {
        this.emailService = new EmailService();
    }

    /**
     * Creates an IPO application if the customer is eligible.
     * @param customer The customer applying for the IPO.
     * @param companyName The name of the company.
     * @param numberOfShares The number of shares to purchase (>0).
     * @param amount The amount of money to invest.
     * @param document Legal allowance documentation (non-null).
     * @return True if the application is created successfully, false otherwise.
     */
    public boolean createIpoApplication(Customer customer, String companyName, int numberOfShares, double amount, String document) {
        if (customer.getFailedAttempts() >= 3) {
            return false; // Customer restricted due to failed attempts
        }
        if (numberOfShares <= 0 || document == null || document.isEmpty()) {
            customer.incrementFailedAttempts();
            return false; // Invalid input
        }
        for (IpoApplication app : customer.getApplications()) {
            if (app.getCompanyName().equals(companyName) && !app.getStatus().equals("rejected")) {
                return false; // Duplicate application for the same company
            }
        }
        IpoApplication application = new IpoApplication(customer, companyName, numberOfShares, amount, document);
        customer.addApplication(application);
        return true;
    }

    /**
     * Approves or rejects an IPO application.
     * @param application The IPO application to approve or reject.
     * @param approve True to approve, false to reject.
     * @return True if the operation succeeds, false otherwise.
     */
    public boolean approveOrRejectApplication(IpoApplication application, boolean approve) {
        if (application == null || application.getStatus().equals("approved") || application.getStatus().equals("rejected")) {
            return false; // Application already processed
        }
        if (approve) {
            application.setStatus("approved");
            emailService.sendApprovalEmail(application);
            emailService.sendCompanyNotification(application);
        } else {
            application.setStatus("rejected");
            emailService.sendRejectionEmail(application);
        }
        return true;
    }

    /**
     * Retrieves the total number of IPO applications filed by a customer.
     * @param customer The customer whose applications are being counted.
     * @return The total number of applications (approved + rejected).
     */
    public int getApplicationCountSummary(Customer customer) {
        int count = 0;
        for (IpoApplication app : customer.getApplications()) {
            if (!app.getStatus().equals("pending")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total amount of approved IPO applications for a customer.
     * @param customer The customer whose approved amounts are being calculated.
     * @return The sum of all approved application amounts.
     */
    public double getTotalApprovedAmount(Customer customer) {
        double total = 0.0;
        for (IpoApplication app : customer.getApplications()) {
            if (app.getStatus().equals("approved")) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending IPO application.
     * @param customer The customer canceling the application.
     * @param companyName The name of the company for which the application was made.
     * @return True if the cancellation succeeds, false otherwise.
     */
    public boolean cancelPendingApplication(Customer customer, String companyName) {
        for (IpoApplication app : customer.getApplications()) {
            if (app.getCompanyName().equals(companyName) && app.getStatus().equals("pending")) {
                app.setStatus("canceled");
                return true;
            }
        }
        return false;
    }
}

/**
 * Handles email notifications.
 */
class EmailService {
    /**
     * Sends an approval email to the customer.
     * @param application The approved IPO application.
     */
public EmailService() {
    }
    public void sendApprovalEmail(IpoApplication application) {
        Customer customer = application.getCustomer();
        String content = String.format("Dear %s %s,\nYour IPO application for %s has been approved.\n" +
                "Number of Shares: %d\nAmount Paid: %.2f", customer.getName(), customer.getSurname(),
                application.getCompanyName(), application.getNumberOfShares(), application.getAmount());
        // Simulate sending email
    }

    /**
     * Sends a rejection email to the customer.
     * @param application The rejected IPO application.
     */
    public void sendRejectionEmail(IpoApplication application) {
        Customer customer = application.getCustomer();
        String content = String.format("Dear %s %s,\nYour IPO application for %s has been rejected.", customer.getName(),
                customer.getSurname(), application.getCompanyName());
        // Simulate sending email
    }

    /**
     * Sends a notification email to the company.
     * @param application The approved IPO application.
     */
    public void sendCompanyNotification(IpoApplication application) {
        String content = String.format("Notification for %s:\nCustomer %s %s has purchased %d shares for %.2f.",
                application.getCompanyName(), application.getCustomer().getName(),
                application.getCustomer().getSurname(), application.getNumberOfShares(), application.getAmount());
        // Simulate sending email
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:03:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
