import java.util.*;

/**
 * Represents a customer.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private List<Application> applications;

public Customer() {
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String telephoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
        this.applications = new ArrayList<>();
    }

    // Getter and Setter methods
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

    public List<Application> getApplications() {
        return applications;
    }

    public void setApplications(List<Application> applications) {
        this.applications = applications;
    }

    /**
     * Adds an application to the customer's list of applications.
     * @param application The application to add.
     */
    public void addApplication(Application application) {
        this.applications.add(application);
    }

    /**
     * Removes an application from the customer's list of applications.
     * @param application The application to remove.
     */
    public void removeApplication(Application application) {
        this.applications.remove(application);
    }
}

/**
 * Represents an IPO application.
 */
 class Application {
    private String targetCompany;
    private int numberOfShares;
    private double amountOfMoney;
    private String document;
    private String status;

public Application() {
        this.status = "pending";
    }
    public Application(String targetCompany, int numberOfShares, double amountOfMoney, String document) {
        this.targetCompany = targetCompany;
        this.numberOfShares = numberOfShares;
        this.amountOfMoney = amountOfMoney;
        this.document = document;
        this.status = "pending";
    }

    // Getter and Setter methods
    public String getTargetCompany() {
        return targetCompany;
    }

    public void setTargetCompany(String targetCompany) {
        this.targetCompany = targetCompany;
    }

    public int getNumberOfShares() {
        return numberOfShares;
    }

    public void setNumberOfShares(int numberOfShares) {
        this.numberOfShares = numberOfShares;
    }

    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    public void setAmountOfMoney(double amountOfMoney) {
        this.amountOfMoney = amountOfMoney;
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

/**
 * Represents the bank that processes IPO applications.
 */
 class Bank {
    private Map<String, Customer> customers;

    public Bank() {
        this.customers = new HashMap<>();
    }

    /**
     * Creates an IPO application for a customer.
     * @param customer The customer making the application.
     * @param targetCompany The target company.
     * @param numberOfShares The number of shares.
     * @param amountOfMoney The amount of money.
     * @param document The uploaded document.
     * @return true if the application is successful, false otherwise.
     */
    public boolean createApplication(Customer customer, String targetCompany, int numberOfShares, double amountOfMoney, String document) {
        if (customer.getApplications().stream().anyMatch(app -> app.getTargetCompany().equals(targetCompany) && app.getStatus().equals("pending"))) {
            return false;
        }
        Application application = new Application(targetCompany, numberOfShares, amountOfMoney, document);
        customer.addApplication(application);
        return true;
    }

    /**
     * Approves an IPO application.
     * @param customer The customer whose application is being approved.
     * @param targetCompany The target company.
     * @return true if the application is approved, false otherwise.
     */
    public boolean approveApplication(Customer customer, String targetCompany) {
        for (Application application : customer.getApplications()) {
            if (application.getTargetCompany().equals(targetCompany) && application.getStatus().equals("pending")) {
                application.setStatus("approved");
                sendEmail(customer, targetCompany, application.getNumberOfShares(), application.getAmountOfMoney());
                sendCompanyEmail(customer, targetCompany, application.getNumberOfShares(), application.getAmountOfMoney());
                return true;
            }
        }
        return false;
    }

    /**
     * Rejects an IPO application.
     * @param customer The customer whose application is being rejected.
     * @param targetCompany The target company.
     * @return true if the application is rejected, false otherwise.
     */
    public boolean rejectApplication(Customer customer, String targetCompany) {
        for (Application application : customer.getApplications()) {
            if (application.getTargetCompany().equals(targetCompany) && application.getStatus().equals("pending")) {
                application.setStatus("rejected");
                sendEmail(customer, targetCompany, 0, 0);
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the number of applications made by a customer.
     * @param customer The customer whose applications are being counted.
     * @return The number of applications made by the customer.
     */
    public int getApplicationCountSummary(Customer customer) {
        return (int) customer.getApplications().stream().filter(app -> app.getStatus().equals("approved") || app.getStatus().equals("rejected")).count();
    }

    /**
     * Queries the total amount of money for approved IPO applications by a customer.
     * @param customer The customer whose approved applications are being summed.
     * @return The total amount of money for approved IPO applications by the customer.
     */
    public double getTotalApprovedIPOApplicationAmount(Customer customer) {
        return customer.getApplications().stream().filter(app -> app.getStatus().equals("approved")).mapToDouble(Application::getAmountOfMoney).sum();
    }

    /**
     * Cancels a pending IPO application.
     * @param customer The customer whose application is being canceled.
     * @param targetCompany The target company.
     * @return true if the application is canceled, false otherwise.
     */
    public boolean cancelPendingApplication(Customer customer, String targetCompany) {
        for (Application application : customer.getApplications()) {
            if (application.getTargetCompany().equals(targetCompany) && application.getStatus().equals("pending")) {
                customer.removeApplication(application);
                return true;
            }
        }
        return false;
    }

    /**
     * Sends an email to the customer.
     * @param customer The customer to receive the email.
     * @param targetCompany The target company.
     * @param numberOfShares The number of shares.
     * @param amountOfMoney The amount of money.
     */
    private void sendEmail(Customer customer, String targetCompany, int numberOfShares, double amountOfMoney) {
        // Implementation for sending email
    }

    /**
     * Sends an email to the company.
     * @param customer The customer making the application.
     * @param targetCompany The target company.
     * @param numberOfShares The number of shares.
     * @param amountOfMoney The amount of money.
     */
    private void sendCompanyEmail(Customer customer, String targetCompany, int numberOfShares, double amountOfMoney) {
        // Implementation for sending email to the company
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:13:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
