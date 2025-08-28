import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer who can apply for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private List<IPOApplication> applications = new ArrayList<>();
    private int failedAttempts = 0;

public Customer() {
    }
    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
    }

    /**
     * Creates an IPO application if the customer is eligible.
     * @param company The target company for the IPO application.
     * @param shares The number of shares (>0).
     * @param amount The amount of money for the IPO application.
     * @param document Legal allowance documentation (non-null).
     * @return True if the application is created successfully; otherwise, false.
     */
    public boolean applyForIPO(Company company, int shares, double amount, String document) {
        if (failedAttempts >= 3 || shares <= 0 || document == null || hasApprovedApplication(company)) {
            return false;
        }
        IPOApplication application = new IPOApplication(this, company, shares, amount, document);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the total number of applications filed by the customer.
     * @return The total number of applications, including approved and rejected ones.
     */
    public int getApplicationCountSummary() {
        return (int) applications.stream()
                .filter(app -> app.getStatus() != IPOApplication.Status.PENDING)
                .count();
    }

    /**
     * Retrieves the total approved IPO application amount for the customer.
     * @return The sum of all approved IPO application amounts.
     */
    public double getTotalApprovedAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == IPOApplication.Status.APPROVED)
                .mapToDouble(IPOApplication::getAmount)
                .sum();
    }

    /**
     * Cancels a pending application for a specific company.
     * @param companyName The name of the company for which the application was made.
     * @return True if the cancellation succeeds; otherwise, false.
     */
    public boolean cancelPendingApplication(String companyName) {
        return applications.removeIf(app -> 
            app.getCompany().getName().equals(companyName) && app.getStatus() == IPOApplication.Status.PENDING);
    }

    // Getter and Setter methods
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    private boolean hasApprovedApplication(Company company) {
        return applications.stream()
                .anyMatch(app -> app.getCompany().equals(company) && app.getStatus() == IPOApplication.Status.APPROVED);
    }
}

/**
 * Represents an IPO application made by a customer.
 */
 class IPOApplication {
 enum Status { PENDING, APPROVED, REJECTED }

    private Customer customer;
    private Company company;
    private int shares;
    private double amount;
    private String document;
    private Status status = Status.PENDING;

public IPOApplication() {
    }
    public IPOApplication(Customer customer, Company company, int shares, double amount, String document) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
    }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Customer getCustomer() { return customer; }
    public Company getCompany() { return company; }
    public int getShares() { return shares; }
    public double getAmount() { return amount; }
}

/**
 * Represents the bank managing the IPO application process.
 */
 class Bank {
    /**
     * Approves or rejects an IPO application and sends appropriate emails.
     * @param application The IPO application to be processed.
     * @param isApproved Whether the application is approved.
     * @return True if the operation succeeds; otherwise, false.
     */
public Bank() {
    }
    public boolean approveOrRejectApplication(IPOApplication application, boolean isApproved) {
        if (!application.getStatus().equals(IPOApplication.Status.PENDING)) {
            return false;
        }
        if (isApproved) {
            application.setStatus(IPOApplication.Status.APPROVED);
            sendEmail(application.getCustomer(), application.getCompany(), application.getShares(), application.getAmount(), false);
            sendEmailToCompany(application.getCustomer(), application.getCompany(), application.getShares(), application.getAmount());
        } else {
            application.setStatus(IPOApplication.Status.REJECTED);
            sendEmail(application.getCustomer(), application.getCompany(), application.getShares(), application.getAmount(), true);
        }
        return true;
    }

    private void sendEmail(Customer customer, Company company, int shares, double amount, boolean isRejection) {
        String subject = isRejection ? "IPO Application Rejected" : "IPO Application Approved";
        String body = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n"
                + "Your IPO application for " + company.getName() + " has been " + (isRejection ? "rejected." : "approved.") + "\n"
                + "Shares: " + shares + "\n"
                + "Amount: $" + amount + "\n"
                + "Thank you.";
        System.out.println("Email sent to " + customer.getEmail() + ": " + subject + "\n" + body);
    }

    private void sendEmailToCompany(Customer customer, Company company, int shares, double amount) {
        String subject = "IPO Application Approved";
        String body = "Dear " + company.getName() + ",\n"
                + "The IPO application for " + customer.getName() + " " + customer.getSurname() + " has been approved.\n"
                + "Shares: " + shares + "\n"
                + "Amount: $" + amount + "\n"
                + "Thank you.";
        System.out.println("Email sent to company: " + subject + "\n" + body);
    }
}

/**
 * Represents a company for which the IPO is being applied.
 */
 class Company {
    private String name;

public Company() {
    }
    public Company(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    /**
     * Rejects an application and informs the customer.
     * @param customer The customer whose application is being rejected.
     * @param application The IPO application to be rejected.
     */
    public void rejectApplication(Customer customer, IPOApplication application) {
        application.setStatus(IPOApplication.Status.REJECTED);
        System.out.println("Application rejected for " + customer.getName() + " " + customer.getSurname());
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:13:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
