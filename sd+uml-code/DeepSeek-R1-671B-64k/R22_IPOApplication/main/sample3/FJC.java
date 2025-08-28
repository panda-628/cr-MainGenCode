import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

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
     * Creates an IPO application after validating eligibility, document validity, and no existing approved applications for the same company.
     * @param company Target company for the IPO
     * @param shares Number of shares to purchase (must be positive)
     * @param amount Total monetary amount for the shares
     * @param doc Legal allowance documentation
     * @return true if application created successfully, false otherwise
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (shares <= 0 || doc == null || !isEligibleForIPO()) return false;
        
        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return false;
            }
        }
        
        applications.add(new Application(shares, amount, this, company, doc));
        return true;
    }

    /**
     * Retrieves count of processed applications (approved or rejected)
     * @return Number of non-pending applications
     */
    public int getApplicationCount() {
        int count = 0;
        for (Application app : applications) {
            if (app.getStatus() != ApplicationStatus.PENDING) count++;
        }
        return count;
    }

    /**
     * Calculates total approved investment amount across all applications
     * @return Sum of amounts from approved applications
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Attempts to cancel a pending application for specified company
     * @param companyName Name of company to cancel application for
     * @return true if cancellation succeeded, false otherwise
     */
    public boolean cancelApplication(String companyName) {
        Iterator<Application> it = applications.iterator();
        while (it.hasNext()) {
            Application app = it.next();
            if (app.getCompany().getName().equals(companyName) && app.cancel()) {
                it.remove();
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
    private final Customer customer;
    private final Company company;
    private Document allowance;
    private List<Email> emails = new ArrayList<>();

    public Application(int share, double amountOfMoney, Customer customer, Company company, Document allowance) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.status = ApplicationStatus.PENDING;
    }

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
     * Approves application if customer remains eligible and application is pending
     * @return true if approval succeeded, false otherwise
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING || !customer.isEligibleForIPO()) return false;
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects application if in pending state
     * @return true if rejection succeeded, false otherwise
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) return false;
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Checks if application can be canceled (pending status)
     * @return true if cancellation is possible
     */
    public boolean cancel() {
        return status == ApplicationStatus.PENDING;
    }

    private void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent(String.format(
            "Approved Application Details:%nName: %s %s%nEmail: %s%nPhone: %s%nCompany: %s%nShares: %d%nAmount: %.2f",
            customer.getName(), customer.getSurname(), customer.getEmail(),
            customer.getTelephone(), company.getName(), share, amountOfMoney
        ));
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent(String.format(
            "New Approved Application:%nCustomer: %s %s%nContact: %s | %s%nShares: %d%nAmount: %.2f",
            customer.getName(), customer.getSurname(), customer.getEmail(),
            customer.getTelephone(), share, amountOfMoney
        ));
        emails.add(companyEmail);
    }

    private void sendRejectionEmail() {
        Email email = new Email();
        email.setReceiver(customer.getEmail());
        email.setContent(String.format(
            "Application Rejected:%nCompany: %s%nShares: %d%nAmount: %.2f%nContact support for details",
            company.getName(), share, amountOfMoney
        ));
        emails.add(email);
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

class Document {
    // Implementation details omitted as per problem statement
}
/*=== COMPILE LOG ===
2025-06-27 14:31:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
