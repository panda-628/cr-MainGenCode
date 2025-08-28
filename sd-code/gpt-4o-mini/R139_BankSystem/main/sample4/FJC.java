import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a customer in the bank system.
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

    public String getAddress() {
        return address;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public boolean removeAccount(String accountId) {
        for (Account account : accounts) {
            if (account.getId().equals(accountId) && account.canBeRemoved()) {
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
    protected double balance;

public Account() {
        this.balance = 0;
    }
    public Account(String id) {
        this.id = id;
        this.balance = 0;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
        }
    }

    public abstract boolean canBeRemoved();
}

/**
 * Represents a savings account with an interest rate.
 */
class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, double interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Calculates daily interest and updates the balance.
     * Daily interest = balance * interest rate / 360.
     * @return The new balance after interest is added.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (getBalance() * interestRate) / 360;
        balance += Math.round(dailyInterest * 100.0) / 100.0; // Keep two decimal places
        return balance;
    }

    @Override
    public boolean canBeRemoved() {
        return getBalance() == 0;
    }
}

/**
 * Represents an investment account for buying stocks.
 */
class InvestmentAccount extends Account {
    private List<TransactionRecord> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param ticker the stock ticker
     * @param quantity the number of stocks to buy
     * @param price the price per stock
     * @return true if the transaction is successful, false otherwise
     */
    public boolean buyStocks(String ticker, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.10;

        if (balance >= (stockCost + commission)) {
            balance -= (stockCost + commission);
            transactions.add(new TransactionRecord(ticker, quantity, price));
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account, including the account balance and the total value of stocks.
     * @return total value of the investment account
     */
    public double calculateAccountValue() {
        double totalValue = balance;
        for (TransactionRecord transaction : transactions) {
            totalValue += transaction.getCurrentValue();
        }
        return Math.round(totalValue * 100.0) / 100.0; // Keep two decimal places
    }

    @Override
    public boolean canBeRemoved() {
        return getBalance() == 0 && transactions.isEmpty();
    }
}

/**
 * Represents a record of stock transactions.
 */
class TransactionRecord {
    private String ticker;
    private int quantity;
    private double purchasePrice;

public TransactionRecord() {
    }
    public TransactionRecord(String ticker, int quantity, double purchasePrice) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
    }

    /**
     * Calculates the current value of the stocks based on the market price.
     * @return the total current value of this stock transaction
     */
    public double getCurrentValue() {
        return quantity * (purchasePrice * 1.1); // Assuming a 10% increase in stock price
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:57:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
