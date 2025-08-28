import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPOs.
 */
class Customer {
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
    private List<IPOApplication> applications;
    private int failedAttempts;

public Customer() {
        this.applications = new ArrayList<>();
        this.failedAttempts = 0;
    }
    public Customer(String name, String surname, String email, String phoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.applications = new ArrayList<>();
        this.failedAttempts = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public List<IPOApplication> getApplications() { return applications; }
    public int getFailedAttempts() { return failedAttempts; }

    public void addFailedAttempt() { this.failedAttempts++; }
    public void resetFailedAttempts() { this.failedAttempts = 0; }

    /**
     * Applies for an IPO if the customer is eligible.
     * @param targetCompany the name of the company for the IPO
     * @param shares the number of shares to apply for
     * @param amount the amount of money for the application
     * @param document the legal allowance documentation
     * @return true if the application is created successfully, false otherwise
     */
    public boolean applyForIPO(String targetCompany, int shares, double amount, String document) {
        if (failedAttempts > 3) {
            return false; // Restricted from applying
        }
        for (IPOApplication app : applications) {
            if (app.getTargetCompany().equals(targetCompany) && app.getStatus() == IPOStatus.PENDING) {
                return false; // Existing application for the same company
            }
        }
        if (shares > 0 && document != null) {
            IPOApplication newApplication = new IPOApplication(targetCompany, shares, amount);
            applications.add(newApplication);
            return true;
        }
        return false;
    }

    /**
     * Cancels a pending IPO application.
     * @param targetCompany the name of the company for the IPO
     * @return true if cancellation is successful, false otherwise
     */
    public boolean cancelApplication(String targetCompany) {
        for (IPOApplication app : applications) {
            if (app.getTargetCompany().equals(targetCompany) && app.getStatus() == IPOStatus.PENDING) {
                app.setStatus(IPOStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the total count of applications that have been approved or rejected.
     * @return the count of applications
     */
    public int getApplicationCount() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() == IPOStatus.APPROVED || app.getStatus() == IPOStatus.REJECTED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Queries the total amount of approved IPO applications.
     * @return the sum of amounts of approved applications
     */
    public double getApprovedAmount() {
        double total = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() == IPOStatus.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }
}

/**
 * Represents an IPO application.
 */
class IPOApplication {
    private String targetCompany;
    private int shares;
    private double amount;
    private IPOStatus status;

public IPOApplication() {
    }
    public IPOApplication(String targetCompany, int shares, double amount) {
        this.targetCompany = targetCompany;
        this.shares = shares;
        this.amount = amount;
        this.status = IPOStatus.PENDING; // Default status
    }

    // Getters and Setters
    public String getTargetCompany() { return targetCompany; }
    public int getShares() { return shares; }
    public double getAmount() { return amount; }
    public IPOStatus getStatus() { return status; }
    public void setStatus(IPOStatus status) { this.status = status; }
}

/**
 * Enum representing the status of an IPO application.
 */
enum IPOStatus {
    PENDING,
    APPROVED,
    REJECTED,
    CANCELLED
}

/**
 * Represents a bank which processes IPO applications.
 */
class Bank {

    /**
     * Approves an IPO application and sends notifications.
     * @param application the IPO application to be approved
     * @param customer the customer who made the application
     * @return true if approval is successful, false otherwise
     */
public Bank() {
    }
    public boolean approveApplication(IPOApplication application, Customer customer) {
        if (application.getStatus() == IPOStatus.PENDING) {
            application.setStatus(IPOStatus.APPROVED);
            // Logic to send emails to customer and company
            sendApprovalEmail(customer, application);
            return true;
        }
        return false;
    }

    /**
     * Rejects an IPO application and sends a rejection notice to the customer.
     * @param application the IPO application to be rejected
     * @param customer the customer who made the application
     * @return true if rejection is successful, false otherwise
     */
    public boolean rejectApplication(IPOApplication application, Customer customer) {
        if (application.getStatus() == IPOStatus.PENDING) {
            application.setStatus(IPOStatus.REJECTED);
            sendRejectionEmail(customer, application);
            return true;
        }
        return false;
    }

    private void sendApprovalEmail(Customer customer, IPOApplication application) {
        // Logic to send approval email
        // Email content includes customer's personal details and application details
    }

    private void sendRejectionEmail(Customer customer, IPOApplication application) {
        // Logic to send rejection email
        // Email content includes a rejection notice
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:17:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
