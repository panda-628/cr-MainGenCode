import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with a list of accounts.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

    /**
     * Gets an account by its ID.
     * @param accountId The ID of the account to retrieve.
     * @return The account with the specified ID, or null if not found.
     */
public Customer() {
    }
    public Account getAccountById(String accountId) {
        return accounts.stream().filter(account -> account.getAccountId().equals(accountId)).findFirst().orElse(null);
    }

    /**
     * Adds an account to the customer's account list.
     * @param account The account to add.
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }

    /**
     * Removes an account from the customer's account list if it has no balance and no transactions.
     * @param accountId The ID of the account to remove.
     * @return true if the account was removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account account = getAccountById(accountId);
        if (account != null && account.getBalance() == 0 && (account instanceof InvestmentAccount ? ((InvestmentAccount) account).getTransactions().isEmpty() : true)) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    // Getters and setters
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
}

/**
 * Represents a generic account with a balance.
 */
abstract class Account {
    private String accountId;
    private double balance;

    /**
     * Deposits a specified amount into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit was successful, false otherwise.
     */
public Account() {
    }
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }

    /**
     * Gets the current balance of the account.
     * @return The account balance.
     */
    public double getBalance() {
        return balance;
    }

    // Getters and setters
    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

/**
 * Represents a savings account with an interest rate.
 */
 class SavingsAccount extends Account {
    private double interestRate;

    /**
     * Calculates the daily interest and updates the balance.
     */
public SavingsAccount() {
    }
    public void calculateDailyInterest() {
        double dailyInterest = getBalance() * interestRate / 360;
        setBalance(getBalance() + dailyInterest);
    }

    /**
     * Gets the interest rate of the savings account.
     * @return The interest rate.
     */
    public double getInterestRate() {
        return interestRate;
    }

    // Setter
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}

/**
 * Represents an investment account with stock transactions.
 */
 class InvestmentAccount extends Account {
    private List<Transaction> transactions = new ArrayList<>();

    /**
     * Buys stocks and updates the investment account balance.
     * @param stockTicker The ticker of the stock to buy.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction was successful, false otherwise.
     */
public InvestmentAccount() {
    }
    public boolean buyStock(String stockTicker, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        if (getBalance() >= stockCost + commission) {
            setBalance(getBalance() - stockCost - commission);
            transactions.add(new Transaction(stockTicker, quantity, price, commission, stockCost + commission));
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account.
     * @return The total value of the investment account, including stock value and balance.
     */
    public double calculateInvestmentValue() {
        double investmentValue = 0;
        for (Transaction transaction : transactions) {
            double stockValue = transaction.getQuantity() * (transaction.getPrice() * 1.1);
            investmentValue += stockValue;
        }
        return investmentValue + getBalance();
    }

    /**
     * Gets the list of stock transactions.
     * @return The list of transactions.
     */
    public List<Transaction> getTransactions() {
        return transactions;
    }

    // Getters and setters
    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }
}

/**
 * Represents a stock with a ticker, quantity, and price.
 */
 class Stock {
    private String ticker;
    private int quantity;
    private double price;

    /**
     * Gets the value of the stock.
     * @param currentPrice The current market price of the stock.
     * @return The value of the stock.
     */
public Stock() {
    }
    public double getValue(double currentPrice) {
        return quantity * (currentPrice * 1.1);
    }

    // Getters and setters
    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

/**
 * Represents a stock transaction with details.
 */
 class Transaction {
    private String stockTicker;
    private int quantity;
    private double price;
    private double commission;
    private double amount;

    /**
     * Gets the stock ticker of the transaction.
     * @return The stock ticker.
     */
public Transaction() {
    }
    public String getStockTicker() {
        return stockTicker;
    }

    // Getters and setters
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getCommission() {
        return commission;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample3\src\FJC.java:159: 错误: 无法将类 Transaction中的构造器 Transaction应用到给定类型;
            transactions.add(new Transaction(stockTicker, quantity, price, commission, stockCost + commission));
                             ^
  需要: 没有参数
  找到:    String,int,double,double,double
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
