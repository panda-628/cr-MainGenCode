import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a bank customer.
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
     * Adds an account to the customer and sets the account's customer reference.
     *
     * @param account The account to add.
     * @return true if added, false if the account is null.
     */
    public boolean addAccount(Account account) {
        if (account == null) {
            return false;
        }
        accounts.add(account);
        account.setCustomer(this);
        return true;
    }

    /**
     * Removes an account if it has a zero balance and no stock transactions (for investment accounts).
     *
     * @param account The account to remove.
     * @return true if removed, false if conditions are not met or the account is not found.
     */
    public boolean removeAccount(Account account) {
        if (account == null || !accounts.contains(account)) {
            return false;
        }
        if (account.canBeRemoved()) {
            accounts.remove(account);
            account.setCustomer(null);
            return true;
        }
        return false;
    }
}

/**
 * Abstract base class for all bank accounts.
 */
public abstract class Account {
    private String id;
    private double balance;
    private Customer customer;

public Account() {
    }
    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
     * Checks if the account can be removed (zero balance).
     *
     * @return true if the balance is zero.
     */
    public boolean canBeRemoved() {
        return balance == 0;
    }

    /**
     * Deposits money into the account if the amount is valid.
     *
     * @param amount The amount to deposit.
     * @return true if successful, false if the amount is invalid.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        balance += amount;
        return true;
    }
}

/**
 * Represents a savings account with an interest rate.
 */
 class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates and adds daily interest to the balance.
     * Daily interest = balance * interest rate / 360.
     * Rounded to two decimal places.
     */
    public void calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100.0) / 100.0;
        setBalance(getBalance() + interest);
    }
}

/**
 * Represents a stock transaction.
 */
 class StockTransaction {
    private String ticker;
    private int quantity;
    private double purchasePrice;
    private double commission;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double purchasePrice, double commission) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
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

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public double getCommission() {
        return commission;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }
}

/**
 * Represents an investment account for buying stocks.
 */
 class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions;

public InvestmentAccount() {
        this.stockTransactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, double balance) {
        super(id, balance);
        this.stockTransactions = new ArrayList<>();
    }

    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    public void setStockTransactions(List<StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }

    /**
     * Checks if the account can be removed (zero balance and no stock transactions).
     *
     * @return true if the balance is zero and there are no stock transactions.
     */
    @Override
    public boolean canBeRemoved() {
        return super.canBeRemoved() && stockTransactions.isEmpty();
    }

    /**
     * Buys stocks if the account has sufficient funds and records the transaction.
     *
     * @param ticker        The stock symbol.
     * @param quantity      The number of stocks to buy.
     * @param purchasePrice The price per stock.
     * @return true if successful, false if insufficient funds.
     */
    public boolean buyStock(String ticker, int quantity, double purchasePrice) {
        double totalCost = quantity * purchasePrice;
        double commission = totalCost * 0.10;
        double totalAmount = totalCost + commission;

        if (getBalance() < totalAmount) {
            return false;
        }

        setBalance(getBalance() - totalAmount);
        stockTransactions.add(new StockTransaction(ticker, quantity, purchasePrice, commission));
        return true;
    }

    /**
     * Calculates the total value of the investment account (balance + stock value).
     * Stock value = quantity × (purchase price × 1.1).
     *
     * @return The total value rounded to two decimal places.
     */
    public double calculateTotalValue() {
        double stockValue = stockTransactions.stream()
                .mapToDouble(t -> t.getQuantity() * (t.getPurchasePrice() * 1.1))
                .sum();
        stockValue = Math.round(stockValue * 100.0) / 100.0;
        return getBalance() + stockValue;
    }
}

/**
 * Manages the bank system and ensures unique account IDs.
 */
 class BankSystem {
    private Set<String> accountIds;
    private List<Customer> customers;

    public BankSystem() {
        this.accountIds = new HashSet<>();
        this.customers = new ArrayList<>();
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    /**
     * Registers an account ID to ensure uniqueness.
     *
     * @param id The account ID to register.
     * @return true if the ID is unique and registered, false otherwise.
     */
    public boolean registerAccountId(String id) {
        if (id == null || id.isEmpty()) {
            return false;
        }
        return accountIds.add(id);
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:39:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample7\src\FJC.java:81: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Account() {
}
