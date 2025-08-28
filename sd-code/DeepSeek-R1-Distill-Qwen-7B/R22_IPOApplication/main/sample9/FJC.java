import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with personal and contact information.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String phone;
    private String id;

public Customer() {
    }
    public Customer(String name, String surname, String email, String phone, String id) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phone = phone;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Represents an IPO application with details about the customer, company, shares, amount, and status.
 */
 class IPOApplication {
    private Customer customer;
    private String company;
    private int shares;
    private double amount;
    private String status;

public IPOApplication() {
    }
    public IPOApplication(Customer customer, String company, int shares, double amount, String status) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.status = status;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setShares(int shares) {
        this.shares = shares;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Customer getCusotmer() {
        return customer;
    }

    public String getCompany() {
        return company;
    }

    public int getShares() {
        return shares;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public void checkEligibility(Customer customer, String company) {
        // Implementation for eligibility check
    }
}

/**
 * Manages the overall system for processing IPO applications.
 */
 class SoftwareSystem {
    private List<IPOApplication> applications = new ArrayList<>();

    public SoftwareSystem() {
        this.applications = new ArrayList<>();
    }

    public void createIPOApplication(Customer customer, String company, int shares, double amount) {
        // Check eligibility
        if (!customer.checkEligibility(company)) {
            return false;
        }

        // Check if customer has already applied for this company
        for (IPOApplication app : applications) {
            if (app.getStatus() != null && app.getStatus().equals("APPROVED") && app.getCompany().equals(company)) {
                return false;
            }
        }

        // Create new application
        String status = "PENDING";
        IPOApplication newApp = new IPOApplication(customer, company, shares, amount, status);
        applications.add(newApp);
        return true;
    }

    public boolean approveApplication(IPOApplication app) {
        if (app.getStatus() != "PENDING") {
            return false;
        }

        // Send approval emails
        String emailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
        sendEmail(app.customer, emailContent, "APPROVED");
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
        sendEmail(app.company, rejectionEmailContent, "APPROVED");

        // Mark application as approved
        app.setStatus("APPROVED");
        return true;
    }

    public boolean rejectApplication(IPOApplication app) {
        if (app.getStatus() != "PENDING") {
            return false;
        }

        // Send rejection email
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "REJECTED");
        sendEmail(app.customer, rejectionEmailContent, "REJECTED");

        // Mark application as rejected
        app.setStatus("REJECTED");
        return true;
    }

    public int getApplicationCount() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() != null && (app.getStatus().equals("APPROVED") || app.getStatus().equals("REJECTED"))) {
                count++;
            }
        }
        return count;
    }

    public double getApprovedSum() {
        double sum = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus().equals("APPROVED")) {
                sum += app.getAmount();
            }
        }
        return sum;
    }

    public void cancelApplication(IPOApplication app) {
        if (app.getStatus() != "PENDING") {
            return false;
        }

        // Mark application as pending
        app.setStatus("PENDING");
        return true;
    }

    private void sendEmail(Customer customer, String emailContent, String status) {
        // Implementation for sending emails
    }

    private String getEmailContent(Customer customer, String company, int shares, double amount, String status) {
        // Implementation for generating email content
    }
}

/**
 * Represents an email content with specific information.
 */
 class EmailContent {
    private String subject;
    private String body;

public EmailContent() {
    }
    public EmailContent(String subject, String body) {
        this.subject = subject;
        this.body = body;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:01:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:122: 错误: 找不到符号
        if (!customer.checkEligibility(company)) {
                     ^
  符号:   方法 checkEligibility(String)
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:123: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:129: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:137: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:146: 错误: customer 在 IPOApplication 中是 private 访问控制
        String emailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:146: 错误: company 在 IPOApplication 中是 private 访问控制
        String emailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:146: 错误: shares 在 IPOApplication 中是 private 访问控制
        String emailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
                                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:146: 错误: amount 在 IPOApplication 中是 private 访问控制
        String emailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
                                                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:146: 错误: 找不到符号
        String emailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
                                 ^
  符号:   方法 getEmailContent(Customer,String,int,double,String)
  位置: 类型为IPOApplication的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:147: 错误: customer 在 IPOApplication 中是 private 访问控制
        sendEmail(app.customer, emailContent, "APPROVED");
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:148: 错误: customer 在 IPOApplication 中是 private 访问控制
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:148: 错误: company 在 IPOApplication 中是 private 访问控制
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
                                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:148: 错误: shares 在 IPOApplication 中是 private 访问控制
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
                                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:148: 错误: amount 在 IPOApplication 中是 private 访问控制
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
                                                                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:148: 错误: 找不到符号
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "APPROVED");
                                          ^
  符号:   方法 getEmailContent(Customer,String,int,double,String)
  位置: 类型为IPOApplication的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:149: 错误: company 在 IPOApplication 中是 private 访问控制
        sendEmail(app.company, rejectionEmailContent, "APPROVED");
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:162: 错误: customer 在 IPOApplication 中是 private 访问控制
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "REJECTED");
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:162: 错误: company 在 IPOApplication 中是 private 访问控制
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "REJECTED");
                                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:162: 错误: shares 在 IPOApplication 中是 private 访问控制
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "REJECTED");
                                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:162: 错误: amount 在 IPOApplication 中是 private 访问控制
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "REJECTED");
                                                                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:162: 错误: 找不到符号
        String rejectionEmailContent = app.getEmailContent(app.customer, app.company, app.shares, app.amount, "REJECTED");
                                          ^
  符号:   方法 getEmailContent(Customer,String,int,double,String)
  位置: 类型为IPOApplication的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:163: 错误: customer 在 IPOApplication 中是 private 访问控制
        sendEmail(app.customer, rejectionEmailContent, "REJECTED");
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:192: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample9\src\FJC.java:197: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
24 个错误
=== END COMPILE LOG ===*/
