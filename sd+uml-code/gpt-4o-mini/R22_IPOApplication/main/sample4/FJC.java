import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing the status of an IPO application.
 */
enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED
}

/**
 * Class representing a customer in the IPO application system.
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
     * @param company The target company for the application.
     * @param shares The number of shares to apply for, must be greater than 0.
     * @param amount The amount of money for the application.
     * @param doc The legal allowance document for the application.
     * @return true if the application is created successfully, false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || hasApprovedApplicationForCompany(company)) {
            return false;
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        return true;
    }

    private boolean hasApprovedApplicationForCompany(Company company) {
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the total number of IPO applications filed by the customer.
     * @return The count of applications excluding pending ones.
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
     * Cancels a pending application for a specific company.
     * @param companyName The name of the company for which the application should be canceled.
     * @return true if the cancellation succeeds, false otherwise.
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
 * Class representing a company in the IPO application system.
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
 * Class representing legal documentation for an IPO application.
 */
class Document {
    // Implementation for Document class can go here
}

/**
 * Class representing an email.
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
 * Class representing an IPO application.
 */
class Application {
    private int shares;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public Application(int shares, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.shares = shares;
        this.amountOfMoney = amountOfMoney;
        this.status = ApplicationStatus.PENDING;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = new ArrayList<>();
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

    public Company getCompany() {
        return company;
    }

    /**
     * Approves this application and sends emails to customer and company.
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
     * Rejects this application and sends a rejection email to the customer.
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
     * Cancels this application.
     * @return true if the cancellation is successful, false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED; // Assuming cancellation results in rejection
            return true;
        }
        return false;
    }

    /**
     * Sends emails to both the customer and the company upon approval.
     */
    public void sendEmailsToCustomerAndCompany() {
        String emailContent = String.format("Dear %s %s,\n\nYour application for %d shares at %s has been approved.\nAmount: %.2f\n",
                customer.getName(), customer.getSurname(), shares, company.getName(), amountOfMoney);
        emails.add(new Email(customer.getEmail(), emailContent));
        emails.add(new Email(company.getEmail(), emailContent));
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        String rejectionContent = String.format("Dear %s %s,\n\nYour application for %d shares at %s has been rejected.\n",
                customer.getName(), customer.getSurname(), shares, company.getName());
        emails.add(new Email(customer.getEmail(), rejectionContent));
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:30:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
