import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for all bank accounts.
 */
public abstract class Account {
    private String id;
    private double balance;
    private Customer owner;

    /**
     * Constructs an account with the specified ID and initial balance.
     *
     * @param id      the unique account ID
     * @param balance the initial account balance
     */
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
     * Deposits the specified amount into the account.
     *
     * @param amount the amount to deposit
     * @return true if the deposit is successful, false otherwise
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

    /**
     * Constructs a savings account with the specified ID, balance, and interest rate.
     *
     * @param id           the unique account ID
     * @param balance      the initial account balance
     * @param interestRate the annual interest rate
     */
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
     * Applies daily interest to the savings account.
     * Daily interest is calculated as (balance * interestRate) / 360.
     * The result is rounded to two decimal places and added to the balance.
     */
    public void applyDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100.0) / 100.0;
        setBalance(getBalance() + interest);
    }
}

/**
 * Represents a stock transaction with ticker symbol, quantity, and price.
 */
 class StockTransaction {
    private String ticker;
    private int quantity;
    private double price;

    /**
     * Constructs a stock transaction with the specified ticker, quantity, and price.
     *
     * @param ticker   the stock symbol
     * @param quantity the number of shares
     * @param price    the price per share at purchase time
     */
public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double price) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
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
}

/**
 * Represents an investment account that holds stocks.
 */
 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    /**
     * Constructs an investment account with the specified ID and balance.
     *
     * @param id      the unique account ID
     * @param balance the initial account balance
     */
public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, double balance) {
        super(id, balance);
        this.transactions = new ArrayList<>();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<StockTransaction> transactions) {
        this.transactions = transactions;
    }

    /**
     * Buys stocks by recording a transaction and updating the account balance.
     * The total cost includes the stock cost and a 10% commission.
     *
     * @param ticker   the stock symbol
     * @param quantity the number of shares to buy
     * @param price    the price per share
     * @return true if the purchase is successful, false otherwise
     */
    public boolean buyStock(String ticker, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalRequired = stockCost + commission;

        if (getBalance() < totalRequired) {
            return false;
        }

        setBalance(getBalance() - totalRequired);
        transactions.add(new StockTransaction(ticker, quantity, price));
        return true;
    }

    /**
     * Calculates the current value of the investment account.
     * The value includes the account balance and the current market value of all stocks.
     * The current market price per share is 1.1 times the purchase price.
     *
     * @return the total value rounded to two decimal places
     */
    public double getCurrentValue() {
        double stocksValue = 0.0;
        for (StockTransaction t : transactions) {
            stocksValue += t.getQuantity() * (t.getPrice() * 1.1);
        }
        stocksValue = Math.round(stocksValue * 100.0) / 100.0;
        double totalValue = getBalance() + stocksValue;
        totalValue = Math.round(totalValue * 100.0) / 100.0;
        return totalValue;
    }
}

/**
 * Represents a bank customer with a name, address, and associated accounts.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Constructs a customer with the specified name and address.
     *
     * @param name    the customer's name
     * @param address the customer's address
     */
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
     * Adds an account to the customer. If the account already has an owner, it is removed from the previous owner.
     *
     * @param account the account to add
     */
    public void addAccount(Account account) {
        Customer oldOwner = account.getOwner();
        if (oldOwner != null) {
            oldOwner.accounts.remove(account);
        }
        account.setOwner(this);
        accounts.add(account);
    }

    /**
     * Removes an account by its ID if it has a zero balance and no stock transactions (for investment accounts).
     *
     * @param accountId the ID of the account to remove
     * @return true if the account is removed, false otherwise
     */
    public boolean removeAccount(String accountId) {
        for (Account acc : accounts) {
            if (acc.getId().equals(accountId)) {
                if (acc instanceof SavingsAccount) {
                    if (acc.getBalance() == 0) {
                        accounts.remove(acc);
                        acc.setOwner(null);
                        return true;
                    }
                } else if (acc instanceof InvestmentAccount) {
                    InvestmentAccount ia = (InvestmentAccount) acc;
                    if (ia.getBalance() == 0 && ia.getTransactions().isEmpty()) {
                        accounts.remove(acc);
                        acc.setOwner(null);
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:42:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R139_BankSystem_sample9\src\FJC.java:7: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Account() {
}
