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

    /**
     * Creates a new IPO application after validating eligibility and existing approvals.
     * @param company Target company for the application
     * @param shares Number of shares (must be >0)
     * @param amount Amount of money to invest
     * @param doc Legal allowance documentation (non-null)
     * @return true if application was created successfully
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!isEligibleForIPO() || shares <= 0 || doc == null) return false;
        
        boolean hasApproved = applications.stream()
            .anyMatch(app -> app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL);
        if (hasApproved) return false;

        Application app = new Application();
        app.setCompany(company);
        app.setShare(shares);
        app.setAmountOfMoney(amount);
        app.setAllowance(doc);
        app.setStatus(ApplicationStatus.PENDING);
        app.setCustomer(this);
        applications.add(app);
        return true;
    }

    /**
     * Counts processed applications (approved or rejected)
     * @return Total count of non-pending applications
     */
    public int getApplicationCount() {
        return (int) applications.stream()
            .filter(app -> app.getStatus() != ApplicationStatus.PENDING)
            .count();
    }

    /**
     * Calculates total approved investment amount
     * @return Sum of approved application amounts
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
            .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
            .mapToDouble(Application::getAmountOfMoney)
            .sum();
    }

    /**
     * Cancels pending application for specified company
     * @param companyName Target company name
     * @return true if cancellation succeeded
     */
    public boolean cancelApplication(String companyName) {
        Iterator<Application> iter = applications.iterator();
        while (iter.hasNext()) {
            Application app = iter.next();
            if (app.getStatus() == ApplicationStatus.PENDING && 
                app.getCompany().getName().equals(companyName)) {
                iter.remove();
                app.setCustomer(null);
                return true;
            }
        }
        return false;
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

class Document {
    // Document content implementation would be domain-specific
}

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
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public Document getAllowance() { return allowance; }
    public void setAllowance(Document allowance) { this.allowance = allowance; }
    public List<Email> getEmails() { return emails; }

    private String createEmailContent() {
        return String.format("Name: %s %s\nEmail: %s\nPhone: %s\nCompany: %s\nShares: %d\nAmount: %.2f",
            customer.getName(), customer.getSurname(),
            customer.getEmail(), customer.getTelephone(),
            company.getName(), share, amountOfMoney);
    }

    /**
     * Approves application if customer remains eligible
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
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent("Application rejected for " + company.getName());
        emails.add(rejectionEmail);
        return true;
    }

    private void sendEmailsToCustomerAndCompany() {
        Email custEmail = new Email();
        custEmail.setReceiver(customer.getEmail());
        custEmail.setContent("Application approved\n" + createEmailContent());
        
        Email compEmail = new Email();
        compEmail.setReceiver(company.getEmail());
        compEmail.setContent("New investor\n" + createEmailContent());
        
        emails.add(custEmail);
        emails.add(compEmail);
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:32:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
