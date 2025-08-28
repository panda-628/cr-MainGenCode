package com.example.example1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

 class Customer {
    private final String name;
    private final String surname;
    private final String email;
    private final String telephone;
    private final List<IPOApplication> applications;
    private final AtomicInteger blocked;
    private final String id;

    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.applications = new ArrayList<>();
        this.blocked = new AtomicInteger(false);
        this.id = name + surname;
    }

    public String getId() {
        return id;
    }

    public void createApplication(String company, int shares, String amount, String document) {
        if (isEligible() && !applications.stream().anyMatch(a -> a.getCompany().equals(company))) {
            // Create application
            Customer customer = getCustomerById(id);
            if (customer != null) {
                return customer.createApplication(company, shares, amount, document);
            }
            // Create new application
            return true;
        }
        return false;
    }

    public boolean isEligible() {
        return !isBlocked();
    }

    public boolean isBlocked() {
        return blocked.get();
    }

    public void blockCustomer() {
        blocked.set(true);
    }

    public void cancelApplication(String company) {
        if (isApplicationPending(company)) {
            // Update application status to rejected
            Customer customer = getCustomerById(id);
            if (customer != null) {
                for (IPOApplication app : customer.getApplications()) {
                    if (app.getCompanyName().equals(company)) {
                        app.setStatus("rejected");
                        notifyCustomer(app.getEmail(), app.getCompanyName() + " has rejected your application.");
                        return;
                    }
                }
            }
            return false;
        }
        return true;
    }

    private boolean isApplicationPending(String company) {
        for (IPOApplication app : getApplications()) {
            return app.getCompanyName().equals(company) && app.getStatus().equals("pending");
        }
        return false;
    }

    private void notifyCustomer(String email, String message) {
        // Implementation for notification
    }

    public List<IPOApplication> getApplications() {
        return applications;
    }

    public void markApplicationAsApproved(IPOApplication application) {
        application.setStatus("approved");
    }

    public void markApplicationAsRejected(IPOApplication application) {
        application.setStatus("rejected");
    }

    public boolean getApplicationCount() {
        return applications.size();
    }

    public boolean getApprovedSum() {
        return getApprovedSum();
    }
}

 class IPOApplication {
    private final Customer customer;
    private final String companyName;
    private final int shares;
    private final String amount;
    private final String document;
    private final String status;

public IPOApplication() {
    }
    public IPOApplication(Customer customer, String companyName, int shares, String amount, String document, String status) {
        this.customer = customer;
        this.companyName = companyName;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getCompanyName() {
        return companyName;
    }

    public int getShares() {
        return shares;
    }

    public String getAmount() {
        return amount;
    }

    public String getDocument() {
        return document;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void save() {
        // Implementation for saving to database
    }

    public void receiveEmail(String sender, String subject, String body) {
        // Implementation for sending emails
    }
}

 class Rules {
public Rules() {
    }
    public static void checkEligibility(Customer customer) {
        // Implementation for checking eligibility
    }

    public static void preventMultipleApplications(Customer customer, String company) {
        // Implementation for preventing multiple applications
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:01:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:22: 错误: 不兼容的类型: boolean无法转换为int
        this.blocked = new AtomicInteger(false);
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:31: 错误: 找不到符号
        if (isEligible() && !applications.stream().anyMatch(a -> a.getCompany().equals(company))) {
                                                                  ^
  符号:   方法 getCompany()
  位置: 类型为IPOApplication的变量 a
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:33: 错误: 找不到符号
            Customer customer = getCustomerById(id);
                                ^
  符号:   方法 getCustomerById(String)
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:35: 错误: 不兼容的类型: 意外的返回值
                return customer.createApplication(company, shares, amount, document);
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:38: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:40: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:48: 错误: 不兼容的类型: int无法转换为boolean
        return blocked.get();
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:52: 错误: 不兼容的类型: boolean无法转换为int
        blocked.set(true);
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:58: 错误: 找不到符号
            Customer customer = getCustomerById(id);
                                ^
  符号:   方法 getCustomerById(String)
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:63: 错误: 找不到符号
                        notifyCustomer(app.getEmail(), app.getCompanyName() + " has rejected your application.");
                                          ^
  符号:   方法 getEmail()
  位置: 类型为IPOApplication的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:68: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:70: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:97: 错误: 不兼容的类型: int无法转换为boolean
        return applications.size();
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:147: 错误: 无法为 final 变量 status 分配值
        this.status = status;
            ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
14 个错误
=== END COMPILE LOG ===*/
