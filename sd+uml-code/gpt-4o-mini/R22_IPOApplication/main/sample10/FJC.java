import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing the application status.
 */
enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED
}

/**
 * Class representing a customer who can apply for IPOs.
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
        this.canApplyForIPO = true; // Default to true, can be changed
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
     * Creates an IPO application for the customer.
     * @param company The company for the IPO application.
     * @param shares The number of shares to apply for (must be greater than 0).
     * @param amount The amount of money for the IPO application.
     * @param doc The legal document required for the application (must not be null).
     * @return true if the application was created successfully; false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || doc == null || hasApprovedApplication(company)) {
            return false;
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        return true;
    }

    /**
     * Checks if the customer has an approved application for the given company.
     * @param company The company to check for existing approved applications.
     * @return true if an approved application exists; false otherwise.
     */
    private boolean hasApprovedApplication(Company company) {
        return applications.stream().anyMatch(app -> app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL);
    }

    /**
     * Retrieves the total count of applications made by the customer.
     * @return The count of approved and rejected applications.
     */
    public int getApplicationCount() {
        return (int) applications.stream().filter(app -> app.getStatus() != ApplicationStatus.PENDING).count();
    }

    /**
     * Queries the total approved amount for the customer.
     * @return The sum of all approved application amounts.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancels a pending application for the specified company.
     * @param companyName The name of the company whose application needs to be canceled.
     * @return true if the application was canceled successfully; false otherwise.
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

/**
 * Class representing a company that an IPO application is made to.
 */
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

/**
 * Class representing the legal document required for IPO applications.
 */
class Document {
    // Implementation of Document class could include fields and methods specific to documents.
}

/**
 * Class representing an email to be sent to customers or companies.
 */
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

/**
 * Class representing an IPO application made by a customer.
 */
class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;

    public Application(int share, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.status = ApplicationStatus.PENDING; // Default status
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
     * Approves the application and sends necessary emails.
     * @return true if the application is approved successfully; false otherwise.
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
     * Rejects the application and sends a rejection email to the customer.
     * @return true if the application is rejected successfully; false otherwise.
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
     * Cancels the application if it is still pending.
     * @return true if the cancellation was successful; false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED; // Or you may want to use another status
            return true;
        }
        return false;
    }

    /**
     * Sends emails to the customer and the company regarding the application approval.
     */
    public void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email(customer.getEmail(), "Your application for " + company.getName() + " has been approved.");
        Email companyEmail = new Email(company.getEmail(), "A new application has been approved for " + customer.getName());
        // Here you would typically invoke an email service to send the emails
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        Email rejectionEmail = new Email(customer.getEmail(), "Your application for " + company.getName() + " has been rejected.");
        // Here you would typically invoke an email service to send the rejection email
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:26:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
