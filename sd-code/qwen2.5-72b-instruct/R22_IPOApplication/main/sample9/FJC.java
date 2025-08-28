import java.util.*;

/**
 * Represents a customer applying for IPOs.
 */
class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private int failedAttempts;
    private List<Application> applications;

public Customer() {
        this.failedAttempts = 0;
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.failedAttempts = 0;
        this.applications = new ArrayList<>();
    }

    /**
     * Create an IPO application.
     * @param companyName Name of the company for which the IPO is applied.
     * @param shares Number of shares (>0).
     * @param amount Amount of money invested.
     * @param document Legal allowance documentation (non-null).
     * @return True if the application is created successfully; otherwise, false.
     * @throws IllegalArgumentException If shares <= 0 or document is null.
     */
    public boolean applyForIPO(String companyName, int shares, double amount, String document) {
        if (shares <= 0 || document == null) {
            throw new IllegalArgumentException("Invalid shares or document.");
        }
        if (failedAttempts >= 3) {
            return false; // Restricted due to failed attempts.
        }
        if (applications.stream().anyMatch(app -> app.getCompanyName().equals(companyName) && app.isApproved())) {
            return false; // Already has an approved application for this company.
        }

        Application application = new Application(this, companyName, shares, amount, document);
        applications.add(application);
        return true;
    }

    /**
     * Cancel a pending application.
     * @param companyName Name of the company for which the application is canceled.
     * @return True if the cancellation succeeds; otherwise, false.
     */
    public boolean cancelPendingApplication(String companyName) {
        Optional<Application> app = applications.stream()
                .filter(a -> a.getCompanyName().equals(companyName) && a.isPending())
                .findFirst();
        if (app.isPresent()) {
            applications.remove(app.get());
            return true;
        }
        return false;
    }

    /**
     * Retrieve the total number of applications processed (approved or rejected).
     * @return Total count of processed applications.
     */
    public int getApplicationCountSummary() {
        return (int) applications.stream()
                .filter(a -> a.isApproved() || a.isRejected())
                .count();
    }

    /**
     * Query the total approved IPO amount for the customer.
     * @return Sum of all approved IPO amounts.
     */
    public double getTotalApprovedAmount() {
        return applications.stream()
                .filter(Application::isApproved)
                .mapToDouble(Application::getAmount)
                .sum();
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
    public int getFailedAttempts() { return failedAttempts; }
    public void setFailedAttempts(int failedAttempts) { this.failedAttempts = failedAttempts; }
    public List<Application> getApplications() { return applications; }
}

/**
 * Represents an IPO application.
 */
class Application {
    private Customer customer;
    private String companyName;
    private int shares;
    private double amount;
    private String document;
    private String status; // pending, approved, rejected

public Application() {
        this.status = "pending";
    }
    public Application(Customer customer, String companyName, int shares, double amount, String document) {
        this.customer = customer;
        this.companyName = companyName;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = "pending";
    }

    /**
     * Approve the application.
     * @return True if the application is approved; otherwise, false.
     */
    public boolean approve() {
        if (!status.equals("pending")) {
            return false;
        }
        status = "approved";
        return true;
    }

    /**
     * Reject the application.
     * @return True if the application is rejected; otherwise, false.
     */
    public boolean reject() {
        if (!status.equals("pending")) {
            return false;
        }
        status = "rejected";
        return true;
    }

    public boolean isPending() { return status.equals("pending"); }
    public boolean isApproved() { return status.equals("approved"); }
    public boolean isRejected() { return status.equals("rejected"); }

    public String getCompanyName() { return companyName; }
    public int getShares() { return shares; }
    public double getAmount() { return amount; }
}

/**
 * Represents the bank managing IPO applications.
 */
class Bank {
    private List<Customer> customers;

    public Bank() {
        this.customers = new ArrayList<>();
    }

    /**
     * Approve or reject an application.
     * @param customer The customer whose application is being processed.
     * @param companyName Name of the company for which the application is processed.
     * @param approve True to approve, false to reject.
     * @return True if the operation succeeds; otherwise, false.
     */
    public boolean approveOrRejectApplication(Customer customer, String companyName, boolean approve) {
        Optional<Application> app = customer.getApplications().stream()
                .filter(a -> a.getCompanyName().equals(companyName) && a.isPending())
                .findFirst();
        if (!app.isPresent()) {
            return false;
        }

        if (approve) {
            if (app.get().approve()) {
                sendEmail(customer, companyName, app.get().getShares(), app.get().getAmount(), "approved");
                sendEmailToCompany(customer, companyName, app.get().getShares(), app.get().getAmount());
                return true;
            }
        } else {
            if (app.get().reject()) {
                sendEmail(customer, companyName, app.get().getShares(), app.get().getAmount(), "rejected");
                return true;
            }
        }
        return false;
    }

    /**
     * Send an email to the customer or company.
     * @param customer The customer associated with the application.
     * @param companyName Name of the company.
     * @param shares Number of shares.
     * @param amount Amount of money.
     * @param status Status of the application (approved/rejected).
     */
    private void sendEmail(Customer customer, String companyName, int shares, double amount, String status) {
        String emailContent = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n"
                + "Your IPO application for " + companyName + " has been " + status + ".\n"
                + "Details:\n"
                + "Shares: " + shares + "\n"
                + "Amount: $" + amount + "\n"
                + "Contact us at support@bank.com for further assistance.";
        System.out.println(emailContent); // Placeholder for actual email sending logic.
    }

    private void sendEmailToCompany(Customer customer, String companyName, int shares, double amount) {
        String emailContent = "Dear " + companyName + ",\n"
                + "A customer has successfully applied for your IPO.\n"
                + "Customer Details:\n"
                + "Name: " + customer.getName() + " " + customer.getSurname() + "\n"
                + "Email: " + customer.getEmail() + "\n"
                + "Telephone: " + customer.getTelephone() + "\n"
                + "Shares: " + shares + "\n"
                + "Amount: $" + amount;
        System.out.println(emailContent); // Placeholder for actual email sending logic.
    }

    // Getters and Setters
    public List<Customer> getCustomers() { return customers; }
}
/*=== COMPILE LOG ===
2025-06-29 12:08:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
