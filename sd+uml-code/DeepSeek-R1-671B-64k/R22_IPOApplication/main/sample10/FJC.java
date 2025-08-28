import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

enum ApplicationStatus {
    PENDING, APPROVAL, REJECTED
}

class Document {
    // Placeholder for legal allowance documentation
}

class Email {
    private String receiver;
    private String content;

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

    public void setApplications(List<Application> applications) {
        this.applications = applications;
    }

    /**
     * Creates an IPO application after validating eligibility and constraints.
     * @param company Target company for the IPO application
     * @param shares Number of shares to purchase (>0)
     * @param amount Total monetary amount (>0)
     * @param doc Legal allowance document (non-null)
     * @return true if application was created successfully, false otherwise
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || amount <= 0 || doc == null) return false;
        
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return false;
            }
        }
        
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
     * Counts processed applications (approved or rejected)
     * @return Total count of approved/rejected applications
     */
    public int getApplicationCount() {
        return (int) applications.stream()
            .filter(a -> a.getStatus() == ApplicationStatus.APPROVAL || 
                         a.getStatus() == ApplicationStatus.REJECTED)
            .count();
    }

    /**
     * Calculates total approved IPO purchase amount
     * @return Sum of approved application amounts
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
            .filter(a -> a.getStatus() == ApplicationStatus.APPROVAL)
            .mapToDouble(Application::getAmountOfMoney)
            .sum();
    }

    /**
     * Cancels a pending application for specified company
     * @param companyName Target company name
     * @return true if cancellation succeeded, false otherwise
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
        if (this.customer == customer) return;
        Customer old = this.customer;
        this.customer = customer;
        if (old != null) old.getApplications().remove(this);
        if (customer != null && !customer.getApplications().contains(this)) {
            customer.getApplications().add(this);
        }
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

    public void setEmails(List<Email> emails) {
        this.emails = emails;
    }

    /**
     * Approves application and sends confirmation emails
     * @return true if approval succeeded, false otherwise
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
     * Rejects application and sends rejection email
     * @return true if rejection succeeded, false otherwise
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) return false;
        
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    private void sendEmailsToCustomerAndCompany() {
        if (customer == null || company == null) return;
        
        String custContent = String.format(
            "Name: %s %s\nEmail: %s\nPhone: %s\nCompany: %s\nShares: %d\nAmount: %.2f",
            customer.getName(), customer.getSurname(), customer.getEmail(), 
            customer.getTelephone(), company.getName(), share, amountOfMoney);
        
        Email custEmail = new Email();
        custEmail.setReceiver(customer.getEmail());
        custEmail.setContent("IPO Approved\n" + custContent);
        emails.add(custEmail);

        Email compEmail = new Email();
        compEmail.setReceiver(company.getEmail());
        compEmail.setContent("Customer IPO Approval\n" + custContent);
        emails.add(compEmail);
    }

    private void sendRejectionEmail() {
        if (customer == null || company == null) return;
        
        String content = String.format(
            "IPO Rejected by %s\nName: %s %s\nEmail: %s\nPhone: %s\nShares: %d\nAmount: %.2f",
            company.getName(), customer.getName(), customer.getSurname(),
            customer.getEmail(), customer.getTelephone(), share, amountOfMoney);
        
        Email email = new Email();
        email.setReceiver(customer.getEmail());
        email.setContent(content);
        emails.add(email);
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:32:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
