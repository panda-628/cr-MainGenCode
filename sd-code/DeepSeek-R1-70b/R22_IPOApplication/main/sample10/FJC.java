// Application.java
enum Status {
    PENDING,
    APPROVED,
    REJECTED
}

class Application {
    private Customer customer;
    private Company company;
    private int shares;
    private double amount;
    private String document;
    private Status status;

public Application() {
        this.status = Status.PENDING;
    }
    public Application(Customer customer, Company company, int shares, double amount, String document) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = Status.PENDING;
    }

    // Getters and setters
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
}

// Company.java
import java.util.ArrayList;
import java.util.List;

class Company {
    private String name;
    private List<Application> applications;

public Company() {
        this.applications = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.applications = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Application> getApplications() { return applications; }
    public void setApplications(List<Application> applications) { this.applications = applications; }

    public void addApplication(Application app) {
        this.applications.add(app);
    }

    public void removeApplication(Application app) {
        this.applications.remove(app);
    }
}

// Customer.java
import java.util.ArrayList;
import java.util.List;

class Customer {
    private String name;
    private String surname;
    private String email;
    private String phone;
    private List<Application> applications;
    private int failedAttempts;

public Customer() {
        this.applications = new ArrayList<>();
        this.failedAttempts = 0;
    }
    public Customer(String name, String surname, String email, String phone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phone = phone;
        this.applications = new ArrayList<>();
        this.failedAttempts = 0;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public List<Application> getApplications() { return applications; }
    public void setApplications(List<Application> applications) { this.applications = applications; }
    public int getFailedAttempts() { return failedAttempts; }
    public void setFailedAttempts(int failedAttempts) { this.failedAttempts = failedAttempts; }

    public boolean isEligible() {
        return this.failedAttempts < 3;
    }

    public boolean hasApprovedApplicationForCompany(Company company) {
        for (Application app : applications) {
            if (app.getStatus() == Status.APPROVED && app.getCompany().equals(company)) {
                return true;
            }
        }
        return false;
    }

    public boolean isEligibleForIPO(Company company) {
        for (Application app : applications) {
            if (app.getStatus() == Status.APPROVED && app.getCompany().equals(company)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Creates an IPO application for the customer.
     * @param company The target company for the IPO.
     * @param shares The number of shares to apply for, must be >0.
     * @param amount The amount of money to invest.
     * @param document The legal allowance document, cannot be null.
     * @return true if the application was successfully created, false otherwise.
     */
    public boolean createIPOApplication(Company company, int shares, double amount, String document) {
        if (shares <= 0 || document == null) {
            this.failedAttempts++;
            return false;
        }
        if (!isEligible()) {
            this.failedAttempts++;
            return false;
        }
        if (hasApprovedApplicationForCompany(company)) {
            this.failedAttempts++;
            return false;
        }
        Application app = new Application(this, company, shares, amount, document);
        this.applications.add(app);
        company.addApplication(app);
        return true;
    }

    /**
     * Retrieves the number of IPO applications filed by the customer, excluding pending applications.
     * @return The count of approved and rejected applications.
     */
    public int getApplicationCount() {
        int count = 0;
        for (Application app : applications) {
            if (app.getStatus() == Status.APPROVED || app.getStatus() == Status.REJECTED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the total amount of money invested in approved IPO applications.
     * @return The total amount invested.
     */
    public double getTotalApprovedAmount() {
        double total = 0.0;
        for (Application app : applications) {
            if (app.getStatus() == Status.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending IPO application for the specified company.
     * @param companyName The name of the company associated with the application to cancel.
     * @return true if the application was successfully canceled, false otherwise.
     */
    public boolean cancelPendingApplication(String companyName) {
        for (Application app : applications) {
            if (app.getStatus() == Status.PENDING && app.getCompany().getName().equals(companyName)) {
                this.applications.remove(app);
                app.getCompany().removeApplication(app);
                return true;
            }
        }
        return false;
    }
}

// Bank.java
class Bank {
    /**
     * Approves a pending IPO application if the customer is eligible.
     * @param app The application to approve.
     * @return true if approved successfully, false otherwise.
     */
public Bank() {
    }
    public boolean approveApplication(Application app) {
        if (app.getStatus() != Status.PENDING) {
            return false;
        }
        Customer customer = app.getCustomer();
        Company company = app.getCompany();
        if (!customer.isEligibleForIPO(company)) {
            return false;
        }
        app.setStatus(Status.APPROVED);
        EmailService.sendCustomerApprovalEmail(app);
        EmailService.sendCompanyApprovalEmail(app);
        return true;
    }

    /**
     * Rejects a pending IPO application and notifies the customer.
     * @param app The application to reject.
     * @return true if rejected successfully, false otherwise.
     */
    public boolean rejectApplication(Application app) {
        if (app.getStatus() != Status.PENDING) {
            return false;
        }
        app.setStatus(Status.REJECTED);
        EmailService.sendCustomerRejectionEmail(app);
        return true;
    }
}

// EmailService.java
class EmailService {
    private EmailService() {} // Private constructor to prevent instantiation

    /**
     * Sends a rejection email to the customer.
     * @param app The rejected application.
     * @return The email content.
     */
    public static String sendCustomerRejectionEmail(Application app) {
        String content = String.format("Dear %s %s,\nYour IPO application for %s has been rejected.",
                app.getCustomer().getName(), app.getCustomer().getSurname(), app.getCompany().getName());
        return content;
    }

    /**
     * Sends an approval email to the customer.
     * @param app The approved application.
     * @return The email content.
     */
    public static String sendCustomerApprovalEmail(Application app) {
        String content = String.format("Dear %s %s,\nYour IPO application for %s has been approved.\nShares: %d\nAmount: %.2f",
                app.getCustomer().getName(), app.getCustomer().getSurname(), app.getCompany().getName(), app.getShares(), app.getAmount());
        return content;
    }

    /**
     * Sends an approval email to the company.
     * @param app The approved application.
     * @return The email content.
     */
    public static String sendCompanyApprovalEmail(Application app) {
        String content = String.format("Company %s,\nCustomer %s %s has been approved for %d shares.",
                app.getCompany().getName(), app.getCustomer().getName(), app.getCustomer().getSurname(), app.getShares());
        return content;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:55:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R22_IPOApplication_sample10\src\FJC.java:41: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R22_IPOApplication_sample10\src\FJC.java:42: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R22_IPOApplication_sample10\src\FJC.java:68: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R22_IPOApplication_sample10\src\FJC.java:69: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
4 个错误
=== END COMPILE LOG ===*/
