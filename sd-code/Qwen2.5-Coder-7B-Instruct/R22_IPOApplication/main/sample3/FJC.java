import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer applying for an IPO.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private int failedAttempts;
    private List<Application> applications;

    /**
     * Creates a new customer.
     *
     * @param name           the customer's name
     * @param surname        the customer's surname
     * @param email          the customer's email address
     * @param telephoneNumber the customer's telephone number
     */
public Customer() {
        this.failedAttempts = 0;
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String telephoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
        this.failedAttempts = 0;
        this.applications = new ArrayList<>();
    }

    /**
     * Creates an IPO application.
     *
     * @param company       the target company
     * @param shares        the number of shares to purchase
     * @param amount        the amount of money to pay
     * @param document      the legal allowance documentation
     * @return true if the application is successful, false otherwise
     */
    public boolean createApplication(String company, int shares, double amount, byte[] document) {
        if (failedAttempts >= 3 || hasPendingApplication(company)) {
            return false;
        }
        Application application = new Application(this, company, shares, amount, document);
        applications.add(application);
        return true;
    }

    /**
     * Cancels a pending application.
     *
     * @param company the company name of the application to cancel
     * @return true if the cancellation is successful, false otherwise
     */
    public boolean cancelPendingApplication(String company) {
        for (Application application : applications) {
            if (application.getCompany().equals(company) && !application.isApproved() && !application.isRejected()) {
                applications.remove(application);
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the count of all applications including approved and rejected.
     *
     * @return the total count of applications
     */
    public int getApplicationCountSummary() {
        return applications.size();
    }

    /**
     * Retrieves the total purchase amount of approved applications.
     *
     * @return the total purchase amount
     */
    public double getPurchaseAmountSummary() {
        return applications.stream()
                .filter(Application::isApproved)
                .mapToDouble(Application::getAmount)
                .sum();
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

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void setApplications(List<Application> applications) {
        this.applications = applications;
    }

    private boolean hasPendingApplication(String company) {
        return applications.stream()
                .anyMatch(app -> app.getCompany().equals(company) && !app.isApproved() && !app.isRejected());
    }
}

/**
 * Represents an IPO application.
 */
 class Application {
    private Customer customer;
    private String company;
    private int shares;
    private double amount;
    private byte[] document;
    private boolean approved;
    private boolean rejected;

    /**
     * Creates a new application.
     *
     * @param customer the customer applying for the IPO
     * @param company  the target company
     * @param shares   the number of shares to purchase
     * @param amount   the amount of money to pay
     * @param document the legal allowance documentation
     */
public Application() {
        this.approved = false;
        this.rejected = false;
    }
    public Application(Customer customer, String company, int shares, double amount, byte[] document) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.approved = false;
        this.rejected = false;
    }

    /**
     * Approves the application.
     */
    public void approve() {
        this.approved = true;
        this.rejected = false;
        EmailUtility.sendInfoEmailToCustomer(customer, company, shares, amount);
        EmailUtility.sendInfoEmailToCompany(customer, company, shares, amount);
    }

    /**
     * Rejects the application.
     */
    public void reject() {
        this.approved = false;
        this.rejected = true;
        EmailUtility.sendInfoEmailToCustomer(customer, company, shares, amount);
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

    public byte[] getDocument() {
        return document;
    }

    public void setDocument(byte[] document) {
        this.document = document;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isRejected() {
        return rejected;
    }
}

/**
 * Utility class for sending emails.
 */
 class EmailUtility {
    /**
     * Sends an information email to the customer.
     *
     * @param customer the customer to send the email to
     * @param company  the target company
     * @param shares   the number of shares purchased
     * @param amount   the amount of money paid
     */
public EmailUtility() {
    }
    public static void sendInfoEmailToCustomer(Customer customer, String company, int shares, double amount) {
        // Email content logic here
        String emailContent = "Dear " + customer.getName() + " " + customer.getSurname() +
                ",\n\nYour application for an IPO with " + company + " has been " +
                (customer.getFailedAttempts() >= 3 ? "rejected." : "approved.") +
                "\nNumber of shares: " + shares +
                "\nAmount paid: " + amount;
        System.out.println(emailContent);
    }

    /**
     * Sends an information email to the company.
     *
     * @param customer the customer who applied
     * @param company  the target company
     * @param shares   the number of shares purchased
     * @param amount   the amount of money paid
     */
    public static void sendInfoEmailToCompany(Customer customer, String company, int shares, double amount) {
        // Email content logic here
        String emailContent = "Application for IPO with " + company + " by " +
                customer.getName() + " " + customer.getSurname() +
                "\nNumber of shares: " + shares +
                "\nAmount paid: " + amount;
        System.out.println(emailContent);
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:22:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
