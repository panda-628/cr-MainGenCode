import java.util.ArrayList;
import java.util.List;

// Enum for Application Status
enum ApplicationStatus {
    PENDING, APPROVAL, REJECTED
}

// Customer Class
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

    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Creates an IPO application for the customer.
     * 
     * @param company The target company for the IPO application.
     * @param shares  The number of shares (>0).
     * @param amount  The amount of money to invest.
     * @param doc     The legal allowance document (non-null).
     * @return True if the application is created successfully, false otherwise.
     * @throws IllegalArgumentException If shares <= 0 or doc is null.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO)
            return false;
        if (shares <= 0 || doc == null)
            throw new IllegalArgumentException("Invalid shares or document.");
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return false; // Duplicate application for the same company
            }
        }
        Application application = new Application(shares, amount, this, company, doc);
        applications.add(application);
        return true;
    }

    /**
     * Retrieves the total count of reviewed applications (approved or rejected).
     * 
     * @return The total count of reviewed applications.
     */
    public int getApplicationCount() {
        int count = 0;
        for (Application app : applications) {
            if (app.getStatus() != ApplicationStatus.PENDING)
                count++;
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
     * Cancels a pending application for the specified company.
     * 
     * @param companyName The name of the company associated with the application.
     * @return True if the cancellation is successful, false otherwise.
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

// Company Class
class Company {
    private String name;
    private String email;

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
}

// Document Class
class Document {
}

// Email Class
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

// Application Class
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
     * Approves the application and sends emails to the customer and company.
     * 
     * @return True if the application is approved successfully, false otherwise.
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING)
            return false;
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application and sends a rejection email to the customer.
     * 
     * @return True if the application is rejected successfully, false otherwise.
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING)
            return false;
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Cancels the application if it is still pending.
     * 
     * @return True if the cancellation is successful, false otherwise.
     */
    public boolean cancel() {
        if (status != ApplicationStatus.PENDING)
            return false;
        status = ApplicationStatus.REJECTED; // Treat cancellation as rejection
        return true;
    }

    /**
     * Sends emails to the customer and company upon approval.
     */
    private void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent(generateEmailContent(customer.getName(), company.getName(), share, amountOfMoney));
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent(generateEmailContent(customer.getName(), company.getName(), share, amountOfMoney));
        emails.add(companyEmail);
    }

    /**
     * Sends a rejection email to the customer.
     */
    private void sendRejectionEmail() {
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent("Your IPO application for " + company.getName() + " has been rejected.");
        emails.add(rejectionEmail);
    }

    /**
     * Generates email content based on customer and application details.
     * 
     * @param customerName The customer's name.
     * @param companyName  The company's name.
     * @param shares       The number of shares applied for.
     * @param amount       The amount of money invested.
     * @return The formatted email content.
     */
    private String generateEmailContent(String customerName, String companyName, int shares, double amount) {
        return "Dear " + customerName + ",\n" +
                "Your IPO application for " + companyName + " has been approved.\n" +
                "Shares Purchased: " + shares + "\n" +
                "Amount Paid: $" + amount;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 04:00:51
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:43:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
