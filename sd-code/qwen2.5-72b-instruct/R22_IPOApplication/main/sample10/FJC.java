import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer.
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
     * @param shares The number of shares (>0).
     * @param amount The amount of money to be invested.
     * @param document The legal allowance documentation (non-null).
     * @return true if the application is created successfully; otherwise, false.
     * @throws IllegalArgumentException if shares <= 0 or document is null.
     */
    public boolean createIPOApplication(String companyName, int shares, double amount, String document) {
        if (shares <= 0 || document == null) {
            throw new IllegalArgumentException("Invalid input: shares must be >0 and document must not be null.");
        }
        if (failedAttempts >= 3) {
            return false; // Restricted due to too many failed attempts.
        }
        if (hasApprovedApplicationForCompany(companyName)) {
            return false; // Already has an approved application for this company.
        }
        IPOApplication application = new IPOApplication(companyName, shares, amount, document);
        applications.add(application);
        return true;
    }

    /**
     * Checks if the customer has an approved application for the given company.
     * @param companyName The name of the company.
     * @return true if an approved application exists; otherwise, false.
     */
    private boolean hasApprovedApplicationForCompany(String companyName) {
        return applications.stream()
                .anyMatch(app -> app.getCompanyName().equals(companyName) && app.getStatus() == IPOApplication.Status.APPROVED);
    }

    /**
     * Retrieves the total number of IPO applications filed by the customer.
     * @return The count of all reviewed applications.
     */
    public int getApplicationCountSummary() {
        return (int) applications.stream()
                .filter(app -> app.getStatus() != IPOApplication.Status.PENDING)
                .count();
    }

    /**
     * Calculates the total amount of approved IPO purchases.
     * @return The sum of all approved application amounts.
     */
    public double getTotalApprovedAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == IPOApplication.Status.APPROVED)
                .mapToDouble(IPOApplication::getAmount)
                .sum();
    }

    /**
     * Cancels a pending IPO application.
     * @param companyName The name of the company for which the application was made.
     * @return true if the cancellation succeeds; otherwise, false.
     */
    public boolean cancelPendingApplication(String companyName) {
        return applications.removeIf(app -> app.getCompanyName().equals(companyName) && app.getStatus() == IPOApplication.Status.PENDING);
    }

    // Getter and Setter methods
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

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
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
}

/**
 * Represents an IPO application.
 */
 class IPOApplication {
 enum Status {
        PENDING, APPROVED, REJECTED
    }

    private String companyName;
    private int shares;
    private double amount;
    private String document;
    private Status status;

public IPOApplication() {
        this.status = Status.PENDING;
    }
    public IPOApplication(String companyName, int shares, double amount, String document) {
        this.companyName = companyName;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = Status.PENDING;
    }

    // Getter and Setter methods
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public int getShares() {
        return shares;
    }

    public void setShares(int shares) {
        this.shares = shares;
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

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}

/**
 * Represents the bank managing IPO applications.
 */
 class Bank {
    /**
     * Approves or rejects an IPO application.
     * @param application The IPO application to be processed.
     * @param isApproved Whether the application is approved.
     * @return true if the operation succeeds; otherwise, false.
     */
public Bank() {
    }
    public boolean approveOrRejectApplication(IPOApplication application, boolean isApproved) {
        if (application == null) {
            throw new IllegalArgumentException("Application cannot be null.");
        }
        if (application.getStatus() != IPOApplication.Status.PENDING) {
            return false; // Only pending applications can be processed.
        }
        if (isApproved) {
            application.setStatus(IPOApplication.Status.APPROVED);
            sendApprovalEmails(application);
        } else {
            application.setStatus(IPOApplication.Status.REJECTED);
            sendRejectionNotice(application);
        }
        return true;
    }

    /**
     * Sends a rejection notice to the customer.
     * @param application The rejected IPO application.
     */
    private void sendRejectionNotice(IPOApplication application) {
        // Email content logic here
    }

    /**
     * Sends approval emails to the customer and the company.
     * @param application The approved IPO application.
     */
    private void sendApprovalEmails(IPOApplication application) {
        // Email content logic here
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:12:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
