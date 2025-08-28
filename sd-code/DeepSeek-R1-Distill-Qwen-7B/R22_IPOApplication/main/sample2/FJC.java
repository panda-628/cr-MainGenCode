// Customer.java
package com.example;
import java.util.List;

 class Customer {
    private String name;
    private String surname;
    private String email;
    private String phone;
    private int applicationCount;
    private int approvedApplications;
    private List<IPOApplication> applications;

public Customer() {
        this.applicationCount = 0;
        this.approvedApplications = 0;
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String phone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phone = phone;
        this.applicationCount = 0;
        this.approvedApplications = 0;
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

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getApplicationCount() {
        return applicationCount;
    }

    public void setApplicationCount(int count) {
        this.applicationCount = count;
    }

    public int getApprovedApplications() {
        return approvedApplications;
    }

    public void setApprovedApplications(int count) {
        this.approvedApplications = count;
    }

    public List<IPOApplication> getApplications() {
        return this.applications;
    }

    public void addApplication(IPOApplication application) {
        this.applications.add(application);
        application.setCustomer(this);
    }

    @Override
    public String toString() {
        return String.format("Customer: %s %s, Email: %s, Phone: %s, Applications: %d", 
                name, surname, email, phone, applicationCount);
    }
}

// IPOApplication.java
package com.example;
import java.util.List;

 class IPOApplication {
    private Customer customer;
    private String company;
    private int shares;
    private double amount;
    private List<String> documents;
    private String status;

public IPOApplication() {
    }
    public IPOApplication(Customer customer, String company, int shares, double amount, List<String> documents, String status) {
        this.customer = customer;
        this.company = company;
        this.shares = shares;
        this.amount = amount;
        this.documents = documents;
        this.status = status;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setShares(int shares) {
        this.shares = shares;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setDocuments(List<String> documents) {
        this.documents = documents;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void createApplication(Customer customer, String company, int shares, double amount, List<String> documents) {
        if (!customer.isEligible() || customer.getApplications().stream()
                .anyMatch(app -> app.getCompany().equals(company))) {
            return false;
        }

        return true;
    }

    public void approveApplication() {
        // Logic to send approval emails
        return true;
    }

    public void rejectApplication() {
        // Logic to send rejection emails
        return true;
    }

    public void cancelApplication() {
        // Logic to cancel pending applications
        return true;
    }
}

// Email.java
package com.example;
import java.util.Date;

 class Email {
public Email() {
    }
    public boolean sendEmail(String recipientName, String recipientSurname, String companyName, String amount) {
        // Send email using actual email sending logic
        return true;
    }

    public static void main(String[] args) {
        Email.sendEmail("John Doe", "Doe", "Company Name", 1000.00);
    }
}

// Document.java
package com.example;
import java.util.List;

 class Document {
    private String name;

public Document() {
    }
    public Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean uploadDocument(String document) {
        return true;
    }
}

// CustomerApplicationStatus.java
package com.example;
import java.util.List;

 class CustomerApplicationStatus {
    private Customer customer;
    private List<IPOApplication> applications;

public CustomerApplicationStatus() {
    }
    public CustomerApplicationStatus(Customer customer, List<IPOApplication> applications) {
        this.customer = customer;
        this.applications = applications;
    }

    public void addApplication(IPOApplication application) {
        this.applications.add(application);
    }

    public List<IPOApplication> getApplications() {
        return this.applications;
    }

    public void markAsPending() {
        // Logic to mark application as pending
    }

    public void markAsApproved() {
        // Logic to mark application as approved
    }

    public void markAsRejected() {
        // Logic to mark application as rejected
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:01:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample2\src\FJC.java:73: 错误: 需要 class、interface、enum 或 record
package com.example;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample2\src\FJC.java:74: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample2\src\FJC.java:147: 错误: 需要 class、interface、enum 或 record
package com.example;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample2\src\FJC.java:148: 错误: 需要 class、interface、enum 或 record
import java.util.Date;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample2\src\FJC.java:162: 错误: 需要 class、interface、enum 或 record
package com.example;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample2\src\FJC.java:163: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample2\src\FJC.java:186: 错误: 需要 class、interface、enum 或 record
package com.example;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample2\src\FJC.java:187: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
8 个错误
=== END COMPILE LOG ===*/
