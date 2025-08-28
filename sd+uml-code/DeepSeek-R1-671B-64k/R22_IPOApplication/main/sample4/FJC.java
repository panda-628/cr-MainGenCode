import java.util.ArrayList;
import java.util.Iterator;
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
    public void setCanApplyForIPO(boolean canApply) { this.canApplyForIPO = canApply; }

    public List<Application> getApplications() { return applications; }

    /**
     * Creates an IPO application after validating eligibility and constraints.
     * @param company Target company for the IPO
     * @param shares Number of shares to purchase (must be positive)
     * @param amount Total monetary amount (must be positive)
     * @param doc Legal documentation reference
     * @return true if application created successfully, false otherwise
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (shares <= 0 || amount <= 0 || doc == null || !canApplyForIPO) return false;
        
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return false;
            }
        }
        
        Application newApp = new Application();
        newApp.setCompany(company);
        newApp.setShare(shares);
        newApp.setAmountOfMoney(amount);
        newApp.setAllowance(doc);
        newApp.setStatus(ApplicationStatus.PENDING);
        newApp.setCustomer(this);
        applications.add(newApp);
        return true;
    }

    /**
     * Retrieves count of processed (approved/rejected) applications.
     * @return Number of applications with final status
     */
    public int getApplicationCount() {
        return (int) applications.stream()
            .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL || 
                          app.getStatus() == ApplicationStatus.REJECTED)
            .count();
    }

    /**
     * Calculates total approved investment amount.
     * @return Sum of approved application amounts
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
            .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
            .mapToDouble(Application::getAmountOfMoney)
            .sum();
    }

    /**
     * Attempts to cancel a pending application for specified company.
     * @param companyName Name of company to cancel application for
     * @return true if cancellation successful, false otherwise
     */
    public boolean cancelApplication(String companyName) {
        Iterator<Application> iterator = applications.iterator();
        while (iterator.hasNext()) {
            Application app = iterator.next();
            if (app.getCompany().getName().equals(companyName) && 
                app.getStatus() == ApplicationStatus.PENDING) {
                iterator.remove();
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
     * Approves the application if eligibility criteria are met.
     * @return true if approval successful, false otherwise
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
     * Rejects the application and notifies customer.
     * @return true if rejection successful, false otherwise
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) return false;
        
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    private void sendEmailsToCustomerAndCompany() {
        String content = String.format(
            "Customer %s %s (Email: %s, Tel: %s) purchased %d %s shares for %.2f",
            customer.getName(), customer.getSurname(), customer.getEmail(),
            customer.getTelephone(), share, company.getName(), amountOfMoney
        );
        
        emails.add(createEmail(customer.getEmail(), content));
        emails.add(createEmail(company.getEmail(), content));
    }

    private void sendRejectionEmail() {
        String content = String.format(
            "Dear %s %s, your %s share application for %d shares (%.2f) was rejected",
            customer.getName(), customer.getSurname(),
            company.getName(), share, amountOfMoney
        );
        emails.add(createEmail(customer.getEmail(), content));
    }

    private Email createEmail(String receiver, String content) {
        Email email = new Email();
        email.setReceiver(receiver);
        email.setContent(content);
        return email;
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
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Company)) return false;
        return this.name.equals(((Company)obj).name);
    }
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
    // Legal allowance document placeholder
}
/*=== COMPILE LOG ===
2025-06-27 14:32:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
