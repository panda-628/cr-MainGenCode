/**
 * Represents a customer with a name and address.
 */
 class Customer {
    private String name;
    private String address;

    /**
     * Constructs a customer with the given name and address.
     * @param name The customer's name.
     * @param address The customer's address.
     */
public Customer() {
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
    }

    /**
     * Returns the customer's name.
     * @return The customer's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the customer's address.
     * @return The customer's address.
     */
    public String getAddress() {
        return address;
    }
}

/**
 * Represents a generic account with a unique account ID and balance.
 */
public abstract class Account {
    private String accountId;
    private double balance;

    /**
     * Constructs an account with the given account ID and initial balance.
     * @param accountId The unique account ID.
     * @param balance The initial balance.
     */
public Account() {
    }
    public Account(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    /**
     * Returns the account ID.
     * @return The account ID.
     */
    public String getAccountId() {
        return accountId;
    }

    /**
     * Returns the current balance.
     * @return The current balance.
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Sets the balance.
     * @param balance The new balance.
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            setBalance(getBalance() + amount);
            return true;
        }
        return false;
    }

    /**
     * Withdraws money from the account.
     * @param amount The amount to withdraw.
     * @return true if the withdrawal is successful, false otherwise.
     */
    public boolean withdraw(double amount) {
        if (amount > 0 && getBalance() >= amount) {
            setBalance(getBalance() - amount);
            return true;
        }
        return false;
    }
}

/**
 * Represents a savings account with an interest rate.
 */
 class SavingsAccount extends Account {
    private double interestRate;

    /**
     * Constructs a savings account with the given account ID, initial balance, and interest rate.
     * @param accountId The unique account ID.
     * @param balance The initial balance.
     * @param interestRate The interest rate.
     */
public SavingsAccount() {
    }
    public SavingsAccount(String accountId, double balance, double interestRate) {
        super(accountId, balance);
        this.interestRate = interestRate;
    }

    /**
     * Returns the interest rate.
     * @return The interest rate.
     */
    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Sets the interest rate.
     * @param interestRate The new interest rate.
     */
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates the daily interest and updates the balance.
     */
    public void calculateDailyInterest() {
        double dailyInterest = getBalance() * getInterestRate() / 360;
        setBalance(getBalance() + dailyInterest);
    }
}

/**
 * Represents an investment account with stock transactions.
 */
 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    /**
     * Constructs an investment account with the given account ID and initial balance.
     * @param accountId The unique account ID.
     * @param balance The initial balance.
     */
public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String accountId, double balance) {
        super(accountId, balance);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the account balance.
     * @param ticker The stock ticker.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction is successful, false otherwise.
     */
    public boolean buyStock(String ticker, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.10;
        double totalCost = stockCost + commission;
        if (getBalance() >= totalCost) {
            transactions.add(new StockTransaction(ticker, quantity, price, commission));
            setBalance(getBalance() - totalCost);
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account.
     * @return The total value of the investment account.
     */
    public double getStockValue() {
        if (transactions.isEmpty()) {
            return 0;
        }
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return totalValue;
    }
}

/**
 * Represents a stock transaction with details like ticker, quantity, price, and commission.
 */
 class StockTransaction {
    private String ticker;
    private int quantity;
    private double price;
    private double commission;

    /**
     * Constructs a stock transaction with the given details.
     * @param ticker The stock ticker.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @param commission The commission for the transaction.
     */
public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double price, double commission) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

    /**
     * Returns the stock ticker.
     * @return The stock ticker.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Returns the quantity of stocks.
     * @return The quantity of stocks.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Returns the price per stock.
     * @return The price per stock.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Returns the commission for the transaction.
     * @return The commission for the transaction.
     */
    public double getCommission() {
        return commission;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:38: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:149: 错误: 找不到符号
    private List<StockTransaction> transactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:158: 错误: 找不到符号
        this.transactions = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 InvestmentAccount
3 个错误
=== END COMPILE LOG ===*/
public Account() {
}
