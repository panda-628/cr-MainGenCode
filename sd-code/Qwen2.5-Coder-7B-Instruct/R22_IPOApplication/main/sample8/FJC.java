/**
 * Represents a customer applying for an IPO.
 */
 class Customer {
    private String name;
    private String surname;
    private String email;
    private String telephoneNumber;
    private List<IPOApplication> applications;

    /**
     * Constructs a new customer.
     * @param name The customer's name.
     * @param surname The customer's surname.
     * @param email The customer's email address.
     * @param telephoneNumber The customer's telephone number.
     */
public Customer() {
        this.applications = new ArrayList<>();
    }
    public Customer(String name, String surname, String email, String telephoneNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
        this.applications = new ArrayList<>();
    }

    // Getter and Setter methods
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

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }

    public List<IPOApplication> getApplications() {
        return applications;
    }

    public void setApplications(List<IPOApplication> applications) {
        this.applications = applications;
    }

    /**
     * Creates an IPO application.
     * @param company The target company for the application.
     * @param numberOfShares The number of shares to purchase.
     * @param amount The amount of money to pay.
     * @param documentation The legal allowance documentation.
     * @return true if the application is successful, false otherwise.
     */
    public boolean createIPOApplication(String company, int numberOfShares, double amount, byte[] documentation) {
        if (numberOfShares <= 0 || documentation == null) {
            return false;
        }

        for (IPOApplication app : applications) {
            if (app.getCompany().equals(company)) {
                return false;
            }
        }

        applications.add(new IPOApplication(this, company, numberOfShares, amount, documentation));
        return true;
    }

    /**
     * Retrieves a customer's application-count summary.
     * @return The total number of applications, including approved and rejected ones.
     */
    public int getApplicationCountSummary() {
        return applications.size();
    }

    /**
     * Cancels a pending application.
     * @param company The company name of the application to be canceled.
     * @return true if the cancellation succeeds, false otherwise.
     */
    public boolean cancelPendingApplication(String company) {
        for (IPOApplication app : applications) {
            if (app.getCompany().equals(company) && app.getStatus() == IPOApplication.Status.PENDING) {
                applications.remove(app);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents an IPO application.
 */
 class IPOApplication {
    private Customer customer;
    private String company;
    private int numberOfShares;
    private double amount;
    private byte[] documentation;
    private Status status;

 enum Status {
        PENDING,
        APPROVED,
        REJECTED
    }

    /**
     * Constructs a new IPO application.
     * @param customer The customer applying for the IPO.
     * @param company The target company for the application.
     * @param numberOfShares The number of shares to purchase.
     * @param amount The amount of money to pay.
     * @param documentation The legal allowance documentation.
     */
public IPOApplication() {
        this.status = Status.PENDING;
    }
    public IPOApplication(Customer customer, String company, int numberOfShares, double amount, byte[] documentation) {
        this.customer = customer;
        this.company = company;
        this.numberOfShares = numberOfShares;
        this.amount = amount;
        this.documentation = documentation;
        this.status = Status.PENDING;
    }

    // Getter and Setter methods
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public int getNumberOfShares() {
        return numberOfShares;
    }

    public void setNumberOfShares(int numberOfShares) {
        this.numberOfShares = numberOfShares;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public byte[] getDocumentation() {
        return documentation;
    }

    public void setDocumentation(byte[] documentation) {
        this.documentation = documentation;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    /**
     * Approves the IPO application.
     * @throws IllegalArgumentException If the application is not in the pending state.
     */
    public void approve() {
        if (status != Status.PENDING) {
            throw new IllegalArgumentException("Cannot approve a non-pending application.");
        }
        status = Status.APPROVED;
    }

    /**
     * Rejects the IPO application.
     * @throws IllegalArgumentException If the application is not in the pending state.
     */
    public void reject() {
        if (status != Status.PENDING) {
            throw new IllegalArgumentException("Cannot reject a non-pending application.");
        }
        status = Status.REJECTED;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:03:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample8\src\FJC.java:9: 错误: 找不到符号
    private List<IPOApplication> applications;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample8\src\FJC.java:59: 错误: 找不到符号
    public List<IPOApplication> getApplications() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample8\src\FJC.java:63: 错误: 找不到符号
    public void setApplications(List<IPOApplication> applications) {
                                ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R22_IPOApplication_sample8\src\FJC.java:23: 错误: 找不到符号
        this.applications = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 Customer
4 个错误
=== END COMPILE LOG ===*/
