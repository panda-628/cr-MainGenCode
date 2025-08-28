package com.example.model;

import java.util.ArrayList;
import java.util.List;

 enum ApplicationStatus {
    PENDING, APPROVAL, REJECTED;
}

 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO;
    private List<Application> applications;

    public Customer(String name, String surname, String email, String telephone, boolean canApplyForIPO) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.canApplyForIPO = canApplyForIPO;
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

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void createApplication(CheckCompany company, int shares, double amount, Document doc) {
        if (!isEligibleForIPO() || company.applications.stream().anyMatch(a -> a.company.equals(company.id))) {
            return false;
        }

        Application app = new Application();
        app.setShare(shares);
        app.setAmountOfMoney(amount);
        app.setStatus(ApplicationStatus.APPROVAL);
        app.setCustomer(this);
        app.setCompany(company);
        app.setAllowance(doc);
        app.addEmail(new Email());

        addApplication(app);
        sendEmailsToCustomerAndCompany(app);
        sendRejectionEmail();
        return true;
    }

    public int getApplicationCount() {
        return getApplications().size();
    }

    public double getApprovedTotalAmount() {
        return getApprovedApplications().stream().mapToInt(a -> a.amountOfMoney).sum();
    }

    public void cancelApplication(String companyName) {
        Application app = getApplications().stream()
                .filter(a -> a.company != null && a.company.id.equals(companyName))
                .findFirst()
                .orElse(null);
        if (app != null) {
            app.setStatus(ApplicationStatus.REJECTED);
            removeApplication(app);
        } else {
            throw new IllegalArgumentException("No application found for the company.");
        }
    }
}

 class Company {
    private String name;
    private String email;

    public Company(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return name;
    }

    public void setId(String id) {
        this.name = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean canApproveApplication(Customer customer) {
        // Implementation of approval logic
        return true; // Simplified for example
    }

    public Application createApplication(Customer customer, int shares, double amount, Document doc) {
        Application app = new Application();
        app.setShare(shares);
        app.setAmountOfMoney(amount);
        app.setStatus(ApplicationStatus.APPROVAL);
        app.setCustomer(customer);
        app.setCompany(this);
        app.setAllowance(doc);
        app.addEmail(new Email());

        return canApproveApplication(customer) ? app : null;
    }
}

 class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public Application(int share, double amountOfMoney, ApplicationStatus status, Customer customer, Company company, Document allowance, List<Email> emails) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = emails;
    }

    public int getShare() {
        return share;
    }

    public void setShare(int share) {
        this.share = share;
    }

    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    public void setAmountOfMoney(double amountOfMoney) {
        this.amountOfMoney = amountOfMoney;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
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

    public Document getAllowance() {
        return allowance;
    }

    public void setAllowance(Document allowance) {
        this.allowance = allowance;
    }

    public List<Email> getEmails() {
        return emails;
    }

    public void setEmails(List<Email> emails) {
        this.emails = emails;
    }

    public void approve() {
        if (getStatus() == ApplicationStatus.APPROVAL) {
            setStatus(ApplicationStatus.REJECTED);
            sendRejectionEmail();
        }
    }

    public void reject() {
        if (getStatus() == ApplicationStatus.PENDING) {
            setStatus(ApplicationStatus.APPROVAL);
            sendApprovalsEmail();
        }
    }

    public void cancel() {
        if (getStatus() == ApplicationStatus.PENDING) {
            setStatus(ApplicationStatus.REJECTED);
            sendRejectionEmail();
        }
    }

    public void sendEmailsToCustomerAndCompany() {
        if (getStatus() == ApplicationStatus.APPROVAL) {
            sendApprovalsEmail();
        } else {
            sendRejectionEmail();
        }
    }

    public void sendApprovalsEmail() {
        if (!getCustomer().getAllowance() != null) {
            String content = String.format("You have successfully completed the IPO application.\n\nYour details:\nName: %s\nSurname: %s\nEmail: %s\nTelephone: %s\nApplication details:\nShares: %d\nAmount: %.2f\nAllowance Document: %s", 
                getCustomer().getName(), 
                getCustomer().getSurname(), 
                getCustomer().getEmail(), 
                getCustomer().getTelephone(), 
                getShare(), 
                getAmountOfMoney(), 
                getAllowance());
            sendEmail(getCustomer(), content);
        }
    }

    public void sendRejectionEmail() {
        String content = String.format("Your IPO application has been rejected.\n\nApplication details:\nName: %s\nSurname: %s\nEmail: %s\nTelephone: %s\nRejected Reason: %s", 
            getCustomer().getName(), 
            getCustomer().getSurname(), 
            getCustomer().getEmail(), 
            getCustomer().getTelephone(), 
            getStatus());
        sendEmail(getCustomer(), content);
    }

    public void sendEmail(Customer customer, String content) {
        Email email = new Email();
        email.setReceiver(customer.getEmail());
        email.setContent(content);
        setEmail(email);
    }
}

 class Document {
    private String content;

    public Document(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

 class Email {
    private String receiver;
    private String content;

    public Email(String receiver, String content) {
        this.receiver = receiver;
        this.content = content;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:16:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:67: 错误: 找不到符号
    public void createApplication(CheckCompany company, int shares, double amount, Document doc) {
                                  ^
  符号:   类 CheckCompany
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:69: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:72: 错误: 无法将类 Application中的构造器 Application应用到给定类型;
        Application app = new Application();
                          ^
  需要: int,double,ApplicationStatus,Customer,Company,Document,List<Email>
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:79: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
        app.addEmail(new Email());
                     ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:81: 错误: 找不到符号
        addApplication(app);
        ^
  符号:   方法 addApplication(Application)
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:82: 错误: 找不到符号
        sendEmailsToCustomerAndCompany(app);
        ^
  符号:   方法 sendEmailsToCustomerAndCompany(Application)
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:83: 错误: 找不到符号
        sendRejectionEmail();
        ^
  符号:   方法 sendRejectionEmail()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:84: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:92: 错误: 找不到符号
        return getApprovedApplications().stream().mapToInt(a -> a.amountOfMoney).sum();
               ^
  符号:   方法 getApprovedApplications()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:97: 错误: company 在 Application 中是 private 访问控制
                .filter(a -> a.company != null && a.company.id.equals(companyName))
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:97: 错误: company 在 Application 中是 private 访问控制
                .filter(a -> a.company != null && a.company.id.equals(companyName))
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:97: 错误: 找不到符号
                .filter(a -> a.company != null && a.company.id.equals(companyName))
                                                           ^
  符号:   变量 id
  位置: 类型为Company的变量 company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:102: 错误: 找不到符号
            removeApplication(app);
            ^
  符号:   方法 removeApplication(Application)
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:266: 错误: 找不到符号
        if (!getCustomer().getAllowance() != null) {
                          ^
  符号:   方法 getAllowance()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:290: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
        Email email = new Email();
                      ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:293: 错误: 找不到符号
        setEmail(email);
        ^
  符号:   方法 setEmail(Email)
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:148: 错误: 无法将类 Application中的构造器 Application应用到给定类型;
        Application app = new Application();
                          ^
  需要: int,double,ApplicationStatus,Customer,Company,Document,List<Email>
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:155: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
        app.addEmail(new Email());
                     ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
18 个错误
=== END COMPILE LOG ===*/
