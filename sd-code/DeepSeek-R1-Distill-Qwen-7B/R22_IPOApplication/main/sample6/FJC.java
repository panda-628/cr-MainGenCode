import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPO shares.
 */
 class Customer {
    private final String name;
    private final String surname;
    private final String email;
    private final String phone;
    private List<IPOApplication> applications = new ArrayList<>();

    /**
     * Creates a new IPO application for the current customer.
     * 
     * @param companyName The company name.
     * @param shares The number of shares to purchase.
     * @param money The payment amount.
     * @param document The application document.
     * @return true if the application was successfully created; false otherwise.
     * @throws IllegalArgumentException if shares or money is less than or equal to zero.
     */
public Customer() {
    }
    public boolean createIPOApplication(String companyName, int shares, int money, String document) {
        if (shares <= 0 || money <= 0) {
            return false;
        }
        for (IPOApplication app : applications) {
            if (app.company.equals(companyName) && app.status.equals("approved")) {
                return false;
            }
        }
        IPOApplication app = new IPOApplication();
        app.company = companyName;
        app.shares = shares;
        app.money = money;
        app.document = document;
        app.status = "pending";
        applications.add(app);
        return true;
    }

    /**
     * Approves an existing IPO application if it is pending.
     * 
     * @param application The IPO application to approve.
     * @return true if the application was approved; false otherwise.
     * @throws IllegalArgumentException if the application is already approved or not pending.
     */
    public boolean approveApplication(IPOApplication application) {
        if (application.status != "pending") {
            throw new IllegalArgumentException("Application is not pending");
        }
        application.status = "approved";
        return true;
    }

    /**
     * Declines an existing IPO application if it is pending.
     * 
     * @param application The IPO application to decline.
     * @return true if the application was declined; false otherwise.
     * @throws IllegalArgumentException if the application is already declined or not pending.
     */
    public boolean declineApplication(IPOApplication application) {
        if (application.status != "pending") {
            throw new IllegalArgumentException("Application is not pending");
        }
        application.status = "rejected";
        return true;
    }

    /**
     * Cancels a pending application from the customer's list.
     * 
     * @param application The pending IPO application to cancel.
     * @return true if the application was successfully canceled; false otherwise.
     */
    public boolean cancelPendingApplication(IPOApplication application) {
        if (!applications.contains(application)) {
            return false;
        }
        applications.remove(application);
        return true;
    }

    /**
     * Retrieves the total number of applications.
     * 
     * @return The total number of applications.
     */
    public int getApplicationCount() {
        return applications.size();
    }

    /**
     * Retrieves the number of approved applications.
     * 
     * @return The number of approved applications.
     */
    public int getApprovedApplicationCount() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.status.equals("approved")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the number of rejected applications.
     * 
     * @return The number of rejected applications.
     */
    public int getRejectedApplicationCount() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.status.equals("rejected")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the number of pending applications.
     * 
     * @return The number of pending applications.
     */
    public int getPendingApplicationCount() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.status.equals("pending")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves a list of all applications with their statuses.
     * 
     * @return A list containing all applications with their statuses.
     */
    public List<IPOApplication> getAllApplications() {
        return new ArrayList<>(applications);
    }

    /**
     * Retrieves the total approved amount from all approved applications.
     * 
     * @return The total approved amount.
     */
    public double getApprovedTotalAmount() {
        double total = 0;
        for (IPOApplication app : applications) {
            if (app.status.equals("approved")) {
                total += app.money;
            }
        }
        return total;
    }

    /**
     * Indicates if the customer can approve an application.
     * 
     * @param application The application to check.
     * @return true if the customer can approve the application; false otherwise.
     */
    public boolean canApproveApplication(IPOApplication application) {
        if (application.status != "pending") {
            return false;
        }
        for (IPOApplication existing : applications) {
            if (existing.company.equals(application.company) && existing.status.equals("approved")) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a company that can issue IPO applications.
 */
 class Company {
    private final String name;
    private List<IPOApplication> applications = new ArrayList<>();

    /**
     * Creates a new IPO application for the company.
     * 
     * @param companyName The name of the company.
     * @param shares The number of shares to purchase.
     * @param money The payment amount.
     * @param document The application document.
     * @return true if the application was successfully created; false otherwise.
     * @throws IllegalArgumentException if shares or money is less than or equal to zero.
     */
public Company() {
    }
    public boolean createApplication(String companyName, int shares, int money, String document) {
        if (shares <= 0 || money <= 0) {
            return false;
        }
        for (IPOApplication existing : applications) {
            if (existing.company.equals(companyName) && existing.status.equals("approved")) {
                return false;
            }
        }
        applications.add(new IPOApplication() {
            {
                this.company = companyName;
                this.shares = shares;
                this.money = money;
                this.document = document;
                this.status = "pending";
            }
        });
        return true;
    }

    /**
     * Approves an existing IPO application if it is pending.
     * 
     * @param application The IPO application to approve.
     * @return true if the application was approved; false otherwise.
     * @throws IllegalArgumentException if the application is not pending.
     */
    public boolean approve(IPOApplication application) {
        if (application.status != "pending") {
            throw new IllegalArgumentException("Application is not pending");
        }
        application.status = "approved";
        return true;
    }

    /**
     * Declines an existing IPO application if it is pending.
     * 
     * @param application The IPO application to decline.
     * @return true if the application was declined; false otherwise.
     * @throws IllegalArgumentException if the application is not pending.
     */
    public boolean decline(IPOApplication application) {
        if (application.status != "pending") {
            throw new IllegalArgumentException("Application is not pending");
        }
        application.status = "rejected";
        return true;
    }

    /**
     * Cancels a pending application.
     * 
     * @param application The pending IPO application to cancel.
     * @return true if the application was successfully canceled; false otherwise.
     */
    public boolean cancelPending(IPOApplication application) {
        if (!applications.contains(application)) {
            return false;
        }
        applications.remove(application);
        return true;
    }
}

/**
 * Interface for the Customer class.
 */
 interface CustomerInterface {
    boolean createIPOApplication(String companyName, int shares, int money, String document);
    boolean approveApplication(IPOApplication application);
    boolean declineApplication(IPOApplication application);
    boolean cancelPendingApplication(IPOApplication application);
    int getApplicationCount();
    int getApprovedApplicationCount();
    int getRejectedApplicationCount();
    int getPendingApplicationCount();
    List<IPOApplication> getAllApplications();
    double getApprovedTotalAmount();
    boolean canApproveApplication(IPOApplication application);
}
/*=== COMPILE LOG ===
2025-06-29 18:02:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:12: 错误: 找不到符号
    private List<IPOApplication> applications = new ArrayList<>();
                 ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:50: 错误: 找不到符号
    public boolean approveApplication(IPOApplication application) {
                                      ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:65: 错误: 找不到符号
    public boolean declineApplication(IPOApplication application) {
                                      ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:79: 错误: 找不到符号
    public boolean cancelPendingApplication(IPOApplication application) {
                                            ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:146: 错误: 找不到符号
    public List<IPOApplication> getAllApplications() {
                ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:171: 错误: 找不到符号
    public boolean canApproveApplication(IPOApplication application) {
                                         ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:189: 错误: 找不到符号
    private List<IPOApplication> applications = new ArrayList<>();
                 ^
  符号:   类 IPOApplication
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:229: 错误: 找不到符号
    public boolean approve(IPOApplication application) {
                           ^
  符号:   类 IPOApplication
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:244: 错误: 找不到符号
    public boolean decline(IPOApplication application) {
                           ^
  符号:   类 IPOApplication
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:258: 错误: 找不到符号
    public boolean cancelPending(IPOApplication application) {
                                 ^
  符号:   类 IPOApplication
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:272: 错误: 找不到符号
    boolean approveApplication(IPOApplication application);
                               ^
  符号:   类 IPOApplication
  位置: 接口 CustomerInterface
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:273: 错误: 找不到符号
    boolean declineApplication(IPOApplication application);
                               ^
  符号:   类 IPOApplication
  位置: 接口 CustomerInterface
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:274: 错误: 找不到符号
    boolean cancelPendingApplication(IPOApplication application);
                                     ^
  符号:   类 IPOApplication
  位置: 接口 CustomerInterface
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:279: 错误: 找不到符号
    List<IPOApplication> getAllApplications();
         ^
  符号:   类 IPOApplication
  位置: 接口 CustomerInterface
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:281: 错误: 找不到符号
    boolean canApproveApplication(IPOApplication application);
                                  ^
  符号:   类 IPOApplication
  位置: 接口 CustomerInterface
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:28: 错误: 找不到符号
        for (IPOApplication app : applications) {
             ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:33: 错误: 找不到符号
        IPOApplication app = new IPOApplication();
        ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:33: 错误: 找不到符号
        IPOApplication app = new IPOApplication();
                                 ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:103: 错误: 找不到符号
        for (IPOApplication app : applications) {
             ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:118: 错误: 找不到符号
        for (IPOApplication app : applications) {
             ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:133: 错误: 找不到符号
        for (IPOApplication app : applications) {
             ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:157: 错误: 找不到符号
        for (IPOApplication app : applications) {
             ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:175: 错误: 找不到符号
        for (IPOApplication existing : applications) {
             ^
  符号:   类 IPOApplication
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:205: 错误: 找不到符号
        for (IPOApplication existing : applications) {
             ^
  符号:   类 IPOApplication
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:210: 错误: 找不到符号
        applications.add(new IPOApplication() {
                             ^
  符号:   类 IPOApplication
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:212: 错误: 找不到符号
                this.company = companyName;
                    ^
  符号: 变量 company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:213: 错误: 找不到符号
                this.shares = shares;
                    ^
  符号: 变量 shares
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:214: 错误: 找不到符号
                this.money = money;
                    ^
  符号: 变量 money
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:215: 错误: 找不到符号
                this.document = document;
                    ^
  符号: 变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:216: 错误: 找不到符号
                this.status = "pending";
                    ^
  符号: 变量 status
30 个错误
=== END COMPILE LOG ===*/
