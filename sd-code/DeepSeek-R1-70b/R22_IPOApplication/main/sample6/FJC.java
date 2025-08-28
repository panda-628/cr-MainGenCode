import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can apply for IPOs.
 */
class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private List<Application> applications;
    private boolean isEligible;
    private int failedAttempts;

public Customer() {
        this.applications = new ArrayList<>();
        this.isEligible = true;
        this.failedAttempts = 0;
    }
    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.applications = new ArrayList<>();
        this.isEligible = true;
        this.failedAttempts = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public List<Application> getApplications() { return applications; }
    public void setApplications(List<Application> applications) { this.applications = applications; }
    public boolean isEligible() { return isEligible; }
    public void setEligible(boolean eligible) { isEligible = eligible; }
    public int getFailedAttempts() { return failedAttempts; }
    public void setFailedAttempts(int failedAttempts) { this.failedAttempts = failedAttempts; }

    /**
     * Creates an IPO application for this customer.
     * @param company The target company
     * @param shares Number of shares to purchase
     * @param amount Total amount to invest
     * @param document The uploaded document
     * @return True if application is successfully created, false otherwise
     */
    public boolean createIPOApplication(Company company, int shares, double amount, String document) {
        if (!isEligible() || hasExistingApprovedApplication(company)) {
            return false;
        }
        Application application = new Application(company, shares, amount, document);
        this.applications.add(application);
        company.addApplication(application);
        return true;
    }

    private boolean hasExistingApprovedApplication(Company company) {
        for (Application app : applications) {
            if (app.getCompany() == company && app.getStatus() == Status.APPROVED) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the total number of processed applications (approved or rejected)
     * @return The count of processed applications
     */
    public int getApplicationCount() {
        int count = 0;
        for (Application app : applications) {
            if (app.getStatus() != Status.PENDING) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the total amount of approved IPO applications
     * @return The total approved amount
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
     * Cancels a pending application for the specified company
     * @param companyName The name of the company
     * @return True if cancellation is successful, false otherwise
     */
    public boolean cancelPendingApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == Status.PENDING) {
                app.cancel();
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a company offering IPO
 */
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

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Application> getApplications() { return applications; }
    public void setApplications(List<Application> applications) { this.applications = applications; }

    public void addApplication(Application application) {
        this.applications.add(application);
    }

    /**
     * Processes an application (approves or rejects)
     * @param application The application to process
     * @param approved True if approved, false if rejected
     * @return True if processing was successful, false otherwise
     */
    public boolean processApplication(Application application, boolean approved) {
        if (!applications.contains(application)) {
            return false;
        }
        if (approved) {
            application.approve();
            sendApprovalEmail(application);
        } else {
            application.reject();
            sendRejectionEmail(application);
        }
        return true;
    }

    private void sendApprovalEmail(Application application) {
        String emailContent = String.format("Approval Notification:\n" +
                "Customer: %s %s\n" +
                "Email: %s\n" +
                "Telephone: %s\n" +
                "Company: %s\n" +
                "Shares: %d\n" +
                "Amount: %.2f",
                application.getCustomer().getName(),
                application.getCustomer().getSurname(),
                application.getCustomer().getEmail(),
                application.getCustomer().getTelephone(),
                this.name,
                application.getShares(),
                application.getAmount());
        
        EmailSender.sendEmail(application.getCustomer().getEmail(), "IPO Approval", emailContent);
        EmailSender.sendEmail(this.getContactEmail(), "IPO Approval Notification", 
                String.format("Customer %s %s has been approved for %d shares in %s",
                        application.getCustomer().getName(),
                        application.getCustomer().getSurname(),
                        application.getShares(),
                        this.name));
    }

    private void sendRejectionEmail(Application application) {
        String emailContent = String.format("Rejection Notification:\n" +
                "Customer: %s %s\n" +
                "Email: %s\n" +
                "Telephone: %s\n" +
                "Company: %s\n" +
                "Shares: %d\n" +
                "Amount: %.2f",
                application.getCustomer().getName(),
                application.getCustomer().getSurname(),
                application.getCustomer().getEmail(),
                application.getCustomer().getTelephone(),
                this.name,
                application.getShares(),
                application.getAmount());
        
        EmailSender.sendEmail(application.getCustomer().getEmail(), "IPO Rejection", emailContent);
    }

    private String getContactEmail() {
        // Assume company has a contact email
        return "company@example.com";
    }
}

/**
 * Represents an IPO application
 */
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

    // Getters and Setters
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

    public void approve() {
        this.status = Status.APPROVED;
    }

    public void reject() {
        this.status = Status.REJECTED;
    }

    public void cancel() {
        this.status = Status.CANCELED;
    }
}

enum Status {
    PENDING,
    APPROVED,
    REJECTED,
    CANCELED
}

/**
 * Utility class for sending emails
 */
class EmailSender {
    private EmailSender() {} // Prevent instantiation

    public static void sendEmail(String to, String subject, String content) {
        // Simulate sending email
        System.out.println("Sending email to " + to + " with subject: " + subject);
        System.out.println("Content: " + content);
    }

    public static String getEmailContent(Application application) {
        return String.format("Customer: %s %s\nEmail: %s\nTelephone: %s\nCompany: %s\nShares: %d\nAmount: %.2f",
                application.getCustomer().getName(),
                application.getCustomer().getSurname(),
                application.getCustomer().getEmail(),
                application.getCustomer().getTelephone(),
                application.getCompany().getName(),
                application.getShares(),
                application.getAmount());
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:51:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R22_IPOApplication_sample6\src\FJC.java:54: 错误: 无法将类 Application中的构造器 Application应用到给定类型;
        Application application = new Application(company, shares, amount, document);
                                  ^
  需要: Customer,Company,int,double,String
  找到:    Company,int,double,String
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
