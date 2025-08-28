import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO = true; // Default eligibility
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
     * Creates an IPO application for the customer.
     * @param company The target company for the IPO application.
     * @param shares The number of shares (>0).
     * @param amount The amount of money (>0).
     * @param doc The uploaded legal allowance document (non-null).
     * @return True if the application is created successfully, false otherwise.
     * @throws IllegalArgumentException If shares <= 0, amount <= 0, or doc is null.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!isEligibleForIPO || shares <= 0 || amount <= 0 || doc == null) {
            return false;
        }
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return false; // Duplicate approved application for the same company
            }
        }
        Application application = new Application(this, company, shares, amount, doc);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the total count of IPO applications (approved or rejected).
     * @return The total count of applications.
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
     * Retrieves the total amount of approved IPO applications.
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
     * Cancels a pending IPO application.
     * @param companyName The name of the company for which the application was made.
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
 * Represents an email sent by the system.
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
    private final Customer customer;
    private final Company company;
    private final Document allowance;
    private final List<Email> emails = new ArrayList<>();

    public Application(Customer customer, Company company, int share, double amountOfMoney, Document allowance) {
        this.customer = customer;
        this.company = company;
        this.share = share;
        this.amountOfMoney = amountOfMoney;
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
     * Approves the application if the customer is eligible.
     * @return True if the approval succeeds, false otherwise.
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING || !customer.isEligibleForIPO()) {
            return false;
        }
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application.
     * @return True if the rejection succeeds, false otherwise.
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Cancels the application if it is pending.
     * @return True if the cancellation succeeds, false otherwise.
     */
    public boolean cancel() {
        if (status != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.REJECTED; // Cancellation treated as rejection
        return true;
    }

    /**
     * Sends two emails: one to the customer and one to the company.
     */
    private void sendEmailsToCustomerAndCompany() {
        String customerEmailContent = "Dear " + customer.getName() + ",\nYour IPO application for " +
                company.getName() + " has been approved.\nShares: " + share + "\nAmount: $" + amountOfMoney;
        String companyEmailContent = "A customer (" + customer.getName() + ") has applied for your IPO.\n" +
                "Shares: " + share + "\nAmount: $" + amountOfMoney;

        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent(customerEmailContent);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent(companyEmailContent);

        emails.add(customerEmail);
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer.
     */
    private void sendRejectionEmail() {
        String content = "Dear " + customer.getName() + ",\nYour IPO application for " +
                company.getName() + " has been rejected.";
        Email email = new Email();
        email.setReceiver(customer.getEmail());
        email.setContent(content);
        emails.add(email);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:43:23
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:133: 错误: 找不到符号
    private ApplicationStatus status = ApplicationStatus.PENDING;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:152: 错误: 找不到符号
    public ApplicationStatus getStatus() { return status; }
           ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:153: 错误: 找不到符号
    public void setStatus(ApplicationStatus status) { this.status = status; }
                          ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:37: 错误: 找不到符号
        if (!isEligibleForIPO || shares <= 0 || amount <= 0 || doc == null) {
             ^
  符号:   变量 isEligibleForIPO
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:41: 错误: 找不到符号
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                                                                       ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:57: 错误: 找不到符号
            if (app.getStatus() != ApplicationStatus.PENDING) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:71: 错误: 找不到符号
            if (app.getStatus() == ApplicationStatus.APPROVAL) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:85: 错误: 找不到符号
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                                                                                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:133: 错误: 找不到符号
    private ApplicationStatus status = ApplicationStatus.PENDING;
                                       ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:162: 错误: 找不到符号
        if (status != ApplicationStatus.PENDING || !customer.isEligibleForIPO()) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:165: 错误: 找不到符号
        status = ApplicationStatus.APPROVAL;
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:175: 错误: 找不到符号
        if (status != ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:178: 错误: 找不到符号
        status = ApplicationStatus.REJECTED;
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:188: 错误: 找不到符号
        if (status != ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample8\src\FJC.java:191: 错误: 找不到符号
        status = ApplicationStatus.REJECTED; // Cancellation treated as rejection
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
15 个错误
=== END COMPILE LOG ===*/
