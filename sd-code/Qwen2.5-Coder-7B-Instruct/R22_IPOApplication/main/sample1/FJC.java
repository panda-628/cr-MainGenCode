import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPO.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private int failedAttempts;
    private List<Application> applications;

public Customer() {
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String telephoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
        this.applications = new ArrayList<>();
    }

    /**
     * Adds an application to the customer's list of applications.
     * @param application The application to add.
     * @return true if the application is added successfully, false otherwise.
     */
    public boolean addApplication(Application application) {
        if (!isEligibleToApply(application.getCompany())) {
            return false;
        }
        applications.add(application);
        application.setCustomer(this);
        return true;
    }

    /**
     * Checks if the customer is eligible to apply for IPO.
     * @param company The company the customer is applying for.
     * @return true if the customer is eligible, false otherwise.
     */
    private boolean isEligibleToApply(String company) {
        for (Application app : applications) {
            if (app.getCompany().equals(company) && !app.isApproved()) {
                return false;
            }
        }
        return failedAttempts < 3;
    }

    /**
     * Retrieves the list of all applications made by the customer.
     * @return List of applications.
     */
    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Retrieves the sum of amounts for all approved applications.
     * @return The sum of approved application amounts.
     */
    public double getApprovedApplicationsAmount() {
        return applications.stream()
                .filter(Application::isApproved)
                .mapToDouble(Application::getAmount)
                .sum();
    }

    /**
     * Cancels a pending application for a specific company.
     * @param company The company of the application to cancel.
     * @return true if the cancellation is successful, false otherwise.
     */
    public boolean cancelPendingApplication(String company) {
        for (Application app : applications) {
            if (app.getCompany().equals(company) && !app.isApproved()) {
                applications.remove(app);
                return true;
            }
        }
        return false;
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

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }
}

/**
 * Represents an application for an IPO.
 */
 class Application {
    private Customer customer;
    private String company;
    private int numberOfShares;
    private double amount;
    private String document;
    private boolean approved;

public Application() {
        this.approved = false;
    }
    public Application(String company, int numberOfShares, double amount, String document) {
        this.company = company;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.document = document;
        this.approved = false;
    }

    /**
     * Sets the approval status of the application.
     * @param approved The approval status.
     */
    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    /**
     * Checks if the application is approved.
     * @return true if the application is approved, false otherwise.
     */
    public boolean isApproved() {
        return approved;
    }

    /**
     * Retrieves the customer associated with the application.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer associated with the application.
     * @param customer The customer.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Retrieves the company the application is for.
     * @return The company.
     */
    public String getCompany() {
        return company;
    }

    /**
     * Retrieves the number of shares in the application.
     * @return The number of shares.
     */
    public int getNumberOfShares() {
        return numberOfShares;
    }

    /**
     * Retrieves the amount in the application.
     * @return The amount.
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Retrieves the document associated with the application.
     * @return The document.
     */
    public String getDocument() {
        return document;
    }
}

/**
 * Represents a service for sending emails.
 */
 class EmailService {
    /**
     * Sends an email to the customer.
     * @param customer The customer to send the email to.
     * @param message The message to send.
     * @return A success message.
     */
public EmailService() {
    }
    public String sendEmailToCustomer(Customer customer, String message) {
        // Logic to send email to customer
        return "Email sent to " + customer.getEmail() + ": " + message;
    }

    /**
     * Sends an email to the company.
     * @param customer The customer who made the application.
     * @param company The company the application is for.
     * @param message The message to send.
     * @return A success message.
     */
    public String sendEmailToCompany(Customer customer, String company, String message) {
        // Logic to send email to company
        return "Email sent to company " + company + ": " + message;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:22:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
