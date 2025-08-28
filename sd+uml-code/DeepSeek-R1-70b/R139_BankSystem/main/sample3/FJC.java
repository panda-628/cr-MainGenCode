import java.util.ArrayList;
import java.util.List;

// Represents a customer in the bank system
class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    /**
     * Adds a savings account to the customer's account list.
     * @param id The unique ID of the savings account
     * @return true if the account was added successfully
     */
    public boolean addSavingAccount(String id) {
        SavingAccount account = new SavingAccount(id);
        return accounts.add(account);
    }

    /**
     * Adds an investment account to the customer's account list.
     * @param id The unique ID of the investment account
     * @return true if the account was added successfully
     */
    public boolean addInvestmentAccount(String id) {
        InvestmentAccount account = new InvestmentAccount(id);
        return accounts.add(account);
    }

    /**
     * Removes a specified investment account from the customer's account list.
     * @param id The ID of the account to remove
     * @return true if the account was successfully removed
     */
    public boolean removeInvestmentAccount(String id) {
        return accounts.removeIf(account -> account.getId().equals(id) && account instanceof InvestmentAccount);
    }

    /**
     * Removes a specified savings account from the customer's account list.
     * @param id The ID of the account to remove
     * @return true if the account was successfully removed
     */
    public boolean removeSavingAccount(String id) {
        return accounts.removeIf(account -> account.getId().equals(id) && account instanceof SavingAccount);
    }
}

// Abstract base class for all types of accounts
abstract class Account {
    protected String id;
    protected double balance;

    public Account(String id) {
        this.id = id;
        this.balance = 0.0;
    }

    /**
     * Gets the unique ID of the account
     * @return The account ID
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the current balance of the account
     * @return The balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Gets the type of the account
     * @return The account type
     */
    public abstract AccountType getType();

    /**
     * Deposits money into the account
     * @param amount The amount to deposit
     * @return true if the deposit was successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1_000_000) {
            balance += amount;
            return true;
        }
        return false;
    }
}

// Enum for account types
enum AccountType {
    SAVINGS,
    INVESTMENT
}

// Represents a savings account with interest calculation
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
        this.interestRate = 0.0;
    }

    /**
     * Gets the interest rate of the savings account
     * @return The interest rate
     */
    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Sets the interest rate for the savings account
     * @param rate The new interest rate
     */
    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }

    /**
     * Calculates and adds the daily interest to the account balance
     * The interest is calculated as balance * rate / 360
     * @return The calculated daily interest
     */
    public double calculateDailyInterest() {
        double interest = balance * interestRate / 360;
        balance += interest;
        return interest;
    }
}

// Represents an investment account with stock transactions
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }

    /**
     * Buys stocks and updates the account balance
     * @param stockSymbol The symbol of the stock
     * @param quantity The number of stocks to buy
     * @param price The price per stock
     * @return true if the transaction was successful
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.10; // 10% commission
        double total = totalCost + commission;

        if (balance >= total) {
            balance -= total;
            StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
            transactions.add(transaction);
            return true;
        }
        return false;
    }

    /**
     * Adds a stock transaction to the account's transaction list
     * @param quantity The number of stocks
     * @param price The price per stock
     */
    private void addTransaction(int quantity, double price) {
        double commission = quantity * price * 0.10;
        StockTransaction transaction = new StockTransaction(null, quantity, price, commission);
        transactions.add(transaction);
    }

    /**
     * Calculates the total value of the investment account
     * Including the account balance and the value of all stocks
     * @return The total value of the investment account
     */
    public double calculateValue() {
        double totalValue = balance;
        for (StockTransaction transaction : transactions) {
            double currentValue = transaction.getQuantity() * (transaction.getPrice() * 1.10);
            totalValue += currentValue;
        }
        return Math.round(totalValue * 100.0) / 100.0;
    }
}

// Represents a stock transaction with commission details
class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    public StockTransaction(String stock, int quantity, double price, double commission) {
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

    // Getters and setters
    public String getStock() { return stock; }
    public void setStock(String stock) { this.stock = stock; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getCommission() { return commission; }
    public void setCommission(double commission) { this.commission = commission; }
}
/*=== COMPILE LOG ===
2025-06-28 16:58:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
