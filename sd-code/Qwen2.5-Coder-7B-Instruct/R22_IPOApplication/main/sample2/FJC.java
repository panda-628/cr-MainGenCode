import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a Customer who can apply for IPO.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private int failedAttempts;
    private Map<String, IPOApplication> applications;

    /**
     * Constructs a new Customer.
     *
     * @param name the customer's name
     * @param surname the customer's surname
     * @param email the customer's email address
     * @param telephoneNumber the customer's telephone number
     */
public Customer() {
        this.failedAttempts = 0;
        this.applications = new HashMap<>();
    }
    public Customer(String name, String surname, String email, String telephoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
        this.failedAttempts = 0;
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

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }

    public Map<String, IPOApplication> getApplications() {
        return applications;
    }

    public void setApplications(Map<String, IPOApplication> applications) {
        this.applications = applications;
    }

    /**
     * Creates an IPO application.
     *
     * @param targetCompany the company for which the application is made
     * @param numberOfShares the number of shares being applied for
     * @param amount the amount of money being paid
     * @param document the uploaded legal allowance documentation
     * @return true if the application is created successfully, false otherwise
     */
    public boolean createIPOApplication(String targetCompany, int numberOfShares, double amount, byte[] document) {
        if (numberOfShares <= 0 || document == null) {
            return false;
        }
        if (applications.containsKey(targetCompany)) {
            return false;
        }
        applications.put(targetCompany, new IPOApplication(this, targetCompany, numberOfShares, amount, document));
        return true;
    }

    /**
     * Retrieves a summary of the customer's application count.
     *
     * @return the total number of applications (approved, rejected, and pending)
     */
    public int getApplicationCountSummary() {
        return applications.size();
    }

    /**
     * Queries the total approved IPO application amount for the customer.
     *
     * @return the sum of all approved application amounts
     */
    public double queryTotalApprovedIPOAmount() {
        return applications.values().stream()
                .filter(IPOApplication::isApproved)
                .mapToDouble(IPOApplication::getAmount)
                .sum();
    }

    /**
     * Cancels a pending application.
     *
     * @param targetCompany the company for which the application is made
     * @return true if the cancellation is successful, false otherwise
     */
    public boolean cancelPendingApplication(String targetCompany) {
        IPOApplication application = applications.get(targetCompany);
        if (application != null && !application.isApproved() && !application.isRejected()) {
            applications.remove(targetCompany);
            return true;
        }
        return false;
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
    private byte[] document;
    private boolean approved;
    private boolean rejected;

    /**
     * Constructs a new IPOApplication.
     *
     * @param customer the customer who made the application
     * @param targetCompany the company for which the application is made
     * @param numberOfShares the number of shares being applied for
     * @param amount the amount of money being paid
     * @param document the uploaded legal allowance documentation
     */
public IPOApplication() {
        this.approved = false;
        this.rejected = false;
    }
    public IPOApplication(Customer customer, String targetCompany, int numberOfShares, double amount, byte[] document) {
        this.customer = customer;
        this.targetCompany = targetCompany;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.document = document;
        this.approved = false;
        this.rejected = false;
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

    public byte[] getDocument() {
        return document;
    }

    public void setDocument(byte[] document) {
        this.document = document;
    }

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public boolean isRejected() {
        return rejected;
    }

    public void setRejected(boolean rejected) {
        this.rejected = rejected;
    }

    /**
     * Approves the application.
     */
    public void approve() {
        this.approved = true;
        this.rejected = false;
        sendEmail("Approved", "Your application for " + targetCompany + " has been approved.");
    }

    /**
     * Rejects the application.
     */
    public void reject() {
        this.approved = false;
        this.rejected = true;
        sendEmail("Rejected", "Your application for " + targetCompany + " has been rejected.");
    }

    /**
     * Sends an email to the customer.
     *
     * @param subject the subject of the email
     * @param message the message of the email
     */
    private void sendEmail(String subject, String message) {
        // Implement email sending logic here
        System.out.println("Email sent to " + customer.getEmail() + ": " + subject + ", " + message);
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:19:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
