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
 * Represents a Customer who can apply for IPOs.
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
        this.canApplyForIPO = true; // default eligibility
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
     * Creates an IPO application.
     * @param company The company for the IPO application.
     * @param shares The number of shares to apply for (must be greater than 0).
     * @param amount The amount of money for the application.
     * @param doc The legal allowance documentation.
     * @return True if the application is created successfully; otherwise, false.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || hasApprovedApplication(company)) {
            return false;
        }
        Application application = new Application(shares, amount, ApplicationStatus.PENDING, this, company, doc);
        applications.add(application);
        return true;
    }

    private boolean hasApprovedApplication(Company company) {
        return applications.stream()
            .anyMatch(app -> app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL);
    }

    /**
     * Retrieves the total count of applications that have been processed (approved or rejected).
     * @return The count of processed applications.
     */
    public int getApplicationCount() {
        return (int) applications.stream()
            .filter(app -> app.getStatus() != ApplicationStatus.PENDING)
            .count();
    }

    /**
     * Retrieves the total approved amount for IPO applications.
     * @return The sum of all approved amounts.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
            .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
            .mapToDouble(Application::getAmountOfMoney)
            .sum();
    }

    /**
     * Cancels a pending application for a given company.
     * @param companyName The name of the company for which to cancel the application.
     * @return True if the cancellation is successful; otherwise, false.
     */
    public boolean cancelApplication(String companyName) {
        Application application = applications.stream()
            .filter(app -> app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING)
            .findFirst()
            .orElse(null);
        if (application != null) {
            applications.remove(application);
            return true;
        }
        return false;
    }
}

/**
 * Represents a Company in the IPO application process.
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
 * Represents the legal allowance documentation for an IPO application.
 */
class Document {
    // Implementation details for Document would go here.
}

/**
 * Represents an Email sent to customers and companies.
 */
class Email {
    private String receiver;
    private String content;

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
 * Represents an IPO application made by a customer.
 */
class Application {
    private int shares;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public Application(int shares, double amountOfMoney, ApplicationStatus status, Customer customer, Company company, Document allowance) {
        this.shares = shares;
        this.amountOfMoney = amountOfMoney;
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = new ArrayList<>();
    }

    public int getShare() {
        return shares;
    }

    public void setShare(int shares) {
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
     * Approves the application and sends emails to customer and company.
     * @return True if the application is approved; otherwise, false.
     */
    public boolean approve() {
        if (status == ApplicationStatus.PENDING && customer.isEligibleForIPO()) {
            status = ApplicationStatus.APPROVAL;
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false;
    }

    /**
     * Rejects the application and sends a rejection email to the customer.
     * @return True if the application is rejected; otherwise, false.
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
     * @return True if the application is cancelled; otherwise, false.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED; // Simulate cancellation by rejecting
            return true;
        }
        return false;
    }

    /**
     * Sends emails to both the customer and the company regarding the approval of the application.
     */
    public void sendEmailsToCustomerAndCompany() {
        Email emailToCustomer = new Email();
        emailToCustomer.setReceiver(customer.getEmail());
        emailToCustomer.setContent("Dear " + customer.getName() + " " + customer.getSurname() + ", your application for " 
            + company.getName() + " has been approved for " + shares + " shares at an amount of " + amountOfMoney + ".");
        emails.add(emailToCustomer);
        
        Email emailToCompany = new Email();
        emailToCompany.setReceiver(company.getEmail());
        emailToCompany.setContent("Application from " + customer.getName() + " " + customer.getSurname() + " for " 
            + shares + " shares has been approved.");
        emails.add(emailToCompany);
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() + ", your application for " 
            + company.getName() + " has been rejected.");
        emails.add(rejectionEmail);
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:27:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
