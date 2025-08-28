/**
 * Represents the status of an IPO application.
 */
 enum ApplicationStatus {
    PENDING, APPROVED, REJECTED, CANCELLED
}

/**
 * Represents a legal allowance document uploaded by a customer.
 */
 class Document {
    private String id; // Unique identifier for the document

public Document() {
    }
    public Document(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Represents a company offering IPO shares.
 */
 class Company {
    private String name;

public Company() {
    }
    public Company(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a customer who can apply for IPOs.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean isRetail;
    private int failedAttempts;
    private boolean restricted;

public Customer() {
    }
    public Customer(String name, String surname, String email, String telephone, boolean isRetail) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.isRetail = isRetail;
    }

    // Getters and setters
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

    public boolean isRetail() {
        return isRetail;
    }

    public void setRetail(boolean retail) {
        isRetail = retail;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }

    public boolean isRestricted() {
        return restricted;
    }

    public void setRestricted(boolean restricted) {
        this.restricted = restricted;
    }
}

/**
 * Represents an IPO application submitted by a customer.
 */
 class IPOApplication {
    private Customer customer;
    private Company company;
    private int shares;
    private double amount;
    private Document document;
    private ApplicationStatus status;

public IPOApplication() {
        this.status = ApplicationStatus.PENDING;
    }
    public IPOApplication(Customer customer, Company company, int shares, double amount, Document document) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = ApplicationStatus.PENDING;
    }

    // Getters and setters
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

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

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }
}

/**
 * Service for sending emails (dummy implementation).
 */
 class EmailService {
    /**
     * Sends an email to the specified recipient.
     *
     * @param recipient Email address of the recipient
     * @param subject   Subject of the email
     * @param body      Content of the email
     */
public EmailService() {
    }
    public void sendEmail(String recipient, String subject, String body) {
        // Actual email sending logic would be implemented here
    }
}

/**
 * Manages IPO applications and related operations.
 */
 class Bank {
    private List<IPOApplication> applications = new ArrayList<>();
    private EmailService emailService;

public Bank() {
    }
    public Bank(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Create an IPO application for a retail customer.
     * 
     * A retail customer begins an IPO application by supplying the target company, 
     * the number of shares (>0), the amount of money, and uploading the document (non-null). 
     * The system first checks that the customer is still eligible to apply for IPOs 
     * (retail customer and not restricted) and has no approved application for the same company; 
     * only then is an application record created with status PENDING.
     * 
     * @param customer The customer applying for the IPO
     * @param company The company for which the IPO is being applied
     * @param shares The number of shares to purchase (must be >0)
     * @param amount The amount of money to be paid
     * @param document The uploaded legal allowance document (must be non-null)
     * @return true if the application was created successfully, false otherwise
     */
    public boolean createApplication(Customer customer, Company company, int shares, double amount, Document document) {
        // Validate input parameters
        if (customer == null || company == null || document == null) {
            return false;
        }
        
        // Check eligibility
        if (!customer.isRetail() || customer.isRestricted()) {
            return false;
        }
        
        // Validate shares and document
        if (shares <= 0) {
            return false;
        }
        
        // Check for existing approved application for same company
        for (IPOApplication app : applications) {
            if (app.getCustomer().equals(customer) && 
                app.getCompany().equals(company) && 
                app.getStatus() == ApplicationStatus.APPROVED) {
                return false;
            }
        }
        
        // Create and store new application
        applications.add(new IPOApplication(customer, company, shares, amount, document));
        return true;
    }

    /**
     * Approve or reject an application.
     * 
     * If the application is rejected, the bank immediately emails the customer a rejection notice. 
     * If the application is approved, the bank sends two information emails: one to the customer 
     * and one to the company. The approval is only done if the customer is still eligible (retail and not restricted).
     * 
     * @param application The application to be approved or rejected
     * @param isApprove true to approve, false to reject
     * @return true if the operation was successful (i.e., the application was in PENDING state and the status was updated), false otherwise
     */
    public boolean approveOrRejectApplication(IPOApplication application, boolean isApprove) {
        if (application == null || application.getStatus() != ApplicationStatus.PENDING) {
            return false;
        }
        
        Customer customer = application.getCustomer();
        
        if (isApprove) {
            // Verify current eligibility
            if (!customer.isRetail() || customer.isRestricted()) {
                application.setStatus(ApplicationStatus.REJECTED);
                sendRejectionEmail(application);
            } else {
                application.setStatus(ApplicationStatus.APPROVED);
                sendApprovalEmails(application);
            }
            return true;
        } else {
            application.setStatus(ApplicationStatus.REJECTED);
            sendRejectionEmail(application);
            return true;
        }
    }

    /**
     * Retrieve a customer's application-count summary.
     * 
     * The report includes the number of IPO applications the customer has filed 
     * that have been approved or rejected (excluding pending or cancelled).
     * 
     * @param customer The customer to report on
     * @return the count of applications that are approved or rejected
     */
    public int getCustomerApplicationCount(Customer customer) {
        int count = 0;
        for (IPOApplication app : applications) {
            if (app.getCustomer().equals(customer) && 
                (app.getStatus() == ApplicationStatus.APPROVED || 
                 app.getStatus() == ApplicationStatus.REJECTED)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Query total approval IPO applications amount for a customer.
     * 
     * Returns the sum of the amounts of all approved applications for the customer.
     * 
     * @param customer The customer to report on
     * @return the total amount of money from approved applications
     */
    public double getTotalApprovedAmount(Customer customer) {
        double total = 0.0;
        for (IPOApplication app : applications) {
            if (app.getCustomer().equals(customer) && 
                app.getStatus() == ApplicationStatus.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancel a pending application.
     * 
     * Providing the specific company name, a customer can cancel an application 
     * that is pending (neither approved nor rejected by the bank). 
     * 
     * @param customer The customer who wants to cancel
     * @param companyName The company name for which the application was made
     * @return true if the cancellation was successful (i.e., a pending application was found and set to CANCELLED), false otherwise
     */
    public boolean cancelPendingApplication(Customer customer, String companyName) {
        for (IPOApplication app : applications) {
            if (app.getCustomer().equals(customer) && 
                app.getCompany().getName().equals(companyName) && 
                app.getStatus() == ApplicationStatus.PENDING) {
                app.setStatus(ApplicationStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }

    // Helper method to send approval emails
    private void sendApprovalEmails(IPOApplication application) {
        Customer customer = application.getCustomer();
        String customerEmail = String.format(
            "Dear %s %s,\n\nYour IPO application for %s has been approved.\n\n" +
            "Customer Details:\nName: %s\nSurname: %s\nEmail: %s\nTelephone: %s\n\n" +
            "Application Details:\nShares: %d\nAmount: %.2f\n\nThank you.",
            customer.getName(), customer.getSurname(), application.getCompany().getName(),
            customer.getName(), customer.getSurname(), customer.getEmail(), customer.getTelephone(),
            application.getShares(), application.getAmount()
        );
        
        String companyEmail = String.format(
            "Dear %s,\n\nA new IPO application has been approved.\n\n" +
            "Customer Details:\nName: %s\nSurname: %s\nEmail: %s\nTelephone: %s\n\n" +
            "Application Details:\nShares: %d\nAmount: %.2f\n\nRegards, Bank",
            application.getCompany().getName(),
            customer.getName(), customer.getSurname(), customer.getEmail(), customer.getTelephone(),
            application.getShares(), application.getAmount()
        );
        
        emailService.sendEmail(customer.getEmail(), "IPO Application Approved", customerEmail);
        emailService.sendEmail(application.getCompany().getName(), "IPO Application Approved", companyEmail);
    }

    // Helper method to send rejection email
    private void sendRejectionEmail(IPOApplication application) {
        Customer customer = application.getCustomer();
        String content = String.format(
            "Dear %s %s,\n\nYour IPO application for %s has been rejected.\n\n" +
            "Customer Details:\nName: %s\nSurname: %s\nEmail: %s\nTelephone: %s\n\n" +
            "Application Details:\nShares: %d\nAmount: %.2f\n\nThank you.",
            customer.getName(), customer.getSurname(), application.getCompany().getName(),
            customer.getName(), customer.getSurname(), customer.getEmail(), customer.getTelephone(),
            application.getShares(), application.getAmount()
        );
        
        emailService.sendEmail(customer.getEmail(), "IPO Application Rejected", content);
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:22:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample1\src\FJC.java:214: 错误: 找不到符号
    private List<IPOApplication> applications = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Bank
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R22_IPOApplication_sample1\src\FJC.java:214: 错误: 找不到符号
    private List<IPOApplication> applications = new ArrayList<>();
                                                    ^
  符号:   类 ArrayList
  位置: 类 Bank
2 个错误
=== END COMPILE LOG ===*/
