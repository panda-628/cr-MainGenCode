import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer of the bank with a name and address.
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

    /**
     * Adds an account to the customer's account list.
     * @param account The account to be added.
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }

    /**
     * Removes an account from the customer's account list by ID.
     * @param accountId The ID of the account to be removed.
     * @return true if the account was successfully removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                if (account.getBalance() == 0 && account instanceof InvestmentAccount && ((InvestmentAccount) account).getTransactions().isEmpty()) {
                    accounts.remove(account);
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}

/**
 * Abstract class representing a bank account.
 */
abstract class Account {
    protected String id;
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

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if deposit is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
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

public SavingsAccount() {
    }
    public SavingsAccount(String id, double interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    /**
     * Calculates the daily interest to be applied to the balance.
     * @return The calculated daily interest.
     */
    public double calculateDailyInterest() {
        return Math.round((balance * interestRate / 360) * 100.0) / 100.0;
    }

    /**
     * Applies the daily interest to the balance.
     */
    public void applyDailyInterest() {
        balance += calculateDailyInterest();
    }
}

/**
 * Represents an investment account for buying stocks.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id) {
        super(id);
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
        double totalCost = (quantity * price) * 1.1; // Including commission
        if (balance >= totalCost) {
            balance -= totalCost;
            transactions.add(new StockTransaction(ticker, quantity, price));
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value including balance and stocks, or 0 if no transactions exist.
     */
    public double calculateTotalValue() {
        if (transactions.isEmpty()) {
            return 0;
        }
        double totalValue = balance;
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getTransactionValue(1.1); // Current price is 10% more
        }
        return Math.round(totalValue * 100.0) / 100.0;
    }
}

/**
 * Represents a stock transaction for an investment account.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private double price;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double price) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
    }

    /**
     * Calculates the total value of the stock transaction based on the current price.
     * @param currentPriceMultiplier The multiplier to adjust for current price.
     * @return The total value of the stock transaction.
     */
    public double getTransactionValue(double currentPriceMultiplier) {
        return Math.round((quantity * price * currentPriceMultiplier) * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:54:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
