package banking.system;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a customer in the banking system.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Constructs a new Customer with the given name and address.
     * @param name The customer's name.
     * @param address The customer's address.
     */
public Customer() {
        this.accounts = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Account> getAccounts() { return accounts; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }

    /**
     * Adds a new account to the customer's list of accounts if it doesn't already exist.
     * @param account The account to add.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addAccount(Account account) {
        for (Account existing : accounts) {
            if (existing.getID().equals(account.getID())) {
                return false;
            }
        }
        accounts.add(account);
        return true;
    }

    /**
     * Removes an account from the customer's list if it meets the conditions (balance is zero and no transactions for investment accounts).
     * @param account The account to remove.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeAccount(Account account) {
        if (account.getBalance() == 0) {
            if (account instanceof InvestmentAccount) {
                InvestmentAccount ia = (InvestmentAccount) account;
                if (ia.getStockTransactions().isEmpty()) {
                    accounts.remove(account);
                    return true;
                }
            } else {
                accounts.remove(account);
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves an account by its ID.
     * @param id The ID of the account to find.
     * @return The account with the given ID, or null if not found.
     */
    public Account getAccountByID(String id) {
        for (Account account : accounts) {
            if (account.getID().equals(id)) {
                return account;
            }
        }
        return null;
    }
}

/**
 * Abstract base class representing a bank account.
 */
abstract class Account {
    protected String id;
    protected double balance;

    /**
     * Constructs a new Account with the given ID and initial balance of 0.
     * @param id The unique identifier for the account.
     */
public Account() {
        this.balance = 0.0;
    }
    public Account(String id) {
        this.id = id;
        this.balance = 0.0;
    }

    // Getters and setters
    public String getID() { return id; }
    public void setID(String id) { this.id = id; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    /**
     * Deposits money into the account if the amount is valid.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1e6) {
            this.balance += amount;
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
     * Constructs a new SavingsAccount with the given ID and interest rate.
     * @param id The account ID.
     * @param interestRate The annual interest rate as a decimal.
     */
public SavingsAccount() {
    }
    public SavingsAccount(String id, double interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    // Getters and setters
    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    /**
     * Calculates and adds the daily interest to the balance.
     * The interest is calculated as (balance * interestRate) / 360.
     */
    public void calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100.0) / 100.0; // Round to two decimal places
        this.balance += interest;
    }
}

/**
 * Represents an investment account that can hold stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions;

    /**
     * Constructs a new InvestmentAccount with the given ID.
     * @param id The account ID.
     */
public InvestmentAccount() {
        this.stockTransactions = new ArrayList<>();
    }
    public InvestmentAccount(String id) {
        super(id);
        this.stockTransactions = new ArrayList<>();
    }

    // Getters and setters
    public List<StockTransaction> getStockTransactions() { return stockTransactions; }
    public void setStockTransactions(List<StockTransaction> stockTransactions) { this.stockTransactions = stockTransactions; }

    /**
     * Buys stocks and updates the account balance.
     * The total cost includes a 10% commission.
     * @param ticker The stock ticker symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the purchase was successful, false otherwise.
     */
    public boolean buyStock(String ticker, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.1;
        double total = totalCost + commission;

        if (getBalance() >= total) {
            this.balance -= total;
            StockTransaction transaction = new StockTransaction(ticker, quantity, price);
            stockTransactions.add(transaction);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account, including the account balance and the value of all stocks.
     * The value of each stock is calculated as quantity * price * 1.1.
     * @return The total value rounded to two decimal places.
     */
    public double calculateValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : stockTransactions) {
            double currentValue = transaction.getQuantity() * transaction.getPrice() * 1.1;
            totalValue += currentValue;
        }
        totalValue = Math.round(totalValue * 100.0) / 100.0;
        return totalValue;
    }
}

/**
 * Represents a stock transaction with details about the purchase.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private double price;
    private Date date;

    /**
     * Constructs a new StockTransaction with the given details.
     * @param ticker The stock ticker symbol.
     * @param quantity The number of stocks purchased.
     * @param price The price per stock.
     */
public StockTransaction() {
        this.date = new Date();
    }
    public StockTransaction(String ticker, int quantity, double price) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.date = new Date();
    }

    // Getters
    public String getTicker() { return ticker; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public Date getDate() { return date; }
}
/*=== COMPILE LOG ===
2025-06-29 20:36:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
