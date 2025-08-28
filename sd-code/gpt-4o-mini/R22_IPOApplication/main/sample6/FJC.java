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
    private List<IPOApplication> applications;
    private static final int MAX_FAILED_ATTEMPTS = 3;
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

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public List<IPOApplication> getApplications() { return applications; }

    /**
     * Creates an IPO application for the customer.
     * @param targetCompany The name of the company for the IPO.
     * @param numberOfShares The number of shares to apply for.
     * @param amount The amount of money for the application.
     * @param document The legal allowance documentation (non-null).
     * @return true if the application was created successfully, false otherwise.
     */
    public boolean createIPOApplication(String targetCompany, int numberOfShares, double amount, String document) {
        if (failedAttempts >= MAX_FAILED_ATTEMPTS) {
            return false; // Customer is restricted from applying
        }
        if (numberOfShares <= 0 || document == null) {
            return false; // Invalid application
        }
        for (IPOApplication app : applications) {
            if (app.getTargetCompany().equals(targetCompany) && app.getStatus() == IPOApplication.Status.PENDING) {
                return false; // Already have a pending application for this company
            }
        }
        IPOApplication application = new IPOApplication(targetCompany, numberOfShares, amount);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the count of applications that have been reviewed.
     * @return The total number of applications including approved and rejected.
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
     * Queries the total amount of approved IPO applications.
     * @return The sum of all approved application amounts.
     */
    public double queryTotalApprovedAmount() {
        double total = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() == IPOApplication.Status.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending application for a given company.
     * @param targetCompany The name of the company whose application is to be canceled.
     * @return true if the cancellation was successful, false otherwise.
     */
    public boolean cancelPendingApplication(String targetCompany) {
        for (IPOApplication app : applications) {
            if (app.getTargetCompany().equals(targetCompany) && app.getStatus() == IPOApplication.Status.PENDING) {
                app.setStatus(IPOApplication.Status.CANCELLED);
                return true;
            }
        }
        return false; // No pending application found
    }
}

/**
 * Represents an IPO application made by a customer.
 */
class IPOApplication {
 enum Status {
        PENDING, APPROVED, REJECTED, CANCELLED
    }

    private String targetCompany;
    private int numberOfShares;
    private double amount;
    private Status status;

public IPOApplication() {
        this.status = Status.PENDING;
    }
    public IPOApplication(String targetCompany, int numberOfShares, double amount) {
        this.targetCompany = targetCompany;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.status = Status.PENDING;
    }

    // Getters and Setters
    public String getTargetCompany() { return targetCompany; }
    public void setTargetCompany(String targetCompany) { this.targetCompany = targetCompany; }

    public int getNumberOfShares() { return numberOfShares; }
    public void setNumberOfShares(int numberOfShares) { this.numberOfShares = numberOfShares; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}

/**
 * Represents the bank that manages IPO applications.
 */
class Bank {
    /**
     * Approves or rejects an IPO application.
     * @param application The IPO application to process.
     * @param isApproved true if the application is approved, false if rejected.
     * @return true if the operation was successful, false otherwise.
     */
public Bank() {
    }
    public boolean processApplication(IPOApplication application, boolean isApproved) {
        if (isApproved) {
            application.setStatus(IPOApplication.Status.APPROVED);
            sendNotification(application, true);
            return true; // Application approved
        } else {
            application.setStatus(IPOApplication.Status.REJECTED);
            sendNotification(application, false);
            return true; // Application rejected
        }
    }

    /**
     * Sends notification emails based on the application status.
     * @param application The application for which to send notifications.
     * @param isApproved true if the application was approved, false if rejected.
     */
    private void sendNotification(IPOApplication application, boolean isApproved) {
        // Here we would implement the logic to send emails
        // For simplicity, we'll just simulate this with a message
        String statusMessage = isApproved ? "approved" : "rejected";
        String message = String.format("Application for %s has been %s.\nDetails: Shares: %d, Amount: %.2f",
                application.getTargetCompany(), statusMessage, application.getNumberOfShares(), application.getAmount());
        // System.out.println(message); // This would be replaced with actual email sending logic
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:20:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
