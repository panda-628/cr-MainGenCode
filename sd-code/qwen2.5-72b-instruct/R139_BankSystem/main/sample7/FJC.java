import java.util.ArrayList;
import java.util.List;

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

    /**
     * Adds an account to the customer.
     * @param account The account to be added.
     * @return True if the account is successfully added, false otherwise.
     */
    public boolean addAccount(Account account) {
        if (account != null && !accounts.contains(account)) {
            accounts.add(account);
            account.setCustomer(this); // Maintain back-reference
            return true;
        }
        return false;
    }

    /**
     * Removes an account from the customer if it meets the criteria.
     * @param accountId The ID of the account to be removed.
     * @return True if the account is successfully removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = accounts.stream()
                .filter(account -> account.getId().equals(accountId))
                .findFirst()
                .orElse(null);

        if (accountToRemove != null && accountToRemove.canBeRemoved()) {
            accounts.remove(accountToRemove);
            accountToRemove.setCustomer(null); // Remove back-reference
            return true;
        }
        return false;
    }

    // Getters and Setters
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
}

/**
 * Abstract base class for accounts.
 */
abstract class Account {
    private String id;
    private double balance;
    private Customer customer;

public Account() {
        this.balance = 0.0;
    }
    public Account(String id) {
        this.id = id;
        this.balance = 0.0;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            this.balance += amount;
            return true;
        }
        return false;
    }

    /**
     * Checks if the account can be removed.
     * @return True if the account can be removed, false otherwise.
     */
    public boolean canBeRemoved() {
        return this.balance == 0 && (this instanceof InvestmentAccount ? ((InvestmentAccount) this).getTransactions().isEmpty() : true);
    }

    // Getters and Setters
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
     * Calculates and updates the daily interest.
     */
    public void calculateDailyInterest() {
        double dailyInterest = Math.round((getBalance() * interestRate / 360) * 100.0) / 100.0;
        setBalance(getBalance() + dailyInterest);
    }

    // Getters and Setters
    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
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

    /**
     * Buys stocks and updates the account balance.
     * @param ticker The stock ticker symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction is successful, false otherwise.
     */
    public boolean buyStock(String ticker, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;

        if (totalCost <= getBalance()) {
            setBalance(getBalance() - totalCost);
            transactions.add(new StockTransaction(ticker, quantity, price, commission));
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the account, rounded to two decimal places.
     */
    public double calculateInvestmentValue() {
        double stockValue = transactions.stream()
                .mapToDouble(transaction -> transaction.getQuantity() * transaction.getPrice() * 1.1)
                .sum();
        return Math.round((getBalance() + stockValue) * 100.0) / 100.0;
    }

    // Getters
    public List<StockTransaction> getTransactions() {
        return transactions;
    }
}

/**
 * Represents a stock transaction.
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

    // Getters
    public String getTicker() {
        return ticker;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getCommission() {
        return commission;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:45:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
