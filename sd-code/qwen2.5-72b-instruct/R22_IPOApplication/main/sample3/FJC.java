import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer who can apply for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private int failedAttempts;
    private List<IPOApplication> applications;

public Customer() {
        this.failedAttempts = 0;
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.failedAttempts = 0;
        this.applications = new ArrayList<>();
    }

    /**
     * Create an IPO application.
     * @param companyName The name of the company for which the IPO is being applied.
     * @param shares The number of shares (>0) being applied for.
     * @param amount The amount of money being paid for the shares.
     * @param document Legal allowance documentation (non-null).
     * @return true if the application is created successfully, false otherwise.
     * @throws IllegalArgumentException if shares <= 0 or document is null.
     */
    public boolean createIPOApplication(String companyName, int shares, double amount, String document) {
        if (shares <= 0 || document == null) {
            throw new IllegalArgumentException("Shares must be >0 and document must not be null.");
        }
        if (failedAttempts >= 3) {
            return false; // Restricted due to too many failed attempts.
        }
        if (applications.stream().anyMatch(app -> app.getCompanyName().equals(companyName) && app.isApproved())) {
            return false; // Already has an approved application for this company.
        }
        IPOApplication application = new IPOApplication(companyName, shares, amount, document);
        applications.add(application);
        return true;
    }

    /**
     * Retrieve the total number of IPO applications filed by the customer.
     * @return The total number of applications (approved or rejected).
     */
    public int getApplicationCountSummary() {
        return (int) applications.stream()
                .filter(app -> app.getStatus() != IPOApplication.Status.PENDING)
                .count();
    }

    /**
     * Query the total approved IPO application amount for the customer.
     * @return The sum of all approved IPO application amounts.
     */
    public double getTotalApprovedAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == IPOApplication.Status.APPROVED)
                .mapToDouble(IPOApplication::getAmount)
                .sum();
    }

    /**
     * Cancel a pending IPO application.
     * @param companyName The name of the company for which the application was made.
     * @return true if the cancellation succeeds, false otherwise.
     */
    public boolean cancelPendingApplication(String companyName) {
        return applications.removeIf(app -> app.getCompanyName().equals(companyName) && app.isPending());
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
}

/**
 * Represents an IPO application made by a customer.
 */
 class IPOApplication {
 enum Status { PENDING, APPROVED, REJECTED }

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

    /**
     * Approve the IPO application.
     * @return true if the application is approved successfully, false otherwise.
     */
    public boolean approve() {
        if (this.status == Status.PENDING) {
            this.status = Status.APPROVED;
            Bank.sendEmail(this); // Send approval emails.
            return true;
        }
        return false;
    }

    /**
     * Reject the IPO application.
     * @return true if the application is rejected successfully, false otherwise.
     */
    public boolean reject() {
        if (this.status == Status.PENDING) {
            this.status = Status.REJECTED;
            Bank.sendRejectionEmail(this); // Send rejection email.
            return true;
        }
        return false;
    }

    /**
     * Check if the application is still pending.
     * @return true if the application is pending, false otherwise.
     */
    public boolean isPending() {
        return this.status == Status.PENDING;
    }

    // Getters
    public String getCompanyName() {
        return companyName;
    }

    public int getShares() {
        return shares;
    }

    public double getAmount() {
        return amount;
    }

    public String getDocument() {
        return document;
    }

    public Status getStatus() {
        return status;
    }
}

/**
 * Represents the bank that processes IPO applications.
 */
 class Bank {
    /**
     * Send emails to the customer and the company.
     * @param application The IPO application being processed.
     */
public Bank() {
    }
    public static void sendEmail(IPOApplication application) {
        // Email content logic
        String customerEmailContent = "Dear " + application.getCompanyName() + ",\n"
                + "Your IPO application has been approved.\n"
                + "Shares: " + application.getShares() + "\n"
                + "Amount: " + application.getAmount();
        String companyEmailContent = "Company " + application.getCompanyName() + ",\n"
                + "A customer has successfully applied for your IPO.";
        // Assume emails are sent via an external service.
    }

    /**
     * Send a rejection email to the customer.
     * @param application The IPO application being rejected.
     */
    public static void sendRejectionEmail(IPOApplication application) {
        String rejectionEmailContent = "Dear " + application.getCompanyName() + ",\n"
                + "Your IPO application has been rejected.";
        // Assume email is sent via an external service.
    }

    /**
     * Restrict a customer from applying due to too many failed attempts.
     * @param customer The customer to be restricted.
     */
    public static void restrictCustomer(Customer customer) {
        customer.setFailedAttempts(customer.getFailedAttempts() + 1);
        if (customer.getFailedAttempts() >= 3) {
            // Inform the customer to call the call center.
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:46:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R22_IPOApplication_sample3\src\FJC.java:40: 错误: 找不到符号
        if (applications.stream().anyMatch(app -> app.getCompanyName().equals(companyName) && app.isApproved())) {
                                                                                                 ^
  符号:   方法 isApproved()
  位置: 类型为IPOApplication的变量 app
1 个错误
=== END COMPILE LOG ===*/
