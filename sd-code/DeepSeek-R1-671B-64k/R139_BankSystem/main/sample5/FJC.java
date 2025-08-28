import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * Represents a bank customer with personal details and associated bank accounts.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

    /**
     * Constructs a Customer with the specified name and address.
     *
     * @param name    the name of the customer
     * @param address the address of the customer
     */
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
     * Adds a new account to the customer if the account ID is unique.
     *
     * @param account the account to be added
     * @return true if the account is added successfully, false if the account ID is already in use
     */
    public boolean addAccount(Account account) {
        if (Account.isIdAvailable(account.getId())) {
            accounts.add(account);
            Account.reserveId(account.getId());
            return true;
        }
        return false;
    }

    /**
     * Removes an account from the customer if the account meets removal criteria.
     *
     * @param accountId the ID of the account to be removed
     * @return true if the account is removed successfully, false otherwise
     */
    public boolean removeAccount(String accountId) {
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account account = iterator.next();
            if (account.getId().equals(accountId)) {
                // Check account balance and stock transactions (if applicable)
                if (account.getBalance() != 0) {
                    return false;
                }
                if (account instanceof InvestmentAccount) {
                    InvestmentAccount invAccount = (InvestmentAccount) account;
                    if (!invAccount.getStockTransactions().isEmpty()) {
                        return false;
                    }
                }
                iterator.remove();
                Account.releaseId(accountId);
                return true;
            }
        }
        return false;
    }
}

/**
 * Abstract class representing a bank account with common properties and behaviors.
 */
abstract class Account {
    private static final Set<String> usedIds = new HashSet<>();
    private String id;
    private double balance;

    /**
     * Constructs an Account with the specified ID.
     *
     * @param id the unique account ID
     * @throws IllegalArgumentException if the account ID is already in use
     */
public Account() {
        this.balance = 0.0;
    }
    public Account(String id) {
        if (usedIds.contains(id)) {
            throw new IllegalArgumentException("Account ID already in use");
        }
        this.id = id;
        this.balance = 0.0;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Checks if an account ID is available.
     *
     * @param id the account ID to check
     * @return true if the ID is available, false otherwise
     */
    public static boolean isIdAvailable(String id) {
        return !usedIds.contains(id);
    }

    /**
     * Reserves an account ID to mark it as in use.
     *
     * @param id the account ID to reserve
     */
    public static void reserveId(String id) {
        usedIds.add(id);
    }

    /**
     * Releases an account ID so it can be reused.
     *
     * @param id the account ID to release
     */
    public static void releaseId(String id) {
        usedIds.remove(id);
    }

    /**
     * Deposits a specified amount into the account.
     *
     * @param amount the amount to deposit
     * @return true if the deposit is successful, false if the amount is invalid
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
     * Constructs a SavingsAccount with the specified ID and interest rate.
     *
     * @param id           the unique account ID
     * @param interestRate the annual interest rate (as a decimal)
     */
public SavingsAccount() {
    }
    public SavingsAccount(String id, double interestRate) {
        super(id);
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
     * Calculates and applies the daily interest to the account balance.
     * Daily interest = balance * interest rate / 360, rounded to two decimal places.
     */
    public void calculateDailyInterest() {
        double dailyInterest = getBalance() * interestRate / 360;
        dailyInterest = Math.round(dailyInterest * 100.0) / 100.0;
        setBalance(getBalance() + dailyInterest);
    }
}

/**
 * Represents an investment account used for buying stocks.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions = new ArrayList<>();

    /**
     * Constructs an InvestmentAccount with the specified ID.
     *
     * @param id the unique account ID
     */
public InvestmentAccount() {
    }
    public InvestmentAccount(String id) {
        super(id);
    }

    // Getters and setters
    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    public void setStockTransactions(List<StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }

    /**
     * Buys stocks and records the transaction after validating funds.
     *
     * @param ticker        the stock symbol
     * @param quantity      the number of shares to buy
     * @param pricePerShare the price per share
     * @return true if the transaction is successful, false if funds are insufficient
     */
    public boolean buyStock(String ticker, int quantity, double pricePerShare) {
        double cost = quantity * pricePerShare;
        double commission = cost * 0.1;
        double totalRequired = cost + commission;

        if (getBalance() < totalRequired) {
            return false;
        }

        setBalance(getBalance() - totalRequired);
        stockTransactions.add(new StockTransaction(ticker, quantity, pricePerShare));
        return true;
    }

    /**
     * Calculates the total value of the investment account.
     * The value includes the account balance and the total value of all stocks held.
     * Each stock is valued at 1.1 times its purchase price.
     * Returns 0.0 if there are no stock transactions.
     *
     * @return the total account value rounded to two decimal places
     */
    public double calculateAccountValue() {
        if (stockTransactions.isEmpty()) {
            return 0.0;
        }

        double stockValue = 0.0;
        for (StockTransaction transaction : stockTransactions) {
            double currentPricePerShare = transaction.getPricePerShare() * 1.1;
            stockValue += transaction.getQuantity() * currentPricePerShare;
        }

        double totalValue = getBalance() + stockValue;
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

    /**
     * Constructs a StockTransaction with the specified details.
     *
     * @param ticker        the stock symbol
     * @param quantity      the number of shares
     * @param pricePerShare the price per share at the time of purchase
     */
public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double pricePerShare) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.pricePerShare = pricePerShare;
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

    public double getPricePerShare() {
        return pricePerShare;
    }

    public void setPricePerShare(double pricePerShare) {
        this.pricePerShare = pricePerShare;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:08:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
