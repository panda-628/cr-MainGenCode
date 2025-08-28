import java.util.ArrayList;
import java.util.List;

 enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED
}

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
     * Creates an IPO application. A retail customer begins an IPO application by supplying the target company, the number of shares (>0), the amount of money, and uploading the document(non-null).
     * @param company The company to apply for IPO.
     * @param shares The number of shares to apply for.
     * @param amount The amount of money to apply for.
     * @param doc The legal allowance documentation.
     * @return True if the application is created successfully, otherwise false.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO) {
            System.out.println("Customer is not eligible to apply for IPOs.");
            return false;
        }

        for (Application app : applications) {
            if (app.getCompany().equals(company)) {
                System.out.println("Customer already has an application for this company.");
                return false;
            }
        }

        Application newApplication = new Application(shares, amount, ApplicationStatus.PENDING, this, company, doc);
        applications.add(newApplication);
        return true;
    }

    /**
     * Retrieves a customer's application-count summary. This includes approval and rejected applications.
     * @return The total number of applications.
     */
    public int getApplicationCount() {
        return applications.size();
    }

    /**
     * Query total approval IPO applications amount for a customer.
     * @return The sum of all approved application amounts.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancels an pending application. Providing the specific company name, a customer can cancel an application that is neither approved nor rejected by the bank.
     * @param companyName The name of the company.
     * @return True if the cancellation succeeds, otherwise false.
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                applications.remove(app);
                return true;
            }
        }
        System.out.println("No pending application found for the given company.");
        return false;
    }
}

 class Company {
    private String name;
    private String email;

    public Company(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

 class Document {
    // Document implementation
}

 class Email {
    private String receiver;
    private String content;

    public Email(String receiver, String content) {
        this.receiver = receiver;
        this.content = content;
    }

    // Getters and Setters
    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}

 class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public Application(int share, double amountOfMoney, ApplicationStatus status, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = new ArrayList<>();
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
     * Approves the application and sends emails to the customer and company.
     * @return True if the approval is successful, otherwise false.
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING) {
            System.out.println("Application is not in pending state.");
            return false;
        }
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application and sends a rejection email to the customer.
     * @return True if the rejection is successful, otherwise false.
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) {
            System.out.println("Application is not in pending state.");
            return false;
        }
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Cancels the application if it's pending.
     * @return True if the cancellation is successful, otherwise false.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.CANCELLED;
            return true;
        }
        System.out.println("Application is not in pending state.");
        return false;
    }

    /**
     * Sends emails to both the customer and the company.
     */
    public void sendEmailsToCustomerAndCompany() {
        String customerContent = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                "Your application for " + company.getName() + " has been approved.\n" +
                "Number of Shares: " + share + "\n" +
                "Amount of Money: " + amountOfMoney;
        String companyContent = "Dear " + company.getName() + ",\n" +
                "A new application from " + customer.getName() + " " + customer.getSurname() + " has been approved.\n" +
                "Number of Shares: " + share + "\n" +
                "Amount of Money: " + amountOfMoney;

        emails.add(new Email(customer.getEmail(), customerContent));
        emails.add(new Email(company.getEmail(), companyContent));
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        String content = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                "Your application for " + company.getName() + " has been rejected.";
        emails.add(new Email(customer.getEmail(), content));
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:05:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample8\src\FJC.java:211: 错误: 找不到符号
            status = ApplicationStatus.CANCELLED;
                                      ^
  符号:   变量 CANCELLED
  位置: 类 ApplicationStatus
1 个错误
=== END COMPILE LOG ===*/
