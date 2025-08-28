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
     * @param id The unique ID of the savings account.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(id))) {
            return false; // Account ID must be unique
        }
        SavingAccount account = new SavingAccount(id);
        accounts.add(account);
        return true;
    }

    /**
     * Adds an investment account to the customer.
     * @param id The unique ID of the investment account.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(id))) {
            return false; // Account ID must be unique
        }
        InvestmentAccount account = new InvestmentAccount(id);
        accounts.add(account);
        return true;
    }

    /**
     * Removes a savings account from the customer.
     * @param id The ID of the savings account to remove.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        return removeAccount(id, SavingAccount.class);
    }

    /**
     * Removes an investment account from the customer.
     * @param id The ID of the investment account to remove.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        return removeAccount(id, InvestmentAccount.class);
    }

    private boolean removeAccount(String id, Class<? extends Account> type) {
        Account account = accounts.stream()
                .filter(acc -> acc.getId().equals(id) && type.isInstance(acc))
                .findFirst()
                .orElse(null);

        if (account == null || account.getBalance() != 0 ||
                (account instanceof InvestmentAccount && !((InvestmentAccount) account).getTransactions().isEmpty())) {
            return false; // Cannot remove accounts with balance or transactions
        }

        accounts.remove(account);
        return true;
    }

    public List<Account> getAccounts() {
        return accounts;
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
}

/**
 * Abstract base class for all types of accounts.
 */
abstract class Account {
    private String id;
    private double balance;

    public Account(String id) {
        this.id = id;
        this.balance = 0.0;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = round(balance);
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1_000_000) {
            return false; // Invalid amount
        }
        this.balance = round(this.balance + amount);
        return true;
    }

    protected double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public abstract AccountType getType();
}

class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
        this.interestRate = 0.0;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates and updates the daily interest for the savings account.
     * @return The calculated daily interest.
     */
    public double calculateDailyInterest() {
        double dailyInterest = round(getBalance() * interestRate / 360);
        setBalance(getBalance() + dailyInterest);
        return dailyInterest;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = round(stockCost * 0.1);
        double totalCost = stockCost + commission;

        if (getBalance() < totalCost) {
            return false; // Insufficient balance
        }

        setBalance(getBalance() - totalCost);
        addTransaction(quantity, price, commission, stockSymbol);
        return true;
    }

    private void addTransaction(int quantity, double price, double commission, String stockSymbol) {
        StockTransaction transaction = new StockTransaction();
        transaction.setStock(stockSymbol);
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transaction.setCommission(commission);
        transactions.add(transaction);
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the account, including balance and stocks.
     */
    public double calculateValue() {
        double stockValue = transactions.stream()
                .mapToDouble(tx -> tx.getQuantity() * tx.getPrice() * 1.1)
                .sum();
        return round(getBalance() + stockValue);
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }
}

class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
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

enum AccountType {
    SAVINGS, INVESTMENT
}
/*=== COMPILE LOG ===
2025-07-02 15:34:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
