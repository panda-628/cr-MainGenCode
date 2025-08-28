import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer in the IPO application process.
 */
class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private List<Application> applications; // List of applications made by the customer

public Customer() {
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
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

    public List<Application> getApplications() { return applications; }
}

/**
 * Represents an IPO application.
 */
class Application {
    private String company;
    private int numberOfShares;
    private double amount;
    private String status; // "approved", "rejected", "pending"
    private String document;

public Application() {
    }
    public Application(String company, int numberOfShares, double amount, String document) {
        this.company = company;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.document = document;
        this.status = "pending"; // Default status
    }

    // Getters and Setters
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public int getNumberOfShares() { return numberOfShares; }
    public void setNumberOfShares(int numberOfShares) { this.numberOfShares = numberOfShares; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }
}

/**
 * Manages the IPO application process.
 */
class Bank {
    private static final int MAX_FAILED_ATTEMPTS = 3; // Restriction after failed attempts
    private List<String> restrictedCustomers; // List of restricted customers

    public Bank() {
        this.restrictedCustomers = new ArrayList<>();
    }

    /**
     * Creates an IPO application for a customer.
     * 
     * @param customer The customer making the application.
     * @param company The name of the company for the IPO.
     * @param numberOfShares The number of shares to purchase.
     * @param amount The amount of money to be paid.
     * @param document The legal allowance documentation.
     * @return True if the application is created successfully; otherwise, false.
     */
    public boolean createIPOApplication(Customer customer, String company, int numberOfShares, double amount, String document) {
        // Check eligibility
        if (isCustomerEligible(customer) && !hasApprovedApplication(customer, company)) {
            Application application = new Application(company, numberOfShares, amount, document);
            customer.getApplications().add(application);
            return true;
        }
        return false;
    }

    /**
     * Approves or rejects an application.
     * 
     * @param customer The customer whose application is being processed.
     * @param application The application to approve or reject.
     * @param approve True to approve, false to reject.
     * @return True if the operation was successful; otherwise, false.
     */
    public boolean processApplication(Customer customer, Application application, boolean approve) {
        if (approve && isCustomerEligible(customer)) {
            application.setStatus("approved");
            sendEmail(customer, application, true); // Send success email
            return true;
        } else if (!approve) {
            application.setStatus("rejected");
            sendEmail(customer, application, false); // Send rejection email
            return true;
        }
        return false;
    }

    /**
     * Retrieves the summary of applications made by the customer.
     * 
     * @param customer The customer whose application count is to be retrieved.
     * @return The total number of applications (approved and rejected).
     */
    public int retrieveApplicationCount(Customer customer) {
        return (int) customer.getApplications().stream()
                .filter(app -> !app.getStatus().equals("pending")).count();
    }

    /**
     * Queries the total amount of approved IPO applications for a customer.
     * 
     * @param customer The customer whose approved application amounts are to be summed.
     * @return The total amount of all approved applications.
     */
    public double queryTotalApprovedApplicationsAmount(Customer customer) {
        return customer.getApplications().stream()
                .filter(app -> app.getStatus().equals("approved"))
                .mapToDouble(Application::getAmount)
                .sum();
    }

    /**
     * Cancels a pending application for a customer.
     * 
     * @param customer The customer requesting the cancellation.
     * @param company The company associated with the application to cancel.
     * @return True if the cancellation was successful; otherwise, false.
     */
    public boolean cancelPendingApplication(Customer customer, String company) {
        for (Application application : customer.getApplications()) {
            if (application.getCompany().equals(company) && application.getStatus().equals("pending")) {
                customer.getApplications().remove(application);
                return true;
            }
        }
        return false;
    }

    /**
     * Sends an email to the customer regarding their application status.
     * 
     * @param customer The customer to send the email to.
     * @param application The application related to the email content.
     * @param isApproved Whether the application was approved or rejected.
     */
    private void sendEmail(Customer customer, Application application, boolean isApproved) {
        String subject = isApproved ? "IPO Application Approved" : "IPO Application Rejected";
        String message = String.format("Dear %s %s,\n\nYour application for %s has been %s.\nNumber of Shares: %d\nAmount Paid: %.2f\n",
                customer.getName(), customer.getSurname(), application.getCompany(),
                isApproved ? "approved" : "rejected", application.getNumberOfShares(), application.getAmount());
        // Here, you would implement actual email sending logic.
        // For example, you can call an EmailService.sendEmail(customer.getEmail(), subject, message);
    }

    /**
     * Checks if the customer is eligible to apply for IPOs.
     * 
     * @param customer The customer to check.
     * @return True if the customer is eligible; otherwise, false.
     */
    private boolean isCustomerEligible(Customer customer) {
        // Assume some logic to check if the customer is restricted
        return !restrictedCustomers.contains(customer.getEmail());
    }

    /**
     * Checks if the customer has an approved application for the specified company.
     * 
     * @param customer The customer to check.
     * @param company The company to check against.
     * @return True if the customer has an approved application for that company; otherwise, false.
     */
    private boolean hasApprovedApplication(Customer customer, String company) {
        return customer.getApplications().stream()
                .anyMatch(app -> app.getCompany().equals(company) && app.getStatus().equals("approved"));
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:18:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
