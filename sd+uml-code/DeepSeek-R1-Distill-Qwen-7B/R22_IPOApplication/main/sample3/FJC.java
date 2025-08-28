package {{ Package }};

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPO.
 */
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

    public String getName() { return name; }
    public String setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public String setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public setEmail(String email) { this.email = email; }
    public String getTelephone() { return telephone; }
    public setTelephone(String telephone) { this.telephone = telephone; }
    public boolean isEligibleForIPO() { return canApplyForIPO; }
    public List<Application> getApplications() { return applications; }

    public void createApplication(Company company, int shares, double amount, Document document) {
        if (!isEligibleForIPO() || company.getApplications().stream()
                .anyMatch(custApp -> custApp.getCompany() == company.getCompany())) {
            return;
        }
        if (shares <= 0 || amount <= 0) {
            return;
        }
        Application app = new Application();
        app.setCustomer(this);
        app.setCompany(company);
        app.setAllowance(document);
        app.setShares(shares);
        app.setAmountOfMoney(amount);
        app.setStatus(Application.APPROVAL);
        app.addEmail(new Email());
        this.applications.add(app);
        return true;
    }

    public int getApplicationCount() {
        return this.applications.size();
    }

    public double getApprovedTotalAmount() {
        return this.applications.stream()
                .filter(app -> app.getStatus() == Application.APPROVAL)
                .mapToDouble(app -> app.getAmountOfMoney())
                .sum();
    }

    public void cancelApplication(String companyName) {
        if (!isEligibleForIPO() || getApplications().stream()
                .anyMatch(app -> app.getCompany() == companyName && app.getStatus() == Application.PENDING)) {
            return;
        }
        for (Application app : this.applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == Application.PENDING) {
                app.setStatus(Application.REJECTED);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents an application for IPO.
 */
class Application {
    private int shares;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public Application(int shares, double amount, ApplicationStatus status, Customer customer, Company company, Document allowance, List<Email> emails) {
        this.shares = shares;
        this.amountOfMoney = amount;
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = emails;
    }

    public int getShare() { return shares; }
    public setShare(int share) { this.shares = share; }
    public double getAmountOfMoney() { return amountOfMoney; }
    public setAmountOfMoney(double amount) { this.amountOfMoney = amount; }
    public ApplicationStatus getStatus() { return status; }
    public setStatus(ApplicationStatus status) { this.status = status; }
    public Customer getCustomer() { return customer; }
    public getCustomer Customer() { return customer; }
    public Company getCompany() { return company; }
    public getCompany Company() { return company; }

    public void approve() {
        if (!isApproved()) {
            this.setStatus(Application.APPROVAL);
            addEmail(new Email(getCustomer().getEmail(), "IPO Application Approved"));
            addEmail(new Email(getCompany().getEmail(), "IPO Application Approved"));
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false;
    }

    public void reject() {
        this.setStatus(Application.REJECTED);
        addEmail(new Email(getCustomer().getEmail(), "IPO Application Rejected"));
        sendEmailsToCustomerAndCompany();
        return true;
    }

    public void cancel() {
        if (getStatus() == Application.PENDING) {
            this.setStatus(Application.REJECTED);
            addEmail(new Email(getCustomer().getEmail(), "IPO Application Canceled"));
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false;
    }

    public void sendEmailsToCustomerAndCompany() {
        for (Email email : get_emails()) {
            Email customerEmail = new Email(email.getReceiver(), "IPO Application Update");
            customerEmail.setReceiver(getCustomer().getEmail());
            customerEmail.setContent("IPO Application Update");
            customerEmail.setContent("IPO application status update: " + getStatus());
            customerEmail.send();

            Email companyEmail = new Email(email.getReceiver(), "IPO Application Update");
            companyEmail.setReceiver(getCompany().getEmail());
            companyEmail.setContent("IPO Application Update");
            companyEmail.setContent("IPO application status update: " + getStatus());
            companyEmail.send();
        }
    }

    public void addEmail(Email email) { this.emails.add(email); }
}

/**
 * Represents a company.
 */
class Company {
    private String name;
    private String email;

    public Company(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getId() { return name; }
    public String getName() { return name; }
    public StringsetName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public setEmail(String email) { this.email = email; }
}

/**
 * Represents an email.
 */
class Email {
    private String receiver;
    private String content;

    public Email(String receiver, String content) {
        this.receiver = receiver;
        this.content = content;
    }

    public String getReceiver() { return receiver; }
    public setReceiver(String receiver) { this.receiver = receiver; }
    public String getContent() { return content; }
    public setContent(String content) { this.content = content; }

    public void send() {
        System.out.println("Sending email to " + receiver + " with content: " + content);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:17:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:1: 错误: 需要<标识符>
package {{ Package }};
       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:31: 错误: 方法声明无效; 需要返回类型
    public setEmail(String email) { this.email = email; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:33: 错误: 方法声明无效; 需要返回类型
    public setTelephone(String telephone) { this.telephone = telephone; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:106: 错误: 方法声明无效; 需要返回类型
    public setShare(int share) { this.shares = share; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:108: 错误: 方法声明无效; 需要返回类型
    public setAmountOfMoney(double amount) { this.amountOfMoney = amount; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:110: 错误: 方法声明无效; 需要返回类型
    public setStatus(ApplicationStatus status) { this.status = status; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:177: 错误: 方法声明无效; 需要返回类型
    public StringsetName(String name) { this.name = name; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:179: 错误: 方法声明无效; 需要返回类型
    public setEmail(String email) { this.email = email; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:195: 错误: 方法声明无效; 需要返回类型
    public setReceiver(String receiver) { this.receiver = receiver; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:197: 错误: 方法声明无效; 需要返回类型
    public setContent(String content) { this.content = content; }
           ^
10 个错误
=== END COMPILE LOG ===*/
