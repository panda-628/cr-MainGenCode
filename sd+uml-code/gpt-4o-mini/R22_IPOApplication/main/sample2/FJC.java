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
        this.canApplyForIPO = true; // Default eligibility to apply
        this.applications = new ArrayList<>();
    }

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
     * @param company The company for the IPO application.
     * @param shares The number of shares to apply for (must be greater than 0).
     * @param amount The amount of money for the application.
     * @param doc The legal allowance document.
     * @return true if the application was created successfully; false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || hasExistingApplicationFor(company)) {
            return false;
        }
        
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        return true;
    }

    /**
     * Checks if the customer has an existing application for the specific company.
     * @param company The company to check for existing applications.
     * @return true if there is an existing application; false otherwise.
     */
    private boolean hasExistingApplicationFor(Company company) {
        return applications.stream().anyMatch(app -> app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.PENDING);
    }

    /**
     * Retrieves the total count of applications filed by the customer.
     * @return The count of applications that have been either approved or rejected.
     */
    public int getApplicationCount() {
        return (int) applications.stream().filter(app -> app.getStatus() != ApplicationStatus.PENDING).count();
    }

    /**
     * Retrieves the total amount of approved applications for the customer.
     * @return The total amount of money from approved applications.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancels a pending application for a specified company.
     * @param companyName The name of the company for the application to cancel.
     * @return true if the cancellation was successful; false otherwise.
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
 * Class representing a legal document required for IPO applications.
 */
class Document {
    // Document properties can be defined here
}

/**
 * Class representing an email that can be sent.
 */
class Email {
    private String receiver;
    private String content;

    public Email(String receiver, String content) {
        this.receiver = receiver;
        this.content = content;
    }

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
 * Class representing an IPO application.
 */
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
        this.status = ApplicationStatus.PENDING;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = new ArrayList<>();
    }

    // Getters and Setters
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

    /**
     * Approves the application and sends emails to the customer and company.
     * @return true if the application was approved successfully, false otherwise.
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
     * @return true if the application was rejected successfully, false otherwise.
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
     * @return true if the cancellation was successful; false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED; // or any other appropriate status
            return true;
        }
        return false;
    }

    /**
     * Sends emails to the customer and the company upon approval of the application.
     */
    public void sendEmailsToCustomerAndCompany() {
        String customerContent = String.format("Dear %s %s,\nYou have successfully applied for %d shares of %s. Amount: %.2f.",
                customer.getName(), customer.getSurname(), share, company.getName(), amountOfMoney);
        String companyContent = String.format("New application from %s %s for %d shares. Amount: %.2f.",
                customer.getName(), customer.getSurname(), share, amountOfMoney);

        Email customerEmail = new Email(customer.getEmail(), customerContent);
        Email companyEmail = new Email(company.getEmail(), companyContent);

        emails.add(customerEmail);
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        String rejectionContent = String.format("Dear %s %s,\nYour application for %d shares of %s has been rejected.",
                customer.getName(), customer.getSurname(), share, company.getName());
        Email rejectionEmail = new Email(customer.getEmail(), rejectionContent);
        emails.add(rejectionEmail);
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:26:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
