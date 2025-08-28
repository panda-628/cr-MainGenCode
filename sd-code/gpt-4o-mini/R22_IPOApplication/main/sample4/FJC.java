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
    // ... (generated getters and setters for all attributes)

    /**
     * Initiates an IPO application for the customer.
     * @param companyName The name of the target company.
     * @param numberOfShares The number of shares to apply for (must be > 0).
     * @param amountPaid The amount of money the customer is willing to invest.
     * @param legalDocument The legal document submitted for application.
     * @return True if the application is created successfully; otherwise, false.
     */
    public boolean applyForIPO(String companyName, int numberOfShares, double amountPaid, String legalDocument) {
        if (failedAttempts >= 3 || hasApprovedApplication(companyName)) {
            return false;
        }
        IPOApplication newApplication = new IPOApplication(companyName, numberOfShares, amountPaid, "pending", this);
        applications.add(newApplication);
        return true;
    }

    /**
     * Cancels a pending application for the specified company.
     * @param companyName The name of the company for which the application is to be canceled.
     * @return True if the cancellation is successful; otherwise, false.
     */
    public boolean cancelApplication(String companyName) {
        for (IPOApplication application : applications) {
            if (application.getCompanyName().equals(companyName) && application.getStatus().equals("pending")) {
                applications.remove(application);
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the number of applications filed by the customer.
     * @return The count of applications that have been approved or rejected.
     */
    public int getApplicationSummary() {
        int count = 0;
        for (IPOApplication application : applications) {
            if (!application.getStatus().equals("pending")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Queries the total amount of approved IPO applications for the customer.
     * @return The sum of approved application amounts.
     */
    public double getTotalApprovedAmount() {
        double total = 0.0;
        for (IPOApplication application : applications) {
            if (application.getStatus().equals("approved")) {
                total += application.getAmountPaid();
            }
        }
        return total;
    }

    private boolean hasApprovedApplication(String companyName) {
        for (IPOApplication application : applications) {
            if (application.getCompanyName().equals(companyName) && application.getStatus().equals("approved")) {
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
    private String status; // "approved", "rejected", "pending"
    private Customer customer;

public IPOApplication() {
    }
    public IPOApplication(String companyName, int numberOfShares, double amountPaid, String status, Customer customer) {
        this.companyName = companyName;
        this.numberOfShares = numberOfShares;
        this.amountPaid = amountPaid;
        this.status = status;
        this.customer = customer;
    }

    // Getters and Setters
    // ... (generated getters and setters for all attributes)
}

/**
 * Represents the bank that manages IPO applications and email notifications.
 */
class Bank {
    /**
     * Approves or rejects an application and sends emails accordingly.
     * @param application The IPO application to be processed.
     * @param approve True if approving the application; false if rejecting.
     * @return True if the operation is successful; otherwise, false.
     */
public Bank() {
    }
    public boolean approveApplication(IPOApplication application, boolean approve) {
        if (approve) {
            application.setStatus("approved");
            sendEmail(application.getCustomer(), "approved", application);
        } else {
            application.setStatus("rejected");
            sendEmail(application.getCustomer(), "rejected", application);
        }
        return true;
    }

    /**
     * Sends an email notification to the customer or company about the application status.
     * @param customer The customer to notify.
     * @param status The status of the application (approved/rejected).
     * @param application The application details to include in the email.
     */
    private void sendEmail(Customer customer, String status, IPOApplication application) {
        String emailContent = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                "Your application for " + application.getCompanyName() + " has been " + status + ".\n" +
                "Number of shares: " + application.getNumberOfShares() + "\n" +
                "Amount paid: $" + application.getAmountPaid() + "\n" +
                "Thank you for your application.";
        // Here you would implement the actual email sending logic.
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:04:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:51: 错误: 找不到符号
            if (application.getCompanyName().equals(companyName) && application.getStatus().equals("pending")) {
                           ^
  符号:   方法 getCompanyName()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:51: 错误: 找不到符号
            if (application.getCompanyName().equals(companyName) && application.getStatus().equals("pending")) {
                                                                               ^
  符号:   方法 getStatus()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:66: 错误: 找不到符号
            if (!application.getStatus().equals("pending")) {
                            ^
  符号:   方法 getStatus()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:80: 错误: 找不到符号
            if (application.getStatus().equals("approved")) {
                           ^
  符号:   方法 getStatus()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:81: 错误: 找不到符号
                total += application.getAmountPaid();
                                    ^
  符号:   方法 getAmountPaid()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:89: 错误: 找不到符号
            if (application.getCompanyName().equals(companyName) && application.getStatus().equals("approved")) {
                           ^
  符号:   方法 getCompanyName()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:89: 错误: 找不到符号
            if (application.getCompanyName().equals(companyName) && application.getStatus().equals("approved")) {
                                                                               ^
  符号:   方法 getStatus()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:131: 错误: 找不到符号
            application.setStatus("approved");
                       ^
  符号:   方法 setStatus(String)
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:132: 错误: 找不到符号
            sendEmail(application.getCustomer(), "approved", application);
                                 ^
  符号:   方法 getCustomer()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:134: 错误: 找不到符号
            application.setStatus("rejected");
                       ^
  符号:   方法 setStatus(String)
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:135: 错误: 找不到符号
            sendEmail(application.getCustomer(), "rejected", application);
                                 ^
  符号:   方法 getCustomer()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:147: 错误: 找不到符号
        String emailContent = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                                                ^
  符号:   方法 getName()
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:147: 错误: 找不到符号
        String emailContent = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                                                                           ^
  符号:   方法 getSurname()
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:148: 错误: 找不到符号
                "Your application for " + application.getCompanyName() + " has been " + status + ".\n" +
                                                     ^
  符号:   方法 getCompanyName()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:149: 错误: 找不到符号
                "Number of shares: " + application.getNumberOfShares() + "\n" +
                                                  ^
  符号:   方法 getNumberOfShares()
  位置: 类型为IPOApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R22_IPOApplication_sample4\src\FJC.java:150: 错误: 找不到符号
                "Amount paid: $" + application.getAmountPaid() + "\n" +
                                              ^
  符号:   方法 getAmountPaid()
  位置: 类型为IPOApplication的变量 application
16 个错误
=== END COMPILE LOG ===*/
