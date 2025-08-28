import java.util.ArrayList;
import java.util.List;

enum ApplicationStatus {
    PENDING, APPROVED, REJECTED
}

class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO = true;
    private List<Application> applications = new ArrayList<>();

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public boolean isEligibleForIPO() { return canApplyForIPO; }
    public List<Application> getApplications() { return applications; }

    /**
     * Create an IPO application.
     * @param company The target company for the IPO application.
     * @param shares The number of shares to apply for (>0).
     * @param amount The amount of money to invest (>0).
     * @param doc The legal allowance document (non-null).
     * @return True if the application is successfully created, false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!isEligibleForIPO || shares <= 0 || amount <= 0 || doc == null) {
            return false;
        }
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVED) {
                return false; // Duplicate approved application
            }
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        company.addApplication(application); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Retrieve the total number of reviewed applications (approved or rejected).
     * @return The count of reviewed applications.
     */
    public int getApplicationCount() {
        int count = 0;
        for (Application app : applications) {
            if (app.getStatus() != ApplicationStatus.PENDING) {
                count++;
            }
        }
        return count;
    }

    /**
     * Query the total amount of approved IPO applications.
     * @return The sum of all approved application amounts.
     */
    public double getApprovedTotalAmount() {
        double total = 0;
        for (Application app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                total += app.getAmountOfMoney();
            }
        }
        return total;
    }

    /**
     * Cancel a pending application for a specific company.
     * @param companyName The name of the company for which the application is to be canceled.
     * @return True if the cancellation succeeds, false otherwise.
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                app.cancel();
                return true;
            }
        }
        return false;
    }
}

class Company {
    private String name;
    private String email;
    private List<Application> applications = new ArrayList<>();

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public void addApplication(Application application) {
        applications.add(application);
    }
}

class Document {}

class Email {
    private String receiver;
    private String content;

    // Getters and Setters
    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}

class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status = ApplicationStatus.PENDING;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails = new ArrayList<>();

    public Application(int share, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
    }

    // Getters and Setters
    public int getShare() { return share; }
    public void setShare(int share) { this.share = share; }
    public double getAmountOfMoney() { return amountOfMoney; }
    public void setAmountOfMoney(double amountOfMoney) { this.amountOfMoney = amountOfMoney; }
    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
    public Customer getCustomer() { return customer; }
    public Company getCompany() { return company; }

    /**
     * Approve the application.
     * @return True if the approval succeeds, false otherwise.
     */
    public boolean approve() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.APPROVED;
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false;
    }

    /**
     * Reject the application.
     * @return True if the rejection succeeds, false otherwise.
     */
    public boolean reject() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED;
            sendRejectionEmail();
            return true;
        }
        return false;
    }

    /**
     * Cancel the application if it is pending.
     * @return True if the cancellation succeeds, false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED; // Treat cancellation as rejection
            return true;
        }
        return false;
    }

    /**
     * Send emails to the customer and the company.
     */
    public void sendEmailsToCustomerAndCompany() {
        String content = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                         "Your IPO application for " + company.getName() + " has been approved.\n" +
                         "Shares purchased: " + share + "\nAmount paid: $" + amountOfMoney;
        sendEmail(customer.getEmail(), content);
        sendEmail(company.getEmail(), "New IPO application approved for " + customer.getName());
    }

    /**
     * Send a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        String content = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                         "Your IPO application for " + company.getName() + " has been rejected.";
        sendEmail(customer.getEmail(), content);
    }

    private void sendEmail(String receiver, String content) {
        Email email = new Email();
        email.setReceiver(receiver);
        email.setContent(content);
        emails.add(email);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:43:10
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample12\src\FJC.java:37: 错误: 找不到符号
        if (!isEligibleForIPO || shares <= 0 || amount <= 0 || doc == null) {
             ^
  符号:   变量 isEligibleForIPO
  位置: 类 Customer
1 个错误
=== END COMPILE LOG ===*/
