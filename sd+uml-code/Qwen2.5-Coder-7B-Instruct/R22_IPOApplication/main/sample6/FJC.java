/**
 * Represents an application for an IPO.
 */
 class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    /**
     * Creates a new application.
     * @param share The number of shares to purchase.
     * @param amountOfMoney The amount of money to pay.
     * @param status The initial status of the application.
     * @param customer The customer who is applying.
     * @param company The company for which the application is made.
     * @param allowance The legal allowance documentation.
     * @throws IllegalArgumentException if share is not greater than 0 or amountOfMoney is negative.
     */
    public Application(int share, double amountOfMoney, ApplicationStatus status, Customer customer, Company company, Document allowance) {
        if (share <= 0 || amountOfMoney < 0) {
            throw new IllegalArgumentException("Share must be greater than 0 and amount of money must be non-negative.");
        }
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = new ArrayList<>();
    }

    // Getters and setters
    public int getShare() { return share; }
    public void setShare(int share) { this.share = share; }
    public double getAmountOfMoney() { return amountOfMoney; }
    public void setAmountOfMoney(double amountOfMoney) { this.amountOfMoney = amountOfMoney; }
    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public Document getAllowance() { return allowance; }
    public void setAllowance(Document allowance) { this.allowance = allowance; }
    public List<Email> getEmails() { return emails; }
    public void setEmails(List<Email> emails) { this.emails = emails; }

    /**
     * Approves the application and sends emails to the customer and company.
     * @return true if the application is approved, false otherwise.
     */
    public boolean approve() {
        if (status == ApplicationStatus.APPROVAL) {
            return false;
        }
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application and sends a rejection email to the customer.
     * @return true if the application is rejected, false otherwise.
     */
    public boolean reject() {
        if (status == ApplicationStatus.REJECTED) {
            return false;
        }
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Cancels the application if it is pending.
     * @return true if the application is canceled, false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED;
            return true;
        }
        return false;
    }

    /**
     * Sends emails to the customer and company informing them about the application status.
     */
    private void sendEmailsToCustomerAndCompany() {
        // Logic to send emails
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                "Your application for " + company.getName() + " has been approved.\n" +
                "Number of shares: " + share + "\n" +
                "Amount of money: " + amountOfMoney + "\n" +
                "Thank you for choosing our service.");
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent("Application for " + company.getName() + " has been approved.\n" +
                "Customer: " + customer.getName() + " " + customer.getSurname() + "\n" +
                "Number of shares: " + share + "\n" +
                "Amount of money: " + amountOfMoney);
        emails.add(companyEmail);

        // Simulate sending emails
        System.out.println("Email sent to customer: " + customerEmail.getContent());
        System.out.println("Email sent to company: " + companyEmail.getContent());
    }

    /**
     * Sends a rejection email to the customer.
     */
    private void sendRejectionEmail() {
        // Logic to send rejection email
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                "Your application for " + company.getName() + " has been rejected.\n" +
                "Thank you for choosing our service.");
        emails.add(customerEmail);

        // Simulate sending email
        System.out.println("Rejection email sent to customer: " + customerEmail.getContent());
    }
}

/**
 * Represents a company.
 */
 class Company {
    private String name;
    private String email;

    /**
     * Creates a new company.
     * @param name The name of the company.
     * @param email The email address of the company.
     */
    public Company(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters and setters
    public String getId() {
        return name + "-" + email;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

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

    /**
     * Creates a new customer.
     * @param name The name of the customer.
     * @param surname The surname of the customer.
     * @param email The email address of the customer.
     * @param telephone The telephone number of the customer.
     */
    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.canApplyForIPO = true;
        this.applications = new ArrayList<>();
    }

    // Getters and setters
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
     * Creates a new application for the given company.
     * @param company The company to apply for.
     * @param shares The number of shares to purchase.
     * @param amount The amount of money to pay.
     * @param doc The legal allowance documentation.
     * @return true if the application is created successfully, false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO) {
            return false;
        }
        for (Application app : applications) {
            if (app.getCompany().equals(company)) {
                return false;
            }
        }
        Application application = new Application(shares, amount, ApplicationStatus.PENDING, this, company, doc);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the count of total applications (including approval and rejected).
     * @return The total count of applications.
     */
    public int getApplicationCount() {
        return applications.size();
    }

    /**
     * Retrieves the total amount of money for approved applications.
     * @return The total amount of money.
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
     * Cancels an application for the given company name.
     * @param companyName The name of the company.
     * @return true if the application is canceled successfully, false otherwise.
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName)) {
                return app.cancel();
            }
        }
        return false;
    }
}

/**
 * Represents a document.
 */
 class Document {
    // Document details
}

/**
 * Represents an email.
 */
 class Email {
    private String receiver;
    private String content;

    // Getters and setters
    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
/*=== COMPILE LOG ===
2025-06-28 22:05:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:7: 错误: 找不到符号
    private ApplicationStatus status;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:11: 错误: 找不到符号
    private List<Email> emails;
            ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:23: 错误: 找不到符号
    public Application(int share, double amountOfMoney, ApplicationStatus status, Customer customer, Company company, Document allowance) {
                                                        ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:41: 错误: 找不到符号
    public ApplicationStatus getStatus() { return status; }
           ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:42: 错误: 找不到符号
    public void setStatus(ApplicationStatus status) { this.status = status; }
                          ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:49: 错误: 找不到符号
    public List<Email> getEmails() { return emails; }
           ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:50: 错误: 找不到符号
    public void setEmails(List<Email> emails) { this.emails = emails; }
                          ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:170: 错误: 找不到符号
    private List<Application> applications;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:198: 错误: 找不到符号
    public List<Application> getApplications() { return applications; }
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:33: 错误: 找不到符号
        this.emails = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:57: 错误: 找不到符号
        if (status == ApplicationStatus.APPROVAL) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:60: 错误: 找不到符号
        status = ApplicationStatus.APPROVAL;
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:70: 错误: 找不到符号
        if (status == ApplicationStatus.REJECTED) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:73: 错误: 找不到符号
        status = ApplicationStatus.REJECTED;
                 ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:83: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:84: 错误: 找不到符号
            status = ApplicationStatus.REJECTED;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:185: 错误: 找不到符号
        this.applications = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:217: 错误: 找不到符号
        Application application = new Application(shares, amount, ApplicationStatus.PENDING, this, company, doc);
                                                                  ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample6\src\FJC.java:237: 错误: 找不到符号
            if (app.getStatus() == ApplicationStatus.APPROVAL) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
19 个错误
=== END COMPILE LOG ===*/
