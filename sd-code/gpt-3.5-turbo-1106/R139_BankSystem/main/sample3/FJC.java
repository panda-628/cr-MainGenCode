/**
 * Class representing a customer of the bank.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Constructor for Customer class.
     * @param name The name of the customer.
     * @param address The address of the customer.
     */
public Customer() {
        this.accounts = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    // Getter and Setter methods for name and address

    /**
     * Add an account to the customer's list of accounts.
     * @param account The account to be added.
     */
    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    /**
     * Remove an account from the customer's list of accounts.
     * @param accountId The ID of the account to be removed.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeAccount(int accountId) {
        for (Account account : accounts) {
            if (account.getAccountId() == accountId) {
                if (account.getBalance() == 0 && account.getStockTransactions().isEmpty()) {
                    accounts.remove(account);
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }
}

/**
 * Class representing a bank account.
 */
 class Account {
    private int accountId;
    private double balance;
    private List<StockTransaction> stockTransactions;

    /**
     * Constructor for Account class.
     * @param accountId The ID of the account.
     * @param balance The initial balance of the account.
     */
public Account() {
        this.stockTransactions = new ArrayList<>();
    }
    public Account(int accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
        this.stockTransactions = new ArrayList<>();
    }

    // Getter and Setter methods for accountId and balance

    /**
     * Add a stock transaction to the account's list of transactions.
     * @param stockTransaction The stock transaction to be added.
     */
    public void addStockTransaction(StockTransaction stockTransaction) {
        this.stockTransactions.add(stockTransaction);
    }

    /**
     * Remove a stock transaction from the account's list of transactions.
     * @param stockTransaction The stock transaction to be removed.
     */
    public void removeStockTransaction(StockTransaction stockTransaction) {
        this.stockTransactions.remove(stockTransaction);
    }

    /**
     * Deposit money into the account and update the balance.
     * @param amount The amount to be deposited.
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
     * @param interestRate The interest rate for the savings account.
     */
    public void calculateDailyInterest(double interestRate) {
        double dailyInterest = (this.balance * interestRate) / 360;
        this.balance += dailyInterest;
    }

    /**
     * Calculate the value of the investment account.
     * @param stockMarketPrices A map containing the current stock market prices.
     * @return The value of the investment account.
     */
    public double calculateInvestmentValue(Map<String, Double> stockMarketPrices) {
        double totalValue = this.balance;
        for (StockTransaction transaction : stockTransactions) {
            double currentPrice = stockMarketPrices.get(transaction.getStockTicker());
            totalValue += (transaction.getQuantity() * currentPrice * 1.1);
        }
        return totalValue;
    }
}

/**
 * Class representing a stock transaction.
 */
 class StockTransaction {
    private String stockTicker;
    private int quantity;
    private double price;

    /**
     * Constructor for StockTransaction class.
     * @param stockTicker The ticker symbol of the stock.
     * @param quantity The quantity of stocks bought/sold.
     * @param price The price per stock.
     */
public StockTransaction() {
    }
    public StockTransaction(String stockTicker, int quantity, double price) {
        this.stockTicker = stockTicker;
        this.quantity = quantity;
        this.price = price;
    }

    // Getter and Setter methods for stockTicker, quantity, and price
}
/*=== COMPILE LOG ===
2025-06-29 15:06:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample3\src\FJC.java:7: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample3\src\FJC.java:56: 错误: 找不到符号
    private List<StockTransaction> stockTransactions;
            ^
  符号:   类 List
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample3\src\FJC.java:115: 错误: 找不到符号
    public double calculateInvestmentValue(Map<String, Double> stockMarketPrices) {
                                           ^
  符号:   类 Map
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample3\src\FJC.java:17: 错误: 找不到符号
        this.accounts = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample3\src\FJC.java:37: 错误: 找不到符号
            if (account.getAccountId() == accountId) {
                       ^
  符号:   方法 getAccountId()
  位置: 类型为Account的变量 account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample3\src\FJC.java:38: 错误: 找不到符号
                if (account.getBalance() == 0 && account.getStockTransactions().isEmpty()) {
                           ^
  符号:   方法 getBalance()
  位置: 类型为Account的变量 account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample3\src\FJC.java:38: 错误: 找不到符号
                if (account.getBalance() == 0 && account.getStockTransactions().isEmpty()) {
                                                        ^
  符号:   方法 getStockTransactions()
  位置: 类型为Account的变量 account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample3\src\FJC.java:66: 错误: 找不到符号
        this.stockTransactions = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample3\src\FJC.java:118: 错误: 找不到符号
            double currentPrice = stockMarketPrices.get(transaction.getStockTicker());
                                                                   ^
  符号:   方法 getStockTicker()
  位置: 类型为StockTransaction的变量 transaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample3\src\FJC.java:119: 错误: 找不到符号
            totalValue += (transaction.getQuantity() * currentPrice * 1.1);
                                      ^
  符号:   方法 getQuantity()
  位置: 类型为StockTransaction的变量 transaction
10 个错误
=== END COMPILE LOG ===*/
