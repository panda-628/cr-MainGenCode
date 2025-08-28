package {{ PackageName }}; // Replace {{ PackageName }} with actual package name

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who may apply for IPO.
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

    public String setName(String name) {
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

    /**
     * Creates a new IPO application.
     * @param company The company applying.
     * @param shares The number of shares.
     * @param amount The amount of money.
     * @param document The legal allowance document.
     * @return true if successful, false otherwise.
     */
    public boolean createApplication(Customer customer, Company company, int shares, double amount, Document document) {
        if (!isEligibleForIPO() || 
            customer.getApplications().stream().anyMatch(a -> a.getCompany() == company)) {
            return false;
        }

        Application app = new Application();
        app.setCustomer(customer);
        app.setCompany(company);
        app.setAllowance(document);
        app.setShare(shares);
        app.setAmountOfMoney(amount);
        app.setStatus(ApplicationStatus.PENDING);
        customer.addApplication(app);

        return true;
    }

    /**
     * Returns the number of pending applications.
     * @return The number of applications.
     */
    public int getApplicationCount() {
        return getApplications().size();
    }

    /**
     * Returns the total approved amount.
     * @return The total approved amount.
     */
    public double getApprovedTotalAmount() {
        return getApplications().stream()
                .filter(a -> a.getStatus().equals(ApplicationStatus.APPROVAL))
                .mapToDouble(a -> a.getAmountOfMoney())
                .sum();
    }

    /**
     * Cancels a pending application.
     * @param companyName The name of the company to cancel the application for.
     * @return true if successful, false otherwise.
     */
    public boolean cancelApplication(String companyName) {
        Application app = getApplications().stream()
                .filter(a -> a.getCompany() == company)
                .findFirst();

        if (app != null && app.getStatus().equals(ApplicationStatus.PENDING)) {
            app.setStatus(ApplicationStatus.CANCELLED);
            return true;
        }

        return false;
    }
}

/**
 * Represents a company that may receive IPO applications.
 */
 class Company {
    private String name;
    private String email;

    public Company(String name, String email) {
        this.name = name;
        this.email = email;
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
 * Represents an IPO application.
 */
 class Application {
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private int share;
    private double amountOfMoney;
    private List<Email> emails;

    public Application(ApplicationStatus status, Customer customer, Company company, Document allowance, int share, double amountOfMoney, List<Email> emails) {
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.emails = emails;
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

    public List<Email> getEmails() {
        return emails;
    }

    public void setEmails(List<Email> emails) {
        this.emails = emails;
    }

    /**
     * Approves an application.
     * @return true if successful, false otherwise.
     */
    public boolean approve() {
        if (getStatus() != ApplicationStatus.PENDING) {
            return false;
        }

        setStatus(ApplicationStatus.APPROVAL);
        sendRejectionEmail();
        return true;
    }

    /**
     * Rejects an application.
     * @return true if successful, false otherwise.
     */
    public boolean reject() {
        if (getStatus() != ApplicationStatus.PENDING) {
            return false;
        }

        setStatus(ApplicationStatus.REJECTED);
        sendRejectionEmail();
        return true;
    }

    /**
     * Sends emails to customer and company.
     * @return void
     */
    public void sendEmailsToCustomerAndCompany() {
        if (getCustomer() == null || getCompany() == null) {
            return;
        }

        Email customerEmail = new Email(getCustomer().email, String.format("You have applied for IPO. Shares: %d, Amount: %.2f", getShare(), getAmountOfMoney()));
        Email companyEmail = new Email(getCompany().email, String.format("Application for shares: %d shares at %.2f has been approved. Please review and proceed.", getShare(), getAmountOfMoney()));
        getCustomer().emails.add(customerEmail);
        getCompany().emails.add(companyEmail);
        sendRejectionEmail();
    }

    /**
     * Sends a rejection email to the customer.
     * @return void
     */
    public void sendRejectionEmail() {
        if (getCustomer() == null) {
            return;
        }

        Email customerEmail = new Email(getCustomer().email, String.format("Your application for IPO has been rejected. Please review and try again.", getAmountOfMoney()));
        getCustomer().emails.add(customerEmail);
        // TODO: Implement sending the email
    }

    /**
     * Sends a rejection email to the company.
     * @return void
     */
    public void sendRejectionEmailToCompany() {
        if (getCompany() == null) {
            return;
        }

        Email companyEmail = new Email(getCompany().email, String.format("Your company's application for shares has been rejected. Please review.", getShare()));
        getCompany().emails.add(companyEmail);
        // TODO: Implement sending the email
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:17:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample8\src\FJC.java:1: 错误: 需要<标识符>
package {{ PackageName }}; // Replace {{ PackageName }} with actual package name
       ^
1 个错误
=== END COMPILE LOG ===*/
