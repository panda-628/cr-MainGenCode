import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a customer applying for an IPO.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
    private boolean isEligibleForIPO;
    private Map<String, IPOApplication> applications;

public Customer() {
        this.isEligibleForIPO = true;
        this.applications = new HashMap<>();
    }
    public Customer(String name, String surname, String email, String phoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.isEligibleForIPO = true;
        this.applications = new HashMap<>();
    }

    // Getters and Setters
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isEligibleForIPO() {
        return isEligibleForIPO;
    }

    public void setEligibleForIPO(boolean eligibleForIPO) {
        isEligibleForIPO = eligibleForIPO;
    }

    public Map<String, IPOApplication> getApplications() {
        return applications;
    }

    // Methods to manage applications
    /**
     * Create an IPO application.
     * @param targetCompany The name of the target company.
     * @param numberOfShares The number of shares to be purchased.
     * @param amount The amount of money to be paid.
     * @param document The legal allowance documentation.
     * @return true if the application is created successfully, false otherwise.
     */
    public boolean createIPOApplication(String targetCompany, int numberOfShares, double amount, String document) {
        if (!isEligibleForIPO || applications.containsKey(targetCompany)) {
            return false;
        }
        IPOApplication application = new IPOApplication(this, targetCompany, numberOfShares, amount, document);
        applications.put(targetCompany, application);
        return true;
    }

    /**
     * Retrieve a customer's application-count summary.
     * @return The count of applications filed in total.
     */
    public int getApplicationCountSummary() {
        return applications.size();
    }

    /**
     * Query the total approval amount for a customer.
     * @return The sum of all approved application amounts.
     */
    public double getTotalApprovalAmount() {
        double total = 0;
        for (IPOApplication application : applications.values()) {
            if (application.isApproved()) {
                total += application.getAmount();
            }
        }
        return total;
    }
}

/**
 * Represents an IPO application.
 */
 class IPOApplication {
    private Customer customer;
    private String targetCompany;
    private int numberOfShares;
    private double amount;
    private String document;
    private boolean isApproved;
    private boolean isRejected;

public IPOApplication() {
        this.isApproved = false;
        this.isRejected = false;
    }
    public IPOApplication(Customer customer, String targetCompany, int numberOfShares, double amount, String document) {
        this.customer = customer;
        this.targetCompany = targetCompany;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.document = document;
        this.isApproved = false;
        this.isRejected = false;
    }

    // Getters and Setters
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getTargetCompany() {
        return targetCompany;
    }

    public void setTargetCompany(String targetCompany) {
        this.targetCompany = targetCompany;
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

    public boolean isApproved() {
        return isApproved;
    }

    public void setApproved(boolean approved) {
        isApproved = approved;
    }

    public boolean isRejected() {
        return isRejected;
    }

    public void setRejected(boolean rejected) {
        isRejected = rejected;
    }

    // Methods to manage application status
    /**
     * Approve the application.
     * @param bankEmail The bank's email to send the approval notice.
     * @return true if the application is approved successfully, false otherwise.
     */
    public boolean approve(String bankEmail) {
        if (isApproved || isRejected) {
            return false;
        }
        isApproved = true;
        sendApprovalEmail(bankEmail);
        return true;
    }

    /**
     * Reject the application.
     * @param bankEmail The bank's email to send the rejection notice.
     * @return true if the application is rejected successfully, false otherwise.
     */
    public boolean reject(String bankEmail) {
        if (isApproved || isRejected) {
            return false;
        }
        isRejected = true;
        sendRejectionEmail(bankEmail);
        return true;
    }

    /**
     * Send an approval email to the customer.
     * @param bankEmail The bank's email to send the email.
     */
    private void sendApprovalEmail(String bankEmail) {
        String message = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                         "Your IPO application for " + targetCompany + " has been approved.\n" +
                         "Number of shares: " + numberOfShares + "\n" +
                         "Amount paid: " + amount + "\n" +
                         "Thank you for using our service.\n" +
                         "Best regards,\n" +
                         "Bank";
        System.out.println("Email sent to " + customer.getEmail() + ": " + message);
        System.out.println("Email sent to " + bankEmail + ": " + message);
    }

    /**
     * Send a rejection email to the customer.
     * @param bankEmail The bank's email to send the email.
     */
    private void sendRejectionEmail(String bankEmail) {
        String message = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                         "Your IPO application for " + targetCompany + " has been rejected.\n" +
                         "Thank you for using our service.\n" +
                         "Best regards,\n" +
                         "Bank";
        System.out.println("Email sent to " + customer.getEmail() + ": " + message);
        System.out.println("Email sent to " + bankEmail + ": " + message);
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:22:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
