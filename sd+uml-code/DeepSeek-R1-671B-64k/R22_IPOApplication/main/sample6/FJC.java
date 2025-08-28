import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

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
    private boolean canApplyForIPO;
    private List<Application> applications = new ArrayList<>();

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
     * Creates an IPO application after validating eligibility and document requirements.
     * @param company Target company for the IPO application
     * @param shares Number of shares to purchase (must be positive)
     * @param amount Total monetary amount for the purchase
     * @param doc Legal allowance documentation (must not be null)
     * @return true if application was successfully created, false otherwise
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || doc == null) return false;
        
        boolean hasExistingApproval = applications.stream()
            .anyMatch(a -> a.getCompany().equals(company) && a.getStatus() == ApplicationStatus.APPROVAL);
        if (hasExistingApproval) return false;

        Application app = new Application();
        app.setCustomer(this);
        app.setCompany(company);
        app.setShare(shares);
        app.setAmountOfMoney(amount);
        app.setAllowance(doc);
        app.setStatus(ApplicationStatus.PENDING);
        applications.add(app);
        return true;
    }

    /**
     * Counts all processed applications (approved or rejected).
     * @return Total number of applications with final status
     */
    public int getApplicationCount() {
        return (int) applications.stream()
            .filter(a -> a.getStatus() == ApplicationStatus.APPROVAL || a.getStatus() == ApplicationStatus.REJECTED)
            .count();
    }

    /**
     * Calculates total monetary value of approved applications.
     * @return Sum of amounts from approved applications
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
            .filter(a -> a.getStatus() == ApplicationStatus.APPROVAL)
            .mapToDouble(Application::getAmountOfMoney)
            .sum();
    }

    /**
     * Cancels a pending application for a specific company.
     * @param companyName Name of the company to cancel application for
     * @return true if cancellation was successful, false otherwise
     */
    public boolean cancelApplication(String companyName) {
        Iterator<Application> iterator = applications.iterator();
        while (iterator.hasNext()) {
            Application app = iterator.next();
            if (app.getStatus() == ApplicationStatus.PENDING 
                    && app.getCompany().getName().equals(companyName)) {
                iterator.remove();
                app.setCustomer(null);
                app.setCompany(null);
                return true;
            }
        }
        return false;
    }
}

class Company {
    private String name;
    private String email;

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

class Document {
    // Implementation details omitted as per problem constraints
}

class Email {
    private String receiver;
    private String content;

    public Email(String receiver, String content) {
        this.receiver = receiver;
        this.content = content;
    }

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

class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails = new ArrayList<>();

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

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Document getAllowance() {
        return allowance;
    }

    public void setAllowance(Document allowance) {
        this.allowance = allowance;
    }

    public List<Email> getEmails() {
        return emails;
    }

    /**
     * Approves the application after eligibility verification and sends confirmation emails.
     * @return true if approval succeeded, false if customer is ineligible
     */
    public boolean approve() {
        if (customer == null || !customer.isEligibleForIPO()) return false;
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application and sends rejection notification.
     * @return true if rejection was processed
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) return false;
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    private void sendEmailsToCustomerAndCompany() {
        String custContent = String.format("Customer: %s %s\nEmail: %s\nPhone: %s\nCompany: %s\nShares: %d\nAmount: %.2f",
                customer.getName(), customer.getSurname(), customer.getEmail(),
                customer.getTelephone(), company.getName(), share, amountOfMoney);
        emails.add(new Email(customer.getEmail(), custContent));

        String compContent = String.format("Customer: %s %s\nEmail: %s\nPhone: %s\nShares: %d\nAmount: %.2f",
                customer.getName(), customer.getSurname(), customer.getEmail(),
                customer.getTelephone(), share, amountOfMoney);
        emails.add(new Email(company.getEmail(), compContent));
    }

    private void sendRejectionEmail() {
        String content = String.format("Dear %s %s, Your application to %s has been rejected.",
                customer.getName(), customer.getSurname(), company.getName());
        emails.add(new Email(customer.getEmail(), content));
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:32:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
