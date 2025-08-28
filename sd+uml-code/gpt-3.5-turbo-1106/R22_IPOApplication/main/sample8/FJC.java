import java.util.List;

/**
 * Represents a retail customer who can apply for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO;
    private List<Application> applications;

    /**
     * Creates a new IPO application for the customer.
     * @param company The target company for the IPO
     * @param shares The number of shares to be purchased
     * @param amount The amount of money for the IPO
     * @param doc The legal allowance documentation
     * @return true if the application is successfully created, false otherwise
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        // Method implementation
    }

    /**
     * Retrieves the total count of IPO applications filed by the customer.
     * @return The total count of IPO applications
     */
    public int getApplicationCount() {
        // Method implementation
    }

    /**
     * Queries the total approved amount of IPO applications for the customer.
     * @return The sum of all approved application amounts
     */
    public double getApprovedTotalAmount() {
        // Method implementation
    }

    /**
     * Cancels a pending IPO application for the customer.
     * @param companyName The name of the company for the application to be canceled
     * @return true if the cancellation succeeds, false otherwise
     */
    public boolean cancelApplication(String companyName) {
        // Method implementation
    }

    // Getters and setters for private properties
    // ...

}

/**
 * Represents a company for which IPO applications can be made.
 */
 class Company {
    private String name;
    private String email;

    // Getters and setters for private properties
    // ...

}

/**
 * Represents a document required for legal allowance.
 */
 class Document {
    // ...

}

/**
 * Represents an email message.
 */
 class Email {
    private String receiver;
    private String content;

    // Getters and setters for private properties
    // ...

}

/**
 * Represents an IPO application made by a customer for a specific company.
 */
 class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    /**
     * Approves the IPO application and sends information emails.
     * @return true if the approval succeeds, false otherwise
     */
    public boolean approve() {
        // Method implementation
    }

    /**
     * Rejects the IPO application and sends a rejection email.
     * @return true if the rejection succeeds, false otherwise
     */
    public boolean reject() {
        // Method implementation
    }

    /**
     * Cancels the IPO application.
     * @return true if the cancellation succeeds, false otherwise
     */
    public boolean cancel() {
        // Method implementation
    }

    /**
     * Sends information emails to the customer and the company.
     */
    public void sendEmailsToCustomerAndCompany() {
        // Method implementation
    }

    /**
     * Sends a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        // Method implementation
    }

    // Getters and setters for private properties
    // ...

}
/*=== COMPILE LOG ===
2025-06-29 05:12:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R22_IPOApplication_sample8\src\FJC.java:94: 错误: 找不到符号
    private ApplicationStatus status;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
1 个错误
=== END COMPILE LOG ===*/
