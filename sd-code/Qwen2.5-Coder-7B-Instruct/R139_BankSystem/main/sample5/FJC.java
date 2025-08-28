import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bank customer.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Constructs a new customer with the given name and address.
     * @param name The name of the customer.
     * @param address The address of the customer.
     */
public Customer() {
        this.accounts = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    // Getter and Setter methods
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
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }

    /**
     * Removes an account from the customer's list of accounts if it has no balance or stock transactions.
     * @param accountId The ID of the account to remove.
     * @return true if the account was removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = accounts.stream()
                .filter(account -> account.getId().equals(accountId))
                .findFirst()
                .orElse(null);
        if (accountToRemove != null && accountToRemove.getBalance().compareTo(BigDecimal.ZERO) == 0 && accountToRemove.getStockTransactions().isEmpty()) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }
}

/**
 * Represents a bank account.
 */
abstract class Account {
    private String id;
    private BigDecimal balance;

    /**
     * Constructs a new account with the given ID and initial balance.
     * @param id The unique ID of the account.
     * @param balance The initial balance of the account.
     */
public Account() {
    }
    public Account(String id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    /**
     * Deposits money into the account if the amount is positive and within the maximum deposit limit.
     * @param amount The amount to deposit.
     * @return true if the deposit was successful, false otherwise.
     */
    public boolean deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 && amount.compareTo(new BigDecimal("1000000")) <= 0) {
            balance = balance.add(amount);
            return true;
        }
        return false;
    }

    /**
     * Calculates daily interest for the account and updates the balance.
     * @param interestRate The interest rate for the account.
     */
    public void calculateDailyInterest(BigDecimal interestRate) {
        BigDecimal interest = balance.multiply(interestRate).divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
        balance = balance.add(interest);
    }

    /**
     * Returns a list of stock transactions in the account.
     * @return A list of stock transactions.
     */
    public abstract List<StockTransaction> getStockTransactions();

    /**
     * Calculates the value of the account, including the account balance and the total value of stocks.
     * @return The value of the account.
     */
    public abstract BigDecimal calculateValue();
}

/**
 * Represents a savings account.
 */
class SavingsAccount extends Account {
    private BigDecimal interestRate;

    /**
     * Constructs a new savings account with the given ID, initial balance, and interest rate.
     * @param id The unique ID of the savings account.
     * @param balance The initial balance of the savings account.
     * @param interestRate The interest rate for the savings account.
     */
public SavingsAccount() {
    }
    public SavingsAccount(String id, BigDecimal balance, BigDecimal interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    // Getter and Setter methods
    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public List<StockTransaction> getStockTransactions() {
        return new ArrayList<>();
    }

    @Override
    public BigDecimal calculateValue() {
        return balance;
    }
}

/**
 * Represents an investment account.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions;

    /**
     * Constructs a new investment account with the given ID and initial balance.
     * @param id The unique ID of the investment account.
     * @param balance The initial balance of the investment account.
     */
public InvestmentAccount() {
        this.stockTransactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, BigDecimal balance) {
        super(id, balance);
        this.stockTransactions = new ArrayList<>();
    }

    // Getter and Setter methods
    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    public void setStockTransactions(List<StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }

    @Override
    public boolean deposit(BigDecimal amount) {
        throw new UnsupportedOperationException("Cannot deposit into an investment account.");
    }

    @Override
    public void calculateDailyInterest(BigDecimal interestRate) {
        throw new UnsupportedOperationException("Cannot calculate daily interest for an investment account.");
    }

    @Override
    public BigDecimal calculateValue() {
        BigDecimal value = balance;
        for (StockTransaction transaction : stockTransactions) {
            value = value.add(transaction.getValue());
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Buys stocks in the investment account and updates the balance and transaction records.
     * @param stockTransaction The stock transaction to buy.
     * @return true if the stock transaction was saved successfully, false otherwise.
     */
    public boolean buyStock(StockTransaction stockTransaction) {
        BigDecimal stockCost = stockTransaction.getQuantity().multiply(stockTransaction.getPrice());
        BigDecimal commission = stockCost.multiply(new BigDecimal("0.10"));
        BigDecimal totalCost = stockCost.add(commission);

        if (balance.compareTo(totalCost) >= 0) {
            balance = balance.subtract(totalCost);
            stockTransactions.add(stockTransaction);
            return true;
        }
        return false;
    }
}

/**
 * Represents a stock transaction.
 */
class StockTransaction {
    private String stockId;
    private BigDecimal quantity;
    private BigDecimal price;
    private BigDecimal marketPrice;

    /**
     * Constructs a new stock transaction with the given stock ID, quantity, price, and market price.
     * @param stockId The ID of the stock.
     * @param quantity The quantity of the stock.
     * @param price The purchase price of the stock.
     * @param marketPrice The current market price of the stock.
     */
public StockTransaction() {
    }
    public StockTransaction(String stockId, BigDecimal quantity, BigDecimal price, BigDecimal marketPrice) {
        this.stockId = stockId;
        this.quantity = quantity;
        this.price = price;
        this.marketPrice = marketPrice;
    }

    // Getter and Setter methods
    public String getStockId() {
        return stockId;
    }

    public void setStockId(String stockId) {
        this.stockId = stockId;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getMarketPrice() {
        return marketPrice;
    }

    public void setMarketPrice(BigDecimal marketPrice) {
        this.marketPrice = marketPrice;
    }

    /**
     * Calculates the value of the stock transaction based on the current market price.
     * @return The value of the stock transaction.
     */
    public BigDecimal getValue() {
        return getQuantity().multiply(getMarketPrice());
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample5\src\FJC.java:178: 错误: balance 在 Account 中是 private 访问控制
        return balance;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample5\src\FJC.java:219: 错误: balance 在 Account 中是 private 访问控制
        BigDecimal value = balance;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample5\src\FJC.java:236: 错误: balance 在 Account 中是 private 访问控制
        if (balance.compareTo(totalCost) >= 0) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample5\src\FJC.java:237: 错误: balance 在 Account 中是 private 访问控制
            balance = balance.subtract(totalCost);
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample5\src\FJC.java:237: 错误: balance 在 Account 中是 private 访问控制
            balance = balance.subtract(totalCost);
                      ^
5 个错误
=== END COMPILE LOG ===*/
