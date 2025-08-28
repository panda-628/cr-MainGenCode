import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bank customer with personal details and associated accounts.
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
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Account> getAccounts() { return accounts; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }

    /**
     * Adds an account to the customer's profile while maintaining bidirectional relationship.
     * @param account The account to be added
     * @return true if account was added successfully, false otherwise
     */
    public boolean addAccount(Account account) {
        if (accounts.contains(account)) {
            return false;
        }
        accounts.add(account);
        account.setCustomer(this);
        return true;
    }

    /**
     * Removes an account from the customer's profile if conditions are met.
     * @param accountId Unique identifier of the account to remove
     * @return true if removal was successful, false otherwise
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = null;
        for (Account acc : accounts) {
            if (acc.getAccountId().equals(accountId)) {
                accountToRemove = acc;
                break;
            }
        }
        
        if (accountToRemove == null) return false;
        if (accountToRemove.getBalance() != 0) return false;
        
        if (accountToRemove instanceof InvestmentAccount) {
            InvestmentAccount ia = (InvestmentAccount) accountToRemove;
            if (!ia.getStockTransactions().isEmpty()) return false;
        }
        
        accounts.remove(accountToRemove);
        accountToRemove.setCustomer(null);
        return true;
    }
}

/**
 * Abstract base class representing a bank account.
 */
public abstract class Account {
    private String accountId;
    private double balance;
    private Customer customer;

public Account() {
    }
    public Account(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    // Getters and setters
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    /**
     * Deposits money into the account after validating amount constraints.
     * @param amount The amount to deposit
     * @return true if deposit succeeded, false otherwise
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
 * Represents a savings account with interest calculation capabilities.
 */
 class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String accountId, double balance, double interestRate) {
        super(accountId, balance);
        this.interestRate = interestRate;
    }

    // Getters and setters
    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    /**
     * Calculates and applies daily interest to the account balance.
     * Daily interest = balance * interest rate / 360
     * Rounds result to two decimal places.
     */
    public void calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100.0) / 100.0;
        setBalance(getBalance() + interest);
    }
}

/**
 * Represents an investment account with stock trading capabilities.
 */
 class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions = new ArrayList<>();

public InvestmentAccount() {
    }
    public InvestmentAccount(String accountId, double balance) {
        super(accountId, balance);
    }

    // Getters and setters
    public List<StockTransaction> getStockTransactions() { return stockTransactions; }
    public void setStockTransactions(List<StockTransaction> stockTransactions) { 
        this.stockTransactions = stockTransactions; 
    }

    /**
     * Executes a stock purchase transaction after validating sufficient funds.
     * @param ticker Stock symbol identifier
     * @param quantity Number of shares to purchase
     * @param pricePerShare Current price per share
     * @return true if transaction succeeded, false otherwise
     */
    public boolean buyStock(String ticker, int quantity, double pricePerShare) {
        double cost = quantity * pricePerShare;
        double commission = cost * 0.1;
        double totalCost = cost + commission;

        if (totalCost > getBalance()) {
            return false;
        }

        setBalance(getBalance() - totalCost);
        stockTransactions.add(new StockTransaction(ticker, quantity, pricePerShare));
        return true;
    }

    /**
     * Calculates total value of the investment account (balance + stock value).
     * Stock value = quantity * (1.1 * purchase price) for each transaction.
     * @return Total account value rounded to two decimals, or 0 if no transactions exist
     */
    public double calculateAccountValue() {
        if (stockTransactions.isEmpty()) {
            return 0.0;
        }

        double stockValue = 0.0;
        for (StockTransaction t : stockTransactions) {
            stockValue += t.getQuantity() * (1.1 * t.getPricePerShare());
        }
        
        double totalValue = getBalance() + stockValue;
        return Math.round(totalValue * 100.0) / 100.0;
    }
}

/**
 * Represents a stock purchase transaction record.
 */
 class StockTransaction {
    private String ticker;
    private int quantity;
    private double pricePerShare;
    private double commission;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double pricePerShare) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.pricePerShare = pricePerShare;
        this.commission = 0.1 * quantity * pricePerShare;
    }

    // Getters and setters
    public String getTicker() { return ticker; }
    public void setTicker(String ticker) { this.ticker = ticker; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPricePerShare() { return pricePerShare; }
    public void setPricePerShare(double pricePerShare) { this.pricePerShare = pricePerShare; }
    public double getCommission() { return commission; }
    public void setCommission(double commission) { this.commission = commission; }
}
/*=== COMPILE LOG ===
2025-07-01 16:41:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample6\src\FJC.java:70: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Account() {
}
