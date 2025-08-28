import java.util.*;

 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private Map<String, List<IPOApplication>> applications = new HashMap<>();

public Customer() {
    }
    public Customer(String name, String surname, String email, String telephoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
    }

    /**
     * Create an IPO application.
     * @param targetCompany The target company for the IPO application.
     * @param shares The number of shares to purchase.
     * @param amount The amount of money to be paid.
     * @param document The legal allowance documentation.
     * @return true if the application is successful, false otherwise.
     */
    public boolean createIPOApplication(String targetCompany, int shares, double amount, String document) {
        if (!isEligibleToApply(targetCompany)) {
            return false;
        }
        if (applications.containsKey(targetCompany) && !applications.get(targetCompany).isEmpty()) {
            return false;
        }

        IPOApplication application = new IPOApplication(this, targetCompany, shares, amount, document, "pending");
        applications.computeIfAbsent(targetCompany, k -> new ArrayList<>()).add(application);
        return true;
    }

    /**
     * Get the number of IPO applications.
     * @return The total number of IPO applications.
     */
    public int getIPOApplicationCount() {
        return applications.values().stream().flatMap(List::stream).filter(app -> !app.isApproved() && !app.isRejected()).mapToInt(app -> 1).sum();
    }

    /**
     * Query the total approved IPO application amount.
     * @return The sum of all approved application amounts.
     */
    public double getApprovedIPOAmount() {
        return applications.values().stream().flatMap(List::stream).filter(IPOApplication::isApproved).mapToDouble(app -> app.getAmount()).sum();
    }

    /**
     * Cancel a pending application.
     * @param targetCompany The target company for the application to cancel.
     * @return true if the cancellation is successful, false otherwise.
     */
    public boolean cancelPendingApplication(String targetCompany) {
        List<IPOApplication> list = applications.get(targetCompany);
        if (list != null) {
            for (IPOApplication app : list) {
                if (app.getStatus().equals("pending")) {
                    list.remove(app);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Check if the customer is eligible to apply for IPOs.
     * @param targetCompany The target company for the application.
     * @return true if the customer is eligible, false otherwise.
     */
    private boolean isEligibleToApply(String targetCompany) {
        return applications.containsKey(targetCompany) && applications.get(targetCompany).isEmpty();
    }

    // Getters and Setters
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

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }
}

 class IPOApplication {
    private Customer customer;
    private String targetCompany;
    private int shares;
    private double amount;
    private String document;
    private String status;

public IPOApplication() {
    }
    public IPOApplication(Customer customer, String targetCompany, int shares, double amount, String document, String status) {
        this.customer = customer;
        this.targetCompany = targetCompany;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = status;
    }

    /**
     * Approve an application and send emails.
     * @param emailService The email service to send emails.
     * @return true if the approval is successful, false otherwise.
     */
    public boolean approve(EmailService emailService) {
        if (status.equals("pending")) {
            status = "approved";
            emailService.sendInformationEmailToCustomer(customer.getName(), customer.getSurname(), customer.getEmail(), customer.getTelephoneNumber(), targetCompany, shares, amount);
            emailService.sendInformationEmailToCompany(targetCompany, customer.getName(), customer.getSurname(), customer.getEmail(), customer.getTelephoneNumber(), shares, amount);
            return true;
        }
        return false;
    }

    /**
     * Reject an application and send a rejection notice.
     * @param emailService The email service to send emails.
     * @return true if the rejection is successful, false otherwise.
     */
    public boolean reject(EmailService emailService) {
        if (status.equals("pending")) {
            status = "rejected";
            emailService.sendRejectionNotice(customer.getName(), customer.getSurname(), customer.getEmail(), customer.getTelephoneNumber(), targetCompany);
            return true;
        }
        return false;
    }

    /**
     * Check if the application is approved.
     * @return true if the application is approved, false otherwise.
     */
    public boolean isApproved() {
        return status.equals("approved");
    }

    /**
     * Check if the application is rejected.
     * @return true if the application is rejected, false otherwise.
     */
    public boolean isRejected() {
        return status.equals("rejected");
    }

    // Getters and Setters
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getTargetCompany() {
        return targetCompany;
    }

    public void setTargetCompany(String targetCompany) {
        this.targetCompany = targetCompany;
    }

    public int getShares() {
        return shares;
    }

    public void setShares(int shares) {
        this.shares = shares;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

 class EmailService {
    /**
     * Send an information email to the customer.
     * @param name The customer's name.
     * @param surname The customer's surname.
     * @param email The customer's email address.
     * @param telephoneNumber The customer's telephone number.
     * @param targetCompany The target company for the application.
     * @param shares The number of shares to purchase.
     * @param amount The amount of money to be paid.
     */
public EmailService() {
    }
    public void sendInformationEmailToCustomer(String name, String surname, String email, String telephoneNumber, String targetCompany, int shares, double amount) {
        // Implementation to send email to customer
    }

    /**
     * Send an information email to the company.
     * @param targetCompany The target company for the application.
     * @param name The customer's name.
     * @param surname The customer's surname.
     * @param email The customer's email address.
     * @param telephoneNumber The customer's telephone number.
     * @param shares The number of shares to purchase.
     * @param amount The amount of money to be paid.
     */
    public void sendInformationEmailToCompany(String targetCompany, String name, String surname, String email, String telephoneNumber, int shares, double amount) {
        // Implementation to send email to company
    }

    /**
     * Send a rejection notice to the customer.
     * @param name The customer's name.
     * @param surname The customer's surname.
     * @param email The customer's email address.
     * @param telephoneNumber The customer's telephone number.
     * @param targetCompany The target company for the application.
     */
    public void sendRejectionNotice(String name, String surname, String email, String telephoneNumber, String targetCompany) {
        // Implementation to send rejection notice
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:25:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
