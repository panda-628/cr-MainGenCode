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
     * @param id The unique ID of the savings account.
     * @return True if the account is successfully added, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        SavingAccount account = new SavingAccount(id);
        account.setCustomer(this);
        return accounts.add(account);
    }

    /**
     * Adds a new investment account to the customer.
     * @param id The unique ID of the investment account.
     * @return True if the account is successfully added, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        InvestmentAccount account = new InvestmentAccount(id);
        account.setCustomer(this);
        return accounts.add(account);
    }

    /**
     * Removes a savings account from the customer.
     * @param id The unique ID of the savings account.
     * @return True if the account is successfully removed, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        return removeAccount(id, AccountType.SAVINGS);
    }

    /**
     * Removes an investment account from the customer.
     * @param id The unique ID of the investment account.
     * @return True if the account is successfully removed, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        return removeAccount(id, AccountType.INVESTMENT);
    }

    private boolean removeAccount(String id, AccountType type) {
        for (Account account : accounts) {
            if (account.getId().equals(id) && account.getType() == type) {
                if (account.getBalance() == 0 && !(account instanceof InvestmentAccount && !((InvestmentAccount) account).getTransactions().isEmpty())) {
                    account.setCustomer(null);
                    return accounts.remove(account);
                }
            }
        }
        return false;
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

    public abstract AccountType getType();

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }
}

enum AccountType {
    SAVINGS,
    INVESTMENT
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

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }

    /**
     * Calculates the daily interest for the savings account.
     * @return The daily interest amount.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (balance * interestRate) / 360;
        return Math.round(dailyInterest * 100.0) / 100.0;
    }

    /**
     * Updates the balance with the daily interest at the end of the day.
     */
    public void applyDailyInterest() {
        balance += calculateDailyInterest();
    }
}

/**
 * Represents an investment account for managing stock transactions.
 */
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

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction is successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double totalCost = cost + commission;

        if (balance >= totalCost) {
            balance -= totalCost;
            StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
            transactions.add(transaction);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value, including balance and stock values.
     */
    public double calculateValue() {
        double stockValue = transactions.stream()
                .mapToDouble(t -> t.getQuantity() * t.getPrice() * 1.1)
                .sum();
        return Math.round((balance + stockValue) * 100.0) / 100.0;
    }
}

/**
 * Represents a single stock transaction.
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
2025-07-02 15:34:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
