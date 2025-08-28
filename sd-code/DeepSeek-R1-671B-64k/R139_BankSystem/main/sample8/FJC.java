import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bank customer with name, address, and associated accounts.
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
     * Adds an account to the customer's list of accounts.
     * 
     * @param account The account to be added.
     * @return true if account is added successfully, false if account is null or already exists.
     */
    public boolean addAccount(Account account) {
        if (account == null) {
            return false;
        }
        for (Account acc : accounts) {
            if (acc.getId().equals(account.getId())) {
                return false;
            }
        }
        accounts.add(account);
        return true;
    }

    /**
     * Removes an account from the customer's list if it meets removal criteria.
     * 
     * @param accountId The ID of the account to remove.
     * @return true if successfully removed, false if account not found or cannot be removed.
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = null;
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                accountToRemove = account;
                break;
            }
        }
        if (accountToRemove == null) {
            return false;
        }
        if (accountToRemove.canBeRemoved()) {
            accounts.remove(accountToRemove);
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
    protected double balance;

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

    /**
     * Checks if the account can be removed (balance is zero and no transactions if applicable).
     * 
     * @return true if account can be removed, false otherwise.
     */
    public abstract boolean canBeRemoved();

    /**
     * Deposits money into the account.
     * 
     * @param amount The amount to deposit.
     * @return true if deposit successful, false if amount is invalid.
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public boolean canBeRemoved() {
        return balance == 0;
    }

    /**
     * Applies daily interest to the account balance.
     * Daily interest = balance * interestRate / 360 (rounded to 2 decimals).
     */
    public void applyDailyInterest() {
        double interest = balance * interestRate / 360.0;
        interest = Math.round(interest * 100.0) / 100.0;
        balance += interest;
    }
}

/**
 * Represents an investment account for stock transactions.
 */
 class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions = new ArrayList<>();

public InvestmentAccount() {
    }
    public InvestmentAccount(String id, double balance) {
        super(id, balance);
    }

    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    public void setStockTransactions(List<StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }

    @Override
    public boolean canBeRemoved() {
        return balance == 0 && stockTransactions.isEmpty();
    }

    /**
     * Buys stocks and records the transaction.
     * 
     * @param ticker The stock ticker symbol.
     * @param quantity The number of stocks to buy.
     * @param pricePerShare The price per share at time of purchase.
     * @return true if transaction successful, false if insufficient funds.
     */
    public boolean buyStock(String ticker, int quantity, double pricePerShare) {
        double stockCost = quantity * pricePerShare;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;

        if (totalCost > balance) {
            return false;
        }

        balance -= totalCost;
        stockTransactions.add(new StockTransaction(ticker, quantity, pricePerShare));
        return true;
    }

    /**
     * Calculates the total value of the investment account.
     * 
     * @return Total account value (balance + stock value) if transactions exist, 
     *         0 if no transactions. Rounded to 2 decimal places.
     */
    public double calculateTotalValue() {
        if (stockTransactions.isEmpty()) {
            return 0.0;
        }

        double totalStockValue = 0.0;
        for (StockTransaction transaction : stockTransactions) {
            double marketPrice = transaction.getPricePerShare() * 1.1;
            totalStockValue += transaction.getQuantity() * marketPrice;
        }
        totalStockValue = Math.round(totalStockValue * 100.0) / 100.0;
        double totalValue = balance + totalStockValue;
        return Math.round(totalValue * 100.0) / 100.0;
    }
}

/**
 * Represents a stock purchase transaction.
 */
 class StockTransaction {
    private String ticker;
    private int quantity;
    private double pricePerShare;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double pricePerShare) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.pricePerShare = pricePerShare;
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

    public double getPricePerShare() {
        return pricePerShare;
    }

    public void setPricePerShare(double pricePerShare) {
        this.pricePerShare = pricePerShare;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:41:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample8\src\FJC.java:88: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Account() {
}
