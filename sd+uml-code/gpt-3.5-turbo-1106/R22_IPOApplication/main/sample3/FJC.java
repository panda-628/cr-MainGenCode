import java.util.List;

 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO;
    private List<Application> applications;

    /**
     * Create an IPO application.
     * @param company The target company for the application
     * @param shares The number of shares to be purchased
     * @param amount The amount of money for the application
     * @param doc The legal allowance documentation
     * @return True if the application is created successfully, otherwise false
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        // Check eligibility and previous applications
        // Create application record
        // Return true on success, false otherwise
    }

    /**
     * Retrieve a customer's application-count summary.
     * @return The total number of IPO applications filed by the customer
     */
    public int getApplicationCount() {
        // Return the total number of applications
    }

    /**
     * Query total approval IPO applications amount for a customer.
     * @return The sum of all approved application amounts
     */
    public double getApprovedTotalAmount() {
        // Calculate the sum of all approved application amounts
    }

    /**
     * Cancel a pending application.
     * @param companyName The name of the company for the application to be canceled
     * @return True if the cancellation succeeds, otherwise false
     */
    public boolean cancelApplication(String companyName) {
        // Find the application and cancel it
        // Return true on success, false otherwise
    }

    // Getter and setter methods
}

 class Company {
    private String name;
    private String email;

    // Getter and setter methods
}

 class Document {
    // Class definition
}

 class Email {
    private String receiver;
    private String content;

    // Getter and setter methods
}

 class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    /**
     * Approve the application.
     * @return True if the application is approved, otherwise false
     */
    public boolean approve() {
        // Verify customer's eligibility
        // Send approval emails
        // Return true on success, false otherwise
    }

    /**
     * Reject the application.
     * @return True if the application is rejected, otherwise false
     */
    public boolean reject() {
        // Send rejection email
        // Return true on success, false otherwise
    }

    /**
     * Send emails to customer and company after application approval.
     */
    public void sendEmailsToCustomerAndCompany() {
        // Send emails to customer and company with the required information
    }

    /**
     * Send rejection email to the customer.
     */
    public void sendRejectionEmail() {
        // Send rejection email to the customer
    }

    // Getter and setter methods
}
/*=== COMPILE LOG ===
2025-06-29 05:12:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R22_IPOApplication_sample3\src\FJC.java:75: 错误: 找不到符号
    private ApplicationStatus status;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
1 个错误
=== END COMPILE LOG ===*/
