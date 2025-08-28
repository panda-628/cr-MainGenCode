import java.util.ArrayList;
import java.util.List;
import java.util_ENUM;
import java.util.concurrent enums;

 enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED;

    // No operations needed for this enum

    public static int getPending() {
        return 1;
    }

    public static int getApproval() {
        return 2;
    }

    public static int getRejected() {
        return 3;
    }
}

class Customer {
    private final String name;
    private final String surname;
    private final String email;
    private final String telephone;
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

    public String setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public String setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public String setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public String setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void createApplication(Customer(customer), Company(company), int shares, double amount, Document document) {
        if (!isEligibleForIPO() || company.getApplications().stream().anyMatch(c -> c.getCompany().getName().equals(company.getName()))) {
            return false;
        }
        if (document == null) {
            return false;
        }
        Customer newCustomer = this;
        newCustomer.applications.add(new Application(newCustomer, company, shares, amount, document));
        return true;
    }
}

class Company {
    private final String name;
    private final String email;

    public Company(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return name;
    }

    public String getName() {
        return name;
    }

    public String setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public String setEmail(String email) {
        this.email = email;
    }

    public List<Application> getApplications() {
        return new ArrayList<>();
    }

    public void addApplication(Application application) {
        this.applications.add(application);
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void removeApplication(int index) {
        this.applications.remove(index);
    }
}

class Document {
    private final String content;

    public Document(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public String setContent(String content) {
        this.content = content;
    }
}

class Email {
    private final String receiver;
    private final String content;

    public Email(String receiver, String content) {
        this.receiver = receiver;
        this.content = content;
    }

    public String getReceiver() {
        return receiver;
    }

    public String setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

class Application {
    private final int share;
    private final double amountOfMoney;
    private final ApplicationStatus status;
    private final Customer customer;
    private final Company company;
    private final Document allowance;
    private final List<Email> emails;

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
        if (getStatus() != ApplicationStatus.PENDING) {
            return;
        }
        status = ApplicationStatus.APPROVAL;
        sendRejectionEmail();
        sendEmailsToCustomerAndCompany();
    }

    public void reject() {
        if (getStatus() != ApplicationStatus.PENDING) {
            return;
        }
        status = ApplicationStatus.REJECTED;
        sendEmailsToCustomerAndCompany();
    }

    public void cancel() {
        if (getStatus() != ApplicationStatus.PENDING) {
            return;
        }
        removeApplication(0);
    }

    public void sendEmailsToCustomerAndCompany() {
        if (getStatus() != ApplicationStatus.PENDING) {
            return;
        }
        for (Email email : getEmails()) {
            Email customerEmail = new Email();
            customerEmail.setReceiver(customer.getName() + "@" + customer.surname + ".com");
            customerEmail.setContent(email.getContent());
            sendEmail(customerEmail);
        }
        sendRejectionEmail();
    }

    public void sendRejectionEmail() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getName() + "@" + customer.surname + ".com");
        customerEmail.setContent("Your IPO application has been rejected.");
        sendEmail(customerEmail);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:16:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample5\src\FJC.java:4: 错误: 需要';'
import java.util.concurrent enums;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample5\src\FJC.java:83: 错误: 需要<标识符>
    public void createApplication(Customer(customer), Company(company), int shares, double amount, Document document) {
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample5\src\FJC.java:83: 错误: 需要<标识符>
    public void createApplication(Customer(customer), Company(company), int shares, double amount, Document document) {
                                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample5\src\FJC.java:83: 错误: 需要';'
    public void createApplication(Customer(customer), Company(company), int shares, double amount, Document document) {
                                                                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample5\src\FJC.java:83: 错误: 需要<标识符>
    public void createApplication(Customer(customer), Company(company), int shares, double amount, Document document) {
                                                                                                                    ^
5 个错误
=== END COMPILE LOG ===*/
