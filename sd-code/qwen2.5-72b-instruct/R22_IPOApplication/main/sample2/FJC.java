import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer applying for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private int failedAttempts;
    private List<IPOApplication> applications;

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
     * Creates an IPO application if the customer is eligible.
     * @param companyName The name of the company for which the IPO is applied.
     * @param shares The number of shares (>0).
     * @param amount The amount of money (>0).
     * @param document The legal allowance documentation (non-null).
     * @return true if the application is created successfully, false otherwise.
     */
    public boolean applyForIPO(String companyName, int shares, double amount, String document) {
        if (failedAttempts >= 3) {
            return false; // Restricted due to too many failed attempts
        }
        if (shares <= 0 || amount <= 0 || document == null || document.isEmpty()) {
            failedAttempts++;
            return false; // Invalid input
        }
        for (IPOApplication app : applications) {
            if (app.getCompanyName().equals(companyName) && app.getStatus() == IPOApplication.Status.APPROVED) {
                return false; // Already has an approved application for this company
            }
        }
        IPOApplication application = new IPOApplication(this, companyName, shares, amount, document);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the total number of IPO applications filed by the customer.
     * @return The total number of applications (approved or rejected).
     */
    public int getApplicationCountSummary() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() != IPOApplication.Status.PENDING) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total amount of approved IPO applications for the customer.
     * @return The sum of all approved IPO amounts.
     */
    public double getTotalApprovedAmount() {
        double total = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() == IPOApplication.Status.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending IPO application for a specific company.
     * @param companyName The name of the company for which the application is canceled.
     * @return true if the cancellation succeeds, false otherwise.
     */
    public boolean cancelPendingApplication(String companyName) {
        for (IPOApplication app : applications) {
            if (app.getCompanyName().equals(companyName) && app.getStatus() == IPOApplication.Status.PENDING) {
                app.setStatus(IPOApplication.Status.CANCELED);
                return true;
            }
        }
        return false;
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
    public List<IPOApplication> getApplications() { return applications; }
}

/**
 * Represents an IPO application.
 */
 class IPOApplication {
 enum Status { PENDING, APPROVED, REJECTED, CANCELED }

    private Customer customer;
    private String companyName;
    private int shares;
    private double amount;
    private String document;
    private Status status;

public IPOApplication() {
        this.status = Status.PENDING;
    }
    public IPOApplication(Customer customer, String companyName, int shares, double amount, String document) {
        this.customer = customer;
        this.companyName = companyName;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = Status.PENDING;
    }

    /**
     * Approves the IPO application and sends emails.
     * @param bank The bank responsible for sending emails.
     * @return true if the approval succeeds, false otherwise.
     */
    public boolean approve(Bank bank) {
        if (customer.getFailedAttempts() >= 3) {
            return false; // Customer is restricted
        }
        this.status = Status.APPROVED;
        bank.sendEmail(customer, companyName, shares, amount);
        return true;
    }

    /**
     * Rejects the IPO application and notifies the customer.
     * @param bank The bank responsible for sending emails.
     * @return true if the rejection succeeds, false otherwise.
     */
    public boolean reject(Bank bank) {
        this.status = Status.REJECTED;
        bank.notifyRejection(customer, companyName);
        return true;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public int getShares() { return shares; }
    public void setShares(int shares) { this.shares = shares; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}

/**
 * Represents the bank managing IPO applications.
 */
 class Bank {
    /**
     * Sends information emails to the customer and company.
     * @param customer The customer who applied for the IPO.
     * @param companyName The name of the company.
     * @param shares The number of shares.
     * @param amount The amount of money.
     */
public Bank() {
    }
    public void sendEmail(Customer customer, String companyName, int shares, double amount) {
        // Email content includes customer details, company name, shares, and amount
        String emailContent = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                              "Your IPO application for " + companyName + " has been approved.\n" +
                              "Shares: " + shares + "\n" +
                              "Amount: $" + amount;
        System.out.println(emailContent); // Simulated email sending
    }

    /**
     * Notifies the customer about a rejected IPO application.
     * @param customer The customer who applied for the IPO.
     * @param companyName The name of the company.
     */
    public void notifyRejection(Customer customer, String companyName) {
        String emailContent = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                              "Your IPO application for " + companyName + " has been rejected.";
        System.out.println(emailContent); // Simulated email sending
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:11:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
