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
     * Adds an account to the customer's list of accounts.
     * @param account The account to be added.
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }

    /**
     * Removes an account from the customer's list of accounts.
     * @param accountId The unique ID of the account to be removed.
     * @return True if the account was successfully removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = null;
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                if (account.getBalance() == 0 && !(account instanceof InvestmentAccount)) {
                    accountToRemove = account;
                    break;
                } else if (account instanceof InvestmentAccount) {
                    InvestmentAccount investmentAccount = (InvestmentAccount) account;
                    if (investmentAccount.getBalance() == 0 && investmentAccount.getTransactions().isEmpty()) {
                        accountToRemove = account;
                        break;
                    }
                }
            }
        }
        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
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

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }
}

/**
 * Abstract base class for all types of accounts.
 */
public abstract class Account {
    private String id;
    private double balance;

public Account() {
    }
    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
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

    // Getters and Setters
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

    /**
     * Calculates the daily interest and updates the balance.
     * Daily interest = balance * interest rate / 360.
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
    public InvestmentAccount(String id, double balance) {
        super(id, balance);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the account balance.
     * @param ticker The stock ticker symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String ticker, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;

        if (getBalance() >= totalCost) {
            setBalance(getBalance() - totalCost);
            transactions.add(new StockTransaction(ticker, quantity, price, commission));
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the account, including balance and stock values.
     */
    public double calculateInvestmentValue() {
        double stockValue = 0;
        for (StockTransaction transaction : transactions) {
            stockValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return Math.round((getBalance() + stockValue) * 100.0) / 100.0;
    }

    // Getters and Setters
    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<StockTransaction> transactions) {
        this.transactions = transactions;
    }
}

/**
 * Represents a single stock transaction.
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

    // Getters and Setters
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
2025-06-29 09:29:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample2\src\FJC.java:83: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Account() {
}
