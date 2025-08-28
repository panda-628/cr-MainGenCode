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
     * Get customer's name.
     * @return customer's name
     */
    public String getName() {
        return name;
    }

    /**
     * Set customer's name.
     * @param n customer's name
     */
    public void setName(String n) {
        this.name = n;
    }

    /**
     * Get customer's surname.
     * @return customer's surname
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Set customer's surname.
     * @param s customer's surname
     */
    public void setSurname(String s) {
        this.surname = s;
    }

    /**
     * Get customer's email.
     * @return customer's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set customer's email.
     * @param e customer's email
     */
    public void setEmail(String e) {
        this.email = e;
    }

    /**
     * Get customer's telephone.
     * @return customer's telephone
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Set customer's telephone.
     * @param t customer's telephone
     */
    public void setTelephone(String t) {
        this.telephone = t;
    }

    /**
     * Check if the customer is eligible for IPO.
     * @return true if eligible, false otherwise
     */
    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    /**
     * Get customer's applications.
     * @return list of applications
     */
    public List<Application> getApplications() {
        return applications;
    }

    /**
     * Create an IPO application.
     * @param company target company
     * @param shares number of shares
     * @param amount amount of money
     * @param doc legal allowance documentation
     * @return true on success, false otherwise
     */
    public boolean createApplication(Company company, int shares, double amount, Document doc) {
        if (canApplyForIPO && !hasPendingApplicationForCompany(company)) {
            Application application = new Application();
            application.setShare(shares);
            application.setAmountOfMoney(amount);
            application.setStatus(ApplicationStatus.PENDING);
            application.setCustomer(this);
            application.setCompany(company);
            application.setAllowance(doc);
            applications.add(application);
            return true;
        }
        return false;
    }

    /**
     * Get the count of applications.
     * @return count of applications
     */
    public int getApplicationCount() {
        return (int) applications.stream().filter(app -> app.getStatus() != ApplicationStatus.PENDING).count();
    }

    /**
     * Get the total amount of approved applications.
     * @return total amount of approved applications
     */
    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(Application::getAmountOfMoney)
                .sum();
    }

    /**
     * Cancel a pending application.
     * @param companyName company name
     * @return true on success, false otherwise
     */
    public boolean cancelApplication(String companyName) {
        for (Application app : applications) {
            if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                app.setStatus(ApplicationStatus.PENDING);
                return true;
            }
        }
        return false;
    }

    private boolean hasPendingApplicationForCompany(Company company) {
        return applications.stream().anyMatch(app -> app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.PENDING);
    }
}

class Company {
    private String name;
    private String email;

    /**
     * Get company's ID.
     * @return company's ID
     */
    public String getId() {
        return name;
    }

    /**
     * Get company's name.
     * @return company's name
     */
    public String getName() {
        return name;
    }

    /**
     * Set company's name.
     * @param n company's name
     */
    public void setName(String n) {
        this.name = n;
    }

    /**
     * Get company's email.
     * @return company's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set company's email.
     * @param e company's email
     */
    public void setEmail(String e) {
        this.email = e;
    }
}

class Document {
}

class Email {
    private String receiver;
    private String content;

    /**
     * Get email receiver.
     * @return email receiver
     */
    public String getReceiver() {
        return receiver;
    }

    /**
     * Set email receiver.
     * @param r email receiver
     */
    public void setReceiver(String r) {
        this.receiver = r;
    }

    /**
     * Get email content.
     * @return email content
     */
    public String getContent() {
        return content;
    }

    /**
     * Set email content.
     * @param c email content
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
     * @return number of shares
     */
    public int getShare() {
        return share;
    }

    /**
     * Set the number of shares.
     * @param s number of shares
     */
    public void setShare(int s) {
        this.share = s;
    }

    /**
     * Get the amount of money.
     * @return amount of money
     */
    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    /**
     * Set the amount of money.
     * @param a amount of money
     */
    public void setAmountOfMoney(double a) {
        this.amountOfMoney = a;
    }

    /**
     * Get the application status.
     * @return application status
     */
    public ApplicationStatus getStatus() {
        return status;
    }

    /**
     * Set the application status.
     * @param st application status
     */
    public void setStatus(ApplicationStatus st) {
        this.status = st;
    }

    /**
     * Get the customer associated with the application.
     * @return customer
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Get the company associated with the application.
     * @return company
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Approve the application.
     * @return true on success, false otherwise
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
     * Reject the application.
     * @return true on success, false otherwise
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
     * Cancel the application.
     * @return true on success, false otherwise
     */
    public boolean cancel() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.PENDING;
            sendRejectionEmail();
            return true;
        }
        return false;
    }

    /**
     * Send emails to customer and company.
     */
    public void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email();
        customerEmail.setReceiver(customer.getEmail());
        customerEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                "Your IPO application for " + company.getName() + " has been approved.\n" +
                "Number of shares: " + share + "\n" +
                "Amount of money: " + amountOfMoney);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent("IPO application approved for " + customer.getName() + " " + customer.getSurname() + " for " + company.getName() + "\n" +
                "Number of shares: " + share + "\n" +
                "Amount of money: " + amountOfMoney);

        emails.add(customerEmail);
        emails.add(companyEmail);
    }

    /**
     * Send rejection email.
     */
    public void sendRejectionEmail() {
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(customer.getEmail());
        rejectionEmail.setContent("Dear " + customer.getName() + " " + customer.getSurname() + ",\n" +
                "Your IPO application for " + company.getName() + " has been rejected.");

        emails.add(rejectionEmail);
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:06:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample1\src\FJC.java:110: 错误: 找不到符号
            application.setCustomer(this);
                       ^
  符号:   方法 setCustomer(Customer)
  位置: 类型为Application的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample1\src\FJC.java:111: 错误: 找不到符号
            application.setCompany(company);
                       ^
  符号:   方法 setCompany(Company)
  位置: 类型为Application的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample1\src\FJC.java:112: 错误: 找不到符号
            application.setAllowance(doc);
                       ^
  符号:   方法 setAllowance(Document)
  位置: 类型为Application的变量 application
3 个错误
=== END COMPILE LOG ===*/
