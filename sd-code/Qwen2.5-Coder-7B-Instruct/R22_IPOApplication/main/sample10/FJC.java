import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a customer who can apply for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private List<Application> applications;

public Customer() {
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String telephoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
        this.applications = new ArrayList<>();
    }

    /**
     * Creates an IPO application.
     * @param softwareSystem The software system handling the application.
     * @param company The target company for the IPO.
     * @param shares The number of shares to purchase.
     * @param amount The amount of money to pay.
     * @param document The legal allowance documentation.
     * @return true if the application is successful, false otherwise.
     */
    public boolean createIPOApplication(SoftwareSystem softwareSystem, String company, int shares, double amount, String document) {
        if (!isEligible() || hasActiveApplication(company)) {
            return false;
        }
        Application application = new Application(this, company, shares, amount, document);
        applications.add(application);
        softwareSystem.applications.add(application);
        return true;
    }

    /**
     * Cancels a pending IPO application.
     * @param softwareSystem The software system handling the application.
     * @param company The company associated with the application.
     * @return true if the cancellation is successful, false otherwise.
     */
    public boolean cancelIPOApplication(SoftwareSystem softwareSystem, String company) {
        Optional<Application> application = applications.stream()
                .filter(app -> app.getCompany().equals(company) && app.getStatus() == Application.Status.PENDING)
                .findFirst();
        if (application.isPresent()) {
            applications.remove(application.get());
            softwareSystem.applications.remove(application.get());
            return true;
        }
        return false;
    }

    /**
     * Retrieves a summary of the customer's application count.
     * @return The count of applications, including approved and rejected.
     */
    public int getApplicationCountSummary() {
        return applications.size();
    }

    /**
     * Retrieves the total amount of money for approved IPO applications.
     * @return The total amount.
     */
    public double getTotalApprovedIPOAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == Application.Status.APPROVED)
                .mapToDouble(Application::getAmount)
                .sum();
    }

    /**
     * Checks if the customer is eligible to apply for IPOs.
     * @return true if eligible, false otherwise.
     */
    private boolean isEligible() {
        // Implementation of eligibility logic
        return true;
    }

    /**
     * Checks if the customer has an active application for the same company.
     * @param company The company to check.
     * @return true if an active application exists, false otherwise.
     */
    private boolean hasActiveApplication(String company) {
        return applications.stream()
                .anyMatch(app -> app.getCompany().equals(company) && app.getStatus() != Application.Status.REJECTED);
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

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void setApplications(List<Application> applications) {
        this.applications = applications;
    }
}

/**
 * Represents an application for an IPO.
 */
class Application {
 enum Status { PENDING, APPROVED, REJECTED }
    private Customer customer;
    private String company;
    private int shares;
    private double amount;
    private String document;
    private Status status;

public Application() {
        this.status = Status.PENDING;
    }
    public Application(Customer customer, String company, int shares, double amount, String document) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = Status.PENDING;
    }

    public void setApproved() {
        this.status = Status.APPROVED;
    }

    public void setRejected() {
        this.status = Status.REJECTED;
    }

    // Getters and Setters
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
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

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}

/**
 * Represents the software system handling IPO applications.
 */
 class SoftwareSystem {
    private List<Customer> customers;
    private List<Application> applications;

    public SoftwareSystem() {
        this.customers = new ArrayList<>();
        this.applications = new ArrayList<>();
    }

    /**
     * Approves or rejects an IPO application.
     * @param application The application to approve or reject.
     * @param approve true to approve, false to reject.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean approveOrRejectApplication(Application application, boolean approve) {
        if (approve) {
            application.setApproved();
            sendCustomerEmail(application, "Your application has been approved.");
            sendCompanyEmail(application);
        } else {
            application.setRejected();
            sendCustomerEmail(application, "Your application has been rejected.");
        }
        return true;
    }

    /**
     * Sends an email to the customer.
     * @param application The application related to the email.
     * @param message The message to send.
     */
    private void sendCustomerEmail(Application application, String message) {
        // Implementation of email sending logic
        System.out.println("Sending email to " + application.getCustomer().getEmail() + ": " + message);
    }

    /**
     * Sends an email to the company.
     * @param application The application related to the email.
     */
    private void sendCompanyEmail(Application application) {
        // Implementation of email sending logic
        System.out.println("Sending email to company about application of " + application.getCustomer().getName() + " for " + application.getCompany());
    }

    // Getters and Setters
    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void setApplications(List<Application> applications) {
        this.applications = applications;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:03:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample10\src\FJC.java:37: 错误: applications 在 SoftwareSystem 中是 private 访问控制
        softwareSystem.applications.add(application);
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample10\src\FJC.java:53: 错误: applications 在 SoftwareSystem 中是 private 访问控制
            softwareSystem.applications.remove(application.get());
                          ^
2 个错误
=== END COMPILE LOG ===*/
