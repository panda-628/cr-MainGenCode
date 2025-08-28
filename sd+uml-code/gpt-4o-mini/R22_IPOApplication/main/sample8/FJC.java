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
        this.canApplyForIPO = true; // New customers are eligible by default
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
    
    /**
     * Check if the customer is eligible to apply for IPO.
     * @return true if eligible, false otherwise.
     */
    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    public List<Application> getApplications() { return applications; }

    /**
     * Creates an IPO application if eligible.
     * @param company The company for the IPO.
     * @param shares The number of shares to apply for (must be > 0).
     * @param amount The amount of money for the application.
     * @param doc The document to upload for the application.
     * @return true if the application was created successfully, false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || hasApprovedApplication(company) || hasPendingApplication(company)) {
            return false;
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        return true;
    }

    private boolean hasApprovedApplication(Company company) {
        return applications.stream().anyMatch(app -> app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL);
    }

    private boolean hasPendingApplication(Company company) {
        return applications.stream().anyMatch(app -> app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.PENDING);
    }

    /**
     * Retrieves the count of applications filed by the customer.
     * @return The total count of applications (approved and rejected).
     */
    public int getApplicationCount() {
        return (int) applications.stream().filter(app -> app.getStatus() != ApplicationStatus.PENDING).count();
    }

    /**
     * Retrieves the total amount of approved applications for the customer.
     * @return The sum of approved application amounts.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancels a pending application.
     * @param companyName The name of the company for the application to cancel.
     * @return true if the cancellation succeeded, false otherwise.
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
 * Class representing a company that offers IPOs.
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
 * Class representing a document required for the IPO application.
 */
class Document {
    // Document details can be defined here
}

/**
 * Class representing an email sent to customers and companies.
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

    // Getters and Setters
    public int getShare() { return shares; }
    public void setShare(int shares) { this.shares = shares; }
    public double getAmountOfMoney() { return amountOfMoney; }
    public void setAmountOfMoney(double amountOfMoney) { this.amountOfMoney = amountOfMoney; }
    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
    public Customer getCustomer() { return customer; }
    public Company getCompany() { return company; }

    /**
     * Approves the application, sending emails to both the customer and the company.
     * @return true if the application is approved, false otherwise.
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
     * Rejects the application, sending a rejection email to the customer.
     * @return true if the application is rejected, false otherwise.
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
     * Cancels the application.
     * @return true if the cancellation is successful, false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED; // Mark as rejected for simplicity
            return true;
        }
        return false;
    }

    /**
     * Sends emails to the customer and the company regarding the application status.
     */
    public void sendEmailsToCustomerAndCompany() {
        String customerEmailContent = String.format("Dear %s %s,\n\nYour application for %d shares at %s has been approved. The amount paid is %.2f.",
                customer.getName(), customer.getSurname(), shares, company.getName(), amountOfMoney);
        emails.add(new Email(customer.getEmail(), customerEmailContent));

        String companyEmailContent = String.format("A new application from %s %s for %d shares has been approved.",
                customer.getName(), customer.getSurname(), shares);
        emails.add(new Email(company.getEmail(), companyEmailContent));
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        String rejectionEmailContent = String.format("Dear %s %s,\n\nYour application for %d shares at %s has been rejected.",
                customer.getName(), customer.getSurname(), shares, company.getName());
        emails.add(new Email(customer.getEmail(), rejectionEmailContent));
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:25:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
