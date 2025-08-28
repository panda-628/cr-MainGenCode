import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.math.BigDecimal;
import java.math.RoundingMode;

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
     * @param account The account to add.
     * @return True if the account was added successfully.
     */
    public boolean addAccount(Account account) {
        return this.accounts.add(account);
    }

    /**
     * Removes an account from the customer's list of accounts.
     * @param accountId The ID of the account to remove.
     * @return True if the account was removed successfully.
     */
    public boolean removeAccount(String accountId) {
        return this.accounts.removeIf(account -> account.getAccountId().equals(accountId));
    }
}

/**
 * Represents a bank account with basic functionality.
 */
abstract class Account {
    private String accountId;
    private BigDecimal balance;

public Account() {
        this.balance = BigDecimal.ZERO;
    }
    public Account(String accountId) {
        this.accountId = accountId;
        this.balance = BigDecimal.ZERO;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful.
     */
    public boolean deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0 || amount.compareTo(new BigDecimal(1000000)) > 0) {
            return false;
        }
        this.balance = this.balance.add(amount);
        return true;
    }
}

/**
 * Represents a savings account with interest calculation.
 */
class SavingsAccount extends Account {
    private BigDecimal interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String accountId, BigDecimal interestRate) {
        super(accountId);
        this.interestRate = interestRate;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates and adds the daily interest to the balance.
     */
    public void calculateDailyInterest() {
        BigDecimal interest = super.getBalance().multiply(this.interestRate).divide(new BigDecimal(360), 2, RoundingMode.HALF_UP);
        super.setBalance(super.getBalance().add(interest));
    }
}

/**
 * Represents an investment account with stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions;

public InvestmentAccount() {
        this.stockTransactions = new ArrayList<>();
    }
    public InvestmentAccount(String accountId) {
        super(accountId);
        this.stockTransactions = new ArrayList<>();
    }

    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    public void setStockTransactions(List<StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }

    /**
     * Buys stocks and records the transaction.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction was successful.
     */
    public boolean buyStocks(int quantity, BigDecimal price) {
        BigDecimal cost = new BigDecimal(quantity).multiply(price);
        BigDecimal commission = cost.multiply(new BigDecimal(0.10));
        BigDecimal total = cost.add(commission);

        if (super.getBalance().compareTo(total) < 0) {
            return false;
        }

        StockTransaction transaction = new StockTransaction(quantity, price, commission, new Date());
        this.stockTransactions.add(transaction);
        super.setBalance(super.getBalance().subtract(total));
        return true;
    }

    /**
     * Calculates the total value of the investment account including stocks.
     * @return The total value of the account.
     */
    public BigDecimal calculateValue() {
        BigDecimal stockValue = BigDecimal.ZERO;
        for (StockTransaction transaction : this.stockTransactions) {
            BigDecimal currentValue = transaction.getPrice().multiply(new BigDecimal(1.1)).multiply(new BigDecimal(transaction.getQuantity()));
            stockValue = stockValue.add(currentValue);
        }
        return super.getBalance().add(stockValue).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a stock transaction with details.
 */
class StockTransaction {
    private int quantity;
    private BigDecimal price;
    private BigDecimal commission;
    private Date transactionDate;

public StockTransaction() {
    }
    public StockTransaction(int quantity, BigDecimal price, BigDecimal commission, Date transactionDate) {
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
        this.transactionDate = transactionDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getCommission() {
        return commission;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:39:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
