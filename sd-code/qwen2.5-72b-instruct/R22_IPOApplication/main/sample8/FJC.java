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

    /**
     * Adds an IPO application to the customer's list of applications.
     * @param application The IPO application to add.
     */
    public void addApplication(IPOApplication application) {
        this.applications.add(application);
    }

    /**
     * Removes an IPO application from the customer's list of applications.
     * @param application The IPO application to remove.
     */
    public void removeApplication(IPOApplication application) {
        this.applications.remove(application);
    }
}

/**
 * Represents an individual IPO application.
 */
class IPOApplication {
    private Company company;
    private int shares;
    private double amount;
    private String document;
    private String status; // "pending", "approved", "rejected"

public IPOApplication() {
        this.status = "pending";
    }
    public IPOApplication(Company company, int shares, double amount, String document) {
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = "pending";
    }

    // Getters and Setters
    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public int getShares() {
        return shares;
    }

    public void setShares(int shares) {
        this.shares = shares;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Manages the IPO application process.
 */
class Bank {
    /**
     * Creates an IPO application for a customer.
     * @param customer The customer applying for the IPO.
     * @param company The company for which the IPO is being applied.
     * @param shares The number of shares (>0).
     * @param amount The amount of money.
     * @param document The uploaded legal allowance document (non-null).
     * @return true if the application is created successfully, false otherwise.
     */
public Bank() {
    }
    public boolean createIPOApplication(Customer customer, Company company, int shares, double amount, String document) {
        if (customer.getFailedAttempts() >= 3 || document == null || shares <= 0 || amount <= 0) {
            return false;
        }

        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompany().getName().equals(company.getName()) && !app.getStatus().equals("rejected")) {
                return false; // Duplicate application for the same company
            }
        }

        IPOApplication application = new IPOApplication(company, shares, amount, document);
        customer.addApplication(application);
        return true;
    }

    /**
     * Approves or rejects an IPO application.
     * @param application The IPO application to approve or reject.
     * @param approve Whether to approve (true) or reject (false) the application.
     * @return true if the operation succeeds, false otherwise.
     */
    public boolean approveOrRejectApplication(IPOApplication application, boolean approve) {
        if (application == null || !application.getStatus().equals("pending")) {
            return false;
        }

        if (approve) {
            application.setStatus("approved");
            sendEmail(application, "approved");
            sendEmailToCompany(application);
        } else {
            application.setStatus("rejected");
            sendEmail(application, "rejected");
        }

        return true;
    }

    /**
     * Retrieves the total number of IPO applications filed by a customer.
     * @param customer The customer whose applications are being counted.
     * @return The total number of applications filed, excluding pending ones.
     */
    public int getApplicationCountSummary(Customer customer) {
        int count = 0;
        for (IPOApplication app : customer.getApplications()) {
            if (!app.getStatus().equals("pending")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total amount of approved IPO applications for a customer.
     * @param customer The customer whose approved amounts are being aggregated.
     * @return The sum of all approved IPO amounts.
     */
    public double getTotalApprovedAmount(Customer customer) {
        double total = 0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus().equals("approved")) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending IPO application.
     * @param customer The customer canceling the application.
     * @param companyName The name of the company for which the application was made.
     * @return true if the cancellation succeeds, false otherwise.
     */
    public boolean cancelPendingApplication(Customer customer, String companyName) {
        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus().equals("pending")) {
                customer.removeApplication(app);
                return true;
            }
        }
        return false;
    }

    /**
     * Sends an email to the customer regarding the application status.
     * @param application The IPO application.
     * @param status The status of the application ("approved" or "rejected").
     */
    private void sendEmail(IPOApplication application, String status) {
        Customer customer = findCustomerByApplication(application);
        String emailContent = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n"
                + "Your IPO application for " + application.getCompany().getName() + " has been " + status + ".\n"
                + "Details:\n"
                + "Number of Shares: " + application.getShares() + "\n"
                + "Amount Paid: " + application.getAmount() + "\n"
                + "Contact Information:\n"
                + "Email: " + customer.getEmail() + "\n"
                + "Telephone: " + customer.getTelephone();

        // Simulate sending email
        System.out.println("Email sent to customer: " + customer.getEmail());
        System.out.println(emailContent);
    }

    /**
     * Sends an email to the company regarding the approved application.
     * @param application The IPO application.
     */
    private void sendEmailToCompany(IPOApplication application) {
        Customer customer = findCustomerByApplication(application);
        String emailContent = "Dear " + application.getCompany().getName() + ",\n"
                + "An IPO application has been approved for customer:\n"
                + "Name: " + customer.getName() + " " + customer.getSurname() + "\n"
                + "Email: " + customer.getEmail() + "\n"
                + "Telephone: " + customer.getTelephone() + "\n"
                + "Details:\n"
                + "Number of Shares: " + application.getShares() + "\n"
                + "Amount Paid: " + application.getAmount();

        // Simulate sending email
        System.out.println("Email sent to company: " + application.getCompany().getName());
        System.out.println(emailContent);
    }

    /**
     * Finds the customer associated with an IPO application.
     * @param application The IPO application.
     * @return The associated customer.
     */
    private Customer findCustomerByApplication(IPOApplication application) {
        // In a real system, this would involve querying the database or a registry.
        // For simplicity, assume the customer is known.
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:10:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
