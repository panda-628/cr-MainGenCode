import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer applying for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO = true; // Default eligibility
    private List<Application> applications = new ArrayList<>();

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
     * Creates an IPO application if the customer is eligible and has no approved application for the same company.
     * @param company The target company.
     * @param shares The number of shares (>0).
     * @param amount The amount of money (>0).
     * @param doc The legal allowance document (non-null).
     * @return True if the application is created successfully, false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || amount <= 0 || doc == null) {
            return false;
        }
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return false; // Already has an approved application for this company
            }
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        application.setCustomer(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Retrieves the total number of applications filed by the customer (approved or rejected).
     * @return The count of applications.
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
     * Calculates the total amount of money from all approved applications.
     * @return The sum of approved amounts.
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
     * Cancels a pending application for a specific company.
     * @param companyName The name of the company.
     * @return True if cancellation succeeds, false otherwise.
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
 * Represents a company offering IPOs.
 */
 class Company {
    private String name;
    private String email;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

/**
 * Represents a legal allowance document.
 */
 class Document {
    // Placeholder for document details
}

/**
 * Represents an email sent during the IPO process.
 */
 class Email {
    private String receiver;
    private String content;

    // Getters and Setters
    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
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
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Company getCompany() { return company; }

    /**
     * Approves the application and sends emails to the customer and company.
     * @return True if the application is approved successfully, false otherwise.
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING || !customer.isEligibleForIPO()) {
            return false;
        }
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application and sends a rejection email to the customer.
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
     * Cancels a pending application.
     * @return True if the application is canceled successfully, false otherwise.
     */
    public boolean cancel() {
        if (status != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.REJECTED; // Treat cancellation as rejection
        return true;
    }

    /**
     * Sends emails to the customer and company upon approval.
     */
    public void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent("Dear " + customer.getName() + ", your IPO application for " + company.getName() +
                " has been approved. Shares: " + share + ", Amount: " + amountOfMoney);
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent("Customer " + customer.getName() + " has been approved for IPO. Shares: " + share +
                ", Amount: " + amountOfMoney);
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent("Dear " + customer.getName() + ", your IPO application for " + company.getName() +
                " has been rejected.");
        emails.add(rejectionEmail);
    }
}

/**
 * Enum representing the status of an IPO application.
 */
 enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED
}
/*=== COMPILE LOG ===
2025-07-02 15:43:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
