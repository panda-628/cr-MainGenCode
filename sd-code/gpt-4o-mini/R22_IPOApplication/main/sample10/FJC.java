import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPOs.
 */
class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private List<IPOApplication> applications;
    private int failedAttempts;

public Customer() {
        this.applications = new ArrayList<>();
        this.failedAttempts = 0;
    }
    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.applications = new ArrayList<>();
        this.failedAttempts = 0;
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

    public List<IPOApplication> getApplications() { return applications; }
    public int getFailedAttempts() { return failedAttempts; }
    public void incrementFailedAttempts() { this.failedAttempts++; }

    /**
     * Creates an IPO application for the customer.
     * @param companyName The name of the company for the IPO.
     * @param numberOfShares The number of shares to be purchased (must be > 0).
     * @param amount The amount of money for the application.
     * @param document The legal documentation required for the application.
     * @return true if the application is created successfully; false otherwise.
     */
    public boolean applyForIPO(String companyName, int numberOfShares, double amount, String document) {
        if (failedAttempts > 3) {
            return false; // Customer is restricted from applying
        }
        
        for (IPOApplication app : applications) {
            if (app.getCompanyName().equals(companyName) && app.getStatus() == ApplicationStatus.APPROVED) {
                return false; // Already approved for this company
            }
        }

        IPOApplication newApplication = new IPOApplication(this, companyName, numberOfShares, amount, document);
        applications.add(newApplication);
        return true;
    }

    /**
     * Retrieves the total number of applications filed by the customer.
     * @return The count of applications filed (approved and rejected).
     */
    public int getApplicationCountSummary() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() != ApplicationStatus.PENDING) {
                count++;
            }
        }
        return count;
    }

    /**
     * Queries total approved IPO application amounts for the customer.
     * @return The sum of all approved application amounts.
     */
    public double getTotalApprovedAmount() {
        double total = 0.0;
        for (IPOApplication app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending application for a specific company.
     * @param companyName The name of the company whose application is to be canceled.
     * @return true if the cancellation is successful; false otherwise.
     */
    public boolean cancelPendingApplication(String companyName) {
        for (IPOApplication app : applications) {
            if (app.getCompanyName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                applications.remove(app);
                return true; // Successful cancellation
            }
        }
        return false; // No pending application found
    }
}

/**
 * Represents a single IPO application made by a customer.
 */
class IPOApplication {
    private Customer customer;
    private String companyName;
    private int numberOfShares;
    private double amount;
    private ApplicationStatus status;
    private String document;

public IPOApplication() {
        this.status = ApplicationStatus.PENDING;
    }
    public IPOApplication(Customer customer, String companyName, int numberOfShares, double amount, String document) {
        this.customer = customer;
        this.companyName = companyName;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.status = ApplicationStatus.PENDING;
        this.document = document;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public String getCompanyName() { return companyName; }
    public int getNumberOfShares() { return numberOfShares; }
    public double getAmount() { return amount; }
    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }

    /**
     * Approves or rejects the IPO application.
     * @param approved true to approve the application; false to reject it.
     * @return true if the operation was successful; false otherwise.
     */
    public boolean processApplication(boolean approved) {
        if (status != ApplicationStatus.PENDING) {
            return false; // Cannot process already processed applications
        }

        status = approved ? ApplicationStatus.APPROVED : ApplicationStatus.REJECTED;
        if (approved) {
            sendEmailToCustomer();
            sendEmailToCompany();
        } else {
            notifyCustomerOfRejection();
        }
        return true;
    }

    private void sendEmailToCustomer() {
        String emailContent = String.format("Dear %s %s,\nYour application for %d shares of %s has been approved. Amount paid: %.2f.",
                customer.getName(), customer.getSurname(), numberOfShares, companyName, amount);
        // Send email to customer (implementation not shown)
    }

    private void sendEmailToCompany() {
        String emailContent = String.format("Company %s,\nCustomer %s %s has purchased %d shares. Amount paid: %.2f.",
                companyName, customer.getName(), customer.getSurname(), numberOfShares, amount);
        // Send email to company (implementation not shown)
    }

    private void notifyCustomerOfRejection() {
        String emailContent = String.format("Dear %s %s,\nYour application for %d shares of %s has been rejected.",
                customer.getName(), customer.getSurname(), numberOfShares, companyName);
        // Send rejection email to customer (implementation not shown)
    }
}

/**
 * Enum representing the status of an IPO application.
 */
enum ApplicationStatus {
    PENDING,
    APPROVED,
    REJECTED
}
/*=== COMPILE LOG ===
2025-06-30 11:27:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
