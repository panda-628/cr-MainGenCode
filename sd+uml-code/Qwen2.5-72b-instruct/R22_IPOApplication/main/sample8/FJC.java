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

    /**
     * Creates a new IPO application if the customer is eligible.
     * @param company The target company for the IPO application.
     * @param shares The number of shares to purchase (>0).
     * @param amount The amount of money to invest.
     * @param doc The legal allowance document (non-null).
     * @return True if the application is successfully created, false otherwise.
     * @throws IllegalArgumentException if shares <= 0 or doc is null.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO) {
            return false; // Customer is restricted from applying
        }
        if (shares <= 0 || doc == null) {
            throw new IllegalArgumentException("Shares must be greater than 0 and document cannot be null.");
        }
        // Check for duplicate applications for the same company
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.PENDING) {
                return false; // Duplicate pending application
            }
        }

        // Create and add the application
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        company.addApplication(application); // Maintain bidirectional relationship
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
     * Calculates the total amount of approved IPO applications.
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
     * @param companyName The name of the company for which the application is to be canceled.
     * @return True if the cancellation succeeds, false otherwise.
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                app.cancel(); // Cancel the application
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
    private List<Application> applications = new ArrayList<>();

    public void addApplication(Application application) {
        applications.add(application);
    }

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

    /**
     * Approves the IPO application and sends emails.
     * @return True if the application is successfully approved, false otherwise.
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING) {
            return false; // Only pending applications can be approved
        }
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the IPO application and sends a rejection email.
     * @return True if the application is successfully rejected, false otherwise.
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) {
            return false; // Only pending applications can be rejected
        }
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Cancels the IPO application if it is pending.
     * @return True if the application is successfully canceled, false otherwise.
     */
    public boolean cancel() {
        if (status != ApplicationStatus.PENDING) {
            return false; // Only pending applications can be canceled
        }
        status = ApplicationStatus.REJECTED; // Canceled applications are treated as rejected
        return true;
    }

    /**
     * Sends information emails to the customer and the company.
     */
    private void sendEmailsToCustomerAndCompany() {
        String customerEmailContent = "Dear " + customer.getName() + " " + customer.getSurname() +
                ",\nYour IPO application for " + company.getName() + " has been approved.\n" +
                "Shares: " + share + "\nAmount Paid: " + amountOfMoney;
        String companyEmailContent = "Customer " + customer.getName() + " " + customer.getSurname() +
                " has successfully applied for IPO.\n" +
                "Shares: " + share + "\nAmount Paid: " + amountOfMoney;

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
        String rejectionContent = "Dear " + customer.getName() + " " + customer.getSurname() +
                ",\nYour IPO application for " + company.getName() + " has been rejected.";
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent(rejectionContent);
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
2025-07-02 15:43:13
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:145: 错误: 找不到符号
    private ApplicationStatus status = ApplicationStatus.PENDING;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:237: 错误: 找不到符号
    public ApplicationStatus getStatus() { return status; }
           ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:238: 错误: 找不到符号
    public void setStatus(ApplicationStatus status) { this.status = status; }
                          ^
  符号:   类 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:33: 错误: 找不到符号
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.PENDING) {
                                                                       ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:52: 错误: 找不到符号
            if (app.getStatus() != ApplicationStatus.PENDING) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:66: 错误: 找不到符号
            if (app.getStatus() == ApplicationStatus.APPROVAL) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:80: 错误: 找不到符号
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                                                                                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:145: 错误: 找不到符号
    private ApplicationStatus status = ApplicationStatus.PENDING;
                                       ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:164: 错误: 找不到符号
        if (status != ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:167: 错误: 找不到符号
        status = ApplicationStatus.APPROVAL;
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:177: 错误: 找不到符号
        if (status != ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:180: 错误: 找不到符号
        status = ApplicationStatus.REJECTED;
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:190: 错误: 找不到符号
        if (status != ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample13\src\FJC.java:193: 错误: 找不到符号
        status = ApplicationStatus.REJECTED; // Canceled applications are treated as rejected
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
14 个错误
=== END COMPILE LOG ===*/
