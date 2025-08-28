import java.util.ArrayList;
import java.util.List;

/**
 * Represents an application for IPO.
 */
class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public Application(Customer customer, Company company, int share, double amountOfMoney, Document allowance) {
        this.customer = customer;
        this.company = company;
        this.share = share;
        this.amountOfMoney = amountOfMoney;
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
     * Approves the application and sends emails to the customer and company.
     * @return true if approved successfully, otherwise false.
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
     * @return true if rejected successfully, otherwise false.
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
     * Cancels the application.
     * @return true if cancellation is successful, otherwise false.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.CANCELLED;
            return true;
        }
        return false;
    }

    /**
     * Sends emails to both the customer and the company.
     */
    private void sendEmailsToCustomerAndCompany() {
        // Logic to send emails
        emails.add(new Email(customer.getEmail(), "Your application has been approved. Details: " + toString()));
        emails.add(new Email(company.getEmail(), "New application received. Details: " + toString()));
    }

    /**
     * Sends a rejection email to the customer.
     */
    private void sendRejectionEmail() {
        // Logic to send emails
        emails.add(new Email(customer.getEmail(), "Your application has been rejected. Details: " + toString()));
    }

    @Override
    public String toString() {
        return "Application{" +
                "share=" + share +
                ", amountOfMoney=" + amountOfMoney +
                ", status=" + status +
                ", customer=" + customer +
                ", company=" + company +
                ", allowance=" + allowance +
                ", emails=" + emails +
                '}';
    }
}

/**
 * Represents a document.
 */
class Document {
    // Simple data holder
}

/**
 * Represents an email.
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
 * Represents an application status.
 */
enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED,
    CANCELLED
}

/**
 * Represents a company.
 */
class Company {
    private String name;
    private String email;

    public Company(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return name; // Placeholder for unique identifier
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
 * Represents a customer.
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
     * Creates an application for IPO.
     * @param company The target company.
     * @param shares The number of shares.
     * @param amount The amount of money.
     * @param doc The legal allowance documentation.
     * @return true if the application is created successfully, otherwise false.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO) {
            return false;
        }
        if (applications.stream().anyMatch(app -> app.getCompany().equals(company))) {
            return false;
        }
        Application application = new Application(this, company, shares, amount, doc);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the count of applications.
     * @return The total count of applications.
     */
    public int getApplicationCount() {
        return applications.size();
    }

    /**
     * Retrieves the total amount of approved applications.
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
     * @param companyName The name of the company.
     * @return true if the cancellation is successful, otherwise false.
     */
    public boolean cancelApplication(String companyName) {
        for (Application application : applications) {
            if (application.getCompany().getName().equals(companyName) && application.getStatus() == ApplicationStatus.PENDING) {
                if (application.cancel()) {
                    return true;
                }
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:27:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
