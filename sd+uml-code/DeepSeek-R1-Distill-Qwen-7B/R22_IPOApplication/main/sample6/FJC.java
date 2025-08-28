// Customer class
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private boolean canApplyForIPO;
    private List<Application> applications;

    public Customer(String name, String surname, String email, String telephone, boolean canApplyForIPO, List<Application> applications) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.canApplyForIPO = canApplyForIPO;
        this.applications = applications;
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

    public boolean isEligibleForIPO() {
        return canApplyForIPO;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void createApplication(CheckCompany company, int shares, double amount, Document document) {
        if (canApplyForIPO && shares > 0 && amount > 0 && document != null) {
            Application app = new Application();
            app.setShare(shares);
            app.setAmountOfMoney(amount);
            app.setStatus(ApplicationStatus.PENDING);
            app.setCustomer(this);
            app.setCompany(company);
            app.setAllowance(document);
            this.applications.add(app);
            return true;
        }
        return false;
    }

    // Other methods as needed
}

// Application class
 class Application {
    private int share;
    private double amountOfMoney;
    private ApplicationStatus status;
    private Customer customer;
    private Company company;
    private Document allowance;
    private List<Email> emails;

    public Application(int share, double amountOfMoney, ApplicationStatus status, Customer customer, Company company, Document allowance, List<Email> emails) {
        this.share = share;
        this.amountOfMoney = amountOfMoney;
        this.status = status;
        this.customer = customer;
        this.company = company;
        this.allowance = allowance;
        this.emails = emails;
    }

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

    public void getCustomer(Customer customer) {
        this.customer = customer;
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

    public void approve() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.APPROVAL;
            notifyCustomer();
            notifyCompany();
        }
    }

    public void reject() {
        if (status == ApplicationStatus.PENDING) {
            status = ApplicationStatus.REJECTED;
            sendRejectionEmail();
        }
    }

    public void cancel() {
        if (status == ApplicationStatus.APPROVAL) {
            status = ApplicationStatus.PENDING;
            notifyCustomer();
            notifyCompany();
        }
    }

    private void notifyCustomer() {
        Email customerEmail = new Email();
        customerEmail.receiver = customer.getEmail();
        customerEmail.content = String.format("You have successfully applied for IPO.\nShare: %d, Amount: %.2f", share, amountOfMoney);
        customer.sendEmail(customerEmail);
    }

    private void notifyCompany() {
        Email companyEmail = new Email();
        companyEmail.receiver = company.getEmail();
        companyEmail.content = String.format("Application approved for %s. Share: %d, Amount: %.2f", company.getName(), share, amountOfMoney);
        company.sendEmail(companyEmail);
    }

    private void sendRejectionEmail() {
        Email rejectionEmail = new Email();
        rejectionEmail.receiver = customer.getEmail();
        rejectionEmail.content = String.format("IPO application rejected for %s. Share: %d, Amount: %.2f", company.getName(), share, amountOfMoney);
        customer.sendEmail(rejectionEmail);
    }

    // Other methods as needed
}

// Company class
 class Company {
    private String name;
    private String email;

    public Company(String name, String email) {
        this.name = name;
        this.email = email;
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

    // Other methods as needed
}

// Document class
 class Document {
    private String content;

    public Document(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    // Other methods as needed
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

    // Other methods as needed
}

// Application class (additional methods)
 class Application {
    // Other methods as needed
}

// Customer class (additional methods)
 class Customer {
    // Other methods as needed
}
/*=== COMPILE LOG ===
2025-06-29 03:16:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:278: 错误: 类重复: Application
 class Application {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:283: 错误: 类重复: Customer
 class Customer {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:8: 错误: 找不到符号
    private List<Application> applications;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:10: 错误: 找不到符号
    public Customer(String name, String surname, String email, String telephone, boolean canApplyForIPO, List<Application> applications) {
                                                                                                         ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:55: 错误: 找不到符号
    public List<Application> getApplications() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:59: 错误: 找不到符号
    public void createApplication(CheckCompany company, int shares, double amount, Document document) {
                                  ^
  符号:   类 CheckCompany
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:81: 错误: 找不到符号
    private ApplicationStatus status;
            ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:85: 错误: 找不到符号
    private List<Email> emails;
            ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:87: 错误: 找不到符号
    public Application(int share, double amountOfMoney, ApplicationStatus status, Customer customer, Company company, Document allowance, List<Email> emails) {
                                                        ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:87: 错误: 找不到符号
    public Application(int share, double amountOfMoney, ApplicationStatus status, Customer customer, Company company, Document allowance, List<Email> emails) {
                                                                                                                                          ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:113: 错误: 找不到符号
    public ApplicationStatus getStatus() {
           ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:117: 错误: 找不到符号
    public void setStatus(ApplicationStatus status) {
                          ^
  符号:   类 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:145: 错误: 找不到符号
    public List<Email> getEmails() {
           ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:149: 错误: 找不到符号
    public void setEmails(List<Email> emails) {
                          ^
  符号:   类 List
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:61: 错误: 无法将类 Application中的构造器 Application应用到给定类型;
            Application app = new Application();
                              ^
  需要: int,double,ApplicationStatus,Customer,Company,Document,<any>
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:64: 错误: 找不到符号
            app.setStatus(ApplicationStatus.PENDING);
                          ^
  符号:   变量 ApplicationStatus
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:65: 错误: 找不到符号
            app.setCustomer(this);
               ^
  符号:   方法 setCustomer(Customer)
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:69: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:71: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:154: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:155: 错误: 找不到符号
            status = ApplicationStatus.APPROVAL;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:162: 错误: 找不到符号
        if (status == ApplicationStatus.PENDING) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:163: 错误: 找不到符号
            status = ApplicationStatus.REJECTED;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:169: 错误: 找不到符号
        if (status == ApplicationStatus.APPROVAL) {
                      ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:170: 错误: 找不到符号
            status = ApplicationStatus.PENDING;
                     ^
  符号:   变量 ApplicationStatus
  位置: 类 Application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:177: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
        Email customerEmail = new Email();
                              ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:178: 错误: receiver 在 Email 中是 private 访问控制
        customerEmail.receiver = customer.getEmail();
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:179: 错误: content 在 Email 中是 private 访问控制
        customerEmail.content = String.format("You have successfully applied for IPO.\nShare: %d, Amount: %.2f", share, amountOfMoney);
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:180: 错误: 找不到符号
        customer.sendEmail(customerEmail);
                ^
  符号:   方法 sendEmail(Email)
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:184: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
        Email companyEmail = new Email();
                             ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:185: 错误: receiver 在 Email 中是 private 访问控制
        companyEmail.receiver = company.getEmail();
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:186: 错误: content 在 Email 中是 private 访问控制
        companyEmail.content = String.format("Application approved for %s. Share: %d, Amount: %.2f", company.getName(), share, amountOfMoney);
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:187: 错误: 找不到符号
        company.sendEmail(companyEmail);
               ^
  符号:   方法 sendEmail(Email)
  位置: 类型为Company的变量 company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:191: 错误: 无法将类 Email中的构造器 Email应用到给定类型;
        Email rejectionEmail = new Email();
                               ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:192: 错误: receiver 在 Email 中是 private 访问控制
        rejectionEmail.receiver = customer.getEmail();
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:193: 错误: content 在 Email 中是 private 访问控制
        rejectionEmail.content = String.format("IPO application rejected for %s. Share: %d, Amount: %.2f", company.getName(), share, amountOfMoney);
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample6\src\FJC.java:194: 错误: 找不到符号
        customer.sendEmail(rejectionEmail);
                ^
  符号:   方法 sendEmail(Email)
  位置: 类型为Customer的变量 customer
37 个错误
=== END COMPILE LOG ===*/
