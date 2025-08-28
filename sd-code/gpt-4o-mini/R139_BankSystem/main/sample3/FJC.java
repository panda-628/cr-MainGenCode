import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a customer of the bank with a name, address, and a list of accounts.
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

    /**
     * Add an account to the customer's account list.
     * @param account The account to be added.
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }

    /**
     * Remove an account from the customer's account list by ID.
     * @param accountId The ID of the account to be removed.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = null;
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                accountToRemove = account;
                break;
            }
        }
        if (accountToRemove != null && accountToRemove.getBalance().compareTo(BigDecimal.ZERO) == 0 && accountToRemove.getTransactionCount() == 0) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }
}

/**
 * Abstract class representing a bank account.
 */
abstract class Account {
    protected String id;
    protected BigDecimal balance;

public Account() {
        this.balance = BigDecimal.ZERO;
    }
    public Account(String id) {
        this.id = id;
        this.balance = BigDecimal.ZERO;
    }

    public String getId() {
        return id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    /**
     * Deposit money into the account.
     * @param amount The amount to deposit.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 && amount.compareTo(new BigDecimal(1000000)) <= 0) {
            balance = balance.add(amount);
            return true;
        }
        return false;
    }
}

/**
 * Class representing a savings account with interest.
 */
class SavingsAccount extends Account {
    private BigDecimal interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, BigDecimal interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculate daily interest and update the balance.
     * Daily interest = balance * interest rate / 360.
     */
    public void calculateDailyInterest() {
        BigDecimal dailyInterest = balance.multiply(interestRate).divide(new BigDecimal(360), 2, RoundingMode.HALF_UP);
        balance = balance.add(dailyInterest);
    }
}

/**
 * Class representing an investment account for buying stocks.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buy stocks and save the transaction record.
     * @param ticker The stock ticker.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction was successful, false otherwise.
     */
    public boolean buyStocks(String ticker, int quantity, BigDecimal price) {
        BigDecimal totalCost = price.multiply(new BigDecimal(quantity));
        BigDecimal commission = totalCost.multiply(new BigDecimal(0.10));
        BigDecimal totalCostWithCommission = totalCost.add(commission);

        if (balance.compareTo(totalCostWithCommission) >= 0) {
            StockTransaction transaction = new StockTransaction(ticker, quantity, price);
            transactions.add(transaction);
            balance = balance.subtract(totalCostWithCommission);
            return true;
        }
        return false;
    }

    /**
     * Calculate the total value of the investment account.
     * @return The total value including the balance and stocks, or 0 if no transactions exist.
     */
    public BigDecimal calculateTotalValue() {
        if (transactions.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal totalValue = balance;
        for (StockTransaction transaction : transactions) {
            BigDecimal currentPrice = transaction.getPrice().multiply(new BigDecimal(1.1)); // 10% increase
            totalValue = totalValue.add(currentPrice.multiply(new BigDecimal(transaction.getQuantity())));
        }
        return totalValue.setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Class representing a stock transaction.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private BigDecimal price;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, BigDecimal price) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
    }

    public String getTicker() {
        return ticker;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:42:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R139_BankSystem_sample3\src\FJC.java:63: 错误: 找不到符号
        if (accountToRemove != null && accountToRemove.getBalance().compareTo(BigDecimal.ZERO) == 0 && accountToRemove.getTransactionCount() == 0) {
                                                                                                                      ^
  符号:   方法 getTransactionCount()
  位置: 类型为Account的变量 accountToRemove
1 个错误
=== END COMPILE LOG ===*/
