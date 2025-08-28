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
    public boolean isEligibleForIPO() {
        return canApplyForIPO && !applications.stream().anyMatch(app -> app.getStatus() == ApplicationStatus.APPROVAL || app.getStatus() == ApplicationStatus.REJECTED);
    }

    public int getApplicationCount() {
        return applications.stream().filter(app -> app.getStatus() == ApplicationStatus.PENDING).count();
    }

    public double getApprovedTotalAmount() {
        return applications.stream()
                .filter(app -> app.getStatus() == ApplicationStatus.APPROVAL)
                .mapToDouble(app -> app.getAmountOfMoney())
                .sum();
    }

    public void createApplication(Company company, int shares, double amount, Document doc) {
        if (!isEligibleForIPO() || company.getApplications().stream().anyMatch(c -> c.getAllowance() != null)) {
            return false;
        }
        Application app = new Application();
        app.setShares(shares);
        app.setAmountOfMoney(amount);
        app.setStatus(ApplicationStatus.PENDING);
        app.setCustomer(this);
        app.setCompany(company);
        app.setAllowance(doc);
        app.addEmails(new ArrayList<>());
        company.addApplication(app);
        this.applications.add(app);
        return true;
    }
}

// Company class
 class Company {
    private String name;
    private String email;
    private List<Application> applications;

    public Company(String name, String email) {
        this.name = name;
        this.email = email;
        this.applications = new ArrayList<>();
    }

    public String getName() { return name; }
    public setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public setEmail(String email) { this.email = email; }
    public List<Application> getApplications() { return applications; }
    public void addApplication(Application app) { this.applications.add(app); }
}

// Document class
 class Document {
    private String content;

    public Document(String content) { this.content = content; }
    public getContent() { return content; }
    public setContent(String content) { this.content = content; }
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
    public setReceiver(String receiver) { this.receiver = receiver; }
    public getContent() { return content; }
    public setContent(String content) { this.content = content; }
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

    public ApplicationStatus getStatus() { return status; }
    public setStatus(ApplicationStatus status) { this.status = status; }
    public Customer getCustomer() { return customer; }
    public setCustomer(Customer customer) { this.customer = customer; }
    public Company getCompany() { return company; }
    public setCompany(Company company) { this.company = company; }
    public Document getAllowance() { return allowance; }
    public setAllowance(Document allowance) { this.allowance = allowance; }
    public List<Email> getEmails() { return emails; }
    public setEmails(List<Email> emails) { this.emails = emails; }

    public void approve() {
        if (getStatus() != ApplicationStatus.PENDING) {
            return false;
        }
        status = ApplicationStatus.APPROVAL;
        sendEmailsToCustomerAndCompany();
        return true;
    }

    public void reject() {
        sendRejectionEmail();
        return true;
    }

    public void cancel() {
        if (getStatus() != ApplicationStatus.PENDING) {
            return false;
        }
        removeApplicationFromCustomer();
        removeApplicationFromCompany();
        return true;
    }

    void removeApplicationFromCustomer() {
        this.customer.applications.remove(this);
    }

    void removeApplicationFromCompany() {
        this.company.applications.remove(this);
    }

    void sendEmailsToCustomerAndCompany() {
        for (Email email : emails) {
            String customerEmail = email.getReceiver();
            String companyEmail = company.getEmail();
            String content = email.getContent();
            sendEmail(customerEmail, content);
            if (customer != null && !customer.getEmail().isEmpty()) {
                sendEmail(customer.getEmail(), content);
            }
        }
    }

    void sendRejectionEmail() {
        String customerEmail = customer.getEmail();
        if (customer != null && !customer.getEmail().isEmpty()) {
            sendEmail(customerEmail, "Your IPO application has been rejected.");
        }
    }

    void sendEmail(String receiver, String content) {
        System.out.println("Sending email to " + receiver + " with content: " + content);
        // Implement actual email sending logic here
    }

    public void sendRejectionEmail() {
        String customerEmail = customer.getEmail();
        if (customer != null && !customer.getEmail().isEmpty()) {
            sendEmail(customerEmail, "Your IPO application has been rejected.");
        }
    }
}

// Example method implementation for getApplicationCount()
public static void main(String[] args) {
    // Example usage
    Customer customer = new Customer("John", "Doe", "john@example.com", "1234567890", true);
    Company company = new Company("TechCo", "tech@company.com");
    Document doc = new Document("1000");
    Application app = customer.createApplication(company, 100, 500.0, doc);
    // Output app.getApplicationCount() // Should be 1
}
/*=== COMPILE LOG ===
2025-06-29 03:17:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:24: 错误: 方法声明无效; 需要返回类型
    public setEmail(String email) { this.email = email; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:26: 错误: 方法声明无效; 需要返回类型
    public setTelephone(String telephone) { this.telephone = telephone; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:73: 错误: 方法声明无效; 需要返回类型
    public setName(String name) { this.name = name; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:75: 错误: 方法声明无效; 需要返回类型
    public setEmail(String email) { this.email = email; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:85: 错误: 方法声明无效; 需要返回类型
    public getContent() { return content; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:86: 错误: 方法声明无效; 需要返回类型
    public setContent(String content) { this.content = content; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:100: 错误: 方法声明无效; 需要返回类型
    public setReceiver(String receiver) { this.receiver = receiver; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:101: 错误: 方法声明无效; 需要返回类型
    public getContent() { return content; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:102: 错误: 方法声明无效; 需要返回类型
    public setContent(String content) { this.content = content; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:122: 错误: 方法声明无效; 需要返回类型
    public setStatus(ApplicationStatus status) { this.status = status; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:124: 错误: 方法声明无效; 需要返回类型
    public setCustomer(Customer customer) { this.customer = customer; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:126: 错误: 方法声明无效; 需要返回类型
    public setCompany(Company company) { this.company = company; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:128: 错误: 方法声明无效; 需要返回类型
    public setAllowance(Document allowance) { this.allowance = allowance; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:130: 错误: 方法声明无效; 需要返回类型
    public setEmails(List<Email> emails) { this.emails = emails; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample4\src\FJC.java:196: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public static void main(String[] args) {
              ^
  （请使用 --enable-preview 以启用 隐式声明的类）
15 个错误
=== END COMPILE LOG ===*/
