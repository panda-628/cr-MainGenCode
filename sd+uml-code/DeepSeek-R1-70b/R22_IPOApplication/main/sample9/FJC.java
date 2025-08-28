// Define the ApplicationStatus enum
enum ApplicationStatus {
    PENDING,
    APPROVED,
    REJECTED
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
}

// Document class (assuming a simple implementation)
class Document {
    private String data;

    public Document(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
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
    private int shares;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private java.util.List<Email> emails;

    public Application(int shares, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.shares = shares;
        this.amountOfMoney = amountOfMoney;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.status = ApplicationStatus.PENDING;
        this.emails = new java.util.ArrayList<>();
    }

    public int getShares() {
        return shares;
    }

    public void setShares(int shares) {
        this.shares = shares;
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

    public void setEmails(java.util.List<Email> emails) {
        this.emails = emails;
    }

    /**
     * Approve the application and send notification emails
     * @return true if approved successfully, false otherwise
     */
    public boolean approve() {
        if (this.status != ApplicationStatus.PENDING) {
            return false;
        }
        this.status = ApplicationStatus.APPROVED;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Reject the application and send rejection email
     * @return true if rejected successfully, false otherwise
     */
    public boolean reject() {
        if (this.status != ApplicationStatus.PENDING) {
            return false;
        }
        this.status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Cancel the application if it's pending
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancel() {
        if (this.status != ApplicationStatus.PENDING) {
            return false;
        }
        this.status = ApplicationStatus.REJECTED; // Mark as canceled
        return true;
    }

    private void sendEmailsToCustomerAndCompany() {
        // Email to customer
        Email customerEmail = new Email(
            this.customer.getEmail(),
            String.format("""
                Dear %s %s,
                Your IPO application for %s has been approved.
                Shares: %d
                Amount: %.2f
                """,
                this.customer.getName(),
                this.customer.getSurname(),
                this.company.getName(),
                this.shares,
                this.amountOfMoney
            )
        );
        this.emails.add(customerEmail);

        // Email to company
        Email companyEmail = new Email(
            this.company.getEmail(),
            String.format("""
                Dear %s,
                Customer %s %s has been approved for IPO.
                Shares: %d
                Amount: %.2f
                """,
                this.company.getName(),
                this.customer.getName(),
                this.customer.getSurname(),
                this.shares,
                this.amountOfMoney
            )
        );
        this.emails.add(companyEmail);
    }

    private void sendRejectionEmail() {
        Email rejectionEmail = new Email(
            this.customer.getEmail(),
            String.format("""
                Dear %s %s,
                Your IPO application for %s has been rejected.
                """,
                this.customer.getName(),
                this.customer.getSurname(),
                this.company.getName()
            )
        );
        this.emails.add(rejectionEmail);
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

    public void setApplications(java.util.List<Application> applications) {
        this.applications = applications;
    }

    /**
     * Check if customer is eligible for IPO
     * @return true if eligible, false otherwise
     */
    public boolean isEligibleForIPO() {
        return this.canApplyForIPO;
    }

    /**
     * Create a new IPO application
     * @param company The target company
     * @param shares Number of shares to purchase (>0)
     * @param amount The amount of money
     * @param document The legal allowance document
     * @return true if application was created successfully, false otherwise
     */
    public boolean createApplication(Company company, int shares, double amount, Document document) {
        if (!this.isEligibleForIPO()) {
            return false;
        }
        if (shares <= 0 || amount <= 0) {
            return false;
        }
        if (document == null) {
            return false;
        }

        // Check if there's an existing approved application for the same company
        for (Application app : this.applications) {
            if (app.getCompany().getName().equals(company.getName()) &&
                (app.getStatus() == ApplicationStatus.APPROVED)) {
                return false;
            }
        }

        Application newApp = new Application(shares, amount, this, company, document);
        this.applications.add(newApp);
        return true;
    }

    /**
     * Get the total number of applications (approved, rejected, pending)
     * @return The count of applications
     */
    public int getApplicationCount() {
        return this.applications.size();
    }

    /**
     * Get the total amount of approved applications
     * @return The sum of amounts from approved applications
     */
    public double getApprovedTotalAmount() {
        double total = 0.0;
        for (Application app : this.applications) {
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                total += app.getAmountOfMoney();
            }
        }
        return total;
    }

    /**
     * Cancel a pending application for a specific company
     * @param companyName The name of the company
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : this.applications) {
            if (app.getCompany().getName().equals(companyName) &&
                app.getStatus() == ApplicationStatus.PENDING) {
                app.cancel();
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:09:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
