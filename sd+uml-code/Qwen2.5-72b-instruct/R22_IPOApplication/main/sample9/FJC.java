import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer who can apply for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO = true; // Default eligibility
    private List<Application> applications = new ArrayList<>();

    /**
     * Creates an IPO application if the customer is eligible.
     * @param company The target company for the IPO application.
     * @param shares The number of shares (>0) being applied for.
     * @param amount The total amount of money for the shares.
     * @param doc The legal allowance document (non-null).
     * @return True if the application is successfully created, false otherwise.
     * @throws IllegalArgumentException If shares <= 0 or document is null.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || doc == null) {
            return false;
        }
        // Check for duplicate applications for the same company
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return false;
            }
        }
        // Create and add the application
        Application application = new Application(this, company, shares, amount, doc);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the total number of reviewed IPO applications (approved or rejected).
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
     * Calculates the total amount of approved IPO purchases.
     * @return The sum of all approved application amounts.
     */
    public double getApprovedTotalAmount() {
        double total = 0;
        for (Application app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVAL) {
                total += app.getAmountOfMoney();
            }
        }
        return total;
    }

    /**
     * Cancels a pending IPO application for a specific company.
     * @param companyName The name of the company for which the application is canceled.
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
    public void setEligibleForIPO(boolean canApplyForIPO) { this.canApplyForIPO = canApplyForIPO; }
    public List<Application> getApplications() { return applications; }
}

/**
 * Represents a company offering IPOs.
 */
 class Company {
    private String name;
    private String email;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

/**
 * Represents a legal allowance document.
 */
 class Document {}

/**
 * Represents an email sent during the IPO application process.
 */
 class Email {
    private String receiver;
    private String content;

    // Getters and Setters
    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}

/**
 * Represents an IPO application.
 */
 class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status = ApplicationStatus.PENDING;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails = new ArrayList<>();

    public Application(Customer customer, Company company, int share, double amountOfMoney, Document allowance) {
        this.customer = customer;
        this.company = company;
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.allowance = allowance;
    }

    /**
     * Approves the IPO application if the customer is eligible.
     * @return True if the application is approved, false otherwise.
     */
    public boolean approve() {
        if (customer.isEligibleForIPO()) {
            this.status = ApplicationStatus.APPROVAL;
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false;
    }

    /**
     * Rejects the IPO application and sends a rejection email.
     * @return True if the application is rejected, false otherwise.
     */
    public boolean reject() {
        this.status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Cancels the IPO application if it is still pending.
     * @return True if the application is canceled, false otherwise.
     */
    public boolean cancel() {
        if (this.status == ApplicationStatus.PENDING) {
            this.status = ApplicationStatus.REJECTED; // Treat cancellation as rejection
            return true;
        }
        return false;
    }

    /**
     * Sends information emails to the customer and company upon approval.
     */
    private void sendEmailsToCustomerAndCompany() {
        String content = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                         "Your IPO application for " + company.getName() + " has been approved.\n" +
                         "Shares: " + share + "\nAmount Paid: " + amountOfMoney;
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent(content);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent("New IPO application approved for " + customer.getName() + " " + customer.getSurname());

        emails.add(customerEmail);
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer.
     */
    private void sendRejectionEmail() {
        String content = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                         "Your IPO application for " + company.getName() + " has been rejected.";
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent(content);
        emails.add(rejectionEmail);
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
}
/*=== COMPILE LOG ===
2025-07-02 15:43:16
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:136: 错误: 找不到符号
    private ApplicationStatus status = ApplicationStatus.PENDING;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:221: 错误: 找不到符号
    public ApplicationStatus getStatus() { return status; }
           ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:222: 错误: 找不到符号
    public void setStatus(ApplicationStatus status) { this.status = status; }
                          ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:30: 错误: 找不到符号
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                                                                       ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:47: 错误: 找不到符号
            if (app.getStatus() != ApplicationStatus.PENDING) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:61: 错误: 找不到符号
            if (app.getStatus() == ApplicationStatus.APPROVAL) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:75: 错误: 找不到符号
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                                                                                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:136: 错误: 找不到符号
    private ApplicationStatus status = ApplicationStatus.PENDING;
                                       ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:156: 错误: 找不到符号
            this.status = ApplicationStatus.APPROVAL;
                          ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:168: 错误: 找不到符号
        this.status = ApplicationStatus.REJECTED;
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:178: 错误: 找不到符号
        if (this.status == ApplicationStatus.PENDING) {
                           ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample14\src\FJC.java:179: 错误: 找不到符号
            this.status = ApplicationStatus.REJECTED; // Treat cancellation as rejection
                          ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
12 个错误
=== END COMPILE LOG ===*/
