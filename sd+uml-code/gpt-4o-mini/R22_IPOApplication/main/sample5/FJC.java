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

    /**
     * Creates an IPO application for the customer.
     * @param company The target company for the IPO.
     * @param shares The number of shares to apply for, must be greater than 0.
     * @param amount The amount of money being applied for.
     * @param doc The legal allowance documentation.
     * @return true if the application is successfully created; false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || hasPendingOrApprovedApplication(company)) {
            return false;
        }
        Application application = new Application(shares, amount, ApplicationStatus.PENDING, this, company, doc);
        applications.add(application);
        return true;
    }

    private boolean hasPendingOrApprovedApplication(Company company) {
        for (Application app : applications) {
            if (app.getCompany().equals(company) && 
                (app.getStatus() == ApplicationStatus.APPROVAL || app.getStatus() == ApplicationStatus.PENDING)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the count of applications made by the customer.
     * @return The count of applications that have been approved or rejected.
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
     * Queries the total approved amount for the customer's applications.
     * @return The total amount of approved applications.
     */
    public double getApprovedTotalAmount() {
        double total = 0.0;
        for (Application app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVAL) {
                total += app.getAmountOfMoney();
            }
        }
        return total;
    }

    /**
     * Cancels a pending application for the specified company.
     * @param companyName The name of the company for which to cancel the application.
     * @return true if the cancellation was successful; false otherwise.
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

    // Additional methods to control eligibility can be added later
}

/**
 * Represents a company that receives IPO applications.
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
 * Represents legal documentation required for IPO applications.
 */
class Document {
    // Document properties can be added here
}

/**
 * Represents an email sent to customers and companies regarding IPO applications.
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
 * Represents an IPO application made by a customer.
 */
class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public Application(int share, double amountOfMoney, ApplicationStatus status, 
                       Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = new ArrayList<>();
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

    public Company getCompany() {
        return company;
    }

    /**
     * Approves the application and sends emails to the customer and the company.
     * @return true if the application is approved successfully; false otherwise.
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
     * Rejects the application and sends a rejection email to the customer.
     * @return true if the application is rejected successfully; false otherwise.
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
     * Cancels the application.
     * @return true if the cancellation was successful; false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED; // Mark it as rejected or any other status as per business logic
            return true;
        }
        return false;
    }

    /**
     * Sends emails to both the customer and the company for approved applications.
     */
    public void sendEmailsToCustomerAndCompany() {
        String emailContent = String.format("Dear %s %s, \nYou have successfully applied for %d shares at %s for an amount of %.2f.",
                customer.getName(), customer.getSurname(), share, company.getName(), amountOfMoney);
        emails.add(new Email(customer.getEmail(), emailContent));
        emails.add(new Email(company.getEmail(), emailContent));
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        String rejectionContent = String.format("Dear %s %s, \nYour application has been rejected.",
                customer.getName(), customer.getSurname());
        emails.add(new Email(customer.getEmail(), rejectionContent));
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:07:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:208: 错误: 找不到符号
    private ApplicationStatus status;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:214: 错误: 找不到符号
    public Application(int share, double amountOfMoney, ApplicationStatus status, 
                                                        ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:241: 错误: 找不到符号
    public ApplicationStatus getStatus() {
           ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:245: 错误: 找不到符号
    public void setStatus(ApplicationStatus status) {
                          ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:76: 错误: 找不到符号
        Application application = new Application(shares, amount, ApplicationStatus.PENDING, this, company, doc);
                                                                  ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:84: 错误: 找不到符号
                (app.getStatus() == ApplicationStatus.APPROVAL || app.getStatus() == ApplicationStatus.PENDING)) {
                                    ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:84: 错误: 找不到符号
                (app.getStatus() == ApplicationStatus.APPROVAL || app.getStatus() == ApplicationStatus.PENDING)) {
                                                                                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:98: 错误: 找不到符号
            if (app.getStatus() != ApplicationStatus.PENDING) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:112: 错误: 找不到符号
            if (app.getStatus() == ApplicationStatus.APPROVAL) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:126: 错误: 找不到符号
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                                                                                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:262: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:263: 错误: 找不到符号
            status = ApplicationStatus.APPROVAL;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:275: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:276: 错误: 找不到符号
            status = ApplicationStatus.REJECTED;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:288: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample5\src\FJC.java:289: 错误: 找不到符号
            status = ApplicationStatus.REJECTED; // Mark it as rejected or any other status as per business logic
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
16 个错误
=== END COMPILE LOG ===*/
