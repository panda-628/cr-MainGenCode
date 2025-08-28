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
    private List<IPOApplication> approvedApplications;
    private List<IPOApplication> rejectedApplications;
    private List<IPOApplication> pendingApplications;
    private int failedApplicationAttempts;

    /**
     * Constructor for Customer.
     * @param name The name of the customer.
     * @param surname The surname of the customer.
     * @param email The email address of the customer.
     * @param phoneNumber The telephone number of the customer.
     */
public Customer() {
        this.approvedApplications = new ArrayList<>();
        this.rejectedApplications = new ArrayList<>();
        this.pendingApplications = new ArrayList<>();
        this.failedApplicationAttempts = 0;
    }
    public Customer(String name, String surname, String email, String phoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.approvedApplications = new ArrayList<>();
        this.rejectedApplications = new ArrayList<>();
        this.pendingApplications = new ArrayList<>();
        this.failedApplicationAttempts = 0;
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

    public List<IPOApplication> getApprovedApplications() {
        return approvedApplications;
    }

    public void setApprovedApplications(List<IPOApplication> approvedApplications) {
        this.approvedApplications = approvedApplications;
    }

    public List<IPOApplication> getRejectedApplications() {
        return rejectedApplications;
    }

    public void setRejectedApplications(List<IPOApplication> rejectedApplications) {
        this.rejectedApplications = rejectedApplications;
    }

    public List<IPOApplication> getPendingApplications() {
        return pendingApplications;
    }

    public void setPendingApplications(List<IPOApplication> pendingApplications) {
        this.pendingApplications = pendingApplications;
    }

    public int getFailedApplicationAttempts() {
        return failedApplicationAttempts;
    }

    public void setFailedApplicationAttempts(int failedApplicationAttempts) {
        this.failedApplicationAttempts = failedApplicationAttempts;
    }

    /**
     * Apply for IPO.
     * @param targetCompany The target company for the IPO.
     * @param numberOfShares The number of shares to purchase.
     * @param amount The amount of money to pay.
     * @param document The legal allowance documentation.
     * @return true if the application is successful, otherwise false.
     */
    public boolean applyIPO(String targetCompany, int numberOfShares, double amount, byte[] document) {
        if (failedApplicationAttempts >= 3) {
            System.out.println("Customer is restricted from applying for IPO.");
            return false;
        }
        if (pendingApplications.stream().anyMatch(app -> app.getTargetCompany().equals(targetCompany))) {
            System.out.println("Customer already has a pending application for the same company.");
            return false;
        }
        if (approvedApplications.stream().anyMatch(app -> app.getTargetCompany().equals(targetCompany))) {
            System.out.println("Customer already has an approved application for the same company.");
            return false;
        }
        IPOApplication application = new IPOApplication(targetCompany, numberOfShares, amount, document, this);
        pendingApplications.add(application);
        return true;
    }

    /**
     * Retrieve the count of applications.
     * @return The count of applications.
     */
    public int retrieveApplicationCountSummary() {
        return approvedApplications.size() + rejectedApplications.size();
    }

    /**
     * Query the total approved IPO applications amount.
     * @return The total approved IPO applications amount.
     */
    public double queryTotalApprovalIPOApplicationsAmount() {
        return approvedApplications.stream().mapToDouble(IPOApplication::getAmount).sum();
    }

    /**
     * Cancel a pending application.
     * @param targetCompany The target company of the application to cancel.
     * @return true if the cancellation succeeds, otherwise false.
     */
    public boolean cancelPendingApplication(String targetCompany) {
        for (IPOApplication application : pendingApplications) {
            if (application.getTargetCompany().equals(targetCompany)) {
                pendingApplications.remove(application);
                return true;
            }
        }
        System.out.println("No pending application found for the specified company.");
        return false;
    }
}

/**
 * Represents an IPO application.
 */
 class IPOApplication {
    private String targetCompany;
    private int numberOfShares;
    private double amount;
    private byte[] document;
    private Customer customer;
    private boolean isApproved;
    private boolean isRejected;

    /**
     * Constructor for IPOApplication.
     * @param targetCompany The target company for the IPO.
     * @param numberOfShares The number of shares to purchase.
     * @param amount The amount of money to pay.
     * @param document The legal allowance documentation.
     * @param customer The customer who applied for the IPO.
     */
public IPOApplication() {
        this.isApproved = false;
        this.isRejected = false;
    }
    public IPOApplication(String targetCompany, int numberOfShares, double amount, byte[] document, Customer customer) {
        this.targetCompany = targetCompany;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.document = document;
        this.customer = customer;
        this.isApproved = false;
        this.isRejected = false;
    }

    // Getters and Setters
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

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public void setApproved(boolean approved) {
        this.isApproved = approved;
    }

    public boolean isRejected() {
        return isRejected;
    }

    public void setRejected(boolean rejected) {
        this.isRejected = rejected;
    }

    /**
     * Approve the IPO application.
     * @return true if the approval succeeds, otherwise false.
     */
    public boolean approve() {
        if (isRejected) {
            System.out.println("Cannot approve a rejected application.");
            return false;
        }
        isApproved = true;
        isRejected = false;
        customer.getApprovedApplications().add(this);
        customer.getPendingApplications().remove(this);
        customer.getSoftwareSystem().sendApplicationConfirmationEmails(this, true);
        return true;
    }

    /**
     * Reject the IPO application.
     * @return true if the rejection succeeds, otherwise false.
     */
    public boolean reject() {
        if (isApproved) {
            System.out.println("Cannot reject an approved application.");
            return false;
        }
        isRejected = true;
        isApproved = false;
        customer.getRejectedApplications().add(this);
        customer.getPendingApplications().remove(this);
        customer.getSoftwareSystem().sendApplicationConfirmationEmails(this, false);
        return true;
    }
}

/**
 * Represents the software system handling IPO applications.
 */
 class SoftwareSystem {
    private List<Customer> customers;
    private List<IPOApplication> applications;

    /**
     * Constructor for SoftwareSystem.
     */
    public SoftwareSystem() {
        this.customers = new ArrayList<>();
        this.applications = new ArrayList<>();
    }

    // Getters and Setters
    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<IPOApplication> getApplications() {
        return applications;
    }

    public void setApplications(List<IPOApplication> applications) {
        this.applications = applications;
    }

    /**
     * Create an IPO application for a customer.
     * @param customer The customer to create the application for.
     * @param targetCompany The target company for the IPO.
     * @param numberOfShares The number of shares to purchase.
     * @param amount The amount of money to pay.
     * @param document The legal allowance documentation.
     * @return true if the application is created successfully, otherwise false.
     */
    public boolean createIPOApplication(Customer customer, String targetCompany, int numberOfShares, double amount, byte[] document) {
        return customer.applyIPO(targetCompany, numberOfShares, amount, document);
    }

    /**
     * Send confirmation emails for an IPO application.
     * @param application The IPO application.
     * @param isApproved true if the application is approved, otherwise false.
     */
    public void sendApplicationConfirmationEmails(IPOApplication application, boolean isApproved) {
        String customerName = application.getCustomer().getName();
        String customerSurname = application.getCustomer().getSurname();
        String customerEmail = application.getCustomer().getEmail();
        String customerPhoneNumber = application.getCustomer().getPhoneNumber();
        String targetCompany = application.getTargetCompany();
        int numberOfShares = application.getNumberOfShares();
        double amount = application.getAmount();

        String message = "Dear " + customerName + " " + customerSurname + ",\n";
        message += "Your application for " + targetCompany + " has been " + (isApproved ? "approved." : "rejected.") + "\n";
        message += "Details:\n";
        message += "Company: " + targetCompany + "\n";
        message += "Number of Shares: " + numberOfShares + "\n";
        message += "Amount: " + amount + "\n";
        message += "Email: " + customerEmail + "\n";
        message += "Telephone Number: " + customerPhoneNumber + "\n";

        System.out.println(message);
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:03:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample7\src\FJC.java:259: 错误: 找不到符号
        customer.getSoftwareSystem().sendApplicationConfirmationEmails(this, true);
                ^
  符号:   方法 getSoftwareSystem()
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample7\src\FJC.java:276: 错误: 找不到符号
        customer.getSoftwareSystem().sendApplicationConfirmationEmails(this, false);
                ^
  符号:   方法 getSoftwareSystem()
  位置: 类型为Customer的变量 customer
2 个错误
=== END COMPILE LOG ===*/
