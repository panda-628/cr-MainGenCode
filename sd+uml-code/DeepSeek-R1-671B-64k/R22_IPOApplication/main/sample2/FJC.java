import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

enum ApplicationStatus {
    PENDING,
    APPROVAL,
    REJECTED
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

    public void setEmails(List<Email> emails) {
        this.emails = emails;
    }

    /**
     * Approves the application if eligible, sends confirmation emails.
     * @return true if approved successfully
     */
    public boolean approve() {
        if (customer == null || !customer.isEligibleForIPO() || status != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Rejects the application and sends rejection email.
     * @return true if rejected successfully
     */
    public boolean reject() {
        if (status != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.REJECTED;
        sendRejectionEmail();
        return true;
    }

    /**
     * Checks if application can be canceled (pending status).
     * @return true if cancelable
     */
    public boolean cancel() {
        return status == ApplicationStatus.PENDING;
    }

    private void sendEmailsToCustomerAndCompany() {
        Email custEmail = new Email();
        custEmail.setReceiver(customer.getEmail());
        custEmail.setContent(String.format(
            "Name: %s %s%nEmail: %s%nTel: %s%nCompany: %s%nShares: %d%nAmount: %.2f",
            customer.getName(), customer.getSurname(), customer.getEmail(),
            customer.getTelephone(), company.getName(), share, amountOfMoney
        ));
        emails.add(custEmail);

        Email compEmail = new Email();
        compEmail.setReceiver(company.getEmail());
        compEmail.setContent(String.format(
            "Applicant: %s %s%nContact: %s, %s%nShares: %d%nAmount: %.2f",
            customer.getName(), customer.getSurname(), customer.getEmail(),
            customer.getTelephone(), share, amountOfMoney
        ));
        emails.add(compEmail);
    }

    private void sendRejectionEmail() {
        Email email = new Email();
        email.setReceiver(customer.getEmail());
        email.setContent(String.format(
            "Dear %s %s, your %s application was rejected.",
            customer.getName(), customer.getSurname(), company.getName()
        ));
        emails.add(email);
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
     * Creates an IPO application after validation checks.
     * @param company Target company
     * @param shares Positive shares
     * @param amount Positive amount
     * @param doc Non-null document
     * @return true if created
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || amount <= 0 || doc == null) {
            return false;
        }

        for (Application app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                return false;
            }
        }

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
     * Counts approved or rejected applications.
     * @return Application count
     */
    public int getApplicationCount() {
        return (int) applications.stream()
            .filter(a -> a.getStatus() == ApplicationStatus.APPROVAL || 
                         a.getStatus() == ApplicationStatus.REJECTED)
            .count();
    }

    /**
     * Sums approved application amounts.
     * @return Total amount
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
            .filter(a -> a.getStatus() == ApplicationStatus.APPROVAL)
            .mapToDouble(Application::getAmountOfMoney)
            .sum();
    }

    /**
     * Cancels pending application for given company.
     * @param companyName Target company name
     * @return true if canceled
     */
    public boolean cancelApplication(String companyName) {
        Iterator<Application> iter = applications.iterator();
        while (iter.hasNext()) {
            Application app = iter.next();
            if (app.getCompany().getName().equals(companyName) && app.cancel()) {
                iter.remove();
                app.setCustomer(null);
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:32:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
