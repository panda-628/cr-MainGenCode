import java.util.ArrayList;
import java.util.List;

enum ApplicationStatus {
    PENDING, APPROVAL, REJECTED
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
     * @return The customer's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the customer's name.
     * @param n The customer's name.
     */
    public void setName(String n) {
        this.name = n;
    }

    /**
     * Get the customer's surname.
     * @return The customer's surname.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Set the customer's surname.
     * @param s The customer's surname.
     */
    public void setSurname(String s) {
        this.surname = s;
    }

    /**
     * Get the customer's email address.
     * @return The customer's email address.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the customer's email address.
     * @param e The customer's email address.
     */
    public void setEmail(String e) {
        this.email = e;
    }

    /**
     * Get the customer's telephone number.
     * @return The customer's telephone number.
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Set the customer's telephone number.
     * @param t The customer's telephone number.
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
     * @return The list of applications.
     */
    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Create an IPO application.
     * @param company The target company.
     * @param shares The number of shares.
     * @param amount The amount of money.
     * @param doc The allowance document.
     * @return True if successful, false otherwise.
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (canApplyForIPO && applications.stream().noneMatch(app -> app.getCompany().equals(company))) {
            Application application = new Application(shares, amount, ApplicationStatus.PENDING, this, company, doc);
            applications.add(application);
            return true;
        }
        return false;
    }

    /**
     * Get the total number of applications.
     * @return The total number of applications.
     */
    public int getApplicationCount() {
        return applications.size();
    }

    /**
     * Get the total amount of approved applications.
     * @return The total amount of approved applications.
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancel a pending application.
     * @param companyName The name of the company.
     * @return True if successful, false otherwise.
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
    private String id;
    private String name;
    private String email;

    /**
     * Get the company's unique identifier.
     * @return The company's unique identifier.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the company's unique identifier.
     * @param id The company's unique identifier.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the company's name.
     * @return The company's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the company's name.
     * @param n The company's name.
     */
    public void setName(String n) {
        this.name = n;
    }

    /**
     * Get the company's email.
     * @return The company's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the company's email.
     * @param e The company's email.
     */
    public void setEmail(String e) {
        this.email = e;
    }
}

class Document {
    // No methods needed
}

class Email {
    private String receiver;
    private String content;

    /**
     * Get the email receiver.
     * @return The email receiver.
     */
    public String getReceiver() {
        return receiver;
    }

    /**
     * Set the email receiver.
     * @param r The email receiver.
     */
    public void setReceiver(String r) {
        this.receiver = r;
    }

    /**
     * Get the email content.
     * @return The email content.
     */
    public String getContent() {
        return content;
    }

    /**
     * Set the email content.
     * @param c The email content.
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
     * @return The number of shares.
     */
    public int getShare() {
        return share;
    }

    /**
     * Set the number of shares.
     * @param s The number of shares.
     */
    public void setShare(int s) {
        this.share = s;
    }

    /**
     * Get the amount of money.
     * @return The amount of money.
     */
    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    /**
     * Set the amount of money.
     * @param a The amount of money.
     */
    public void setAmountOfMoney(double a) {
        this.amountOfMoney = a;
    }

    /**
     * Get the application status.
     * @return The application status.
     */
    public ApplicationStatus getStatus() {
        return status;
    }

    /**
     * Set the application status.
     * @param st The application status.
     */
    public void setStatus(ApplicationStatus st) {
        this.status = st;
    }

    /**
     * Get the customer associated with the application.
     * @return The customer associated with the application.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Get the company associated with the application.
     * @return The company associated with the application.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Approve the application and send emails.
     * @return True if successful, false otherwise.
     */
    public boolean approve() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.APPROVAL;
            sendEmailsToCustomerAndCompany();
            return true;
        }
        return false;
    }

    /**
     * Reject the application and send a rejection email.
     * @return True if successful, false otherwise.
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
     * Cancel the application if it's pending.
     * @return True if successful, false otherwise.
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED;
            return true;
        }
        return false;
    }

    /**
     * Send emails to the customer and company.
     */
    public void sendEmailsToCustomerAndCompany() {
        // Implement email sending logic here
    }

    /**
     * Send a rejection email to the customer.
     */
    public void sendRejectionEmail() {
        // Implement rejection email sending logic here
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:06:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample4\src\FJC.java:106: 错误: 无法将类 Application中的构造器 Application应用到给定类型;
            Application application = new Application(shares, amount, ApplicationStatus.PENDING, this, company, doc);
                                      ^
  需要: 没有参数
  找到:    int,double,ApplicationStatus,Customer,Company,Document
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
