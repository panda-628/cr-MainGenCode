import java.util.ArrayList;
import java.util.Collections;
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

    /**
     * Adds a new account to the customer's account list if the account ID is unique.
     * 
     * @param account The account to be added
     * @return true if the account was added successfully, false if an account with the same ID exists
     */
    public boolean addAccount(Account account) {
        for (Account acc : accounts) {
            if (acc.getId().equals(account.getId())) {
                return false;
            }
        }
        accounts.add(account);
        account.setCustomer(this);
        return true;
    }

    /**
     * Removes an account from the customer's account list if it has zero balance and no stock transactions.
     * 
     * @param accountId The ID of the account to be removed
     * @return true if the account was removed successfully, false otherwise
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = null;
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                accountToRemove = account;
                break;
            }
        }
        
        if (accountToRemove != null && 
            accountToRemove.getBalance() == 0 && 
            accountToRemove.getStockTransactions().isEmpty()) {
            
            accounts.remove(accountToRemove);
            accountToRemove.setCustomer(null);
            return true;
        }
        return false;
    }
}

/**
 * Abstract class representing a bank account.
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

    // Getters and setters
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
     * Gets the list of stock transactions for this account.
     * 
     * @return List of stock transactions (empty for savings accounts)
     */
    public abstract List<StockTransaction> getStockTransactions();

    /**
     * Deposits a specified amount into the account.
     * 
     * @param amount The amount to deposit
     * @return true if deposit was successful, false if amount is invalid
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
 * Represents a savings account with interest rate.
 */
 class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    // Getters and setters
    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Returns an empty list since savings accounts don't have stock transactions.
     */
    @Override
    public List<StockTransaction> getStockTransactions() {
        return Collections.emptyList();
    }

    /**
     * Applies daily interest to the account balance.
     * Interest is calculated as (balance * interest rate) / 360, rounded to two decimal places.
     */
    public void applyDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100.0) / 100.0; // Round to two decimals
        setBalance(getBalance() + interest);
    }
}

/**
 * Represents an investment account for buying stocks.
 */
 class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions = new ArrayList<>();

public InvestmentAccount() {
    }
    public InvestmentAccount(String id, double balance) {
        super(id, balance);
    }

    // Getters and setters
    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    public void setStockTransactions(List<StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }

    /**
     * Buys stocks and updates the account balance.
     * 
     * @param ticker The stock symbol
     * @param quantity The number of stocks to buy
     * @param price The price per stock
     * @return true if transaction succeeds, false if insufficient balance
     */
    public boolean buyStock(String ticker, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;

        if (getBalance() < totalCost) {
            return false;
        }

        setBalance(getBalance() - totalCost);
        stockTransactions.add(new StockTransaction(ticker, quantity, price, commission));
        return true;
    }

    /**
     * Calculates the total value of the investment account.
     * Value = account balance + (sum of all stock values where each stock's value = quantity * current market price).
     * Current market price is defined as 1.1 * purchase price.
     * 
     * @return Total value rounded to two decimal places, or 0 if no stock transactions exist
     */
    public double calculateAccountValue() {
        if (stockTransactions.isEmpty()) {
            return 0.0;
        }

        double stockValue = 0.0;
        for (StockTransaction transaction : stockTransactions) {
            double currentMarketPrice = 1.1 * transaction.getPrice();
            stockValue += transaction.getQuantity() * currentMarketPrice;
        }

        double totalValue = getBalance() + stockValue;
        return Math.round(totalValue * 100.0) / 100.0; // Round to two decimals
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

    // Getters and setters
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
2025-07-01 16:41:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample10\src\FJC.java:90: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Account() {
}
