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
    private boolean canApplyForIPO = true;
    private List<Application> applications = new ArrayList<>();

    /**
     * Gets the customer's name.
     *
     * @return The customer's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the customer's name.
     *
     * @param name The customer's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the customer's surname.
     *
     * @return The customer's surname.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Sets the customer's surname.
     *
     * @param surname The customer's surname.
     */
    public void setSurname(String surname) {
        this.surname = surname;
    }

    /**
     * Gets the customer's email.
     *
     * @return The customer's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the customer's email.
     *
     * @param email The customer's email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the customer's telephone number.
     *
     * @return The customer's telephone number.
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Sets the customer's telephone number.
     *
     * @param telephone The customer's telephone number.
     */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    /**
     * Checks if the customer is eligible for IPO applications.
     *
     * @return True if the customer is eligible, false otherwise.
     */
    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    /**
     * Gets the list of applications.
     *
     * @return The list of applications.
     */
    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Creates a new application if the customer is eligible.
     *
     * @param company The target company.
     * @param shares The number of shares.
     * @param amount The amount of money.
     * @param doc The allowance document.
     * @return True if the application is created successfully, false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || applications.stream().anyMatch(app -> app.getCompany().getName().equals(company.getName()))) {
            return false;
        }
        applications.add(new Application(this, company, shares, amount, doc));
        return true;
    }

    /**
     * Gets the total number of applications.
     *
     * @return The total number of applications.
     */
    public int getApplicationCount() {
        return applications.size();
    }

    /**
     * Gets the total amount of approved applications.
     *
     * @return The total amount of approved applications.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancels a pending application.
     *
     * @param companyName The name of the company.
     * @return True if the cancellation is successful, false otherwise.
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

    /**
     * Gets the company's name.
     *
     * @return The company's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the company's name.
     *
     * @param name The company's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the company's email.
     *
     * @return The company's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the company's email.
     *
     * @param email The company's email.
     */
    public void setEmail(String email) {
        this.email = email;
    }
}

/**
 * Represents a document for the IPO application.
 */
 class Document {
    // Document class can be a placeholder
}

/**
 * Represents an email.
 */
 class Email {
    private String receiver;
    private String content;

    /**
     * Gets the email receiver.
     *
     * @return The email receiver.
     */
    public String getReceiver() {
        return receiver;
    }

    /**
     * Sets the email receiver.
     *
     * @param receiver The email receiver.
     */
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    /**
     * Gets the email content.
     *
     * @return The email content.
     */
    public String getContent() {
        return content;
    }

    /**
     * Sets the email content.
     *
     * @param content The email content.
     */
    public void setContent(String content) {
        this.content = content;
    }
}

/**
 * Represents an application for an IPO.
 */
 class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status = ApplicationStatus.PENDING;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails = new ArrayList<>();

    /**
     * Gets the number of shares.
     *
     * @return The number of shares.
     */
    public int getShare() {
        return share;
    }

    /**
     * Sets the number of shares.
     *
     * @param share The number of shares.
     */
    public void setShare(int share) {
        this.share = share;
    }

    /**
     * Gets the amount of money.
     *
     * @return The amount of money.
     */
    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    /**
     * Sets the amount of money.
     *
     * @param amountOfMoney The amount of money.
     */
    public void setAmountOfMoney(double amountOfMoney) {
        this.amountOfMoney = amountOfMoney;
    }

    /**
     * Gets the application status.
     *
     * @return The application status.
     */
    public ApplicationStatus getStatus() {
        return status;
    }

    /**
     * Sets the application status.
     *
     * @param status The application status.
     */
    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    /**
     * Gets the customer.
     *
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Gets the company.
     *
     * @return The company.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Gets the allowance document.
     *
     * @return The allowance document.
     */
    public Document getAllowance() {
        return allowance;
    }

    /**
     * Sets the allowance document.
     *
     * @param allowance The allowance document.
     */
    public void setAllowance(Document allowance) {
        this.allowance = allowance;
    }

    /**
     * Approves the application and sends emails to the customer and company.
     *
     * @return True if the application is approved successfully, false otherwise.
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application and sends a rejection email to the customer.
     *
     * @return True if the application is rejected successfully, false otherwise.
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
     *
     * @return True if the cancellation is successful, false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.CANCELLED;
            return true;
        }
        return false;
    }

    /**
     * Sends emails to the customer and company.
     */
    public void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() +
                ", your application for " + company.getName() + " has been approved. " +
                "Number of shares: " + share + ", Amount paid: " + amountOfMoney);
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent("Application details: " +
                "Customer name: " + customer.getName() + " " + customer.getSurname() +
                ", Company: " + company.getName() + ", Shares: " + share + ", Amount: " + amountOfMoney);
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() +
                ", your application for " + company.getName() + " has been rejected.");
        emails.add(customerEmail);
    }
}

/**
 * Represents the status of an application.
 */
enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED,
    CANCELLED
}
/*=== COMPILE LOG ===
2025-06-28 22:06:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample2\src\FJC.java:118: 错误: 无法将类 Application中的构造器 Application应用到给定类型;
        applications.add(new Application(this, company, shares, amount, doc));
                         ^
  需要: 没有参数
  找到:    Customer,Company,int,double,Document
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
