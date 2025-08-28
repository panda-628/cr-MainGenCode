/**
 * A class to represent a customer in the bank system.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Get the name of the customer.
     * @return The name of the customer.
     */
public Customer() {
    }
    public String getName() {
        return name;
    }

    /**
     * Set the name of the customer.
     * @param name The name of the customer.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the address of the customer.
     * @return The address of the customer.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the customer.
     * @param address The address of the customer.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Get the accounts of the customer.
     * @return The accounts of the customer.
     */
    public List<Account> getAccounts() {
        return accounts;
    }

    /**
     * Add an account to the customer's accounts.
     * @param account The account to be added.
     */
    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    /**
     * Remove an account from the customer's accounts.
     * @param accountId The ID of the account to be removed.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                if (account.getBalance() == 0 && account.getStockTransactions().isEmpty()) {
                    this.accounts.remove(account);
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * A class to represent an account in the bank system.
 */
 class Account {
    private String id;
    private double balance;
    private List<StockTransaction> stockTransactions;

    /**
     * Get the ID of the account.
     * @return The ID of the account.
     */
public Account() {
    }
    public String getId() {
        return id;
    }

    /**
     * Set the ID of the account.
     * @param id The ID of the account.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the balance of the account.
     * @return The balance of the account.
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Set the balance of the account.
     * @param balance The balance of the account.
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Get the stock transactions of the account.
     * @return The stock transactions of the account.
     */
    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    /**
     * Deposit money into the account and update the balance.
     * @param amount The amount of money to deposit.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            this.balance += amount;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Calculate the daily interest of the savings account and update the balance.
     * @param interestRate The interest rate of the savings account.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean calculateDailyInterest(double interestRate) {
        double dailyInterest = this.balance * interestRate / 360;
        this.balance += dailyInterest;
        return true;
    }

    /**
     * Buy stocks and update the investment account balance.
     * @param stock The stock to be bought.
     * @param quantity The quantity of stocks to be bought.
     * @param price The price of the stock.
     * @return True if save the transaction records successfully, false otherwise.
     */
    public boolean buyStock(Stock stock, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;
        if (totalCost <= this.balance) {
            this.balance -= totalCost;
            StockTransaction transaction = new StockTransaction(stock, quantity, price);
            this.stockTransactions.add(transaction);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Calculate the value of the investment account.
     * @return The value of the investment account.
     */
    public double calculateInvestmentValue() {
        double totalStockValue = 0;
        for (StockTransaction transaction : stockTransactions) {
            totalStockValue += transaction.getStock().getPrice() * transaction.getQuantity() * 1.1;
        }
        return totalStockValue + this.balance;
    }
}

/**
 * A class to represent a stock transaction in the bank system.
 */
 class StockTransaction {
    private Stock stock;
    private int quantity;
    private double price;

    // Constructor, getters and setters
public StockTransaction() {
    }
}

/**
 * A class to represent a stock in the bank system.
 */
 class Stock {
    private String ticker;
    private double currentPrice;

    // Constructor, getters and setters
public Stock() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:06:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample2\src\FJC.java:7: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample2\src\FJC.java:45: 错误: 找不到符号
    public List<Account> getAccounts() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample2\src\FJC.java:81: 错误: 找不到符号
    private List<StockTransaction> stockTransactions;
            ^
  符号:   类 List
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample2\src\FJC.java:119: 错误: 找不到符号
    public List<StockTransaction> getStockTransactions() {
           ^
  符号:   类 List
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample2\src\FJC.java:161: 错误: 无法将类 StockTransaction中的构造器 StockTransaction应用到给定类型;
            StockTransaction transaction = new StockTransaction(stock, quantity, price);
                                           ^
  需要: 没有参数
  找到:    Stock,int,double
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample2\src\FJC.java:176: 错误: 找不到符号
            totalStockValue += transaction.getStock().getPrice() * transaction.getQuantity() * 1.1;
                                          ^
  符号:   方法 getStock()
  位置: 类型为StockTransaction的变量 transaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample2\src\FJC.java:176: 错误: 找不到符号
            totalStockValue += transaction.getStock().getPrice() * transaction.getQuantity() * 1.1;
                                                                              ^
  符号:   方法 getQuantity()
  位置: 类型为StockTransaction的变量 transaction
7 个错误
=== END COMPILE LOG ===*/
