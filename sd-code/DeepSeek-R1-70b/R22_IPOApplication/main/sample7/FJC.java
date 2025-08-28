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
    private List<IPOApplication> applications;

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
    public List<IPOApplication> getApplications() { return applications; }
    public void setApplications(List<IPOApplication> applications) { this.applications = applications; }

    /**
     * Applies for an IPO with the specified company, shares, amount, and document.
     * @param company The target company
     * @param shares Number of shares to purchase
     * @param amount Total amount paid
     * @param document Legal allowance document
     * @return True if application was successfully created
     */
    public boolean applyIPO(Company company, int shares, double amount, String document) {
        if (shares <= 0 || amount <= 0 || document == null) {
            return false;
        }
        if (hasExistingApprovedApplication(company)) {
            return false;
        }
        IPOApplication application = new IPOApplication(this, company, shares, amount, document);
        this.applications.add(application);
        return true;
    }

    private boolean hasExistingApprovedApplication(Company company) {
        for (IPOApplication app : applications) {
            if (app.getCompany().getName().equals(company.getName()) && app.getStatus() == IPOApplication.Status.APPROVED) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the total number of applications including approved and rejected ones.
     * @return The count of applications
     */
    public int getApplicationCount() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus() != IPOApplication.Status.PENDING) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the total amount of approved IPO applications.
     * @return Sum of approved amounts
     */
    public double getTotalApprovedAmount() {
        double total = 0.0;
        for (IPOApplication app : applications) {
            if (app.getStatus() == IPOApplication.Status.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }
}

/**
 * Represents a company offering IPO shares.
 */
class Company {
    private String name;
    private int availableShares;

public Company() {
    }
    public Company(String name, int availableShares) {
        this.name = name;
        this.availableShares = availableShares;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAvailableShares() { return availableShares; }
    public void setAvailableShares(int availableShares) { this.availableShares = availableShares; }
}

/**
 * Represents an IPO application with its status and details.
 */
class IPOApplication {
 enum Status { PENDING, APPROVED, REJECTED }
    
    private Customer customer;
    private Company company;
    private int shares;
    private double amount;
    private String document;
    private Status status;
    private String appliedDate;

public IPOApplication() {
        this.status = Status.PENDING;
        this.appliedDate = new java.util.Date().toString();
    }
    public IPOApplication(Customer customer, Company company, int shares, double amount, String document) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = Status.PENDING;
        this.appliedDate = new java.util.Date().toString();
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public int getShares() { return shares; }
    public void setShares(int shares) { this.shares = shares; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public String getAppliedDate() { return appliedDate; }
    public void setAppliedDate(String appliedDate) { this.appliedDate = appliedDate; }

    /**
     * Cancels a pending application.
     * @return True if cancellation was successful
     */
    public boolean cancel() {
        if (this.status != Status.PENDING) {
            return false;
        }
        this.status = Status.REJECTED;
        return true;
    }
}

/**
 * Represents the banking system handling IPO applications.
 */
class Bank {
    private List<IPOApplication> applications;

    public Bank() {
        this.applications = new ArrayList<>();
    }

    public void addApplication(IPOApplication application) {
        this.applications.add(application);
    }

    /**
     * Approves an IPO application if the customer is eligible.
     * @param application The application to approve
     * @return True if approved successfully
     */
    public boolean approveApplication(IPOApplication application) {
        if (application.getStatus() != IPOApplication.Status.PENDING) {
            return false;
        }
        application.setStatus(IPOApplication.Status.APPROVED);
        sendApprovalEmails(application);
        return true;
    }

    /**
     * Rejects an IPO application and notifies the customer.
     * @param application The application to reject
     * @return True if rejected successfully
     */
    public boolean rejectApplication(IPOApplication application) {
        if (application.getStatus() != IPOApplication.Status.PENDING) {
            return false;
        }
        application.setStatus(IPOApplication.Status.REJECTED);
        sendRejectionEmail(application);
        return true;
    }

    private void sendApprovalEmails(IPOApplication application) {
        String messageToCustomer = String.format("Dear %s %s, your IPO application for %s has been approved. Shares: %d, Amount: %.2f",
                application.getCustomer().getName(), application.getCustomer().getSurname(),
                application.getCompany().getName(), application.getShares(), application.getAmount());
        
        String messageToCompany = String.format("Company %s: Customer %s %s has been approved for %d shares, amount %.2f",
                application.getCompany().getName(), application.getCustomer().getName(),
                application.getCustomer().getSurname(), application.getShares(), application.getAmount());
        
        // Implement email sending logic here
        return;
    }

    private void sendRejectionEmail(IPOApplication application) {
        String message = String.format("Dear %s %s, your IPO application for %s has been rejected.",
                application.getCustomer().getName(), application.getCustomer().getSurname(),
                application.getCompany().getName());
        
        // Implement email sending logic here
        return;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:15:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
