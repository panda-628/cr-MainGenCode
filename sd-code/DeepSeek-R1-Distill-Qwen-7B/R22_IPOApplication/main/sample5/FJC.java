import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String name;
    private String surname;
    private String email;
    private String phone;
    private List<IPOApplication> applications;

    public Customer(String name, String surname, String email, String phone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phone = phone;
        this.applications = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public List<IPOApplication> getApplications() {
        return applications;
    }

    public void addApplication(IPOApplication application) {
        applications.add(application);
    }

    public void removeApplication(IPOApplication application) {
        applications.remove(application);
    }

    public boolean isEligible() {
        return isEligibleCustomer();
    }

    private boolean isEligibleCustomer() {
        return !getApplications().stream()
                .anyMatch(app -> app.getCompany() == this.company && app.getStatus().equals("approved"));
    }

    /**
     * Creates an IPO application if the customer is eligible and meets the criteria.
     * @param company The company the customer is applying for.
     * @param shares The number of shares requested.
     * @param payment The payment amount.
     * @param document The legal allowance document.
     * @return true if the application was successfully created, false otherwise.
     */
    public boolean createIPOApplication(String company, int shares, double payment, String document) {
        if (!isEligible()) {
            return false;
        }

        if (shares <= 0 || payment <= 0 || document == null) {
            return false;
        }

        return true;
    }
}

 class IPOApplication {
    private String company;
    private int shares;
    private double payment;
    private String document;
    private String status;

public IPOApplication() {
    }
    public IPOApplication(String company, int shares, double payment, String document, String status) {
        this.company = company;
        this.shares = shares;
        this.payment = payment;
        this.document = document;
        this.status = status;
    }

    public String getCompany() {
        return company;
    }

    public int getShares() {
        return shares;
    }

    public double getPayment() {
        return payment;
    }

    public String getDocument() {
        return document;
    }

    public String getStatus() {
        return status;
    }
}

 class SoftwareSystem {
    private List<Customer> customers;

    public SoftwareSystem() {
        this.customers = new ArrayList<>();
    }

    public void createIPOApplication(String company, int shares, double payment, String document) {
        Customer customer = new Customer(customerName, surname, email, phone);
        if (customer.createIPOApplication(company, shares, payment, document)) {
            customer.addApplication(new IPOApplication(company, shares, payment, document, "pending"));
            return true;
        } else {
            return false;
        }
    }

    public void approveApplication(String company, int shares, double payment, String document) {
        Customer customer = new Customer(customerName, surname, email, phone);
        if (customer.createIPOApplication(company, shares, payment, document)) {
            if (customer.applications.stream()
                    .filter(app -> app.getCompany().equals(company) && app.getStatus().equals("pending"))
                    .findFirst() == null) {
                String message = "Customer " + name + " successfully applied for " + company.getName() + " shares: " + shares + " shares for " + payment + " amount.";
                sendEmailToCustomer(message);
                sendEmailToCompany(company, "approved", shares, payment, document);
                return true;
            } else {
                String message = "Customer " + name + " already has an application with " + company.getName();
                return false;
            }
        } else {
            return false;
        }
    }

    public void rejectApplication(String company, int shares, double payment, String document) {
        Customer customer = new Customer(customerName, surname, email, phone);
        if (customer.createIPOApplication(company, shares, payment, document)) {
            if (customer.applications.stream()
                    .filter(app -> app.getCompany().equals(company) && app.getStatus().equals("pending"))
                    .findFirst() == null) {
                String message = "Customer " + name + " rejected application for " + company.getName();
                sendEmailToCustomer(message);
                return true;
            } else {
                String message = "Customer " + name + " already has an application with " + company.getName();
                return false;
            }
        } else {
            return false;
        }
    }

    public int retrieveApplicationCount(String company) {
        Customer customer = new Customer(customerName, surname, email, phone);
        int count = 0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompany().equals(company)) {
                count++;
            }
        }
        return count;
    }

    public double queryTotalApprovedAmount(String company) {
        Customer customer = new Customer(customerName, surname, email, phone);
        double total = 0;
        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompany().equals(company) && app.getStatus().equals("approved")) {
                total += app.getPayment();
            }
        }
        return total;
    }

    public void cancelPendingApplication(String company) {
        Customer customer = new Customer(customerName, surname, email, phone);
        for (IPOApplication app : customer.getApplications()) {
            if (app.getCompany().equals(company) && app.getStatus().equals("pending")) {
                app.setStatus("canceled");
                return true;
            }
        }
        return false;
    }
}

// Example methods for sending emails (to be implemented as needed)
private void sendEmailToCustomer(String message) {
    // Implementation for sending email to customer
}

private void sendEmailToCompany(String company, String subject, String body, String document) {
    // Implementation for sending email to company
}
/*=== COMPILE LOG ===
2025-06-29 18:01:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample5\src\FJC.java:202: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
private void sendEmailToCustomer(String message) {
        ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
