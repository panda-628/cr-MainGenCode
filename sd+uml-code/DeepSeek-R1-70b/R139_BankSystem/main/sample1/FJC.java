import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the bank system.
 */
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
     * Adds a savings account to the customer.
     * @param id The unique ID of the account.
     * @return True if the account was added successfully.
     */
    public boolean addSavingAccount(String id) {
        SavingAccount account = new SavingAccount(id);
        return accounts.add(account);
    }

    /**
     * Adds an investment account to the customer.
     * @param id The unique ID of the account.
     * @return True if the account was added successfully.
     */
    public boolean addInvestmentAccount(String id) {
        InvestmentAccount account = new InvestmentAccount(id);
        return accounts.add(account);
    }

    /**
     * Removes an investment account from the customer.
     * @param id The ID of the account to remove.
     * @return True if the account was removed successfully.
     */
    public boolean removeInvestmentAccount(String id) {
        return accounts.removeIf(account -> account.getId().equals(id) && account.getType() == AccountType.INVESTMENT);
    }

    /**
     * Removes a savings account from the customer.
     * @param id The ID of the account to remove.
     * @return True if the account was removed successfully.
     */
    public boolean removeSavingAccount(String id) {
        return accounts.removeIf(account -> account.getId().equals(id) && account.getType() == AccountType.SAVING);
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Account> getAccounts() { return accounts; }
}

/**
 * Abstract class representing a bank account.
 */
abstract class Account {
    protected String id;
    protected double balance;
    protected AccountType type;

    public Account(String id) {
        this.id = id;
        this.balance = 0.0;
    }

    public String getId() { return id; }
    public double getBalance() { return balance; }
    public AccountType getType() { return type; }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit. Must be positive and <= $1,000,000.
     * @return True if the deposit was successful.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            this.balance += amount;
            return true;
        }
        return false;
    }
}

/**
 * Enum representing account types.
 */
enum AccountType {
    SAVING,
    INVESTMENT
}

/**
 * Represents a savings account.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
        this.type = AccountType.SAVING;
        this.interestRate = 0.0;
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    /**
     * Calculates and adds daily interest to the balance.
     * @return The calculated interest amount.
     */
    public double calculateDailyInterest() {
        double interest = balance * interestRate / 360.0;
        interest = Math.round(interest * 100.0) / 100.0; // Round to two decimal places
        this.balance += interest;
        return interest;
    }
}

/**
 * Represents an investment account.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.type = AccountType.INVESTMENT;
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction was successful.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        if (quantity <= 0 || price <= 0) {
            return false;
        }

        double totalCost = quantity * price;
        double commission = totalCost * 0.1; // 10% commission
        double totalAmount = totalCost + commission;

        if (this.balance >= totalAmount) {
            // Deduct the total amount from balance
            this.balance -= totalAmount;

            // Create and add the transaction
            StockTransaction transaction = new StockTransaction();
            transaction.setStock(stockSymbol);
            transaction.setQuantity(quantity);
            transaction.setPrice(price);
            transaction.setCommission(commission);
            this.transactions.add(transaction);

            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value including cash and stock value.
     */
    public double calculateValue() {
        double totalValue = this.balance;
        for (StockTransaction transaction : transactions) {
            double currentValue = transaction.getQuantity() * transaction.getPrice() * 1.1;
            totalValue += currentValue;
        }
        // Round to two decimal places
        return Math.round(totalValue * 100.0) / 100.0;
    }

    // Helper method for transactions
    private void addTransaction(int quantity, double price) {
        StockTransaction transaction = new StockTransaction();
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transactions.add(transaction);
    }
}

/**
 * Represents a stock transaction.
 */
class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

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
2025-06-28 16:52:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
