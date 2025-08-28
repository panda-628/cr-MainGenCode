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

    /**
     * Creates an IPO application if the customer is eligible.
     * @param company The target company for the IPO application.
     * @param shares The number of shares (>0).
     * @param amount The amount of money (>0).
     * @param document The legal allowance document (non-null).
     * @return True if the application is created successfully, otherwise false.
     * @throws IllegalArgumentException If shares <= 0, amount <= 0, or document is null.
     */
    public boolean applyForIPO(Company company, int shares, double amount, String document) {
        if (shares <= 0 || amount <= 0 || document == null) {
            throw new IllegalArgumentException("Invalid input for IPO application.");
        }
        if (!isEligibleForApplication(company)) {
            return false;
        }
        IPOApplication application = new IPOApplication(this, company, shares, amount, document);
        applications.add(application);
        return true;
    }

    /**
     * Checks if the customer is eligible to apply for IPOs.
     * @param company The target company for the IPO application.
     * @return True if the customer is eligible, otherwise false.
     */
    private boolean isEligibleForApplication(Company company) {
        // Check for failed attempts or existing approved applications for the same company
        for (IPOApplication app : applications) {
            if (app.getCompany().equals(company) && app.getStatus().equals("approved")) {
                return false;
            }
        }
        return true;
    }

    /**
     * Retrieves the total number of IPO applications filed by the customer.
     * @return The total number of applications (approved + rejected).
     */
    public int getApplicationCountSummary() {
        int count = 0;
        for (IPOApplication app : applications) {
            if (!app.getStatus().equals("pending")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the total amount of approved IPO purchases.
     * @return The sum of all approved application amounts.
     */
    public double getTotalApprovedAmount() {
        double total = 0;
        for (IPOApplication app : applications) {
            if (app.getStatus().equals("approved")) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending IPO application for a specific company.
     * @param company The target company for the IPO application.
     * @return True if the cancellation succeeds, otherwise false.
     */
    public boolean cancelPendingApplication(Company company) {
        for (IPOApplication app : applications) {
            if (app.getCompany().equals(company) && app.getStatus().equals("pending")) {
                app.setStatus("cancelled");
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
}

/**
 * Represents an individual IPO application.
 */
class IPOApplication {
    private Customer customer;
    private Company company;
    private int shares;
    private double amount;
    private String document;
    private String status;

public IPOApplication() {
        this.status = "pending";
    }
    public IPOApplication(Customer customer, Company company, int shares, double amount, String document) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = "pending";
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public Company getCompany() { return company; }
    public int getShares() { return shares; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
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

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Company company = (Company) obj;
        return name.equals(company.name);
    }
}

/**
 * Represents the bank that manages IPO applications.
 */
class Bank {
    /**
     * Approves or rejects an IPO application.
     * @param application The IPO application to be approved or rejected.
     * @param approve True to approve, false to reject.
     * @return True if the operation succeeds, otherwise false.
     */
public Bank() {
    }
    public boolean approveOrRejectApplication(IPOApplication application, boolean approve) {
        if (application == null || !application.getStatus().equals("pending")) {
            return false;
        }
        if (approve) {
            application.setStatus("approved");
            sendEmail(application, true); // Send emails to customer and company
            sendEmail(application, false);
        } else {
            application.setStatus("rejected");
            sendEmail(application, true); // Send rejection email to customer
        }
        return true;
    }

    /**
     * Sends an email to the customer or company.
     * @param application The IPO application related to the email.
     * @param toCustomer True to send to the customer, false to send to the company.
     */
    private void sendEmail(IPOApplication application, boolean toCustomer) {
        Customer customer = application.getCustomer();
        Company company = application.getCompany();
        String emailContent = "Name: " + customer.getName() + " " + customer.getSurname() +
                              "\nEmail: " + customer.getEmail() +
                              "\nPhone: " + customer.getTelephone() +
                              "\nCompany: " + company.getName() +
                              "\nShares: " + application.getShares() +
                              "\nAmount: " + application.getAmount();

        if (toCustomer) {
            System.out.println("Email sent to customer: " + emailContent);
        } else {
            System.out.println("Email sent to company: " + emailContent);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:15:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
