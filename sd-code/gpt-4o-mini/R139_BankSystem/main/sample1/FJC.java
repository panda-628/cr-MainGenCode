import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a customer of the bank.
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

    /**
     * Adds an account to the customer's account list.
     * @param account The account to be added.
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }

    /**
     * Removes an account based on account ID.
     * @param accountId The unique ID of the account to be removed.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        for (Account account : accounts) {
            if (account.getId().equals(accountId) && account.getBalance() == 0 && account.getTransactions().isEmpty()) {
                accounts.remove(account);
                return true;
            }
        }
        return false;
    }
}

/**
 * Abstract class representing a bank account.
 */
abstract class Account {
    private String id;
    private double balance;

public Account() {
    }
    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Deposits a specified amount into the account.
     * @param amount The amount to deposit.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            this.balance += amount;
            return true;
        }
        return false;
    }

    public abstract double calculateValue();
}

/**
 * Represents a savings account with an interest rate.
 */
class SavingsAccount extends Account {
    private double interestRate; // e.g., 0.05 for 5%

public SavingsAccount() {
    }
    public SavingsAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates daily interest and updates the balance.
     * @return The updated balance after interest is added.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (getBalance() * interestRate) / 360;
        setBalance(Math.round((getBalance() + dailyInterest) * 100.0) / 100.0);
        return getBalance();
    }

    @Override
    public double calculateValue() {
        return getBalance();
    }
}

/**
 * Represents an investment account where stocks can be bought.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, double balance) {
        super(id, balance);
        this.transactions = new ArrayList<>();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param ticker The stock ticker symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction is successful, false otherwise.
     */
    public boolean buyStocks(String ticker, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.10; // 10% commission

        if (getBalance() >= (totalCost + commission)) {
            transactions.add(new StockTransaction(ticker, quantity, price));
            setBalance(getBalance() - (totalCost + commission));
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value including the account balance and stocks value.
     */
    @Override
    public double calculateValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.calculateCurrentValue();
        }
        return Math.round(totalValue * 100.0) / 100.0; // Keep two decimal places
    }
}

/**
 * Represents a stock transaction.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private double purchasePrice;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double purchasePrice) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
    }

    public String getTicker() {
        return ticker;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    /**
     * Calculates the current value of the stocks based on the market price.
     * @return The total current value of the stocks.
     */
    public double calculateCurrentValue() {
        double marketPrice = purchasePrice * 1.1; // Assume market price is 10% higher
        return Math.round((quantity * marketPrice) * 100.0) / 100.0; // Keep two decimal places
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:42:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R139_BankSystem_sample1\src\FJC.java:55: 错误: 找不到符号
            if (account.getId().equals(accountId) && account.getBalance() == 0 && account.getTransactions().isEmpty()) {
                                                                                         ^
  符号:   方法 getTransactions()
  位置: 类型为Account的变量 account
1 个错误
=== END COMPILE LOG ===*/
