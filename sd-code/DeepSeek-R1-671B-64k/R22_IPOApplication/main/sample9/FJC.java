import java.util.ArrayList;
import java.util.List;

enum ApplicationStatus {
    PENDING, APPROVED, REJECTED, CANCELLED
}

class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean retail;
    private boolean restricted;
    private List<IPOApplication> applications = new ArrayList<>();

public Customer() {
    }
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

    public boolean isRetail() {
        return retail;
    }

    public void setRetail(boolean retail) {
        this.retail = retail;
    }

    public boolean isRestricted() {
        return restricted;
    }

    public void setRestricted(boolean restricted) {
        this.restricted = restricted;
    }

    public List<IPOApplication> getApplications() {
        return applications;
    }

    public void setApplications(List<IPOApplication> applications) {
        this.applications = applications;
    }

    /**
     * Checks if the customer is eligible for IPO applications.
     * Eligibility requires the customer to be retail and not restricted.
     *
     * @return true if eligible, false otherwise.
     */
    public boolean isEligible() {
        return retail && !restricted;
    }
}

class Company {
    private String name;
    private String email;

public Company() {
    }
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

class IPOApplication {
    private int id;
    private Customer customer;
    private Company company;
    private int numberOfShares;
    private double amount;
    private String document;
    private ApplicationStatus status;
    private String customerName;
    private String customerSurname;
    private String customerEmail;
    private String customerTelephone;
    private String companyEmail;

public IPOApplication() {
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public int getNumberOfShares() {
        return numberOfShares;
    }

    public void setNumberOfShares(int numberOfShares) {
        this.numberOfShares = numberOfShares;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerSurname() {
        return customerSurname;
    }

    public void setCustomerSurname(String customerSurname) {
        this.customerSurname = customerSurname;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerTelephone() {
        return customerTelephone;
    }

    public void setCustomerTelephone(String customerTelephone) {
        this.customerTelephone = customerTelephone;
    }

    public String getCompanyEmail() {
        return companyEmail;
    }

    public void setCompanyEmail(String companyEmail) {
        this.companyEmail = companyEmail;
    }
}

interface EmailService {
    /**
     * Sends an email with the specified content.
     *
     * @param to      Recipient email address.
     * @param subject Email subject.
     * @param body    Email body content.
     * @return true if the email was sent successfully, false otherwise.
     */
    boolean sendEmail(String to, String subject, String body);
}

 class Bank {
    private List<IPOApplication> applications = new ArrayList<>();
    private int nextApplicationId = 1;
    private EmailService emailService;

public Bank() {
    }
    public Bank(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Creates a new IPO application for a retail customer.
     * Validates eligibility, ensures no duplicate approved applications for the same company,
     * and checks for valid shares (>0) and non-null document.
     *
     * @param customer        The customer applying for the IPO.
     * @param company         The company for which the IPO is applied.
     * @param numberOfShares  Number of shares to purchase (must be >0).
     * @param amount          The total amount paid for the shares.
     * @param document        Legal allowance document (non-null).
     * @return true if the application was created successfully, false otherwise.
     * @throws IllegalArgumentException if numberOfShares <= 0 or document is null.
     */
    public boolean createIPOApplication(Customer customer, Company company, int numberOfShares, double amount, String document) {
        if (numberOfShares <= 0) {
            throw new IllegalArgumentException("Number of shares must be greater than zero.");
        }
        if (document == null) {
            throw new IllegalArgumentException("Document must not be null.");
        }

        if (!customer.isEligible()) {
            return false;
        }

        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVED) {
                return false;
            }
        }

        IPOApplication newApp = new IPOApplication();
        newApp.setId(nextApplicationId++);
        newApp.setCustomer(customer);
        newApp.setCompany(company);
        newApp.setNumberOfShares(numberOfShares);
        newApp.setAmount(amount);
        newApp.setDocument(document);
        newApp.setStatus(ApplicationStatus.PENDING);
        newApp.setCustomerName(customer.getName());
        newApp.setCustomerSurname(customer.getSurname());
        newApp.setCustomerEmail(customer.getEmail());
        newApp.setCustomerTelephone(customer.getTelephone());
        newApp.setCompanyEmail(company.getEmail());

        customer.getApplications().add(newApp);
        applications.add(newApp);
        return true;
    }

    /**
     * Approves or rejects an IPO application.
     * For approvals, verifies customer eligibility and sends confirmation emails to the customer and company.
     * For rejections, sends a rejection email to the customer.
     *
     * @param application The application to approve or reject.
     * @param approved    true to approve, false to reject.
     * @return true if the operation succeeded, false otherwise.
     */
    public boolean approveOrRejectApplication(IPOApplication application, boolean approved) {
        if (application.getStatus() != ApplicationStatus.PENDING) {
            return false;
        }

        if (approved) {
            if (!application.getCustomer().isEligible()) {
                return false;
            }
            application.setStatus(ApplicationStatus.APPROVED);

            String customerSubject = "IPO Application Approved";
            String companySubject = "New IPO Application Approved";
            String body = String.format(
                "Customer Name: %s %s\nEmail: %s\nTelephone: %s\nCompany: %s\nShares: %d\nAmount: %.2f",
                application.getCustomerName(), application.getCustomerSurname(),
                application.getCustomerEmail(), application.getCustomerTelephone(),
                application.getCompany().getName(), application.getNumberOfShares(), application.getAmount()
            );

            boolean customerEmailSent = emailService.sendEmail(application.getCustomerEmail(), customerSubject, body);
            boolean companyEmailSent = emailService.sendEmail(application.getCompanyEmail(), companySubject, body);
            
            return customerEmailSent && companyEmailSent;
        } else {
            application.setStatus(ApplicationStatus.REJECTED);
            String subject = "IPO Application Rejected";
            String body = String.format(
                "Dear %s %s, your IPO application for %s has been rejected.",
                application.getCustomerName(), application.getCustomerSurname(),
                application.getCompany().getName()
            );
            return emailService.sendEmail(application.getCustomerEmail(), subject, body);
        }
    }

    /**
     * Retrieves the count of approved or rejected IPO applications for a customer.
     * Pending or cancelled applications are excluded.
     *
     * @param customer The customer to query.
     * @return Total count of approved or rejected applications.
     */
    public int retrieveApplicationCountSummary(Customer customer) {
        int count = 0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus() == ApplicationStatus.APPROVED || app.getStatus() == ApplicationStatus.REJECTED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total amount from all approved IPO applications for a customer.
     *
     * @param customer The customer to query.
     * @return Sum of approved application amounts.
     */
    public double queryTotalApprovedAmount(Customer customer) {
        double total = 0.0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                total += app.getAmount();
            }
        }
        return total;
    }

    /**
     * Cancels a pending IPO application for a specific company.
     *
     * @param customer    The customer cancelling the application.
     * @param companyName The company name associated with the application.
     * @return true if cancellation succeeded, false otherwise.
     */
    public boolean cancelPendingApplication(Customer customer, String companyName) {
        for (IPOApplication app : customer.getApplications()) {
            if (app.getStatus() == ApplicationStatus.PENDING && 
                app.getCompany().getName().equals(companyName)) {
                app.setStatus(ApplicationStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:49:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
