import java.util.ArrayList;
import java.util.List;

enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED
}

class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO;
    private List<Application> applications;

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

    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Create an IPO application.
     * @param company The target company for the application
     * @param shares The number of shares to be purchased
     * @param amount The amount of money to be paid
     * @param doc The legal allowance documentation
     * @return true if the application is created successfully, false otherwise
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        // Method implementation
        return true;
    }

    /**
     * Retrieve a customer's application-count summary.
     * @return The total number of IPO applications filed by the customer
     */
    public int getApplicationCount() {
        // Method implementation
        return 0;
    }

    /**
     * Query total approval IPO applications amount for a customer.
     * @return The sum of all approved application amounts
     */
    public double getApprovedTotalAmount() {
        // Method implementation
        return 0.0;
    }

    /**
     * Cancel a pending application.
     * @param companyName The name of the company for which the application is to be canceled
     * @return true if the cancellation succeeds, false otherwise
     */
    public boolean cancelApplication(String companyName) {
        // Method implementation
        return true;
    }
}

class Company {
    private String name;
    private String email;

    public String getId() {
        return name; // Assuming name can be used as ID
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

class Document {
    // Class definition
}

class Email {
    private String receiver;
    private String content;

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public int getShare() {
        return share;
    }

    public void setShare(int share) {
        this.share = share;
    }

    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    public void setAmountOfMoney(double amountOfMoney) {
        this.amountOfMoney = amountOfMoney;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Company getCompany() {
        return company;
    }

    /**
     * Approve the application.
     * @return true if the application is approved, false otherwise
     */
    public boolean approve() {
        // Method implementation
        return true;
    }

    /**
     * Reject the application.
     * @return true if the application is rejected, false otherwise
     */
    public boolean reject() {
        // Method implementation
        return true;
    }

    /**
     * Cancel the application.
     * @return true if the application is canceled, false otherwise
     */
    public boolean cancel() {
        // Method implementation
        return true;
    }

    /**
     * Send approval emails to customer and company.
     */
    public void sendEmailsToCustomerAndCompany() {
        // Method implementation
    }

    /**
     * Send rejection email to customer.
     */
    public void sendRejectionEmail() {
        // Method implementation
    }
}
/*=== COMPILE LOG ===
2025-06-29 05:27:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
