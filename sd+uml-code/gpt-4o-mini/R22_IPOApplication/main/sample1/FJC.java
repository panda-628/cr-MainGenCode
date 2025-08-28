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
        this.canApplyForIPO = true; // Assuming customers can apply initially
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
     * @param company The company for which the IPO is being applied.
     * @param shares The number of shares to apply for.
     * @param amount The amount of money for the application.
     * @param doc The legal allowance document for the application.
     * @return true if the application is created successfully, otherwise false.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || doc == null) {
            return false; // Not eligible or invalid parameters
        }
        for (Application app : applications) {
            if (app.getCompany() == company && app.getStatus() == ApplicationStatus.PENDING) {
                return false; // Already have a pending application for this company
            }
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the total count of applications filed by the customer.
     * @return The count of applications excluding pending ones.
     */
    public int getApplicationCount() {
        return (int) applications.stream().filter(app -> app.getStatus() != ApplicationStatus.PENDING).count();
    }

    /**
     * Queries the total amount of approved IPO applications for the customer.
     * @return The sum of all approved application amounts.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                          .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                          .mapToDouble(Application::getAmountOfMoney)
                          .sum();
    }

    /**
     * Cancels a pending application for a specific company.
     * @param companyName The name of the company for which the application is to be canceled.
     * @return true if cancellation is successful, otherwise false.
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                app.cancel();
                applications.remove(app);
                return true;
            }
        }
        return false; // No pending application found for the company
    }
}

/**
 * Represents a company that customers can apply IPOs for.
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
    // Document properties can be added as necessary
}

/**
 * Represents an email sent to customers or companies.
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

    public Application(int share, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.status = ApplicationStatus.PENDING; // Default status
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
     * @return true if the application is approved successfully, otherwise false.
     */
    public boolean approve() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.APPROVAL;
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false; // Cannot approve if not pending
    }

    /**
     * Rejects the application and sends a rejection email to the customer.
     * @return true if the application is rejected successfully, otherwise false.
     */
    public boolean reject() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED;
            sendRejectionEmail();
            return true;
        }
        return false; // Cannot reject if not pending
    }

    /**
     * Cancels the application.
     * @return true if the cancellation is successful, otherwise false.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED; // Mark as rejected for record keeping
            return true;
        }
        return false; // Cannot cancel unless pending
    }

    /**
     * Sends emails to both the customer and the company regarding application approval.
     */
    public void sendEmailsToCustomerAndCompany() {
        String customerContent = String.format("Dear %s %s, your application for %s has been approved. You purchased %d shares for %.2f.",
                customer.getName(), customer.getSurname(), company.getName(), share, amountOfMoney);
        Email customerEmail = new Email(customer.getEmail(), customerContent);
        emails.add(customerEmail);

        String companyContent = String.format("Application from %s %s for %s has been approved. Shares: %d, Amount: %.2f.",
                customer.getName(), customer.getSurname(), company.getName(), share, amountOfMoney);
        Email companyEmail = new Email(company.getEmail(), companyContent);
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer regarding the application.
     */
    public void sendRejectionEmail() {
        String content = String.format("Dear %s %s, your application for %s has been rejected.",
                customer.getName(), customer.getSurname(), company.getName());
        Email rejectionEmail = new Email(customer.getEmail(), content);
        emails.add(rejectionEmail);
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:07:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:193: 错误: 找不到符号
    private ApplicationStatus status;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:225: 错误: 找不到符号
    public ApplicationStatus getStatus() {
           ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:229: 错误: 找不到符号
    public void setStatus(ApplicationStatus status) {
                          ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:77: 错误: 找不到符号
            if (app.getCompany() == company && app.getStatus() == ApplicationStatus.PENDING) {
                                                                  ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:91: 错误: 找不到符号
        return (int) applications.stream().filter(app -> app.getStatus() != ApplicationStatus.PENDING).count();
                                                                            ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:100: 错误: 找不到符号
                          .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                                                            ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:112: 错误: 找不到符号
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                                                                                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:202: 错误: 找不到符号
        this.status = ApplicationStatus.PENDING; // Default status
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:246: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:247: 错误: 找不到符号
            status = ApplicationStatus.APPROVAL;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:259: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:260: 错误: 找不到符号
            status = ApplicationStatus.REJECTED;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:272: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R22_IPOApplication_sample1\src\FJC.java:273: 错误: 找不到符号
            status = ApplicationStatus.REJECTED; // Mark as rejected for record keeping
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
14 个错误
=== END COMPILE LOG ===*/
