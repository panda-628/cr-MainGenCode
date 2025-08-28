import java.util.ArrayList;
import java.util.List;

// Customer class to represent a retail customer and their IPO applications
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

    public List<IPOApplication> getApplications() {
        return applications;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void incrementFailedAttempts() {
        this.failedAttempts++;
    }

    public void resetFailedAttempts() {
        this.failedAttempts = 0;
    }
}

// IPOApplication class to represent an IPO application
class IPOApplication {
    private String companyName;
    private int numberOfShares;
    private double amountPaid;
    private boolean isApproved;

public IPOApplication() {
        this.isApproved = false;
    }
    public IPOApplication(String companyName, int numberOfShares, double amountPaid) {
        this.companyName = companyName;
        this.numberOfShares = numberOfShares;
        this.amountPaid = amountPaid;
        this.isApproved = false;
    }

    public String getCompanyName() {
        return companyName;
    }

    public int getNumberOfShares() {
        return numberOfShares;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public void approve() {
        this.isApproved = true;
    }
}

// IPOService class to handle IPO application logic
 class IPOService {
    private static final int MAX_FAILED_ATTEMPTS = 3;

    /**
     * Creates an IPO application for the customer.
     * @param customer The customer applying for the IPO.
     * @param companyName The name of the company for the IPO.
     * @param numberOfShares The number of shares to purchase.
     * @param amountPaid The amount of money to be paid.
     * @param document The legal allowance documentation uploaded by the customer.
     * @return true if the application is created successfully, false otherwise.
     */
public IPOService() {
    }
    public boolean createIPOApplication(Customer customer, String companyName, int numberOfShares, double amountPaid, String document) {
        if (numberOfShares <= 0 || document == null || !isEligibleForIPO(customer, companyName)) {
            customer.incrementFailedAttempts();
            return false;
        }
        
        IPOApplication application = new IPOApplication(companyName, numberOfShares, amountPaid);
        customer.getApplications().add(application);
        return true;
    }

    /**
     * Approves or rejects an IPO application.
     * @param customer The customer whose application is being processed.
     * @param application The application to approve or reject.
     * @param isApproved True if the application is approved, false if rejected.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean processApplication(Customer customer, IPOApplication application, boolean isApproved) {
        if (isApproved) {
            application.approve();
            sendApprovalEmails(customer, application);
        } else {
            sendRejectionEmail(customer);
        }
        return true;
    }

    /**
     * Retrieves the count of applications filed by the customer.
     * @param customer The customer whose application count is requested.
     * @return The total count of applications filed, excluding pending applications.
     */
    public int retrieveApplicationCount(Customer customer) {
        int count = 0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.isApproved()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Queries the total amount of approved IPO applications for the customer.
     * @param customer The customer whose totals are being queried.
     * @return The sum of all approved application amounts.
     */
    public double queryTotalApprovedAmount(Customer customer) {
        double total = 0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.isApproved()) {
                total += app.getAmountPaid();
            }
        }
        return total;
    }

    /**
     * Cancels a pending application for the specified company.
     * @param customer The customer requesting the cancellation.
     * @param companyName The name of the company for which the application is being cancelled.
     * @return true if the cancellation was successful, false otherwise.
     */
    public boolean cancelPendingApplication(Customer customer, String companyName) {
        for (IPOApplication app : customer.getApplications()) {
            if (!app.isApproved() && app.getCompanyName().equals(companyName)) {
                customer.getApplications().remove(app);
                return true;
            }
        }
        return false;
    }

    private boolean isEligibleForIPO(Customer customer, String companyName) {
        if (customer.getFailedAttempts() >= MAX_FAILED_ATTEMPTS) {
            return false;
        }
        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompanyName().equals(companyName)) {
                return false; // Already applied for this company
            }
        }
        return true;
    }

    private void sendApprovalEmails(Customer customer, IPOApplication application) {
        // Logic to send approval emails to customer and company
        // For example: EmailService.sendEmail(customer.getEmail(), "Your application has been approved for " + application.getCompanyName());
    }

    private void sendRejectionEmail(Customer customer) {
        // Logic to send rejection email to the customer
        // For example: EmailService.sendEmail(customer.getEmail(), "Your application has been rejected.");
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:24:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
