import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer applying for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO = true; // Default eligibility
    private List<Application> applications = new ArrayList<>();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public boolean isEligibleForIPO() { return canApplyForIPO; }
    public void setEligibility(boolean canApplyForIPO) { this.canApplyForIPO = canApplyForIPO; }

    public List<Application> getApplications() { return applications; }

    /**
     * Creates an IPO application for the customer.
     * @param company The target company for the IPO application.
     * @param shares The number of shares (>0).
     * @param amount The amount of money (>0).
     * @param doc The legal allowance document (non-null).
     * @return True if the application is created successfully, false otherwise.
     * @throws IllegalArgumentException If shares <= 0, amount <= 0, or doc is null.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!isEligibleForIPO) {
            return false; // Customer is not eligible
        }
        if (shares <= 0 || amount <= 0 || doc == null) {
            throw new IllegalArgumentException("Invalid input: shares, amount, or document.");
        }
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return false; // Already has an approved application for this company
            }
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the total number of reviewed applications (approved or rejected).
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
     * Cancels a pending application for a specific company.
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
}

/**
 * Represents a company for which IPO applications are made.
 */
 class Company {
    private String name;
    private String email;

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
 * Represents an email sent to the customer or company.
 */
 class Email {
    private String receiver;
    private String content;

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

    public Application(int share, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
    }

    public int getShare() { return share; }
    public void setShare(int share) { this.share = share; }

    public double getAmountOfMoney() { return amountOfMoney; }
    public void setAmountOfMoney(double amountOfMoney) { this.amountOfMoney = amountOfMoney; }

    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }

    public Customer getCustomer() { return customer; }
    public Company getCompany() { return company; }

    /**
     * Approves the application and sends emails.
     * @return True if the application is approved, false otherwise.
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING) {
            return false; // Cannot approve a non-pending application
        }
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application and sends a rejection email.
     * @return True if the application is rejected, false otherwise.
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) {
            return false; // Cannot reject a non-pending application
        }
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Cancels a pending application.
     * @return True if the application is canceled, false otherwise.
     */
    public boolean cancel() {
        if (status != ApplicationStatus.PENDING) {
            return false; // Cannot cancel a non-pending application
        }
        status = ApplicationStatus.REJECTED; // Cancellation treated as rejection
        return true;
    }

    /**
     * Sends emails to the customer and company upon approval.
     */
    private void sendEmailsToCustomerAndCompany() {
        String customerContent = "Dear " + customer.getName() + " " + customer.getSurname() +
                ",\nYour IPO application for " + company.getName() + " has been approved.\n" +
                "Shares: " + share + "\nAmount Paid: $" + amountOfMoney;
        String companyContent = "New IPO application approved for " + customer.getName() + " " + customer.getSurname() +
                ".\nShares: " + share + "\nAmount Paid: $" + amountOfMoney;

        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent(customerContent);
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent(companyContent);
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer.
     */
    private void sendRejectionEmail() {
        String content = "Dear " + customer.getName() + " " + customer.getSurname() +
                ",\nYour IPO application for " + company.getName() + " has been rejected.";
        Email email = new Email();
        email.setReceiver(customer.getEmail());
        email.setContent(content);
        emails.add(email);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:43:20
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:141: 错误: 找不到符号
    private ApplicationStatus status = ApplicationStatus.PENDING;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:161: 错误: 找不到符号
    public ApplicationStatus getStatus() { return status; }
           ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:162: 错误: 找不到符号
    public void setStatus(ApplicationStatus status) { this.status = status; }
                          ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:42: 错误: 找不到符号
        if (!isEligibleForIPO) {
             ^
  符号:   变量 isEligibleForIPO
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:49: 错误: 找不到符号
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                                                                       ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:65: 错误: 找不到符号
            if (app.getStatus() != ApplicationStatus.PENDING) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:79: 错误: 找不到符号
            if (app.getStatus() == ApplicationStatus.APPROVAL) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:93: 错误: 找不到符号
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                                                                                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:141: 错误: 找不到符号
    private ApplicationStatus status = ApplicationStatus.PENDING;
                                       ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:172: 错误: 找不到符号
        if (status != ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:175: 错误: 找不到符号
        status = ApplicationStatus.APPROVAL;
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:185: 错误: 找不到符号
        if (status != ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:188: 错误: 找不到符号
        status = ApplicationStatus.REJECTED;
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:198: 错误: 找不到符号
        if (status != ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample7\src\FJC.java:201: 错误: 找不到符号
        status = ApplicationStatus.REJECTED; // Cancellation treated as rejection
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
15 个错误
=== END COMPILE LOG ===*/
