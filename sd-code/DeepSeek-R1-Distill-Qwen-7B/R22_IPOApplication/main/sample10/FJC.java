import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String name;
    private String surname;
    private String email;
    private String phone;
    private boolean canApplyIPO;
    private List<Application> applications;

public Customer() {
        this.canApplyIPO = true;
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String phone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phone = phone;
        this.canApplyIPO = true;
        this.applications = new ArrayList<>();
    }

    public void createIpoApplication(String company, int shares, String amount, String document) {
        if (!isValidApplication(company, shares, amount, document)) {
            return false;
        }
        Application app = new Application(company, shares, amount, document, Application.Status.Pending);
        app.setCompany(company);
        app.setShares(shares);
        app.setAmount(amount);
        app.setDocument(document);
        this.applications.add(app);
        return true;
    }

    public void approveApplication() {
        for (Application app : this.applications) {
            if (app.getStatus() == Application.Status.Pending) {
                app.setStatus(Application.Status.Approved);
                sendEmailToCustomer(app);
                sendEmailToCompany(app);
                return;
            }
        }
        return false;
    }

    public void rejectApplication() {
        for (Application app : this.applications) {
            if (app.getStatus() == Application.Status.Pending) {
                app.setStatus(Application.Status.Rejected);
                sendRejectedEmail(app);
                return;
            }
        }
        return false;
    }

    public int getApplicationCountSummary() {
        int total = this.applications.size();
        return total;
    }

    public int getTotalApprovedAmount() {
        int sum = 0;
        for (Application app : this.applications) {
            if (app.getStatus().equals(Application.Status.Approved)) {
                sum += app.getAmount();
            }
        }
        return sum;
    }

    public void cancelPendingApplication(String company) {
        for (Application app : this.applications) {
            if (app.getStatus().equals(Application.Status.Pending) && app.getCompany().equals(company)) {
                app.setStatus(Application.Status.Pending); // Do nothing, it's already pending
                return;
            }
        }
        return false;
    }

    private boolean isValidApplication(String company, int shares, String amount, String document) {
        if (shares <= 0) return false;
        if (amount <= 0) return false;
        if (document == null) return false;
        return true;
    }

    private void sendEmailToCustomer(Application app) {
        StringBuilder message = new StringBuilder();
        message.append("Your IPO application for ").append(app.getCompany()).append(" has been approved.\n");
        message.append("Thank you for your application.\n");
        message.append("Best regards,\n").append("Customer Support Team");
        System.out.println(message.toString());
    }

    private void sendEmailToCompany(Application app) {
        StringBuilder message = new StringBuilder();
        message.append("Dear ").append(app.getCompany()).append(",\n");
        message.append("Your IPO application from ").append(app.getCustomerName()).append(" has been approved.\n");
        message.append("Please review the details and get in touch if you have any questions.\n");
        message.append("Best regards,\n").append("Customer Support Team");
        System.out.println(message.toString());
    }

    private void sendRejectedEmail(Application app) {
        StringBuilder message = new StringBuilder();
        message.append("Dear ").append(app.getCustomerName()).append(",\n");
        message.append("Your IPO application for ").append(app.getCompany()).append(" has been rejected.\n");
        message.append("The reason for rejection will be communicated shortly.\n");
        message.append("Best regards,\n").append("Customer Support Team");
        System.out.println(message.toString());
    }

    @Override
    public String toString() {
        return String.format("Customer: %s %s, Email: %s, Phone: %s", name, surname, email, phone);
    }
}

 class Application {
    private String company;
    private int shares;
    private String amount;
    private String document;
    private Application.Status status;

    enum Status {
        Pending,
        Approved,
        Rejected;

public Application() {
        }
        Status(String status) {
            this.status = status;
        }
    }

    public Application(String company, int shares, String amount, String document, Application.Status status) {
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.document = document;
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(Application.Status status) {
        this.status = status;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:01:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:23: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:26: 错误: 找不到符号
        app.setCompany(company);
           ^
  符号:   方法 setCompany(String)
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:27: 错误: 找不到符号
        app.setShares(shares);
           ^
  符号:   方法 setShares(int)
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:28: 错误: 找不到符号
        app.setAmount(amount);
           ^
  符号:   方法 setAmount(String)
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:29: 错误: 找不到符号
        app.setDocument(document);
           ^
  符号:   方法 setDocument(String)
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:31: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:36: 错误: 不可比较的类型: String和Status
            if (app.getStatus() == Application.Status.Pending) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:43: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:48: 错误: 不可比较的类型: String和Status
            if (app.getStatus() == Application.Status.Pending) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:54: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:66: 错误: 找不到符号
                sum += app.getAmount();
                          ^
  符号:   方法 getAmount()
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:74: 错误: 找不到符号
            if (app.getStatus().equals(Application.Status.Pending) && app.getCompany().equals(company)) {
                                                                         ^
  符号:   方法 getCompany()
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:79: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:84: 错误: 二元运算符 '<=' 的操作数类型错误
        if (amount <= 0) return false;
                   ^
  第一个类型:  String
  第二个类型: int
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:91: 错误: 找不到符号
        message.append("Your IPO application for ").append(app.getCompany()).append(" has been approved.\n");
                                                              ^
  符号:   方法 getCompany()
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:99: 错误: 找不到符号
        message.append("Dear ").append(app.getCompany()).append(",\n");
                                          ^
  符号:   方法 getCompany()
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:100: 错误: 找不到符号
        message.append("Your IPO application from ").append(app.getCustomerName()).append(" has been approved.\n");
                                                               ^
  符号:   方法 getCustomerName()
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:108: 错误: 找不到符号
        message.append("Dear ").append(app.getCustomerName()).append(",\n");
                                          ^
  符号:   方法 getCustomerName()
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:109: 错误: 找不到符号
        message.append("Your IPO application for ").append(app.getCompany()).append(" has been rejected.\n");
                                                              ^
  符号:   方法 getCompany()
  位置: 类型为Application的变量 app
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:129: 错误: 无法将枚举 Status中的构造器 Status应用到给定类型;
        Pending,
        ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:130: 错误: 无法将枚举 Status中的构造器 Status应用到给定类型;
        Approved,
        ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:131: 错误: 无法将枚举 Status中的构造器 Status应用到给定类型;
        Rejected;
        ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:134: 错误: 找不到符号
            this.status = status;
                ^
  符号: 变量 status
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample10\src\FJC.java:147: 错误: 不兼容的类型: Status无法转换为String
        return status;
               ^
24 个错误
=== END COMPILE LOG ===*/
