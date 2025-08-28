// Customer class
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO;
    private List<Application> applications;

    public Customer(String name, String surname, String email, String telephone, boolean canApplyForIPO) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.canApplyForIPO = canApplyForIPO;
        this.applications = new ArrayList<>();
    }

    public String getName() { return name; }
    public String setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public String setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public setEmail(String email) { this.email = email; }
    public String getTelephone() { return telephone; }
    public setTelephone(String telephone) { this.telephone = telephone; }
    public boolean isEligibleForIPO() { return canApplyForIPO; }
    public List<Application> getApplications() { return applications; }

    public boolean createApplication(CheckCompany company, int shares, double amount, Document doc) {
        if (!isEligibleForIPO() || company.getEligibility() == null) {
            return false;
        }

        if (applications.stream().anyMatch(app -> app.getCompany().getName().equals(company.getName()))) {
            return false;
        }

        if (doc == null) {
            return false;
        }

        Application app = new Application();
        app/customer = this;
        app.company = company;
        app_allowance = doc;
        app.emails = new ArrayList<>();
        app.shares = shares;
        app.amountOfMoney = amount;
        app.status = ApplicationStatus.PENDING;

        applications.add(app);
        return true;
    }

    public int getApplicationCount() { return applications.size(); }
}

// Application class
 class Application {
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public Application(ApplicationStatus status, Customer customer, Company company, Document allowance, List<Email> emails) {
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = emails;
    }

    public void approve() {
        if (isEligibleForIPO() && getStatus() == ApplicationStatus.PENDING && company != null) {
            setStatus(ApplicationStatus.APPROVAL);
            sendEmailsToCustomerAndCompany();
        }
    }

    public void reject() {
        if (getStatus() == ApplicationStatus.PENDING) {
            setStatus(ApplicationStatus.REJECTED);
            sendRejectionEmail();
        }
    }

    public void cancelApplication(String companyName) {
        if (getStatus() == ApplicationStatus.PENDING) {
            for (Application app : getApplications()) {
                if (app.getCompany().getName().equals(companyName)) {
                    app.setApplications(new ArrayList<>());
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public void setAllowance(Document allowance) {
        this.allowance = allowance;
    }

    public void setEmails(List<Email> emails) {
        this.emails = emails;
    }

    public void sendEmailsToCustomerAndCompany() {
        Email customerEmail = new Email();
        customerEmail.receiver = customer.getEmail();
        customerEmail.content = String.format("You have submitted an IPO application for %s. Shares: %d, Amount: %.2f", 
            customer.getName() + " " + customer.surname, 
            getShares(), 
            getAmountOfMoney());
        customer.sendEmail(customerEmail);

        Email companyEmail = new Email();
        companyEmail.receiver = company.getEmail();
        companyEmail.content = String.format("Your company %s has received an IPO application from %s. Shares: %d, Amount: %.2f", 
            company.getName(), 
            customer.getName() + " " + customer.surname, 
            getShares(), 
            getAmountOfMoney());
        company.sendEmail(companyEmail);
    }

    public void sendRejectionEmail() {
        Email rejectionEmail = new Email();
        rejectionEmail.receiver = customer.getEmail();
        rejectionEmail.content = String.format("Your application for IPO with %s has been rejected. Kindly check your details and try again.", 
            company.getName());
        customer.sendEmail(rejectionEmail);
    }

    public ApplicationStatus getStatus() {
        return status;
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

    public List<Email> getEmails() {
        return emails;
    }
}

// Company class
 class Company {
    private String name;
    private String email;

    public Company(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getId() { return name; }
    public String getName() { return name; }
    public setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public setEmail(String email) { this.email = email; }
}

// Document class
 class Document {
    private String content;

    public Document(String content) {
        this.content = content;
    }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}

// Email class
 class Email {
    private String receiver;
    private String content;

    public Email(String receiver, String content) {
        this.receiver = receiver;
        this.content = content;
    }

    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
/*=== COMPILE LOG ===
2025-06-29 03:16:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:24: 错误: 方法声明无效; 需要返回类型
    public setEmail(String email) { this.email = email; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:26: 错误: 方法声明无效; 需要返回类型
    public setTelephone(String telephone) { this.telephone = telephone; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:182: 错误: 方法声明无效; 需要返回类型
    public setName(String name) { this.name = name; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:184: 错误: 方法声明无效; 需要返回类型
    public setEmail(String email) { this.email = email; }
           ^
4 个错误
=== END COMPILE LOG ===*/
