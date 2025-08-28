import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED
}

class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO = true;
    private List<Application> applications = new ArrayList<>();

    /**
     * Get the customer's name.
     * @return The customer's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the customer's name.
     * @param n The customer's name.
     */
    public void setName(String n) {
        this.name = n;
    }

    /**
     * Get the customer's surname.
     * @return The customer's surname.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Set the customer's surname.
     * @param s The customer's surname.
     */
    public void setSurname(String s) {
        this.surname = s;
    }

    /**
     * Get the customer's email.
     * @return The customer's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the customer's email.
     * @param e The customer's email.
     */
    public void setEmail(String e) {
        this.email = e;
    }

    /**
     * Get the customer's telephone number.
     * @return The customer's telephone number.
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Set the customer's telephone number.
     * @param t The customer's telephone number.
     */
    public void setTelephone(String t) {
        this.telephone = t;
    }

    /**
     * Check if the customer is eligible for IPO.
     * @return True if the customer is eligible, false otherwise.
     */
    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    /**
     * Get the list of applications made by the customer.
     * @return The list of applications.
     */
    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Create a new IPO application.
     * @param company The target company.
     * @param shares The number of shares.
     * @param amount The amount of money.
     * @param doc The allowance document.
     * @return True if the application is successful, false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(company.getName())) {
                return false;
            }
        }
        applications.add(new Application(this, company, shares, amount, doc));
        return true;
    }

    /**
     * Get the count of all applications (both approved and rejected).
     * @return The total count of applications.
     */
    public int getApplicationCount() {
        return applications.size();
    }

    /**
     * Get the total amount of all approved applications.
     * @return The total approved amount.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancel a pending application.
     * @param companyName The name of the company.
     * @return True if the cancellation is successful, false otherwise.
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                app.setStatus(ApplicationStatus.PENDING);
                return true;
            }
        }
        return false;
    }
}

class Company {
    private String id = UUID.randomUUID().toString();
    private String name;
    private String email;

    /**
     * Get the unique identifier of the company.
     * @return The company's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the company's name.
     * @return The company's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the company's name.
     * @param n The company's name.
     */
    public void setName(String n) {
        this.name = n;
    }

    /**
     * Get the company's email.
     * @return The company's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the company's email.
     * @param e The company's email.
     */
    public void setEmail(String e) {
        this.email = e;
    }
}

class Document {
    // Placeholder for document
}

class Email {
    private String receiver;
    private String content;

    /**
     * Get the receiver of the email.
     * @return The receiver's email.
     */
    public String getReceiver() {
        return receiver;
    }

    /**
     * Set the receiver of the email.
     * @param r The receiver's email.
     */
    public void setReceiver(String r) {
        this.receiver = r;
    }

    /**
     * Get the content of the email.
     * @return The content of the email.
     */
    public String getContent() {
        return content;
    }

    /**
     * Set the content of the email.
     * @param c The content of the email.
     */
    public void setContent(String c) {
        this.content = c;
    }
}

class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status = ApplicationStatus.PENDING;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails = new ArrayList<>();

    /**
     * Get the number of shares.
     * @return The number of shares.
     */
    public int getShare() {
        return share;
    }

    /**
     * Set the number of shares.
     * @param s The number of shares.
     */
    public void setShare(int s) {
        this.share = s;
    }

    /**
     * Get the amount of money.
     * @return The amount of money.
     */
    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    /**
     * Set the amount of money.
     * @param a The amount of money.
     */
    public void setAmountOfMoney(double a) {
        this.amountOfMoney = a;
    }

    /**
     * Get the application status.
     * @return The application status.
     */
    public ApplicationStatus getStatus() {
        return status;
    }

    /**
     * Set the application status.
     * @param st The application status.
     */
    public void setStatus(ApplicationStatus st) {
        this.status = st;
    }

    /**
     * Get the customer associated with the application.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Get the company associated with the application.
     * @return The company.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Initialize the application with customer and company.
     * @param customer The customer making the application.
     * @param company The target company.
     * @param shares The number of shares.
     * @param amount The amount of money.
     * @param allowance The allowance document.
     */
    public Application(Customer customer, Company company, int shares, double amount, Document allowance) {
        this.customer = customer;
        this.company = company;
        this.share = shares;
        this.amountOfMoney = amount;
        this.allowance = allowance;
        customer.getApplications().add(this);
    }

    /**
     * Approve the application and send emails.
     * @return True if the application is approved, false otherwise.
     */
    public boolean approve() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.APPROVAL;
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false;
    }

    /**
     * Reject the application and send a rejection email.
     * @return True if the application is rejected, false otherwise.
     */
    public boolean reject() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED;
            sendRejectionEmail();
            return true;
        }
        return false;
    }

    /**
     * Cancel the application (though it doesn't make sense in this context).
     * @return True if the cancellation is successful, false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.PENDING;
            return true;
        }
        return false;
    }

    /**
     * Send emails to both the customer and the company.
     */
    public void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() +
                ", your application for " + company.getName() + " has been approved. " +
                "You have purchased " + share + " shares for " + amountOfMoney + " amount.");
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent("Dear " + company.getName() + ", " + customer.getName() + " " +
                customer.getSurname() + " has applied for your company. " +
                "They have purchased " + share + " shares for " + amountOfMoney + " amount.");
        emails.add(companyEmail);
    }

    /**
     * Send a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() +
                ", your application for " + company.getName() + " has been rejected.");
        emails.add(rejectionEmail);
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:28:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
