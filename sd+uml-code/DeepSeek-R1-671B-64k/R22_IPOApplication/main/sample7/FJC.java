import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

enum ApplicationStatus {
    PENDING, APPROVAL, REJECTED
}

class Document {
    // Placeholder for legal allowance document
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
        if (this.customer != null) {
            this.customer.getApplications().remove(this);
        }
        this.customer = customer;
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
     * Approves the application after verifying customer eligibility and pending status.
     * Generates confirmation emails for customer and company upon successful approval.
     * @return true if approval succeeded, false otherwise
     */
    public boolean approve() {
        if (customer != null && customer.isEligibleForIPO() && status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.APPROVAL;
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false;
    }

    /**
     * Rejects the application if in pending status and sends rejection email.
     * @return true if rejection succeeded, false otherwise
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
     * Cancels pending application and removes it from customer's application list.
     * @return true if cancellation succeeded, false otherwise
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            setCustomer(null);
            return true;
        }
        return false;
    }

    private void sendEmailsToCustomerAndCompany() {
        String customerContent = String.format(
            "Customer Name: %s %s\nEmail: %s\nTelephone: %s\nApplied Company: %s\nShares: %d\nAmount Paid: %.2f",
            customer.getName(), customer.getSurname(), customer.getEmail(), 
            customer.getTelephone(), company.getName(), share, amountOfMoney
        );
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent(customerContent);
        emails.add(customerEmail);

        String companyContent = String.format(
            "Customer Name: %s %s\nEmail: %s\nTelephone: %s\nApplied Company: %s\nShares: %d\nAmount Paid: %.2f",
            customer.getName(), customer.getSurname(), customer.getEmail(),
            customer.getTelephone(), company.getName(), share, amountOfMoney
        );
        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent(companyContent);
        emails.add(companyEmail);
    }

    private void sendRejectionEmail() {
        String content = String.format(
            "Dear %s %s,\nYour application to %s has been rejected.\nDetails:\nShares: %d\nAmount: %.2f",
            customer.getName(), customer.getSurname(), company.getName(), share, amountOfMoney
        );
        Email email = new Email();
        email.setReceiver(customer.getEmail());
        email.setContent(content);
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
     * Creates an IPO application after validating eligibility, parameters, and existing approvals.
     * @param company Target company for application
     * @param shares Number of shares (>0)
     * @param amount Application amount (>0)
     * @param doc Non-null legal document
     * @return true if application created successfully
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO || shares <= 0 || doc == null) {
            return false;
        }

        boolean hasApproved = applications.stream()
            .anyMatch(app -> app.getStatus() == ApplicationStatus.APPROVAL && 
                           app.getCompany().equals(company));
        if (hasApproved) return false;

        Application app = new Application();
        app.setCompany(company);
        app.setShare(shares);
        app.setAmountOfMoney(amount);
        app.setAllowance(doc);
        app.setStatus(ApplicationStatus.PENDING);
        app.setCustomer(this);
        return true;
    }

    /**
     * Retrieves count of processed applications (approved or rejected).
     * @return Number of processed applications
     */
    public int getApplicationCount() {
        return (int) applications.stream()
            .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL || 
                          app.getStatus() == ApplicationStatus.REJECTED)
            .count();
    }

    /**
     * Calculates total approved application amounts.
     * @return Sum of approved application amounts
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
            .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
            .mapToDouble(Application::getAmountOfMoney)
            .sum();
    }

    /**
     * Cancels pending applications for specified company.
     * @param companyName Name of target company
     * @return true if any applications were canceled
     */
    public boolean cancelApplication(String companyName) {
        List<Application> toCancel = applications.stream()
            .filter(app -> app.getStatus() == ApplicationStatus.PENDING && 
                          app.getCompany().getName().equals(companyName))
            .collect(Collectors.toList());
        toCancel.forEach(Application::cancel);
        return !toCancel.isEmpty();
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:32:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
