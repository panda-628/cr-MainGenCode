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
     * Adds a new savings account to the customer.
     * @param ID The unique ID of the account.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        if (isAccountIdUnique(ID)) {
            SavingAccount account = new SavingAccount(ID);
            account.setCustomer(this);
            accounts.add(account);
            return true;
        }
        return false;
    }

    /**
     * Adds a new investment account to the customer.
     * @param ID The unique ID of the account.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        if (isAccountIdUnique(ID)) {
            InvestmentAccount account = new InvestmentAccount(ID);
            account.setCustomer(this);
            accounts.add(account);
            return true;
        }
        return false;
    }

    /**
     * Removes a savings account from the customer.
     * @param ID The ID of the account to remove.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeSavingAccount(String ID) {
        Account account = findAccount(ID);
        if (account instanceof SavingAccount && canRemoveAccount(account)) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    /**
     * Removes an investment account from the customer.
     * @param ID The ID of the account to remove.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        Account account = findAccount(ID);
        if (account instanceof InvestmentAccount && canRemoveAccount(account)) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    private boolean isAccountIdUnique(String ID) {
        return accounts.stream().noneMatch(acc -> acc.getId().equals(ID));
    }

    private Account findAccount(String ID) {
        return accounts.stream().filter(acc -> acc.getId().equals(ID)).findFirst().orElse(null);
    }

    private boolean canRemoveAccount(Account account) {
        return account.getBalance() == 0 && !(account instanceof InvestmentAccount && !((InvestmentAccount) account).getTransactions().isEmpty());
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
 * Abstract base class for all types of accounts.
 */
abstract class Account {
    protected String id;
    protected double balance;
    protected Customer customer;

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

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }

    public abstract AccountType getType();
}

enum AccountType {
    SAVINGS, INVESTMENT
}

/**
 * Represents a savings account with an interest rate.
 */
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
     * Calculates the daily interest and updates the balance.
     * @return The calculated daily interest.
     */
    public double calculateDailyInterest() {
        double dailyInterest = Math.round((balance * interestRate / 360) * 100.0) / 100.0;
        balance += dailyInterest;
        return dailyInterest;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }
}

/**
 * Represents an investment account for buying stocks.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<StockTransaction> transactions) {
        this.transactions = transactions;
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double totalCost = cost + commission;

        if (balance >= totalCost) {
            balance -= totalCost;
            addTransaction(stockSymbol, quantity, price, commission);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the account.
     */
    public double calculateValue() {
        double stockValue = transactions.stream()
                .mapToDouble(tx -> tx.getQuantity() * tx.getPrice() * 1.1)
                .sum();
        return Math.round((balance + stockValue) * 100.0) / 100.0;
    }

    private void addTransaction(String stockSymbol, int quantity, double price, double commission) {
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
        transactions.add(transaction);
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }
}

/**
 * Represents a stock transaction record.
 */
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
/*=== COMPILE LOG ===
2025-07-02 15:34:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
