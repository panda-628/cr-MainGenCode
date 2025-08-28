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

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    public void createApplication(CustomerCompany company, int shares, double amount, Document document) {
        if (!isEligibleForIPO() || company.getApplications().contains(this)) {
            throw new IllegalArgumentException("Customer not eligible for IPO or already has an application with this company.");
        }

        Application app = new Application();
        app.setShare(shares);
        app.setAmountOfMoney(amount);
        app.setStatus(APPROVAL);
        app.setCustomer(this);
        app.setCompany(company);
        app.setAllowance(document);
        app.setEmails(new ArrayList<>());
        app.setStatus(approve());

        if (app.getStatus() == APPROVAL) {
            app.setCanApplyForIPO(true);
        } else {
            app.setCanApplyForIPO(false);
        }

        this.applications.add(app);
        if (app.getStatus() == APPROVAL) {
            app.getCustomer().setCanApplyForIPO(true);
        } else {
            app.getCustomer().setCanApplyForIPO(false);
        }

        // Send emails
        Email customerEmail = new Email();
        customerEmail.setReceiver(app.getCustomer().getEmail());
        customerEmail.setContent("Dear " + app.getCustomer().getName() + ",\n\nYour shares have been purchased.\nDaily price: " + app.getCustomer().getTelephone() + "\nTotal shares: " + app.getShare() + "\nAmount: " + app.getAmountOfMoney() + " double\n");
        app.getCustomer().sendEmail(customerEmail);

        Email companyEmail = new Email();
        companyEmail.setReceiver(company.getEmail());
        companyEmail.setContent("Dear " + company.getName() + ",\n\nYour shares have been purchased.\nTotal shares: " + app.getShare() + "\nAmount: " + app.getAmountOfMoney() + " double\n");
        company.sendEmail(companyEmail);

        return true;
    }

    public int getApplicationCount() {
        return this.applications.size();
    }

    public int getApprovedTotalAmount() {
        double total = 0;
        for (Application app : this.applications) {
            if (app.getStatus() == APPROVAL) {
                total += app.getAmountOfMoney();
            }
        }
        return total;
    }

    public void cancelApplication(CustomerCompany company) {
        if (app.getCustomer().getApplications().contains(this) && app.getStatus() == PENDING) {
            app.setStatus(REJECTED);
            app.setCanApplyForIPO(false);
            sendRejectionEmail(app);
            return true;
        }
        return false;
    }
}

// CustomerCompany class (assuming it exists as per the model)
 class CustomerCompany {
    private Customer customer;
    private Company company;

    public CustomerCompany(Customer customer, Company company) {
        this.customer = customer;
        this.company = company;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}

// Document class
 class Document {
    private String document;

    public Document(String document) {
        this.document = document;
    }

    public String getDocument() {
        return document;
    }
}

// Email class
 class Email {
    private String receiver;
    private String content;

    public Email(String receiver, String content) {
        this.receiver = receiver;
        this.content = content;
    }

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

    public void send(String receiver, String content) {
        // Implementation for sending email
    }
}

// Application class
 class Application {
    private String share;
    private double amountOfMoney;
    private String status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public Application(String share, double amountOfMoney, String status, Customer customer, Company company, Document allowance, List<Email> emails) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this_emails = emails;
    }

    public void setShare(String share) {
        this.share = share;
    }

    public void setAmountOfMoney(double amountOfMoney) {
        this.amountOfMoney = amountOfMoney;
    }

    public void setStatus(String status) {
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
        this_emails = emails;
    }

    public String getShare() {
        return share;
    }

    public double getAmountOfMoney() {
        return amountOfMoney;
    }

    public String getStatus() {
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

    public void approve() {
        if (getStatus() != PENDING) {
            throw new IllegalArgumentException("Application not in pending state to approve.");
        }
        setStatus(APPROVAL);
        // Send emails
        sendEmailsToCustomerAndCompany();
        return true;
    }

    public void reject() {
        if (getStatus() != PENDING) {
            throw new IllegalArgumentException("Application not in pending state to reject.");
        }
        setStatus(REJECTED);
        sendRejectionEmail();
        return true;
    }

    public void cancel() {
        if (getStatus() != PENDING) {
            throw new IllegalArgumentException("Application not in pending state to cancel.");
        }
        setStatus(REJECTED);
        sendRejectionEmail();
        return true;
    }

    public void sendEmailsToCustomerAndCompany() {
        if (getStatus() == APPROVAL) {
            Email customerEmail = new Email();
            customerEmail.setReceiver(getCustomer().getEmail());
            customerEmail.setContent("Dear " + getCusTomer().getName() + ",\n\nYour shares have been purchased.\nDaily price: " + getCustomer().getTelephoneNumber() + "\nTotal shares: " + getShare() + "\nAmount: " + getAmountOfMoney() + " double\n");
            getCusTomer().sendEmail(customerEmail);

            Email companyEmail = new Email();
            companyEmail.setReceiver(getCompany().getEmail());
            companyEmail.setContent("Dear " + getCompany().getName() + ",\n\nYour shares have been purchased.\nTotal shares: " + getShare() + "\nAmount: " + getAmountOfMoney() + " double\n");
            getCompany().sendEmail(companyEmail);
        }
    }

    public void sendRejectionEmail() {
        Email rejectionEmail = new Email();
        rejectionEmail.setReceiver(getCustomer().getEmail());
        rejectionEmail.setContent("Dear " + getCusTomer().getName() + ",\n\nYour application for IPO has been rejected. Please try again later.");
        getCusTomer().sendEmail(rejectionEmail);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:17:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:8: 错误: 找不到符号
    private List<Application> applications;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:109: 错误: 找不到符号
    private Company company;
            ^
  符号:   类 Company
  位置: 类 CustomerCompany
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:111: 错误: 找不到符号
    public CustomerCompany(Customer customer, Company company) {
                                              ^
  符号:   类 Company
  位置: 类 CustomerCompany
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:120: 错误: 找不到符号
    public void setCompany(Company company) {
                           ^
  符号:   类 Company
  位置: 类 CustomerCompany
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:175: 错误: 找不到符号
    private Company company;
            ^
  符号:   类 Company
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:177: 错误: 找不到符号
    private List<Email> emails;
            ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:179: 错误: 找不到符号
    public Application(String share, double amountOfMoney, String status, Customer customer, Company company, Document allowance, List<Email> emails) {
                                                                                             ^
  符号:   类 Company
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:179: 错误: 找不到符号
    public Application(String share, double amountOfMoney, String status, Customer customer, Company company, Document allowance, List<Email> emails) {
                                                                                                                                  ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:205: 错误: 找不到符号
    public void setCompany(Company company) {
                           ^
  符号:   类 Company
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:213: 错误: 找不到符号
    public void setEmails(List<Email> emails) {
                          ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:233: 错误: 找不到符号
    public Company getCompany() {
           ^
  符号:   类 Company
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:241: 错误: 找不到符号
    public List<Email> getEmails() {
           ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:16: 错误: 找不到符号
        this.applications = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:40: 错误: 找不到符号
        if (!isEligibleForIPO() || company.getApplications().contains(this)) {
                                          ^
  符号:   方法 getApplications()
  位置: 类型为CustomerCompany的变量 company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:44: 错误: 无法将类 Application中的构造器 Application应用到给定类型;
        Application app = new Application();
                          ^
  需要: String,double,String,Customer,Company,Document,<any>
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:45: 错误: 不兼容的类型: int无法转换为String
        app.setShare(shares);
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:47: 错误: 找不到符号
        app.setStatus(APPROVAL);
                      ^
  符号:   变量 APPROVAL
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:51: 错误: 找不到符号
        app.setEmails(new ArrayList<>());
                          ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:52: 错误: 找不到符号
        app.setStatus(approve());
                      ^
  符号:   方法 approve()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:54: 错误: 找不到符号
        if (app.getStatus() == APPROVAL) {
                               ^
  符号:   变量 APPROVAL
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:55: 错误: 找不到符号
            app.setCanApplyForIPO(true);
               ^
  符号:   方法 setCanApplyForIPO(boolean)
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:57: 错误: 找不到符号
            app.setCanApplyForIPO(false);
               ^
  符号:   方法 setCanApplyForIPO(boolean)
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:61: 错误: 找不到符号
        if (app.getStatus() == APPROVAL) {
                               ^
  符号:   变量 APPROVAL
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:62: 错误: 找不到符号
            app.getCustomer().setCanApplyForIPO(true);
                             ^
  符号:   方法 setCanApplyForIPO(boolean)
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:64: 错误: 找不到符号
            app.getCustomer().setCanApplyForIPO(false);
                             ^
  符号:   方法 setCanApplyForIPO(boolean)
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:68: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
        Email customerEmail = new Email();
                              ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:69: 错误: 找不到符号
        customerEmail.setReceiver(app.getCustomer().getEmail());
                                                   ^
  符号:   方法 getEmail()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:70: 错误: 找不到符号
        customerEmail.setContent("Dear " + app.getCustomer().getName() + ",\n\nYour shares have been purchased.\nDaily price: " + app.getCustomer().getTelephone() + "\nTotal shares: " + app.getShare() + "\nAmount: " + app.getAmountOfMoney() + " double\n");
                                                            ^
  符号:   方法 getName()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:70: 错误: 找不到符号
        customerEmail.setContent("Dear " + app.getCustomer().getName() + ",\n\nYour shares have been purchased.\nDaily price: " + app.getCustomer().getTelephone() + "\nTotal shares: " + app.getShare() + "\nAmount: " + app.getAmountOfMoney() + " double\n");
                                                                                                                                                   ^
  符号:   方法 getTelephone()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:71: 错误: 找不到符号
        app.getCustomer().sendEmail(customerEmail);
                         ^
  符号:   方法 sendEmail(Email)
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:73: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
        Email companyEmail = new Email();
                             ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:74: 错误: 找不到符号
        companyEmail.setReceiver(company.getEmail());
                                        ^
  符号:   方法 getEmail()
  位置: 类型为CustomerCompany的变量 company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:75: 错误: 找不到符号
        companyEmail.setContent("Dear " + company.getName() + ",\n\nYour shares have been purchased.\nTotal shares: " + app.getShare() + "\nAmount: " + app.getAmountOfMoney() + " double\n");
                                                 ^
  符号:   方法 getName()
  位置: 类型为CustomerCompany的变量 company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:76: 错误: 找不到符号
        company.sendEmail(companyEmail);
               ^
  符号:   方法 sendEmail(Email)
  位置: 类型为CustomerCompany的变量 company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:78: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:88: 错误: 找不到符号
            if (app.getStatus() == APPROVAL) {
                                   ^
  符号:   变量 APPROVAL
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:92: 错误: 不兼容的类型: 从double转换到int可能会有损失
        return total;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:96: 错误: 找不到符号
        if (app.getCustomer().getApplications().contains(this) && app.getStatus() == PENDING) {
            ^
  符号:   变量 app
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:96: 错误: 找不到符号
        if (app.getCustomer().getApplications().contains(this) && app.getStatus() == PENDING) {
                                                                  ^
  符号:   变量 app
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:96: 错误: 找不到符号
        if (app.getCustomer().getApplications().contains(this) && app.getStatus() == PENDING) {
                                                                                     ^
  符号:   变量 PENDING
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:97: 错误: 找不到符号
            app.setStatus(REJECTED);
                          ^
  符号:   变量 REJECTED
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:97: 错误: 找不到符号
            app.setStatus(REJECTED);
            ^
  符号:   变量 app
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:98: 错误: 找不到符号
            app.setCanApplyForIPO(false);
            ^
  符号:   变量 app
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:99: 错误: 找不到符号
            sendRejectionEmail(app);
                               ^
  符号:   变量 app
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:100: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:102: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:186: 错误: 找不到符号
        this_emails = emails;
        ^
  符号:   变量 this_emails
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:214: 错误: 找不到符号
        this_emails = emails;
        ^
  符号:   变量 this_emails
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:246: 错误: 找不到符号
        if (getStatus() != PENDING) {
                           ^
  符号:   变量 PENDING
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:249: 错误: 找不到符号
        setStatus(APPROVAL);
                  ^
  符号:   变量 APPROVAL
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:252: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:256: 错误: 找不到符号
        if (getStatus() != PENDING) {
                           ^
  符号:   变量 PENDING
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:259: 错误: 找不到符号
        setStatus(REJECTED);
                  ^
  符号:   变量 REJECTED
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:261: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:265: 错误: 找不到符号
        if (getStatus() != PENDING) {
                           ^
  符号:   变量 PENDING
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:268: 错误: 找不到符号
        setStatus(REJECTED);
                  ^
  符号:   变量 REJECTED
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:270: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:274: 错误: 找不到符号
        if (getStatus() == APPROVAL) {
                           ^
  符号:   变量 APPROVAL
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:275: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
            Email customerEmail = new Email();
                                  ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:276: 错误: 找不到符号
            customerEmail.setReceiver(getCustomer().getEmail());
                                                   ^
  符号:   方法 getEmail()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:277: 错误: 找不到符号
            customerEmail.setContent("Dear " + getCusTomer().getName() + ",\n\nYour shares have been purchased.\nDaily price: " + getCustomer().getTelephoneNumber() + "\nTotal shares: " + getShare() + "\nAmount: " + getAmountOfMoney() + " double\n");
                                               ^
  符号:   方法 getCusTomer()
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:277: 错误: 找不到符号
            customerEmail.setContent("Dear " + getCusTomer().getName() + ",\n\nYour shares have been purchased.\nDaily price: " + getCustomer().getTelephoneNumber() + "\nTotal shares: " + getShare() + "\nAmount: " + getAmountOfMoney() + " double\n");
                                                                                                                                               ^
  符号:   方法 getTelephoneNumber()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:278: 错误: 找不到符号
            getCusTomer().sendEmail(customerEmail);
            ^
  符号:   方法 getCusTomer()
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:280: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
            Email companyEmail = new Email();
                                 ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:288: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
        Email rejectionEmail = new Email();
                               ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:289: 错误: 找不到符号
        rejectionEmail.setReceiver(getCustomer().getEmail());
                                                ^
  符号:   方法 getEmail()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:290: 错误: 找不到符号
        rejectionEmail.setContent("Dear " + getCusTomer().getName() + ",\n\nYour application for IPO has been rejected. Please try again later.");
                                            ^
  符号:   方法 getCusTomer()
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample7\src\FJC.java:291: 错误: 找不到符号
        getCusTomer().sendEmail(rejectionEmail);
        ^
  符号:   方法 getCusTomer()
  位置: 类 Application
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
68 个错误
=== END COMPILE LOG ===*/
