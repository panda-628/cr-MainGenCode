import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a customer with IPO applications.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private List<Application> applications = new ArrayList<>();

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
     * Creates an IPO application.
     * @param targetCompany The target company for the IPO.
     * @param numberOfShares The number of shares to be purchased.
     * @param amountPaid The amount paid for the shares.
     * @param legalDocument The legal documentation for the application.
     * @return true if the application is created successfully, false otherwise.
     */
    public boolean createIPOApplication(String targetCompany, int numberOfShares, double amountPaid, byte[] legalDocument) {
        if (numberOfShares <= 0 || legalDocument == null) {
            return false;
        }
        Application application = new Application(targetCompany, numberOfShares, amountPaid, legalDocument);
        applications.add(application);
        return true;
    }

    /**
     * Cancels a pending application.
     * @param targetCompany The target company of the application to be canceled.
     * @return true if the application is canceled successfully, false otherwise.
     */
    public boolean cancelPendingApplication(String targetCompany) {
        for (Application app : applications) {
            if (app.getTargetCompany().equals(targetCompany) && app.getStatus() == ApplicationStatus.PENDING) {
                applications.remove(app);
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the count of total applications.
     * @return The count of total applications.
     */
    public int getApplicationCountSummary() {
        return applications.size();
    }

    /**
     * Retrieves the total amount of approved IPOs.
     * @return The total amount of approved IPOs.
     */
    public double getTotalApprovedIPOAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVED)
                .mapToDouble(Application::getAmountPaid)
                .sum();
    }
}

/**
 * Represents an IPO application.
 */
class Application {
    private String targetCompany;
    private int numberOfShares;
    private double amountPaid;
    private byte[] legalDocument;
    private ApplicationStatus status = ApplicationStatus.PENDING;

    public Application(String targetCompany, int numberOfShares, double amountPaid, byte[] legalDocument) {
        this.targetCompany = targetCompany;
        this.numberOfShares = numberOfShares;
        this.amountPaid = amountPaid;
        this.legalDocument = legalDocument;
    }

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

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public byte[] getLegalDocument() {
        return legalDocument;
    }

    public void setLegalDocument(byte[] legalDocument) {
        this.legalDocument = legalDocument;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    /**
     * Approves the application and sends emails.
     */
    public void approveApplication() {
        status = ApplicationStatus.APPROVED;
        // Send emails
        EmailService.sendCustomerInfoEmail(this);
        EmailService.sendCompanyInfoEmail(this);
    }

    /**
     * Rejects the application and sends a rejection email.
     */
    public void rejectApplication() {
        status = ApplicationStatus.REJECTED;
        // Send rejection email
        EmailService.sendCustomerInfoEmail(this);
    }

    /**
     * Returns details of the application.
     * @return A string containing details of the application.
     */
    public String getDetails() {
        return String.format("Target Company: %s, Number of Shares: %d, Amount Paid: %.2f", targetCompany, numberOfShares, amountPaid);
    }
}

/**
 * Represents the status of an IPO application.
 */
enum ApplicationStatus {
    PENDING, APPROVED, REJECTED
}

/**
 * Service class for handling email operations.
 */
class EmailService {
    /**
     * Sends an information email to the customer.
     * @param application The application for which the email is being sent.
     */
public EmailService() {
    }
    public static void sendCustomerInfoEmail(Application application) {
        // Implementation to send email to the customer
        System.out.println("Sending info email to customer: " + application.getDetails());
    }

    /**
     * Sends an information email to the company.
     * @param application The application for which the email is being sent.
     */
    public static void sendCompanyInfoEmail(Application application) {
        // Implementation to send email to the company
        System.out.println("Sending info email to company: " + application.getDetails());
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:20:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
