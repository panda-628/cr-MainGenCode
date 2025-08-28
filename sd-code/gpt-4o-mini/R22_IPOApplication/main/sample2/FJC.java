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

    /**
     * Creates an IPO application if the customer is eligible.
     * @param company The name of the company for the IPO.
     * @param numberOfShares The number of shares to apply for (must be > 0).
     * @param amountPaid The total amount paid for the application.
     * @param document The legal allowance documentation.
     * @return True if the application is successfully created, false otherwise.
     */
    public boolean createIPOApplication(String company, int numberOfShares, double amountPaid, String document) {
        if (failedAttempts >= 3 || numberOfShares <= 0 || document == null || hasApprovedApplication(company)) {
            return false;
        }
        IPOApplication application = new IPOApplication(company, numberOfShares, amountPaid, this);
        applications.add(application);
        return true;
    }

    /**
     * Approves or rejects a specific application.
     * @param application The IPO application to be processed.
     * @param isApproved True if the application is approved, false if rejected.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean processApplication(IPOApplication application, boolean isApproved) {
        if (applications.contains(application)) {
            if (isApproved) {
                application.setApproved(true);
                sendEmail(application, true);
            } else {
                application.setRejected(true);
                failedAttempts++;
                sendEmail(application, false);
            }
            return true;
        }
        return false;
    }

    /**
     * Retrieves the count of applications that have been filed by the customer.
     * @return The number of applications that are either approved or rejected.
     */
    public int getApplicationCount() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.isApproved() || app.isRejected()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Queries the total amount of approved IPO applications for the customer.
     * @return The sum of all approved application amounts.
     */
    public double queryTotalApprovedAmount() {
        double total = 0;
        for (IPOApplication app : applications) {
            if (app.isApproved()) {
                total += app.getAmountPaid();
            }
        }
        return total;
    }

    /**
     * Cancels a pending application for the specified company name.
     * @param company The name of the company for which to cancel the application.
     * @return True if the cancellation is successful, false otherwise.
     */
    public boolean cancelPendingApplication(String company) {
        for (IPOApplication app : applications) {
            if (app.getCompany().equals(company) && !app.isApproved() && !app.isRejected()) {
                applications.remove(app);
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if the customer has an approved application for the specified company.
     * @param company The company to check against.
     * @return True if there is an approved application, false otherwise.
     */
    private boolean hasApprovedApplication(String company) {
        for (IPOApplication app : applications) {
            if (app.isApproved() && app.getCompany().equals(company)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Sends an email to the customer and the company regarding the application status.
     * @param application The IPO application.
     * @param isApproved True if the application is approved, false if rejected.
     */
    private void sendEmail(IPOApplication application, boolean isApproved) {
        String message = String.format("Dear %s %s,\nYour application for %s with %d shares at $%.2f has been %s. \nThank you.",
                name, surname, application.getCompany(), application.getNumberOfShares(), application.getAmountPaid(),
                isApproved ? "approved" : "rejected");
        // Here you would implement the actual email sending logic
    }
}

/**
 * Represents an IPO application made by a customer.
 */
class IPOApplication {
    private String company;
    private int numberOfShares;
    private double amountPaid;
    private boolean isApproved;
    private boolean isRejected;
    private Customer customer;

public IPOApplication() {
        this.isApproved = false;
        this.isRejected = false;
    }
    public IPOApplication(String company, int numberOfShares, double amountPaid, Customer customer) {
        this.company = company;
        this.numberOfShares = numberOfShares;
        this.amountPaid = amountPaid;
        this.customer = customer;
        this.isApproved = false;
        this.isRejected = false;
    }

    // Getters and Setters
    public String getCompany() { return company; }
    public int getNumberOfShares() { return numberOfShares; }
    public double getAmountPaid() { return amountPaid; }
    public boolean isApproved() { return isApproved; }
    public boolean isRejected() { return isRejected; }

    public void setApproved(boolean approved) { isApproved = approved; }
    public void setRejected(boolean rejected) { isRejected = rejected; }
}
/*=== COMPILE LOG ===
2025-06-30 11:26:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
