/**
 * Represents a Customer in the bank system.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

public Customer() {
        this.accounts = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    /**
     * Adds an account to the customer.
     * @param account The account to add.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addAccount(Account account) {
        if (!accounts.contains(account)) {
            accounts.add(account);
            return true;
        }
        return false;
    }

    /**
     * Removes an account from the customer.
     * @param accountId The ID of the account to remove.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account account = getAccountById(accountId);
        if (account != null && account.getBalance() == 0 && account.getTransactions().isEmpty()) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    /**
     * Retrieves an account by its ID.
     * @param accountId The ID of the account to retrieve.
     * @return The account if found, null otherwise.
     */
    private Account getAccountById(String accountId) {
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                return account;
            }
        }
        return null;
    }
}

/**
 * Represents an Account in the bank system.
 */
 class Account {
    private String id;
    private double balance;
    private List<Transaction> transactions;

public Account() {
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }
    public Account(String id) {
        this.id = id;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }

    /**
     * Calculates the daily interest and updates the balance.
     */
    public void calculateDailyInterest() {
        // Assuming interest rate is 5%
        double interestRate = 0.05;
        double dailyInterest = balance * interestRate / 360;
        balance += dailyInterest;
    }
}

/**
 * Represents a Transaction in the bank system.
 */
 class Transaction {
    private String type;
    private double amount;
    private String stockTicker;
    private int stockQuantity;
    private double stockPrice;

public Transaction() {
    }
    public Transaction(String type, double amount, String stockTicker, int stockQuantity, double stockPrice) {
        this.type = type;
        this.amount = amount;
        this.stockTicker = stockTicker;
        this.stockQuantity = stockQuantity;
        this.stockPrice = stockPrice;
    }

    // Getters and Setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getStockTicker() {
        return stockTicker;
    }

    public void setStockTicker(String stockTicker) {
        this.stockTicker = stockTicker;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public double getStockPrice() {
        return stockPrice;
    }

    public void setStockPrice(double stockPrice) {
        this.stockPrice = stockPrice;
    }

    /**
     * Buys stocks in the investment account.
     * @param account The investment account.
     * @param stockTicker The stock ticker.
     * @param stockQuantity The quantity of stocks to buy.
     * @param stockPrice The price of each stock.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean buyStock(Account account, String stockTicker, int stockQuantity, double stockPrice) {
        double stockCost = stockQuantity * stockPrice;
        double commission = stockCost * 0.10;
        double totalCost = stockCost + commission;

        if (account.getBalance() >= totalCost) {
            account.setBalance(account.getBalance() - totalCost);
            account.getTransactions().add(new Transaction("BUY", totalCost, stockTicker, stockQuantity, stockPrice));
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account.
     * @param account The investment account.
     * @return The value of the investment account, including the account balance and the total value of stocks.
     */
    public double calculateInvestmentValue(Account account) {
        double totalValue = 0.0;
        for (Transaction transaction : account.getTransactions()) {
            if (transaction.getType().equals("BUY")) {
                totalValue += transaction.getStockQuantity() * transaction.getStockPrice() * 1.1;
            }
        }
        return totalValue + account.getBalance();
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:7: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:32: 错误: 找不到符号
    public List<Account> getAccounts() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:36: 错误: 找不到符号
    public void setAccounts(List<Account> accounts) {
                            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:88: 错误: 找不到符号
    private List<Transaction> transactions;
            ^
  符号:   类 List
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:113: 错误: 找不到符号
    public List<Transaction> getTransactions() {
           ^
  符号:   类 List
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:117: 错误: 找不到符号
    public void setTransactions(List<Transaction> transactions) {
                                ^
  符号:   类 List
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:12: 错误: 找不到符号
        this.accounts = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:93: 错误: 找不到符号
        this.transactions = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 Account
8 个错误
=== END COMPILE LOG ===*/
