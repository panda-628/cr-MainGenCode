import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPOs.
 */
class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private int failedAttempts;
    private boolean isRestricted;

    // Constructor
public Customer() {
        this.failedAttempts = 0;
        this.isRestricted = false;
    }
    public Customer(String name, String surname, String email, String telephoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
        this.failedAttempts = 0;
        this.isRestricted = false;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelephoneNumber() { return telephoneNumber; }
    public void setTelephoneNumber(String telephoneNumber) { this.telephoneNumber = telephoneNumber; }

    public int getFailedAttempts() { return failedAttempts; }
    public void setFailedAttempts(int failedAttempts) { this.failedAttempts = failedAttempts; }

    public boolean isRestricted() { return isRestricted; }
    public void setRestricted(boolean restricted) { isRestricted = restricted; }

    /**
     * Checks if the customer is eligible for IPO applications.
     * @return true if eligible, false otherwise.
     */
    public boolean isEligibleForIPO() {
        return !isRestricted && failedAttempts < 3;
    }

    /**
     * Increments the failed attempts and restricts the customer if necessary.
     */
    public void incrementFailedAttempts() {
        failedAttempts++;
        if (failedAttempts >= 3) {
            isRestricted = true;
        }
    }
}

/**
 * Represents an IPO application.
 */
class IPOApplication {
    private Customer customer;
    private String companyName;
    private int numberOfShares;
    private double amount;
    private String document;
    private String status; // "pending", "approved", "rejected"

    // Constructor
public IPOApplication() {
        this.status = "pending";
    }
    public IPOApplication(Customer customer, String companyName, int numberOfShares, double amount, String document) {
        this.customer = customer;
        this.companyName = companyName;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.document = document;
        this.status = "pending";
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public int getNumberOfShares() { return numberOfShares; }
    public void setNumberOfShares(int numberOfShares) { this.numberOfShares = numberOfShares; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    /**
     * Validates the application creation.
     * @return true if valid, false otherwise.
     */
    public boolean validateApplicationCreation() {
        return numberOfShares > 0 && document != null && !document.isEmpty();
    }
}

/**
 * Represents the bank managing IPO applications.
 */
class Bank {
    private List<IPOApplication> applications;

    // Constructor
    public Bank() {
        this.applications = new ArrayList<>();
    }

    /**
     * Creates an IPO application.
     * @param customer The customer applying.
     * @param companyName The target company.
     * @param numberOfShares The number of shares.
     * @param amount The amount of money.
     * @param document The legal allowance document.
     * @return true if successful, false otherwise.
     */
    public boolean createIPOApplication(Customer customer, String companyName, int numberOfShares, double amount, String document) {
        if (!customer.isEligibleForIPO()) {
            customer.incrementFailedAttempts();
            return false;
        }

        for (IPOApplication app : applications) {
            if (app.getCustomer().equals(customer) && app.getCompanyName().equals(companyName) && app.getStatus().equals("approved")) {
                return false;
            }
        }

        IPOApplication application = new IPOApplication(customer, companyName, numberOfShares, amount, document);
        if (application.validateApplicationCreation()) {
            applications.add(application);
            return true;
        }
        return false;
    }

    /**
     * Approves or rejects an IPO application.
     * @param application The application to process.
     * @param isApproved Whether to approve the application.
     * @return true if successful, false otherwise.
     */
    public boolean approveOrRejectApplication(IPOApplication application, boolean isApproved) {
        if (application == null || !applications.contains(application)) {
            return false;
        }

        if (isApproved) {
            application.setStatus("approved");
            EmailService.sendApprovalEmails(application.getCustomer(), application.getCompanyName(),
                    application.getNumberOfShares(), application.getAmount());
        } else {
            application.setStatus("rejected");
            EmailService.sendRejectionEmail(application.getCustomer(), application.getCompanyName());
        }
        return true;
    }

    /**
     * Retrieves the total number of reviewed applications for a customer.
     * @param customer The customer to query.
     * @return The total number of reviewed applications.
     */
    public int retrieveApplicationCountSummary(Customer customer) {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.getCustomer().equals(customer) && !app.getStatus().equals("pending")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Queries the total approval amount for a customer.
     * @param customer The customer to query.
     * @return The sum of all approved application amounts.
     */
    public double queryTotalApprovalAmount(Customer customer) {
        double total = 0;
        for (IPOApplication app : applications) {
            if (app.getCustomer().equals(customer) && app.getStatus().equals("approved")) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending application for a specific company.
     * @param customer The customer canceling the application.
     * @param companyName The company name.
     * @return true if successful, false otherwise.
     */
    public boolean cancelPendingApplication(Customer customer, String companyName) {
        for (IPOApplication app : applications) {
            if (app.getCustomer().equals(customer) && app.getCompanyName().equals(companyName) && app.getStatus().equals("pending")) {
                applications.remove(app);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents the email service for sending notifications.
 */
class EmailService {
    /**
     * Sends a rejection email to the customer.
     * @param customer The customer to notify.
     * @param companyName The company name.
     */
public EmailService() {
    }
    public static void sendRejectionEmail(Customer customer, String companyName) {
        String content = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n"
                + "Your IPO application for " + companyName + " has been rejected.\n"
                + "Contact details: " + customer.getEmail() + ", " + customer.getTelephoneNumber();
        System.out.println(content); // Assume this is logged or sent via an email API.
    }

    /**
     * Sends approval emails to the customer and the company.
     * @param customer The customer to notify.
     * @param companyName The company name.
     * @param numberOfShares The number of shares purchased.
     * @param amount The amount paid.
     */
    public static void sendApprovalEmails(Customer customer, String companyName, int numberOfShares, double amount) {
        String customerContent = "Dear " + customer.getName() + " " + customer.getSurname() + ",\n"
                + "Your IPO application for " + companyName + " has been approved.\n"
                + "Details: " + numberOfShares + " shares purchased for $" + amount + ".\n"
                + "Contact details: " + customer.getEmail() + ", " + customer.getTelephoneNumber();
        System.out.println(customerContent);

        String companyContent = "Dear " + companyName + ",\n"
                + "An IPO application from " + customer.getName() + " " + customer.getSurname() + " has been approved.\n"
                + "Details: " + numberOfShares + " shares purchased for $" + amount + ".\n"
                + "Contact details: " + customer.getEmail() + ", " + customer.getTelephoneNumber();
        System.out.println(companyContent);
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:19:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
