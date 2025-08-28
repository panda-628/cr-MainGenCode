/**
 * Class representing a retail customer.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private int totalApplications;

    /**
     * Constructor for creating a customer with name, surname, email, and telephone number.
     * @param name The customer's name
     * @param surname The customer's surname
     * @param email The customer's email address
     * @param telephoneNumber The customer's telephone number
     */
public Customer() {
    }
    public Customer(String name, String surname, String email, String telephoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
    }

    // Getter and setter methods for all private properties
    // ...

    /**
     * Create an IPO application for the customer.
     * @param company The target company for the application
     * @param shares The number of shares to purchase
     * @param amount The amount of money to be paid
     * @param document The legal allowance documentation
     * @return True if the application is successfully created, false otherwise
     */
    public boolean createIPOApplication(String company, int shares, double amount, String document) {
        // Implementation of the createIPOApplication method
        return true;
    }

    /**
     * Retrieve the total count of applications for the customer.
     * @return The total count of applications
     */
    public int retrieveApplicationCountSummary() {
        // Implementation of the retrieveApplicationCountSummary method
        return totalApplications;
    }

    /**
     * Query the total approval IPO applications amount for the customer.
     * @return The sum of all approved application amounts
     */
    public double queryTotalApprovalIPOApplicationsAmount() {
        // Implementation of the queryTotalApprovalIPOApplicationsAmount method
        return 0.0;
    }

    /**
     * Cancel a pending application for the customer.
     * @param company The name of the company for the application to be cancelled
     * @return True if the cancellation succeeds, false otherwise
     */
    public boolean cancelPendingApplication(String company) {
        // Implementation of the cancelPendingApplication method
        return true;
    }
}

/**
 * Class representing a bank.
 */
 class Bank {
    /**
     * Approve or reject an IPO application.
     * If the application is rejected, the bank immediately emails the customer a rejection notice.
     * If the application is approved, the bank sends two information emails: one to the customer and one to the company.
     * @param customer The customer for whom the application is being processed
     * @param company The target company for the application
     * @param shares The number of shares in the application
     * @param amount The amount of money in the application
     * @param isApproved True if the application is approved, false if it is rejected
     * @return True on success, false otherwise
     */
public Bank() {
    }
    public boolean processIPOApplication(Customer customer, String company, int shares, double amount, boolean isApproved) {
        // Implementation of the processIPOApplication method
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:21:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
