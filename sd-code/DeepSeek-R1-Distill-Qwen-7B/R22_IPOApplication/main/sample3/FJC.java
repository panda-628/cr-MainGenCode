package com.example.ipo;

import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String name;
    private String surname;
    private String email;
    private String phone;
    private Customer[] companies;

public Customer() {
        this.companies = new Customer[0];
    }
    public Customer(String name, String surname, String email, String phone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phone = phone;
        this.companies = new Customer[0];
    }

    public void addCompany(Customer company) {
        companies = addCompany(this, company);
    }

    private Customer[] addCompany(Customer parent, Customer company) {
        Customer[] newCompanies = new Customer[company.companies.length + 1];
        for (int i = 0; i < company.companies.length; i++) {
            newCompanies[i] = company.companies[i];
        }
        newCompanies[company.companies.length] = company;
        return newCompanies;
    }

    public String getCustomerName() {
        return name;
    }

    public void setCustomerName(String name) {
        this.name = name;
    }

    public String getCustomerSurname() {
        return surname;
    }

    public void setCustomerSurname(String surname) {
        this.surname = surname;
    }

    public String getCustomerEmail() {
        return email;
    }

    public void setCustomerEmail(String email) {
        this.email = email;
    }

    public String getCustomerPhone() {
        return phone;
    }

    public void setCustomerPhone(String phone) {
        this.phone = phone;
    }

    public Customer[] getCompanies() {
        return companies;
    }

    public void setCompanies(Customer[] companies) {
        this.companies = companies;
    }

    public void addApplication(CustomerApplication application) {
        application.setCustomer(this);
        applications.add(application);
    }

    public int getApplicationCount() {
        return applications.size();
    }

    public void getApplicationCount(String name) {
        applications = applications.filter(c -> c.getCompanyName().equals(name));
    }

    public int getTotalApprovedAmount() {
        int total = 0;
        for (CustomerApplication cApp : applications) {
            if (cApp.getStatus().equals(CustomerApplication.APPROVED)) {
                total += cApp.getAmountPaid();
            }
        }
        return total;
    }

    public void cancelApplication(String companyName) {
        applications = applications.filter(c -> !c.getCompanyName().equals(companyName));
    }
}

 class CustomerApplication {
    private String applicationId;
    private Customer customer;
    private String companyName;
    private int numberOfShares;
    private double amountPaid;
    private String document;
    private String status;

public CustomerApplication() {
        this.status = null;
    }
    public CustomerApplication(String applicationId, Customer customer, String companyName, int numberOfShares, double amountPaid, String document) {
        this.applicationId = applicationId;
        this.customer = customer;
        this.companyName = companyName;
        this.numberOfShares = numberOfShares;
        this.amountPaid = amountPaid;
        this.document = document;
        this.status = null;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setNumberOfShares(int numberOfShares) {
        this.numberOfShares = numberOfShares;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public static void setApplicationStatus(CustomerApplication application, String status) {
        application.setStatus(status);
    }
}

 class CustomerApplicationService {
public CustomerApplicationService() {
    }
    public static boolean createApplication(Customer customer, CustomerApplication applicationDetails) {
        CustomerApplication application = new CustomerApplication(
                applicationDetails.applicationId,
                customer,
                applicationDetails.companyName,
                applicationDetails.numberOfShares,
                applicationDetails.amountPaid,
                applicationDetails.document
        );

        customer.addApplication(application);
        return true;
    }

    public static boolean approveApplication(CustomerApplication application) {
        application.setStatus(CustomerApplication.APPROVED);
        return true;
    }

    public static boolean rejectApplication(CustomerApplication application) {
        application.setStatus(CustomerApplication.REJECTED);
        sendRejectionEmail(application);
        return true;
    }

    public static void sendRejectionEmail(CustomerApplication application) {
        String template = "Customer, your application for company {} has been rejected. Please contact our call center for further assistance.";
        String message = String.format(template, application.getCompanyName());
        application.getCustomer().sendEmail(message);
    }

    public static void sendEmail(String template, String variables[]) {
        String message = String.format(template, variables);
        application.getCustomer().sendEmail(message);
    }

    public static int getApplicationCount(Customer customer, String companyName) {
        return customer.getCompanies()
                .stream()
                .filter(c -> c.getApplications().contains(c.getCompanies().stream().filter(app -> app.getCompanyName().equals(companyName)).findFirst()))
                .count();
    }

    public static int getApplicationCount(Customer customer) {
        return customer.getCompanies().stream()
                .filter(c -> c.getApplications().stream().anyMatch(app -> app.getStatus().equals(CustomerApplication.APPROVED)))
                .count();
    }

    public static int getTotalApprovedAmount(Customer customer) {
        return customer.getApplications()
                .stream()
                .filter(app -> app.getStatus().equals(CustomerApplication.APPROVED))
                .mapToInt(app -> app.getAmountPaid())
                .sum();
    }

    public static void cancelPendingApplication(Customer customer, String companyName) {
        CustomerApplication application = customer.getCompanies()
                .stream()
                .filter(c -> c.getApplications().stream().anyMatch(app -> app.getCompanyName().equals(companyName) && !app.getStatus().equals(CustomerApplication.APPROVED)))
                .findFirst()
                .getApplications()
                .stream()
                .findFirst();

        if (application != null) {
            application.setStatus(CustomerApplication.CANCELLED);
            customer.setCompanies(customer.getCompanies().stream()
                    .filter(c -> c.getApplications().stream().noneMatch(app -> app.getApplicationId().equals(application.getApplicationId())))
                    .toArray(Customer[]::new));
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:01:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:76: 错误: 找不到符号
        applications.add(application);
        ^
  符号:   变量 applications
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:80: 错误: 找不到符号
        return applications.size();
               ^
  符号:   变量 applications
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:84: 错误: 找不到符号
        applications = applications.filter(c -> c.getCompanyName().equals(name));
        ^
  符号:   变量 applications
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:84: 错误: 找不到符号
        applications = applications.filter(c -> c.getCompanyName().equals(name));
                       ^
  符号:   变量 applications
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:89: 错误: 找不到符号
        for (CustomerApplication cApp : applications) {
                                        ^
  符号:   变量 applications
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:90: 错误: 找不到符号
            if (cApp.getStatus().equals(CustomerApplication.APPROVED)) {
                                                           ^
  符号:   变量 APPROVED
  位置: 类 CustomerApplication
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:91: 错误: 找不到符号
                total += cApp.getAmountPaid();
                             ^
  符号:   方法 getAmountPaid()
  位置: 类型为CustomerApplication的变量 cApp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:98: 错误: 找不到符号
        applications = applications.filter(c -> !c.getCompanyName().equals(companyName));
        ^
  符号:   变量 applications
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:98: 错误: 找不到符号
        applications = applications.filter(c -> !c.getCompanyName().equals(companyName));
                       ^
  符号:   变量 applications
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:161: 错误: applicationId 在 CustomerApplication 中是 private 访问控制
                applicationDetails.applicationId,
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:163: 错误: companyName 在 CustomerApplication 中是 private 访问控制
                applicationDetails.companyName,
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:164: 错误: numberOfShares 在 CustomerApplication 中是 private 访问控制
                applicationDetails.numberOfShares,
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:165: 错误: amountPaid 在 CustomerApplication 中是 private 访问控制
                applicationDetails.amountPaid,
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:166: 错误: document 在 CustomerApplication 中是 private 访问控制
                applicationDetails.document
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:174: 错误: 找不到符号
        application.setStatus(CustomerApplication.APPROVED);
                                                 ^
  符号:   变量 APPROVED
  位置: 类 CustomerApplication
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:179: 错误: 找不到符号
        application.setStatus(CustomerApplication.REJECTED);
                                                 ^
  符号:   变量 REJECTED
  位置: 类 CustomerApplication
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:186: 错误: 找不到符号
        String message = String.format(template, application.getCompanyName());
                                                            ^
  符号:   方法 getCompanyName()
  位置: 类型为CustomerApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:187: 错误: 找不到符号
        application.getCustomer().sendEmail(message);
                   ^
  符号:   方法 getCustomer()
  位置: 类型为CustomerApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:191: 警告: 最后一个参数使用了不准确的变量类型的 varargs 方法的非 varargs 调用; 
        String message = String.format(template, variables);
                                                 ^
  对于 varargs 调用, 应使用 Object
  对于非 varargs 调用, 应使用 Object[], 这样也可以抑制此警告
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:192: 错误: 找不到符号
        application.getCustomer().sendEmail(message);
        ^
  符号:   变量 application
  位置: 类 CustomerApplicationService
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:197: 错误: 找不到符号
                .stream()
                ^
  符号:   方法 stream()
  位置: 类 Customer[]
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:203: 错误: 找不到符号
        return customer.getCompanies().stream()
                                      ^
  符号:   方法 stream()
  位置: 类 Customer[]
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:204: 错误: 找不到符号
                .filter(c -> c.getApplications().stream().anyMatch(app -> app.getStatus().equals(CustomerApplication.APPROVED)))
                                                                                                                    ^
  符号:   变量 APPROVED
  位置: 类 CustomerApplication
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:209: 错误: 找不到符号
        return customer.getApplications()
                       ^
  符号:   方法 getApplications()
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:211: 错误: 找不到符号
                .filter(app -> app.getStatus().equals(CustomerApplication.APPROVED))
                                                                         ^
  符号:   变量 APPROVED
  位置: 类 CustomerApplication
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:218: 错误: 找不到符号
                .stream()
                ^
  符号:   方法 stream()
  位置: 类 Customer[]
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:219: 错误: 找不到符号
                .filter(c -> c.getApplications().stream().anyMatch(app -> app.getCompanyName().equals(companyName) && !app.getStatus().equals(CustomerApplication.APPROVED)))
                                                                                                                                                                 ^
  符号:   变量 APPROVED
  位置: 类 CustomerApplication
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:226: 错误: 找不到符号
            application.setStatus(CustomerApplication.CANCELLED);
                                                     ^
  符号:   变量 CANCELLED
  位置: 类 CustomerApplication
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:227: 错误: 找不到符号
            customer.setCompanies(customer.getCompanies().stream()
                                                         ^
  符号:   方法 stream()
  位置: 类 Customer[]
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:228: 错误: 找不到符号
                    .filter(c -> c.getApplications().stream().noneMatch(app -> app.getApplicationId().equals(application.getApplicationId())))
                                                                                                                        ^
  符号:   方法 getApplicationId()
  位置: 类型为CustomerApplication的变量 application
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample3\src\FJC.java:231: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
30 个错误
1 个警告
=== END COMPILE LOG ===*/
