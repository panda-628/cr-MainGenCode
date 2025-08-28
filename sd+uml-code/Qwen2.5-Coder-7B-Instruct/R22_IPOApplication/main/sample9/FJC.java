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

    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.canApplyForIPO = true;
        this.applications = new ArrayList<>();
    }

    /**
     * Get the customer's name.
     * @return The customer's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the customer's name.
     * @param name The customer's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the customer's surname.
     * @return The customer's surname.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Set the customer's surname.
     * @param surname The customer's surname.
     */
    public void setSurname(String surname) {
        this.surname = surname;
    }

    /**
     * Get the customer's email.
     * @return The customer's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the customer's email.
     * @param email The customer's email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the customer's telephone number.
     * @return The customer's telephone number.
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Set the customer's telephone number.
     * @param telephone The customer's telephone number.
     */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    /**
     * Check if the customer is eligible to apply for IPO.
     * @return true if the customer is eligible, false otherwise.
     */
    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    /**
     * Get the list of applications.
     * @return The list of applications.
     */
    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Create an IPO application.
     * @param company The target company.
     * @param shares The number of shares.
     * @param amount The amount of money.
     * @param doc The legal allowance document.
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
        Application application = new Application(this, company, shares, amount, doc);
        applications.add(application);
        return true;
    }

    /**
     * Retrieve the count of applications.
     * @return The count of applications.
     */
    public int getApplicationCount() {
        return applications.size();
    }

    /**
     * Get the total amount of approved applications.
     * @return The total amount of approved applications.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancel an pending application.
     * @param companyName The name of the company.
     * @return true if the cancellation is successful, false otherwise.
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

    public Application(Customer customer, Company company, int shares, double amount, Document doc) {
        this.share = shares;
        this.amountOfMoney = amount;
        this.status = ApplicationStatus.PENDING;
        this.customer = customer;
        this.company = company;
        this.allowance = doc;
        this.emails = new ArrayList<>();
    }

    /**
     * Get the number of shares.
     * @return The number of shares.
     */
    public int getShare() {
        return share;
    }

    /**
     * Set the number of shares.
     * @param share The number of shares.
     */
    public void setShare(int share) {
        this.share = share;
    }

    /**
     * Get the amount of money.
     * @return The amount of money.
     */
    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    /**
     * Set the amount of money.
     * @param amount The amount of money.
     */
    public void setAmountOfMoney(double amount) {
        this.amountOfMoney = amount;
    }

    /**
     * Get the status.
     * @return The status.
     */
    public ApplicationStatus getStatus() {
        return status;
    }

    /**
     * Set the status.
     * @param status The status.
     */
    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    /**
     * Get the customer.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Get the company.
     * @return The company.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Approve the application.
     * @return true if the application is approved successfully, false otherwise.
     */
    public boolean approve() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.APPROVAL;
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false;
    }

    /**
     * Reject the application.
     * @return true if the application is rejected successfully, false otherwise.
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
     * Cancel the application.
     * @return true if the application is canceled successfully, false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.PENDING;
            return true;
        }
        return false;
    }

    /**
     * Send emails to customer and company.
     */
    public void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email(customer.getEmail(), "Your application has been approved. Thank you!");
        Email companyEmail = new Email(company.getEmail(), "New application approved: " + customer.getName() + " " + customer.getSurname());
        emails.add(customerEmail);
        emails.add(companyEmail);
    }

    /**
     * Send rejection email to customer.
     */
    public void sendRejectionEmail() {
        Email rejectionEmail = new Email(customer.getEmail(), "Your application has been rejected.");
        emails.add(rejectionEmail);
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

    /**
     * Get the company's name.
     * @return The company's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the company's name.
     * @param name The company's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the company's email.
     * @return The company's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the company's email.
     * @param email The company's email.
     */
    public void setEmail(String email) {
        this.email = email;
    }
}

/**
 * Represents a document.
 */
class Document {
    // Document properties and methods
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

    /**
     * Get the receiver.
     * @return The receiver.
     */
    public String getReceiver() {
        return receiver;
    }

    /**
     * Set the receiver.
     * @param receiver The receiver.
     */
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    /**
     * Get the content.
     * @return The content.
     */
    public String getContent() {
        return content;
    }

    /**
     * Set the content.
     * @param content The content.
     */
    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:05:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:167: 错误: 找不到符号
    private ApplicationStatus status;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:219: 错误: 找不到符号
    public ApplicationStatus getStatus() {
           ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:227: 错误: 找不到符号
    public void setStatus(ApplicationStatus status) {
                          ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:140: 错误: 找不到符号
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                                                  ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:152: 错误: 找不到符号
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                                                                                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:176: 错误: 找不到符号
        this.status = ApplicationStatus.PENDING;
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:252: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:253: 错误: 找不到符号
            status = ApplicationStatus.APPROVAL;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:265: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:266: 错误: 找不到符号
            status = ApplicationStatus.REJECTED;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:278: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample9\src\FJC.java:279: 错误: 找不到符号
            status = ApplicationStatus.PENDING;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
12 个错误
=== END COMPILE LOG ===*/
