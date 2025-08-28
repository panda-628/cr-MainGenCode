import java.util.ArrayList;
import java.util.List;

enum ApplicationStatus {
    PENDING, APPROVAL, REJECTED
}

class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO;
    private List<Application> applications = new ArrayList<>();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public boolean isEligibleForIPO() { return canApplyForIPO; }
    public void setEligibleForIPO(boolean canApplyForIPO) { this.canApplyForIPO = canApplyForIPO; }
    public List<Application> getApplications() { return applications; }

    /**
     * Creates a new IPO application after validating eligibility and existing approvals.
     * @param company Target company for the IPO
     * @param shares Number of shares (>0)
     * @param amount Investment amount (>0)
     * @param doc Legal allowance document
     * @return true if application created successfully
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || amount <= 0 || doc == null) return false;
        
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) return false;
        }
        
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
     * Retrieves count of reviewed applications (APPROVAL/REJECTED)
     * @return Number of non-pending applications
     */
    public int getApplicationCount() {
        return (int) applications.stream()
            .filter(a -> a.getStatus() != ApplicationStatus.PENDING)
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
     * @param companyName Target company name
     * @return true if any cancellation occurred
     */
    public boolean cancelApplication(String companyName) {
        List<Application> toRemove = new ArrayList<>();
        for (Application app : applications) {
            if (app.getStatus() == ApplicationStatus.PENDING && 
                app.getCompany().getName().equals(companyName)) {
                toRemove.add(app);
            }
        }
        return applications.removeAll(toRemove);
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

    public int getShare() { return share; }
    public void setShare(int share) { this.share = share; }
    public double getAmountOfMoney() { return amountOfMoney; }
    public void setAmountOfMoney(double amountOfMoney) { this.amountOfMoney = amountOfMoney; }
    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public Document getAllowance() { return allowance; }
    public void setAllowance(Document allowance) { this.allowance = allowance; }
    public List<Email> getEmails() { return emails; }

    /**
     * Approves application if valid and eligible
     * @return true if approval succeeded
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING || !customer.isEligibleForIPO()) return false;
        
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects application and notifies customer
     * @return true if rejection succeeded
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) return false;
        
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    private void sendEmailsToCustomerAndCompany() {
        Email custEmail = new Email();
        custEmail.setReceiver(customer.getEmail());
        custEmail.setContent(String.format(
            "Name: %s %s%nEmail: %s%nPhone: %s%nCompany: %s%nShares: %d%nAmount: %.2f",
            customer.getName(), customer.getSurname(), customer.getEmail(),
            customer.getTelephone(), company.getName(), share, amountOfMoney));
        emails.add(custEmail);

        Email compEmail = new Email();
        compEmail.setReceiver(company.getEmail());
        compEmail.setContent(custEmail.getContent());
        emails.add(compEmail);
    }

    private void sendRejectionEmail() {
        Email email = new Email();
        email.setReceiver(customer.getEmail());
        email.setContent(String.format(
            "Dear %s %s,%nYour application to %s has been rejected.",
            customer.getName(), customer.getSurname(), company.getName()));
        emails.add(email);
    }
}

class Company {
    private String name;
    private String email;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

class Email {
    private String receiver;
    private String content;

    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}

class Document {
    // Implementation details omitted
}
/*=== COMPILE LOG ===
2025-06-27 14:31:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
