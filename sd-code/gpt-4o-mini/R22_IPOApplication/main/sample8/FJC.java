import java.util.ArrayList;
import java.util.List;

/**
 * Represents a retail customer eligible for IPO applications.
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

    // Getters and Setters
    // ...

    /**
     * Applies for an IPO application.
     * 
     * @param company the name of the target company.
     * @param shares the number of shares to apply for, must be greater than 0.
     * @param amount the amount of money for the IPO.
     * @param document the legal allowance documentation.
     * @return true if the application is successfully created; false otherwise.
     */
    public boolean applyIPO(String company, int shares, double amount, Document document) {
        if (failedAttempts > 3 || hasPendingApplication(company)) {
            return false; // Not eligible
        }
        IPOApplication application = new IPOApplication(this, company, shares, amount);
        applications.add(application);
        return true; // Application created
    }

    /**
     * Cancels a pending IPO application.
     * 
     * @param company the name of the company for which the application is to be canceled.
     * @return true if the cancellation was successful; false otherwise.
     */
    public boolean cancelApplication(String company) {
        for (IPOApplication application : applications) {
            if (application.getCompany().equalsIgnoreCase(company) && application.getStatus() == ApplicationStatus.PENDING) {
                applications.remove(application);
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the count of approved and rejected applications.
     * 
     * @return the count of applications filed, excluding those that are pending.
     */
    public int getApplicationCount() {
        int count = 0;
        for (IPOApplication application : applications) {
            if (application.getStatus() != ApplicationStatus.PENDING) {
                count++;
            }
        }
        return count;
    }

    /**
     * Queries the total approved amount for this customer's IPO applications.
     * 
     * @return the sum of all approved application amounts.
     */
    public double getApprovedAmount() {
        double total = 0;
        for (IPOApplication application : applications) {
            if (application.getStatus() == ApplicationStatus.APPROVED) {
                total += application.getAmount();
            }
        }
        return total;
    }

    private boolean hasPendingApplication(String company) {
        for (IPOApplication application : applications) {
            if (application.getCompany().equalsIgnoreCase(company) && application.getStatus() == ApplicationStatus.PENDING) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents an IPO application for a customer.
 */
class IPOApplication {
    private Customer customer;
    private String company;
    private int shares;
    private double amount;
    private ApplicationStatus status;

public IPOApplication() {
        this.status = ApplicationStatus.PENDING;
    }
    public IPOApplication(Customer customer, String company, int shares, double amount) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.status = ApplicationStatus.PENDING;
    }

    // Getters and Setters
    // ...

    public void approve() {
        this.status = ApplicationStatus.APPROVED;
        // Send email to customer and company
    }

    public void reject() {
        this.status = ApplicationStatus.REJECTED;
        // Send rejection email to customer
    }

    public String getCompany() {
        return company;
    }

    public double getAmount() {
        return amount;
    }

    public ApplicationStatus getStatus() {
        return status;
    }
}

/**
 * Represents the banks' system handling the IPO applications.
 */
class Bank {
    private List<Customer> customers;

    public Bank() {
        this.customers = new ArrayList<>();
    }

    /**
     * Creates an IPO application for the specified customer.
     * 
     * @param customer the customer applying for the IPO.
     * @param company the name of the target company.
     * @param shares the number of shares to apply for.
     * @param amount the amount of money for the IPO.
     * @param document the legal allowance documentation.
     * @return true if the application is created successfully; false otherwise.
     */
    public boolean createApplication(Customer customer, String company, int shares, double amount, Document document) {
        return customer.applyIPO(company, shares, amount, document);
    }

    /**
     * Processes an IPO application for approval or rejection.
     * 
     * @param application the IPO application to process.
     * @param isApproved true if the application is approved; false if rejected.
     * @return true if the processing was successful; false otherwise.
     */
    public boolean processApplication(IPOApplication application, boolean isApproved) {
        if (isApproved) {
            application.approve();
        } else {
            application.reject();
        }
        return true; // Processing done
    }
}

/**
 * Enum representing the status of an IPO application.
 */
enum ApplicationStatus {
    PENDING, APPROVED, REJECTED
}

/**
 * Represents a legal document required for an IPO application.
 */
class Document {
    // Document details
public Document() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:31:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
