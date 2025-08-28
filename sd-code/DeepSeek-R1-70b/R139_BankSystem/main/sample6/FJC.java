import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the bank system.
 */
class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

public Customer() {
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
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

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    /**
     * Adds an account to the customer's list of accounts.
     * @param account The account to add.
     * @return True if the account was successfully added, false if an account with the same ID already exists.
     */
    public boolean addAccount(Account account) {
        for (Account existing : accounts) {
            if (existing.getAccountId().equals(account.getAccountId())) {
                return false;
            }
        }
        accounts.add(account);
        return true;
    }

    /**
     * Removes an account from the customer's list of accounts if it meets the criteria.
     * @param accountId The ID of the account to remove.
     * @return True if the account was successfully removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account toRemove = null;
        for (Account a : accounts) {
            if (a.getAccountId().equals(accountId)) {
                toRemove = a;
                break;
            }
        }
        if (toRemove == null) {
            return false;
        }

        if (toRemove instanceof InvestmentAccount) {
            InvestmentAccount ia = (InvestmentAccount) toRemove;
            if (!ia.getStockTransactions().isEmpty()) {
                return false;
            }
        }

        if (toRemove.getBalance() != 0) {
            return false;
        }

        accounts.remove(toRemove);
        return true;
    }
}

/**
 * Represents a generic bank account with an account ID and balance.
 */
abstract class Account {
    private String accountId;
    private double balance;

public Account() {
    }
    public Account(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Deposits money into the account if the amount is valid.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1e6) {
            return false;
        }
        this.balance += amount;
        return true;
    }
}

/**
 * Represents a savings account that earns daily interest.
 */
class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String accountId, double balance, double interestRate) {
        super(accountId, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates and adds the daily interest to the account balance.
     * The interest is calculated as (balance * interestRate) / 360 and rounded to two decimal places.
     */
    public void calculateDailyInterest() {
        double interest = this.getBalance() * this.interestRate / 360;
        interest = Math.round(interest * 100) / 100.0;
        this.setBalance(this.getBalance() + interest);
    }
}

/**
 * Represents an investment account that can hold stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions = new ArrayList<>();

public InvestmentAccount() {
    }
    public InvestmentAccount(String accountId, double balance) {
        super(accountId, balance);
    }

    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    public void setStockTransactions(List<StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }

    /**
     * Buys stocks and updates the account balance, including a 10% commission.
     * The transaction is recorded if successful.
     * @param ticker The stock ticker symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction was successful, false otherwise.
     */
    public boolean buyStocks(String ticker, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double total = cost + commission;

        if (super.getBalance() < total) {
            return false;
        }

        super.setBalance(super.getBalance() - total);
        StockTransaction tx = new StockTransaction(ticker, quantity, price, commission);
        this.stockTransactions.add(tx);
        return true;
    }

    /**
     * Calculates the total value of the investment account, including the balance and stock value.
     * Each stock's value is calculated as quantity * (purchase price * 1.1).
     * Returns 0 if there are no stock transactions.
     * @return The total value rounded to two decimal places.
     */
    public double calculateValue() {
        if (this.stockTransactions.isEmpty()) {
            return 0.0;
        }

        double totalValue = super.getBalance();
        for (StockTransaction tx : stockTransactions) {
            double currentValue = tx.getQuantity() * (tx.getPrice() * 1.1);
            totalValue += currentValue;
        }

        totalValue = Math.round(totalValue * 100) / 100.0;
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
    private double commission;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double price, double commission) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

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

    public double getCommission() {
        return commission;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:35:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
