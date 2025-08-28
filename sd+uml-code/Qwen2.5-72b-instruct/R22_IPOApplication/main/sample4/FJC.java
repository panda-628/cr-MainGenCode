import java.util.ArrayList;
import java.util.List;

/**
 * Represents the status of an IPO application.
 */
enum ApplicationStatus {
    PENDING, APPROVAL, REJECTED
}

/**
 * Represents a customer who can apply for IPOs.
 */
class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO = true;
    private List<Application> applications = new ArrayList<>();

    // Getters and Setters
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
     * 
     * @param company The target company for the IPO.
     * @param shares  The number of shares to purchase (>0).
     * @param amount  The amount of money to invest.
     * @param doc     The legal allowance document (non-null).
     * @return True if the application is successfully created, false otherwise.
     * @throws IllegalArgumentException If shares <= 0 or doc is null.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO)
            return false;
        if (shares <= 0 || doc == null)
            throw new IllegalArgumentException("Invalid shares or document.");
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.PENDING) {
                return false; // Duplicate pending application for the same company.
            }
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the total number of applications filed by the customer.
     * 
     * @return The count of applications that have been reviewed (approved or
     *         rejected).
     */
    public int getApplicationCount() {
        int count = 0;
        for (Application app : applications) {
            if (app.getStatus() != ApplicationStatus.PENDING)
                count++;
        }
        return count;
    }

    /**
     * Retrieves the total amount of approved IPO applications for the customer.
     * 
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
     * Cancels a pending application for the specified company.
     * 
     * @param companyName The name of the company for which the application is
     *                    canceled.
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

    public void setCanApplyForIPO(boolean canApplyForIPO) {
        this.canApplyForIPO = canApplyForIPO;
    }

    /**
     * Represents a company offering IPOs.
     */
    class Company {
        private String name;
        private String email;

        // Getters and Setters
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
     * Represents a legal allowance document.
     */
    class Document {
    }

    /**
     * Represents an email sent during the IPO process.
     */
    class Email {
        private String receiver;
        private String content;

        // Getters and Setters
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

    // Constructor
    public Application(int share, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.customer = customer;
        this.company = company;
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
     * Approves the application.
     * @return True if the application is successfully approved, false otherwise.
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING) return false;
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application.
     * @return True if the application is successfully rejected, false otherwise.
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) return false;
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Cancels the application.
     * @return True if the application is successfully canceled, false otherwise.
     */
    public boolean cancel() {
        if (status != ApplicationStatus.PENDING) return false;
        status = ApplicationStatus.REJECTED; // Treat cancellation as rejection.
        return true;
    }

    /**
     * Sends information emails to the customer and company upon approval.
     */
    private void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent("Dear " + customer.getName() + ", your IPO application has been approved.");
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent("An IPO application has been approved for " + customer.getName() + ".");
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer.
     */
    private void sendRejectionEmail() {
        Email email = new Email();
        email.setReceiver(customer.getEmail());
        email.setContent("Dear " + customer.getName() + ", your IPO application has been rejected.");
        emails.add(email);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 03:53:43
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:43:24
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample9\src\FJC.java:282: 错误: 进行语法分析时已到达文件结尾
}
 ^
1 个错误
=== END COMPILE LOG ===*/
