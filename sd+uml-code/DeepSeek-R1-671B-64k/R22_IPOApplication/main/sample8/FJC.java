import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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
    private int failedAttempts;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public boolean isEligibleForIPO() { return canApplyForIPO; }
    public void setCanApplyForIPO(boolean canApplyForIPO) { this.canApplyForIPO = canApplyForIPO; }

    public List<Application> getApplications() { return applications; }

    public int getFailedAttempts() { return failedAttempts; }
    public void setFailedAttempts(int failedAttempts) { this.failedAttempts = failedAttempts; }

    /**
     * Creates an IPO application after validating eligibility, parameters, and existing approvals.
     * @param company Target company for IPO application
     * @param shares Number of shares to purchase (>0)
     * @param amount Investment amount (>0)
     * @param doc Legal documentation reference
     * @return true if application created successfully
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (shares <= 0 || amount <= 0 || doc == null || !canApplyForIPO) return false;
        
        boolean hasApproval = applications.stream()
            .anyMatch(a -> a.getCompany().equals(company) && a.getStatus() == ApplicationStatus.APPROVAL);
        if (hasApproval) return false;

        Application app = new Application();
        app.setCustomer(this);
        app.setCompany(company);
        app.setShare(shares);
        app.setAmountOfMoney(amount);
        app.setAllowance(doc);
        app.setStatus(ApplicationStatus.PENDING);
        return true;
    }

    /**
     * Retrieves count of finalized applications (approved or rejected)
     * @return Total count of non-pending applications
     */
    public int getApplicationCount() {
        return (int) applications.stream()
            .filter(a -> a.getStatus() == ApplicationStatus.APPROVAL || 
                         a.getStatus() == ApplicationStatus.REJECTED)
            .count();
    }

    /**
     * Calculates total approved investment amount
     * @return Sum of approved application amounts
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
            .filter(a -> a.getStatus() == ApplicationStatus.APPROVAL)
            .mapToDouble(Application::getAmountOfMoney)
            .sum();
    }

    /**
     * Cancels pending applications for specified company
     * @param companyName Company to cancel applications for
     * @return true if any cancellations occurred
     */
    public boolean cancelApplication(String companyName) {
        List<Application> pendingApps = applications.stream()
            .filter(a -> a.getStatus() == ApplicationStatus.PENDING && 
                       a.getCompany().getName().equals(companyName))
            .collect(Collectors.toList());
        
        pendingApps.forEach(Application::cancel);
        return !pendingApps.isEmpty();
    }
}

class Company {
    private String name;
    private String email;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Company)) return false;
        return Objects.equals(name, ((Company) o).name);
    }

    @Override
    public int hashCode() { return Objects.hash(name); }
}

class Document {}

class Email {
    private String receiver;
    private String content;

    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}

class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails = new ArrayList<>();

    public int getShare() { return share; }
    public void setShare(int share) { this.share = share; }

    public double getAmountOfMoney() { return amountOfMoney; }
    public void setAmountOfMoney(double amountOfMoney) { this.amountOfMoney = amountOfMoney; }

    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) {
        if (this.customer == customer) return;
        if (this.customer != null) this.customer.getApplications().remove(this);
        this.customer = customer;
        if (customer != null && !customer.getApplications().contains(this)) 
            customer.getApplications().add(this);
    }

    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }

    public Document getAllowance() { return allowance; }
    public void setAllowance(Document allowance) { this.allowance = allowance; }

    /**
     * Approves application if eligible and sends confirmation emails
     * @return true if approval successful
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING || 
            customer == null || 
            !customer.isEligibleForIPO()) return false;
        
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects application and sends rejection notice
     * @return true if rejection successful
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) return false;
        
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        
        if (customer != null) {
            customer.setFailedAttempts(customer.getFailedAttempts() + 1);
            if (customer.getFailedAttempts() >= 3) 
                customer.setCanApplyForIPO(false);
        }
        return true;
    }

    /**
     * Cancels pending application and removes associations
     * @return true if cancellation successful
     */
    public boolean cancel() {
        if (status != ApplicationStatus.PENDING) return false;
        setCustomer(null);
        return true;
    }

    private void sendEmailsToCustomerAndCompany() {
        if (customer == null || company == null) return;

        Email custEmail = new Email();
        custEmail.setReceiver(customer.getEmail());
        custEmail.setContent(String.format(
            "Customer: %s %s%nEmail: %s%nTelephone: %s%nCompany: %s%nShares: %d%nAmount: %.2f",
            customer.getName(), customer.getSurname(), customer.getEmail(),
            customer.getTelephone(), company.getName(), share, amountOfMoney));
        
        Email compEmail = new Email();
        compEmail.setReceiver(company.getEmail());
        compEmail.setContent(String.format(
            "Customer: %s %s%nShares: %d%nAmount: %.2f",
            customer.getName(), customer.getSurname(), share, amountOfMoney));
        
        emails.add(custEmail);
        emails.add(compEmail);
    }

    private void sendRejectionEmail() {
        if (customer == null || company == null) return;
        
        Email email = new Email();
        email.setReceiver(customer.getEmail());
        email.setContent(String.format(
            "Rejected application for %s%nShares: %d%nAmount: %.2f",
            company.getName(), share, amountOfMoney));
        
        emails.add(email);
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:32:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
