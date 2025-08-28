import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

enum ApplicationStatus {
    PENDING,
    APPROVED,
    REJECTED
}

class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO = true;
    private List<Application> applications = new ArrayList<>();

    /**
     * Get the customer's name.
     * @return Customer's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the customer's name.
     * @param n Customer's name.
     */
    public void setName(String n) {
        this.name = n;
    }

    /**
     * Get the customer's surname.
     * @return Customer's surname.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Set the customer's surname.
     * @param s Customer's surname.
     */
    public void setSurname(String s) {
        this.surname = s;
    }

    /**
     * Get the customer's email.
     * @return Customer's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the customer's email.
     * @param e Customer's email.
     */
    public void setEmail(String e) {
        this.email = e;
    }

    /**
     * Get the customer's telephone number.
     * @return Customer's telephone number.
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Set the customer's telephone number.
     * @param t Customer's telephone number.
     */
    public void setTelephone(String t) {
        this.telephone = t;
    }

    /**
     * Check if the customer is eligible to apply for IPO.
     * @return True if eligible, false otherwise.
     */
    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    /**
     * Get the list of applications.
     * @return List of applications.
     */
    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Create a new application if the customer is eligible and no application for the same company exists.
     * @param company Target company.
     * @param shares Number of shares.
     * @param amount Amount of money.
     * @param doc Legal allowance documentation.
     * @return True if application created, false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (!canApplyForIPO) {
            return false;
        }
        for (Application app : applications) {
            if (app.getCompany().getName().equals(company.getName())) {
                return false;
            }
        }
        Application newApp = new Application(shares, amount, ApplicationStatus.PENDING, this, company, doc);
        applications.add(newApp);
        return true;
    }

    /**
     * Get the count of applications.
     * @return Count of applications.
     */
    public int getApplicationCount() {
        return applications.size();
    }

    /**
     * Get the total amount of approved applications.
     * @return Total amount of approved applications.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVED)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancel a pending application.
     * @param companyName Name of the company.
     * @return True if cancellation succeeds, false otherwise.
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                applications.remove(app);
                return true;
            }
        }
        return false;
    }
}

class Company {
    private String name;
    private String email;

    /**
     * Get the company's name.
     * @return Company's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the company's name.
     * @param n Company's name.
     */
    public void setName(String n) {
        this.name = n;
    }

    /**
     * Get the company's email.
     * @return Company's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the company's email.
     * @param e Company's email.
     */
    public void setEmail(String e) {
        this.email = e;
    }
}

class Document {
    // No specific methods required
}

class Email {
    private String receiver;
    private String content;

    /**
     * Get the email receiver.
     * @return Email receiver.
     */
    public String getReceiver() {
        return receiver;
    }

    /**
     * Set the email receiver.
     * @param r Email receiver.
     */
    public void setReceiver(String r) {
        this.receiver = r;
    }

    /**
     * Get the email content.
     * @return Email content.
     */
    public String getContent() {
        return content;
    }

    /**
     * Set the email content.
     * @param c Email content.
     */
    public void setContent(String c) {
        this.content = c;
    }
}

class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status = ApplicationStatus.PENDING;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails = new ArrayList<>();

    /**
     * Get the number of shares.
     * @return Number of shares.
     */
    public int getShare() {
        return share;
    }

    /**
     * Set the number of shares.
     * @param s Number of shares.
     */
    public void setShare(int s) {
        this.share = s;
    }

    /**
     * Get the amount of money.
     * @return Amount of money.
     */
    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    /**
     * Set the amount of money.
     * @param a Amount of money.
     */
    public void setAmountOfMoney(double a) {
        this.amountOfMoney = a;
    }

    /**
     * Get the application status.
     * @return Application status.
     */
    public ApplicationStatus getStatus() {
        return status;
    }

    /**
     * Set the application status.
     * @param st Application status.
     */
    public void setStatus(ApplicationStatus st) {
        this.status = st;
    }

    /**
     * Get the customer.
     * @return Customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Get the company.
     * @return Company.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Approve the application and send emails.
     * @return True if approved, false otherwise.
     */
    public boolean approve() {
        if (status != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.APPROVED;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    /**
     * Reject the application and send a rejection email.
     * @return True if rejected, false otherwise.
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
     * Cancel the application.
     * @return True if cancelled, false otherwise.
     */
    public boolean cancel() {
        if (status != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.PENDING;
        emails.clear();
        return true;
    }

    /**
     * Send emails to both the customer and the company.
     */
    public void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent(
                "Name: " + customer.getName() + " " + customer.getSurname() +
                "\nCompany: " + company.getName() +
                "\nShares: " + share +
                "\nAmount: " + amountOfMoney
        );
        emails.add(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent(
                "Name: " + customer.getName() + " " + customer.getSurname() +
                "\nCompany: " + company.getName() +
                "\nShares: " + share +
                "\nAmount: " + amountOfMoney
        );
        emails.add(companyEmail);
    }

    /**
     * Send a rejection email.
     */
    public void sendRejectionEmail() {
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent(
                "Name: " + customer.getName() + " " + customer.getSurname() +
                "\nYour application for " + company.getName() + " has been rejected."
        );
        emails.add(rejectionEmail);
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:06:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample10\src\FJC.java:117: 错误: 无法将类 Application中的构造器 Application应用到给定类型;
        Application newApp = new Application(shares, amount, ApplicationStatus.PENDING, this, company, doc);
                             ^
  需要: 没有参数
  找到:    int,double,ApplicationStatus,Customer,Company,Document
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
