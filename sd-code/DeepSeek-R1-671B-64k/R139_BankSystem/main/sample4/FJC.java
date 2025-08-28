import java.util.ArrayList;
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
     * Adds an account to the customer's account list and sets back-reference.
     * @param account The account to be added
     * @return true if the account was added successfully, false if account ID is not unique
     */
    public boolean addAccount(Account account) {
        for (Account a : accounts) {
            if (a.getId().equals(account.getId())) {
                return false; // Account ID must be unique
            }
        }
        accounts.add(account);
        account.setOwner(this);
        return true;
    }

    /**
     * Removes an account by its ID if balance is zero and no stock transactions exist.
     * @param accountId The ID of the account to be removed
     * @return true if the account was removed, false otherwise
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

        if (accountToRemove.getBalance() != 0) {
            return false;
        }

        if (accountToRemove instanceof InvestmentAccount) {
            InvestmentAccount investmentAccount = (InvestmentAccount) accountToRemove;
            if (!investmentAccount.getStockTransactions().isEmpty()) {
                return false;
            }
        }

        accounts.remove(accountToRemove);
        accountToRemove.setOwner(null);
        return true;
    }
}

/**
 * Abstract base class for bank accounts.
 */
public abstract class Account {
    private String id;
    private double balance;
    private Customer owner;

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

    public Customer getOwner() {
        return owner;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit
     * @return true if deposit successful, false if amount is invalid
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

    /**
     * Calculates and adds daily interest to the balance.
     * Daily interest = balance * interest rate / 360, rounded to two decimal places.
     */
    public void calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360.0;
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

/**
 * Represents an investment account for stock trading.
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

    /**
     * Buys stocks and updates account balance after deducting cost and commission.
     * @param ticker Stock symbol
     * @param quantity Number of shares
     * @param price Price per share
     * @return true if transaction successful, false if insufficient funds
     */
    public boolean buyStock(String ticker, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double totalCost = cost + commission;

        if (getBalance() < totalCost) {
            return false;
        }

        setBalance(getBalance() - totalCost);
        stockTransactions.add(new StockTransaction(ticker, quantity, price, commission));
        return true;
    }

    /**
     * Calculates total account value (balance + stock value).
     * Stock value = quantity * (price * 1.1) for each transaction.
     * @return Total account value rounded to two decimals, or 0 if no transactions
     */
    public double calculateAccountValue() {
        if (stockTransactions.isEmpty()) {
            return 0.0;
        }

        double stockValue = 0.0;
        for (StockTransaction transaction : stockTransactions) {
            double marketPrice = transaction.getPrice() * 1.1;
            stockValue += transaction.getQuantity() * marketPrice;
        }

        double totalValue = getBalance() + stockValue;
        return Math.round(totalValue * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:42:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample4\src\FJC.java:95: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Account() {
}
