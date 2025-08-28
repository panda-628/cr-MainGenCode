import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer eligible for applying for IPOs.
 */
class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private List<IPOApplication> applications;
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

    public List<IPOApplication> getApplications() { return applications; }
    
    public int getFailedAttempts() { return failedAttempts; }
    public void incrementFailedAttempts() { this.failedAttempts++; }
    public void resetFailedAttempts() { this.failedAttempts = 0; }

    /**
     * Applies for an IPO application.
     * @param companyName the name of the company for the IPO
     * @param numberOfShares the number of shares to apply for (must be > 0)
     * @param amountPaid the amount of money paid for shares
     * @param document the legal documentation uploaded
     * @return true if the application is successfully created, false otherwise
     */
    public boolean applyForIPO(String companyName, int numberOfShares, double amountPaid, String document) {
        if (numberOfShares <= 0 || document == null || !isEligible()) {
            incrementFailedAttempts();
            return false;
        }
        
        if (hasApprovedApplication(companyName)) {
            return false; // Already has an approved application for this company
        }
        
        IPOApplication application = new IPOApplication(companyName, numberOfShares, amountPaid, "pending");
        applications.add(application);
        return true;
    }

    /**
     * Checks if the customer is eligible to apply for IPOs.
     * @return true if eligible, false otherwise
     */
    public boolean isEligible() {
        return failedAttempts < 3; // Limit of 3 failed attempts
    }

    /**
     * Checks if the customer has an approved application for a specific company.
     * @param companyName the name of the company to check against
     * @return true if there's an approved application, false otherwise
     */
    private boolean hasApprovedApplication(String companyName) {
        return applications.stream()
                .anyMatch(app -> app.getCompanyName().equals(companyName) && app.getStatus().equals("approved"));
    }

    /**
     * Retrieves the total count of applications filed by the customer.
     * @return the number of applications filed (approved and rejected)
     */
    public int getApplicationCountSummary() {
        return (int) applications.stream().filter(app -> !app.getStatus().equals("pending")).count();
    }

    /**
     * Cancels a pending application for a specific company.
     * @param companyName the name of the company whose application is to be canceled
     * @return true if the cancellation is successful, false otherwise
     */
    public boolean cancelPendingApplication(String companyName) {
        return applications.removeIf(app -> app.getCompanyName().equals(companyName) && app.getStatus().equals("pending"));
    }
}

/**
 * Represents an IPO application made by a customer.
 */
class IPOApplication {
    private String companyName;
    private int numberOfShares;
    private double amountPaid;
    private String status; // "pending", "approved", "rejected"

public IPOApplication() {
    }
    public IPOApplication(String companyName, int numberOfShares, double amountPaid, String status) {
        this.companyName = companyName;
        this.numberOfShares = numberOfShares;
        this.amountPaid = amountPaid;
        this.status = status;
    }

    // Getters and Setters
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public int getNumberOfShares() { return numberOfShares; }
    public void setNumberOfShares(int numberOfShares) { this.numberOfShares = numberOfShares; }

    public double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(double amountPaid) { this.amountPaid = amountPaid; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

/**
 * Represents a bank that processes IPO applications.
 */
class Bank {
    /**
     * Approves or rejects an IPO application after verification.
     * @param application the IPO application to process
     * @return true if the application is approved, false if rejected
     */
public Bank() {
    }
    public boolean processApplication(IPOApplication application) {
        if ("pending".equals(application.getStatus())) {
            // Here we would do some checks to verify if the customer can apply
            // For simplicity, let's assume we approve it
            application.setStatus("approved");
            sendEmail(application, true);
            return true; // Approved
        } else {
            application.setStatus("rejected");
            sendEmail(application, false);
            return false; // Rejected
        }
    }

    /**
     * Sends an email notification to the customer and the company.
     * @param application the IPO application that was processed
     * @param isApproved true if the application is approved, false if rejected
     */
    private void sendEmail(IPOApplication application, boolean isApproved) {
        String emailMessage = String.format("Dear Customer, your application for %s has been %s.\n" +
                "Details:\n - Number of Shares: %d\n - Amount Paid: %.2f",
                application.getCompanyName(), (isApproved ? "approved" : "rejected"),
                application.getNumberOfShares(), application.getAmountPaid());
        // Here we would actually send the email
        // For now, we'll just assume it's sent
    }

    /**
     * Retrieves the total approved applications amount for a customer.
     * @param customer the customer whose applications are being queried
     * @return the sum of all approved application amounts
     */
    public double queryTotalApprovedAmount(Customer customer) {
        return customer.getApplications().stream()
                .filter(app -> "approved".equals(app.getStatus()))
                .mapToDouble(IPOApplication::getAmountPaid)
                .sum();
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:29:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
