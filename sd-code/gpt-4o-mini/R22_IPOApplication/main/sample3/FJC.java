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
    private List<IPOApplication> applications;

public Customer() {
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.applications = new ArrayList<>();
    }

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
     * Apply for an IPO application.
     * @param companyName the name of the company for the IPO.
     * @param numberOfShares the number of shares to apply for (must be > 0).
     * @param amountPaid the amount of money paid for the shares.
     * @param documentation the legal documentation uploaded by the customer.
     * @return true if the application is successfully created; otherwise, false.
     */
    public boolean applyForIPO(String companyName, int numberOfShares, double amountPaid, String documentation) {
        if (numberOfShares <= 0 || documentation == null || !isEligibleForIPO(companyName)) {
            return false;
        }
        IPOApplication application = new IPOApplication(companyName, numberOfShares, amountPaid, this);
        applications.add(application);
        return true;
    }

    private boolean isEligibleForIPO(String companyName) {
        // Check if the customer has no approved application for the same company
        for (IPOApplication app : applications) {
            if (app.getCompanyName().equals(companyName) && app.getStatus() == ApplicationStatus.APPROVED) {
                return false;
            }
        }
        return true;
    }

    /**
     * Get the count of applications made by the customer, excluding unreviewed applications.
     * @return the number of reviewed applications.
     */
    public int getApplicationCount() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() != ApplicationStatus.PENDING) {
                count++;
            }
        }
        return count;
    }

    /**
     * Query the total approved IPO applications amount for the customer.
     * @return the sum of all approved application amounts.
     */
    public double getApprovedAmount() {
        double totalAmount = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                totalAmount += app.getAmountPaid();
            }
        }
        return totalAmount;
    }

    /**
     * Cancel a pending application for a specific company.
     * @param companyName the name of the company for which the application is to be canceled.
     * @return true if the cancellation succeeds; otherwise, false.
     */
    public boolean cancelApplication(String companyName) {
        for (IPOApplication app : applications) {
            if (app.getCompanyName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                applications.remove(app);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents an IPO application made by a customer.
 */
class IPOApplication {
    private String companyName;
    private int numberOfShares;
    private double amountPaid;
    private ApplicationStatus status;
    private Customer customer;

public IPOApplication() {
        this.status = ApplicationStatus.PENDING;
    }
    public IPOApplication(String companyName, int numberOfShares, double amountPaid, Customer customer) {
        this.companyName = companyName;
        this.numberOfShares = numberOfShares;
        this.amountPaid = amountPaid;
        this.status = ApplicationStatus.PENDING;
        this.customer = customer;
    }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    
    public int getNumberOfShares() { return numberOfShares; }
    public void setNumberOfShares(int numberOfShares) { this.numberOfShares = numberOfShares; }
    
    public double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(double amountPaid) { this.amountPaid = amountPaid; }

    public ApplicationStatus getStatus() { return status; }
    public void approve() {
        status = ApplicationStatus.APPROVED;
    }
    public void reject() {
        status = ApplicationStatus.REJECTED;
    }
}

/**
 * Enum representing the status of an IPO application.
 */
enum ApplicationStatus {
    PENDING,
    APPROVED,
    REJECTED
}

/**
 * Represents the bank that processes the IPO applications.
 */
class Bank {
    /**
     * Approve or reject an application.
     * @param application the IPO application to be processed.
     * @param approve true to approve the application; false to reject.
     * @return true if the operation is successful; otherwise, false.
     */
public Bank() {
    }
    public boolean approveApplication(IPOApplication application, boolean approve) {
        if (approve) {
            application.approve();
            sendEmail(application.getCustomer(), "Approved", "Your application has been approved.");
            return true;
        } else {
            application.reject();
            sendEmail(application.getCustomer(), "Rejected", "Your application has been rejected.");
            return false;
        }
    }

    /**
     * Sends an email to the customer or company.
     * @param recipient the customer receiving the email.
     * @param subject the subject of the email.
     * @param message the content of the email.
     */
    private void sendEmail(Customer recipient, String subject, String message) {
        // Here you would implement actual email sending logic
        // This is a placeholder implementation
        System.out.println("Email sent to: " + recipient.getEmail() + " with subject: " + subject);
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:05:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:165: 错误: 找不到符号
            sendEmail(application.getCustomer(), "Approved", "Your application has been approved.");
                                 ^
  符号:   方法 getCustomer()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:169: 错误: 找不到符号
            sendEmail(application.getCustomer(), "Rejected", "Your application has been rejected.");
                                 ^
  符号:   方法 getCustomer()
  位置: 类型为IPOApplication的变量 application
2 个错误
=== END COMPILE LOG ===*/
