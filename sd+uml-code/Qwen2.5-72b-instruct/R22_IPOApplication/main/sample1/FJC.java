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
    private boolean canApplyForIPO = true;
    private List<Application> applications = new ArrayList<>();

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

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    public void setCanApplyForIPO(boolean canApplyForIPO) {
        this.canApplyForIPO = canApplyForIPO;
    }

    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Creates an IPO application for the customer.
     * 
     * @param company The target company for the IPO application.
     * @param shares  The number of shares (>0).
     * @param amount  The amount of money to be paid.
     * @param doc     The legal allowance document (non-null).
     * @return True if the application is created successfully; otherwise, false.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || doc == null) {
            return false;
        }
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return false; // Already has an approved application for this company
            }
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        company.addApplication(application); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Retrieves the total count of approved and rejected applications.
     * 
     * @return The count of reviewed applications.
     */
    public int getApplicationCount() {
        int count = 0;
        for (Application app : applications) {
            if (app.getStatus() != ApplicationStatus.PENDING) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the total amount of approved IPO applications.
     * 
     * @return The sum of all approved application amounts.
     */
    public double getApprovedTotalAmount() {
        double total = 0;
        for (Application app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVAL) {
                total += app.getAmountOfMoney();
            }
        }
        return total;
    }

    /**
     * Cancels a pending IPO application for the specified company.
     * 
     * @param companyName The name of the company for which the application is made.
     * @return True if the cancellation succeeds; otherwise, false.
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                app.cancel();
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a company offering IPOs.
 */
class Company {
    private String name;
    private String email;
    private List<Application> applications = new ArrayList<>();

    // Getters and Setters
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

    /**
     * Adds an application to the company's list of applications.
     * 
     * @param application The application to add.
     */
    public void addApplication(Application application) {
        applications.add(application);
    }
}

/**
 * Represents a document uploaded by the customer.
 */
class Document {
}

/**
 * Represents an email sent by the system.
 */
class Email {
    private String receiver;
    private String content;

    // Getters and Setters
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

/**
 * Represents an IPO application.
 */
class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status = ApplicationStatus.PENDING;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails = new ArrayList<>();

    // Constructor
    public Application(int share, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
    }

    // Getters and Setters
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
     * Approves the application.
     * 
     * @return True if the approval succeeds; otherwise, false.
     */
    public boolean approve() {
        if (customer.isEligibleForIPO()) {
            this.status = ApplicationStatus.APPROVAL;
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false;
    }

    /**
     * Rejects the application.
     * 
     * @return True if the rejection succeeds; otherwise, false.
     */
    public boolean reject() {
        this.status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Cancels the application if it is pending.
     * 
     * @return True if the cancellation succeeds; otherwise, false.
     */
    public boolean cancel() {
        if (this.status == ApplicationStatus.PENDING) {
            this.status = ApplicationStatus.REJECTED; // Treat cancellation as rejection
            return true;
        }
        return false;
    }

    /**
     * Sends emails to the customer and the company upon approval.
     */
    private void sendEmailsToCustomerAndCompany() {
        String content = generateEmailContent();
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent(content);
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent(content);
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer.
     */
    private void sendRejectionEmail() {
        String content = "Your IPO application for " + company.getName() + " has been rejected.";
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent(content);
        emails.add(rejectionEmail);
    }

    /**
     * Generates email content for approved applications.
     * 
     * @return The email content as a string.
     */
    private String generateEmailContent() {
        return "Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                "Your IPO application for " + company.getName() + " has been approved.\n" +
                "Details:\n" +
                "- Shares: " + share + "\n" +
                "- Amount Paid: " + amountOfMoney + "\n" +
                "Thank you!";
    }
}

/**
 * Enum representing the status of an IPO application.
 */
enum ApplicationStatus {
    PENDING, APPROVAL, REJECTED
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 03:53:19
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:43:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
