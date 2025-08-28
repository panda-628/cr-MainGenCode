import java.util.ArrayList;
import java.util.List;

// Enum for application status
enum ApplicationStatus {
    PENDING,
    APPROVED,
    REJECTED
}

class Document {
    // Placeholder for Document class
}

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

    public Document getAllowance() {
        return allowance;
    }

    public List<Email> getEmails() {
        return emails;
    }

    /**
     * Approve the application if the customer is eligible.
     * @return true if approved successfully, false otherwise
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING || !customer.isEligibleForIPO()) {
            return false;
        }
        status = ApplicationStatus.APPROVED;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Reject the application and send a rejection email.
     * @return true if rejected successfully, false otherwise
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
     * Cancel the application if it's pending.
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancel() {
        if (status != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.REJECTED; // Assuming cancel sets status to REJECTED
        return true;
    }

    private void sendEmailsToCustomerAndCompany() {
        String content = String.format("Customer: %s %s\nEmail: %s\nPhone: %s\nCompany: %s\nShares: %d\nAmount: %.2f",
                customer.getName(), customer.getSurname(), customer.getEmail(),
                customer.getTelephone(), company.getName(), share, amountOfMoney);

        Email customerEmail = new Email(customer.getEmail(), content);
        Email companyEmail = new Email(company.getEmail(), content);
        
        emails.add(customerEmail);
        emails.add(companyEmail);
    }

    private void sendRejectionEmail() {
        String content = String.format("Customer: %s %s\nEmail: %s\nPhone: %s\nCompany: %s\nApplication Rejected",
                customer.getName(), customer.getSurname(), customer.getEmail(),
                customer.getTelephone(), company.getName());
        
        Email email = new Email(customer.getEmail(), content);
        emails.add(email);
    }
}

class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO;
    private int failedAttemptCount;
    private List<Application> applications;

    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.canApplyForIPO = true;
        this.failedAttemptCount = 0;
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
     * Create an IPO application if eligible.
     * @param company The target company
     * @param shares Number of shares (>0)
     * @param amount Amount of money
     * @param doc Allowance document (non-null)
     * @return true if application is created successfully
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || doc == null) {
            return false;
        }
        
        // Check if already has an approved application for this company
        for (Application app : applications) {
            if (app.getCompany().getName().equals(company.getName()) && 
                app.getStatus() == ApplicationStatus.APPROVED) {
                return false;
            }
        }
        
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        return true;
    }

    /**
     * Get the total number of approved and rejected applications.
     * @return The count of processed applications
     */
    public int getApplicationCount() {
        int count = 0;
        for (Application app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVED || 
                app.getStatus() == ApplicationStatus.REJECTED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Get the total amount of approved applications.
     * @return The sum of approved amounts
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
     * Cancel a pending application for the specified company.
     * @param companyName Name of the company
     * @return true if canceled successfully
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && 
                app.getStatus() == ApplicationStatus.PENDING) {
                return app.cancel();
            }
        }
        return false;
    }

    // Increment failed attempt count and check eligibility
    public void incrementFailedAttempt() {
        failedAttemptCount++;
        if (failedAttemptCount >= 3) {
            canApplyForIPO = false;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:11:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
