import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO = true;
    private List<Application> applications = new ArrayList<>();

    /**
     * Get customer's name
     * @return customer's name
     */
    public String getName() {
        return name;
    }

    /**
     * Set customer's name
     * @param name customer's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get customer's surname
     * @return customer's surname
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Set customer's surname
     * @param surname customer's surname
     */
    public void setSurname(String surname) {
        this.surname = surname;
    }

    /**
     * Get customer's email
     * @return customer's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set customer's email
     * @param email customer's email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get customer's telephone number
     * @return customer's telephone number
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Set customer's telephone number
     * @param telephone customer's telephone number
     */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    /**
     * Check if the customer is eligible for IPO
     * @return true if the customer can apply for IPO, false otherwise
     */
    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    /**
     * Get list of all applications
     * @return list of applications
     */
    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Create a new IPO application
     * @param company target company
     * @param shares number of shares
     * @param amount amount of money
     * @param doc legal allowance documentation
     * @return true if application is successful, false otherwise
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || applications.stream().anyMatch(app -> app.getCompany().equals(company))) {
            return false;
        }
        Application application = new Application();
        application.setShare(shares);
        application.setAmountOfMoney(amount);
        application.setStatus(ApplicationStatus.PENDING);
        application.setCustomer(this);
        application.setCompany(company);
        application.setAllowance(doc);
        applications.add(application);
        return true;
    }

    /**
     * Get count of all applications
     * @return count of applications
     */
    public int getApplicationCount() {
        return applications.size();
    }

    /**
     * Get total amount of approved applications
     * @return total amount of approved applications
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancel a pending application
     * @param companyName name of the company
     * @return true if cancellation is successful, false otherwise
     */
    public boolean cancelApplication(String companyName) {
        for (Application application : applications) {
            if (application.getCompany().getName().equals(companyName)
                    && application.getStatus() == ApplicationStatus.PENDING) {
                applications.remove(application);
                return true;
            }
        }
        return false;
    }
}

 class Company {
    private String id;
    private String name;
    private String email;

    /**
     * Get company's ID
     * @return company's ID
     */
    public String getId() {
        return id;
    }

    /**
     * Set company's ID
     * @param id company's ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get company's name
     * @return company's name
     */
    public String getName() {
        return name;
    }

    /**
     * Set company's name
     * @param name company's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get company's email
     * @return company's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set company's email
     * @param email company's email
     */
    public void setEmail(String email) {
        this.email = email;
    }
}

 class Document {
    // No methods needed as it's a simple POJO
}

 class Email {
    private String receiver;
    private String content;

    /**
     * Get receiver of the email
     * @return receiver of the email
     */
    public String getReceiver() {
        return receiver;
    }

    /**
     * Set receiver of the email
     * @param receiver receiver of the email
     */
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    /**
     * Get content of the email
     * @return content of the email
     */
    public String getContent() {
        return content;
    }

    /**
     * Set content of the email
     * @param content content of the email
     */
    public void setContent(String content) {
        this.content = content;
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
     * Get number of shares
     * @return number of shares
     */
    public int getShare() {
        return share;
    }

    /**
     * Set number of shares
     * @param share number of shares
     */
    public void setShare(int share) {
        this.share = share;
    }

    /**
     * Get amount of money
     * @return amount of money
     */
    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    /**
     * Set amount of money
     * @param amountOfMoney amount of money
     */
    public void setAmountOfMoney(double amountOfMoney) {
        this.amountOfMoney = amountOfMoney;
    }

    /**
     * Get application status
     * @return application status
     */
    public ApplicationStatus getStatus() {
        return status;
    }

    /**
     * Set application status
     * @param status application status
     */
    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    /**
     * Get customer
     * @return customer
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Set customer
     * @param customer customer
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Get company
     * @return company
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Set company
     * @param company company
     */
    public void setCompany(Company company) {
        this.company = company;
    }

    /**
     * Get legal allowance documentation
     * @return legal allowance documentation
     */
    public Document getAllowance() {
        return allowance;
    }

    /**
     * Set legal allowance documentation
     * @param allowance legal allowance documentation
     */
    public void setAllowance(Document allowance) {
        this.allowance = allowance;
    }

    /**
     * Get emails
     * @return emails
     */
    public List<Email> getEmails() {
        return emails;
    }

    /**
     * Approve the application
     * @return true if approval is successful, false otherwise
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
     * Reject the application
     * @return true if rejection is successful, false otherwise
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
     * Cancel the application
     * @return true if cancellation is successful, false otherwise
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.PENDING;
            emails.clear();
            return true;
        }
        return false;
    }

    /**
     * Send emails to customer and company
     */
    public void sendEmailsToCustomerAndCompany() {
        // Logic to send emails
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() +
                ", your application for " + company.getName() + " has been approved. " +
                "Number of shares: " + share + ", Amount: " + amountOfMoney);
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent("Dear " + company.getName() +
                ", " + customer.getName() + " " + customer.getSurname() +
                " has applied for your company with " + share + " shares and amount of " + amountOfMoney);
        emails.add(companyEmail);
    }

    /**
     * Send rejection email to customer
     */
    public void sendRejectionEmail() {
        // Logic to send rejection email
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() +
                ", your application for " + company.getName() +
                " has been rejected.");
        emails.add(rejectionEmail);
    }
}

enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED
}
/*=== COMPILE LOG ===
2025-06-28 22:26:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
