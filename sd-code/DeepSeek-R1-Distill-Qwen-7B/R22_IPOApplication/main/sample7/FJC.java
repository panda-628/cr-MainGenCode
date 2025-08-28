package com.examplefinance;

import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String name;
    private String surname;
    private String email;
    private String phone;
    private List<IPOApplication> applications;

public Customer() {
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String phone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phone = phone;
        this.applications = new ArrayList<>();
    }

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<IPOApplication> getApplications() {
        return applications;
    }

    public void setApplications(List<IPOApplication> applications) {
        this.applications = applications;
    }

    public boolean isEligible() {
        return applications.isEmpty();
    }
}

 class IPOApplication {
    private Customer customer;
    private Company company;
    private int shares;
    private double amount;
    private String[] documents;
    private String companyName;
    private String status;
    private String date;

public IPOApplication() {
        this.date = new java.util.Date().toString();
        this.status = "pending";
    }
    public IPOApplication(Customer customer, Company company, int shares, double amount, String[] documents, String companyName) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.documents = documents;
        this.companyName = companyName;
        this.date = new java.util.Date().toString();
        this.status = "pending";
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public int getShares() {
        return shares;
    }

    public void setShares(int shares) {
        this.shares = shares;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String[] getDocuments() {
        return documents;
    }

    public void setDocuments(String[] documents) {
        this.documents = documents;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void createApplication(int shares, double amount, String[] documents, String companyName) {
        if (!isEligible() || isApprovedApplicationExists(company)) {
            return false;
        }
        return true;
    }

    public boolean isApprovedApplicationExists(Company company) {
        for (IPOApplication app : applications) {
            if (app.getCompany() == company) {
                return true;
            }
        }
        return false;
    }

    public void approveApplication(Company company) {
        if (!canApproveApplication(company)) {
            return false;
        }
        setStatus("approved");
        notifyCustomer("approved");
        notifyCompany("approvals", shares, amount);
        return true;
    }

    public void rejectApplication(Company company) {
        setStatus("rejected");
        notifyCustomer("rejected");
        notifyCompany("rejected", shares, amount);
        return true;
    }

    public boolean canApproveApplication(Company company) {
        for (IPOApplication app : applications) {
            if (app.getCompany() == company) {
                return false;
            }
        }
        return true;
    }

    public void notifyCustomer(String message, String... params) {
        StringBuilder messageBuilder = new StringBuilder();
        messageBuilder.append("Customer notification: ").append(message);
        for (String param : params) {
            messageBuilder.append(" ").append(param);
        }
        System.out.println(messageBuilder.toString());
    }

    public void notifyCompany(String message, int shares, double amount) {
        StringBuilder messageBuilder = new StringBuilder();
        messageBuilder.append("Company notification: ").append(message);
        messageBuilder.append(" Shares: ").append(shares);
        messageBuilder.append(" Amount: ").append(amount);
        System.out.println(messageBuilder.toString());
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

 class Company {
    private String name;
    private List<IPOApplication> pendingApplications;

public Company() {
        this.pendingApplications = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.pendingApplications = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<IPOApplication> getPendingApplications() {
        return pendingApplications;
    }

    public void setPendingApplications(List<IPOApplication> pendingApplications) {
        this.pendingApplications = pendingApplications;
    }

    public boolean hasPendingApplication() {
        return !pendingApplications.isEmpty();
    }

    public void checkApplication(Customer customer) {
        for (IPOApplication app : pendingApplications) {
            if (app.getCustomer() == customer) {
                return;
            }
        }
    }

    public void rejectApplication(Customer customer, int shares, double amount) {
        for (IPOApplication app : pendingApplications) {
            if (app.getCustomer() == customer) {
                app.setStatus("rejected");
                return;
            }
        }
        throw new IllegalStateException("Customer already has an approved application for this company.");
    }
}

 class IPOSystem {
    private Customer customer;
    private Company company;

public IPOSystem() {
    }
    public IPOSystem(Customer customer, Company company) {
        this.customer = customer;
        this.company = company;
    }

    public boolean createIPOApplication(int shares, double amount, String[] documents, String companyName) {
        if (!customer.isEligible()) {
            return false;
        }
        if (customer.applications.stream().anyMatch(app -> app.getCompany() == company)) {
            return false;
        }
        CustomerModifications mods = new CustomerModifications();
        mods.createApplication(customer, company, shares, amount, documents, companyName);
        return true;
    }

    public boolean approveIPOApplication(int shares, double amount, String[] documents, String companyName) {
        return customer.approveApplication(company);
    }

    public boolean rejectIPOApplication(int shares, double amount, String[] documents, String companyName) {
        return customer.rejectApplication(company);
    }

    public List<IPOApplication> getApplicationSummary() {
        List<IPOApplication> applications = new ArrayList<>();
        for (IPOApplication app : customer.applications) {
            applications.add(app);
        }
        return applications;
    }

    public double getTotalApprovedAmount() {
        double total = 0;
        for (IPOApplication app : customer.applications) {
            if (app.getStatus().equals("approved")) {
                total += app.getAmount();
            }
        }
        return total;
    }

    public void cancelApplication(String companyName) {
        for (IPOApplication app : customer.applications) {
            if (app.getCompany() == companyName) {
                app.setStatus("pending");
                return;
            }
        }
        throw new IllegalStateException("No pending application found for this company.");
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:01:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:194: 错误: 已在类 IPOApplication中定义了方法 setStatus(String)
    public void setStatus(String status) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:136: 错误: 找不到符号
        if (!isEligible() || isApprovedApplicationExists(company)) {
             ^
  符号:   方法 isEligible()
  位置: 类 IPOApplication
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:137: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:139: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:143: 错误: 找不到符号
        for (IPOApplication app : applications) {
                                  ^
  符号:   变量 applications
  位置: 类 IPOApplication
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:153: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:158: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:165: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:169: 错误: 找不到符号
        for (IPOApplication app : applications) {
                                  ^
  符号:   变量 applications
  位置: 类 IPOApplication
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:260: 错误: applications 在 Customer 中是 private 访问控制
        if (customer.applications.stream().anyMatch(app -> app.getCompany() == company)) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:263: 错误: 找不到符号
        CustomerModifications mods = new CustomerModifications();
        ^
  符号:   类 CustomerModifications
  位置: 类 IPOSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:263: 错误: 找不到符号
        CustomerModifications mods = new CustomerModifications();
                                         ^
  符号:   类 CustomerModifications
  位置: 类 IPOSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:269: 错误: 找不到符号
        return customer.approveApplication(company);
                       ^
  符号:   方法 approveApplication(Company)
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:273: 错误: 找不到符号
        return customer.rejectApplication(company);
                       ^
  符号:   方法 rejectApplication(Company)
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:278: 错误: applications 在 Customer 中是 private 访问控制
        for (IPOApplication app : customer.applications) {
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:286: 错误: applications 在 Customer 中是 private 访问控制
        for (IPOApplication app : customer.applications) {
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:295: 错误: applications 在 Customer 中是 private 访问控制
        for (IPOApplication app : customer.applications) {
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:296: 错误: 不可比较的类型: Company和String
            if (app.getCompany() == companyName) {
                                 ^
18 个错误
=== END COMPILE LOG ===*/
