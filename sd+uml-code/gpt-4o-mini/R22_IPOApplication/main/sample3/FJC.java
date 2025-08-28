import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPO.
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
        this.canApplyForIPO = true; // Default value, can be changed based on logic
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
     * @param company The company for which the application is being made.
     * @param shares The number of shares to apply for (must be greater than 0).
     * @param amount The amount of money for the application.
     * @param doc The legal allowance document to upload.
     * @return true if the application is created successfully, false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || hasApprovedApplication(company)) {
            return false;
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        return true;
    }

    /**
     * Checks if the customer has an approved application for the specified company.
     * @param company The company to check against.
     * @return true if an approved application exists, false otherwise.
     */
    private boolean hasApprovedApplication(Company company) {
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the count of applications that have been filed (approved and rejected).
     * @return The count of filed applications.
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
     * Queries the total amount of approved IPO applications for the customer.
     * @return The sum of approved application amounts.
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
     * Cancels a pending application for the specified company.
     * @param companyName The name of the company for the application to cancel.
     * @return true if cancellation succeeds, false otherwise.
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                applications.remove(app);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a company that can receive IPO applications.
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
 * Represents a legal document required for IPO applications.
 */
class Document {
    // Document fields and methods can be added here as needed
}

/**
 * Represents an email that can be sent to customers and companies.
 */
class Email {
    private String receiver;
    private String content;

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

    public Application(int share, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.status = ApplicationStatus.PENDING;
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
     * Approves the IPO application, sending emails to both the customer and the company.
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
     * Rejects the IPO application, sending a rejection email to the customer.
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
     * Sends emails to the customer and the company with the application details.
     */
    public void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() +
                ", your application for " + company.getName() + " has been approved for " +
                share + " shares at the amount of " + amountOfMoney);
        emails.add(customerEmail);
        
        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent("Application approved for customer: " + customer.getName() + " " + customer.getSurname() +
                ", Amount: " + amountOfMoney + ", Shares: " + share);
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() +
                ", your application for " + company.getName() + " has been rejected.");
        emails.add(rejectionEmail);
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:07:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:205: 错误: 找不到符号
    private ApplicationStatus status;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:237: 错误: 找不到符号
    public ApplicationStatus getStatus() {
           ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:241: 错误: 找不到符号
    public void setStatus(ApplicationStatus status) {
                          ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:88: 错误: 找不到符号
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                                                                       ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:102: 错误: 找不到符号
            if (app.getStatus() != ApplicationStatus.PENDING) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:116: 错误: 找不到符号
            if (app.getStatus() == ApplicationStatus.APPROVAL) {
                                   ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:130: 错误: 找不到符号
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                                                                                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:217: 错误: 找不到符号
        this.status = ApplicationStatus.PENDING;
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:258: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:259: 错误: 找不到符号
            status = ApplicationStatus.APPROVAL;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:271: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample3\src\FJC.java:272: 错误: 找不到符号
            status = ApplicationStatus.REJECTED;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
12 个错误
=== END COMPILE LOG ===*/
