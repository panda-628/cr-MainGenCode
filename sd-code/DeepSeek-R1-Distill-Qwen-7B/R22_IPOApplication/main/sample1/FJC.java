// Customer class
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephone;
    private String applicationStatus;
    private int applicationCount;

    // Constructor
public Customer() {
        this.applicationStatus = "available";
        this.applicationCount = 0;
    }
    public Customer(String name, String surname, String email, String telephone) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephone = telephone;
        this.applicationStatus = "available";
        this.applicationCount = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getEmail() { return email; }
    public String getTelephone() { return telephone; }
    public String getStatus() { return applicationStatus; }
    public String getAppCount() { return applicationCount; }
    public void setApplicationStatus(String status) { this.applicationStatus = status; }
    public void setApplicationCount(int count) { this.applicationCount = count; }
}

// Software System class
 class SoftwareSystem {
    private Map<String, Customer> companyMapping;
    private List<Application> applications;

    // Constructor
    public SoftwareSystem() {
        this.companyMapping = new HashMap<>();
        this.applications = new ArrayList<>();
    }

    // Getters and Setters
    public Customer getCusomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    // Similar getters and setters for other fields

    // Methods
    public boolean createApplication(Customer customer, String companyName, int shares, double amount, Document doc) {
        if (!isValidApplication(customer, companyName)) {
            return false;
        }
        if (hasApplication(customer, companyName)) {
            return false;
        }
        Application app = new Application(customer, companyName, shares, amount, doc, "pending");
        addApplication(app);
        return true;
    }

    public boolean approveApplication(Customer customer, String companyName) {
        Application app = getAppApplication(customer, companyName);
        if (app == null) {
            return false;
        }
        if (!isEligible(customer)) {
            return false;
        }
        if (!canApprove(app.getCompanyName())) {
            return false;
        }
        updateApplication(app, "approved");
        sendApprovalEmails(app);
        return true;
    }

    public boolean rejectApplication(Customer customer, String companyName) {
        Application app = getAppApplication(customer, companyName);
        if (app == null) {
            return false;
        }
        if (isEligible(customer)) {
            updateApplication(app, "rejected");
            addToRules(app);
            sendRejectEmail(app);
            return true;
        }
        return false;
    }

    // Helper methods
    private boolean isValidApplication(Customer customer, String companyName) {
        return customer.getStatus().equals("available");
    }

    private boolean hasApplication(Customer customer, String companyName) {
        return companyMapping.containsKey(customer) && 
               companyMapping.get(customer).containsKeyOrCreate(new Customer(customer.getName(), 
            // ... (rest of the method)
    }

    // Similar helper methods for other rules and checks
}

// Rules class
 class Rules {
    private List<Application> applications;

    // Constructor
    public Rules() {
        this.applications = new ArrayList<>();
    }

    // Getters and Setters
    public void addApplication(Application app) { this.applications.add(app); }
    // Other getters/setters

    // Method
    public void rejectApplication(Application app) {
        if (app.getStatus().equals("pending") || app.getStatus().equals("approving")) {
            app.setStatus("rejected");
            updateRules(app);
        }
    }
}

// Application class
 class Application {
    private Customer customer;
    private String companyName;
    private int shares;
    private double amount;
    private Document doc;
    private String status;

    // Constructor
public Application() {
    }
    public Application(Customer customer, String companyName, int shares, double amount, Document doc, String status) {
        this.customer = customer;
        this.companyName = companyName;
        this.shares = shares;
        this.amount = amount;
        this.doc = doc;
        this.status = status;
    }

    // Getters and Setters
    public void setCustomer(Customer customer) { this.customer = customer; }
    // Similar for others

    // Method
    public void updateApplication(Application app, String newStatus) {
        app.setStatus(newStatus);
    }

    // Method
    public void sendApprovalEmails(Application app) {
        StringBuilder message = new StringBuilder();
        message.append("Customer: ").append(app(customer).getName())
                .append(", Surname: ").append(app(customer).getSurname())
                .append(", Email: ").append(app(customer).getEmail())
                .append(", Telephone: ").append(app(customer).getTelephone())
                .append("\nApplied Company: ").append(app.getCompanyName())
                .append("\nNumber of Shares: ").append(app.shares)
                .append("\nAmount Paid: ").append(app.amount);
        // Similar for rejection
    }

    // Method
    public void sendRejectEmail(Application app) {
        // Similar logic
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:01:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R22_IPOApplication_sample1\src\FJC.java:99: 错误: 非法的表达式开始
    }
    ^
1 个错误
=== END COMPILE LOG ===*/
