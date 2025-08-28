// Define the ApplicationStatus enum
enum ApplicationStatus {
    PENDING,
    APPROVED,
    REJECTED,
    CANCELED
}

// Email class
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

    /**
     * Sends an email and returns a confirmation message.
     * @return A message indicating the email was sent successfully.
     */
    public String sendEmail() {
        return "Email sent to " + receiver + " with content: " + content;
    }
}

// Document class
class Document {
    // Placeholder class as per the model
}

// Company class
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

// Application class
class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private java.util.List<Email> emails;

    public Application(int share, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.status = ApplicationStatus.PENDING;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = new java.util.ArrayList<>();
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

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Document getAllowance() {
        return allowance;
    }

    public void setAllowance(Document allowance) {
        this.allowance = allowance;
    }

    public java.util.List<Email> getEmails() {
        return emails;
    }

    /**
     * Approves the application and sends confirmation emails.
     * @return true if approval was successful, false otherwise.
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING) {
            return false;
        }
        if (!customer.isEligibleForIPO()) {
            return false;
        }
        status = ApplicationStatus.APPROVED;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application and sends a rejection email.
     * @return true if rejection was successful, false otherwise.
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
     * Cancels a pending application.
     * @return true if cancellation was successful, false otherwise.
     */
    public boolean cancel() {
        if (status != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.CANCELED;
        return true;
    }

    private void sendRejectionEmail() {
        String content = String.format("Dear %s %s,\nYour IPO application for %s has been rejected.",
                customer.getName(), customer.getSurname(), company.getName());
        Email email = new Email(customer.getEmail(), content);
        emails.add(email);
    }

    private void sendEmailsToCustomerAndCompany() {
        // Email to customer
        String customerContent = String.format("Dear %s %s,\nYour IPO application for %s has been approved." +
                        "\nShares: %d\nAmount: %.2f",
                customer.getName(), customer.getSurname(), company.getName(), share, amountOfMoney);
        Email customerEmail = new Email(customer.getEmail(), customerContent);
        emails.add(customerEmail);

        // Email to company
        String companyContent = String.format("Dear %s,\nCustomer %s %s has been approved for IPO." +
                        "\nShares: %d\nAmount: %.2f",
                company.getName(), customer.getName(), customer.getSurname(), share, amountOfMoney);
        Email companyEmail = new Email(company.getEmail(), companyContent);
        emails.add(companyEmail);
    }

    /**
     * Sends emails to both customer and company upon approval.
     * @return A message confirming the emails were sent.
     */
    public String sendEmailsToCustomerAndCompany() {
        sendEmailsToCustomerAndCompany();
        return "Emails sent successfully to customer and company.";
    }

    /**
     * Sends a rejection email to the customer.
     * @return A message confirming the email was sent.
     */
    public String sendRejectionEmail() {
        sendRejectionEmail();
        return "Rejection email sent successfully.";
    }
}

// Customer class
class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO;
    private java.util.List<Application> applications;

    public Customer(String name, String surname, String email, String telephone, boolean canApplyForIPO) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.canApplyForIPO = canApplyForIPO;
        this.applications = new java.util.ArrayList<>();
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

    public boolean isCanApplyForIPO() {
        return canApplyForIPO;
    }

    public void setCanApplyForIPO(boolean canApplyForIPO) {
        this.canApplyForIPO = canApplyForIPO;
    }

    public java.util.List<Application> getApplications() {
        return applications;
    }

    /**
     * Creates an IPO application if the customer is eligible.
     * @param company The target company
     * @param shares Number of shares to purchase
     * @param amount Total amount of money
     * @param document The legal allowance document
     * @return true if application was created successfully, false otherwise
     */
    public boolean createApplication(Company company, int shares, double amount, Document document) {
        if (!isEligibleForIPO()) {
            return false;
        }
        if (shares <= 0 || amount <= 0 || document == null) {
            return false;
        }
        for (Application app : applications) {
            if (app.getCompany().getName().equals(company.getName()) && app.getStatus() == ApplicationStatus.APPROVED) {
                return false;
            }
        }
        Application application = new Application(shares, amount, this, company, document);
        applications.add(application);
        return true;
    }

    /**
     * Checks if the customer is eligible for IPO applications.
     * @return true if eligible, false otherwise
     */
    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    /**
     * Retrieves the total number of applications excluding pending ones.
     * @return The count of applications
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
     * Retrieves the total amount of approved applications.
     * @return The total amount of approved applications
     */
    public double getApprovedTotalAmount() {
        double total = 0.0;
        for (Application app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                total += app.getAmountOfMoney();
            }
        }
        return total;
    }

    /**
     * Cancels a pending application for a specific company.
     * @param companyName The name of the company
     * @return true if cancellation was successful, false otherwise
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                return app.cancel();
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:51:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R22_IPOApplication_sample2\src\FJC.java:216: 错误: 已在类 Application中定义了方法 sendEmailsToCustomerAndCompany()
    public String sendEmailsToCustomerAndCompany() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R22_IPOApplication_sample2\src\FJC.java:225: 错误: 已在类 Application中定义了方法 sendRejectionEmail()
    public String sendRejectionEmail() {
                  ^
2 个错误
=== END COMPILE LOG ===*/
