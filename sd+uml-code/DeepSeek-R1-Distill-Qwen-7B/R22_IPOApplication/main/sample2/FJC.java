package {{ Package }};
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer.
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

    public void createApplication(CoCompany company, int shares, double amount, Document doc) {
        if (canApplyForIPO && !company.getApprovedApplications().stream().anyMatch(a -> a.getStatus() == ApplicationStatus.APPROVAL)) {
            Application app = new Application();
            app.setShare(shares);
            app.setAmountOfMoney(amount);
            app.setStatus(ApplicationStatus.APPROVAL);
            app.setCustomer(this);
            app.setCompany(company);
            app.setAllowance(doc);
            this.applications.add(app);
            company.addApplication(app);
            return true;
        }
        return false;
    }

    public int getApplicationCount() {
        return this.applications.size();
    }

    public double getApprovedTotalAmount() {
        return this.applications.stream()
                .filter(a -> a.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(a -> a.getAmountOfMoney())
                .sum();
    }

    public void cancelApplication(String companyName) {
        Application app = this.applications.stream()
                .filter(a -> a.getStatus() == ApplicationStatus.PENDING && a.getCompany().getName().equals(companyName))
                .findFirst()
                .orElse(null);
        if (app != null) {
            app.setStatus(ApplicationStatus.REJECTED);
            this.applications.remove(app);
            company.removeApplication(app);
            return true;
        }
        return false;
    }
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

    public boolean isEligibleForIPO() {
        return getApplications().stream().anyMatch(a -> a.getStatus() == ApplicationStatus.APPROVAL);
    }

    public void createApplication(Customer customer, int shares, double amount, Document doc) {
        if (customer.isEligibleForIPO() && !customer.applications.stream().anyMatch(a -> a.getStatus() == ApplicationStatus.APPROVAL)) {
            Application app = new Application();
            app.setShare(shares);
            app.setAmountOfMoney(amount);
            app.setStatus(ApplicationStatus.APPROVAL);
            app.setCustomer(customer);
            app.setCompany(this);
            app.setAllowance(doc);
            this.applications.add(app);
            customer.applications.add(app);
            return true;
        }
        return false;
    }
}

/**
 * Represents an application.
 */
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
        this_emails = emails;
    }

    public Application(int share, double amountOfMoney, ApplicationStatus status, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this_emails = new ArrayList<>();
    }

    public void setShare(int share) {
        this.share = share;
    }

    public void setAmountOfMoney(double amountOfMoney) {
        this.amountOfMoney = amountOfMoney;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public void setAllowance(Document allowance) {
        this.allowance = allowance;
    }

    public void setEmails(List<Email> emails) {
        this_emails = emails;
    }

    public Application getShare() {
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

    public Application getStatus() {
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
        this_emails = emails;
    }

    public void approve() {
        if (getStatus() == ApplicationStatus.PENDING) {
            setStatus(ApplicationStatus.APPROVAL);
            sendRejectionEmail();
        }
    }

    public void reject() {
        if (getStatus() == ApplicationStatus.PENDING) {
            setStatus(ApplicationStatus.REJECTED);
            sendRejectionEmail();
        }
    }

    public void cancel() {
        if (getStatus() == ApplicationStatus.PENDING) {
            setStatus(ApplicationStatus.REJECTED);
            sendRejectionEmail();
            return true;
        }
        return false;
    }

    public void sendEmailsToCustomerAndCompany() {
        if (getStatus() == ApplicationStatus.APPROVAL) {
            sendRejectionEmail();
        } else {
            sendApprovalsEmail();
        }
    }

    private void sendApprovalsEmail() {
        String content = String.format("Dear %s, please find your approval for the IPO application. The number of shares purchased is %d, and the amount paid is %.2f.", 
                customer.surname, share, amountOfMoney);
        sendEmail(customer, content);
        sendEmail(company, content);
    }

    private void sendRejectionEmail() {
        String content = String.format("Dear %s, unfortunately, your IPO application has been rejected. The number of shares requested was %d, and the amount paid was %.2f.", 
                customer.surname, share, amountOfMoney);
        sendEmail(customer, content);
    }

    private void sendEmail(Customer customer, String content) {
        Email email = new Email();
        email.setReceiver(customer.surname + "." + customer.name + "@" + customer.email);
        email.setContent(content);
        customerEmails.add(email);
    }

    public List<Email> getEmails() {
        return emails;
    }
}

/**
 * Represents an email.
 */
 class Email {
    private String receiver;
    private String content;

    public Email() {
        this.receiver = "";
        this.content = "";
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

/**
 * Represents a document.
 */
 class Document {
    public Document() {}
}

/**
 * Represents an application status.
 */
enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED
}
/*=== COMPILE LOG ===
2025-06-29 03:16:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample2\src\FJC.java:1: 错误: 需要<标识符>
package {{ Package }};
       ^
1 个错误
=== END COMPILE LOG ===*/
