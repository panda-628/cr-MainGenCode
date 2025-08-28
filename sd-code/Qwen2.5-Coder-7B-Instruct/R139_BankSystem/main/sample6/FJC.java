import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a customer with a name, address, and accounts.
 */
 class Customer {
    private String name;
    private String address;
    private Map<String, Account> accounts = new HashMap<>();

    /**
     * Adds an account to the customer.
     * @param account The account to add.
     * @return true if the account was added successfully, false otherwise.
     */
public Customer() {
    }
    public boolean addAccount(Account account) {
        if (!accounts.containsKey(account.getId())) {
            accounts.put(account.getId(), account);
            return true;
        }
        return false;
    }

    /**
     * Removes an account from the customer.
     * @param accountId The ID of the account to remove.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account account = accounts.get(accountId);
        if (account != null && account.getBalance().compareTo(BigDecimal.ZERO) == 0 && account.getStockTransactions().isEmpty()) {
            accounts.remove(accountId);
            return true;
        }
        return false;
    }

    /**
     * Gets an account by its ID.
     * @param accountId The ID of the account.
     * @return The account if found, null otherwise.
     */
    public Account getAccountById(String accountId) {
        return accounts.get(accountId);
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

    public Map<String, Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(Map<String, Account> accounts) {
        this.accounts = accounts;
    }
}

/**
 * Abstract base class for accounts.
 */
abstract class Account {
    private String id;
    private BigDecimal balance = BigDecimal.ZERO;

    /**
     * Constructs an account with an ID.
     * @param id The account ID.
     */
public Account() {
    }
    public Account(String id) {
        this.id = id;
    }

    /**
     * Gets the account ID.
     * @return The account ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the account balance.
     * @return The account balance.
     */
    public BigDecimal getBalance() {
        return balance;
    }

    /**
     * Deposits money into the account.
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

    // Getters and Setters
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}

/**
 * Represents a savings account with an interest rate.
 */
class SavingsAccount extends Account {
    private BigDecimal interestRate;

    /**
     * Constructs a savings account with an ID and interest rate.
     * @param id The account ID.
     * @param interestRate The interest rate.
     */
public SavingsAccount() {
    }
    public SavingsAccount(String id, BigDecimal interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    /**
     * Calculates the daily interest and updates the balance.
     */
    public void calculateDailyInterest() {
        BigDecimal dailyInterest = getBalance().multiply(interestRate).divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
        balance = balance.add(dailyInterest);
    }

    // Getters and Setters
    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }
}

/**
 * Represents an investment account with stock transactions.
 */
class InvestmentAccount extends Account {
    private Map<String, StockTransaction> stockTransactions = new HashMap<>();

    /**
     * Constructs an investment account with an ID.
     * @param id The account ID.
     */
public InvestmentAccount() {
    }
    public InvestmentAccount(String id) {
        super(id);
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param ticker The stock ticker.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @return true if the stock was bought successfully, false otherwise.
     */
    public boolean buyStock(String ticker, int quantity, BigDecimal price) {
        BigDecimal totalCost = price.multiply(BigDecimal.valueOf(quantity));
        BigDecimal commission = totalCost.multiply(new BigDecimal("0.10"));
        BigDecimal totalAmount = totalCost.add(commission);

        if (getBalance().compareTo(totalAmount) >= 0) {
            balance = balance.subtract(totalAmount);
            StockTransaction transaction = new StockTransaction(ticker, quantity, price, commission, totalCost);
            stockTransactions.put(ticker, transaction);
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account.
     * @return The value of the investment account.
     */
    public BigDecimal calculateInvestmentValue() {
        BigDecimal value = BigDecimal.ZERO;
        for (StockTransaction transaction : stockTransactions.values()) {
            value = value.add(transaction.getQuantity().multiply(transaction.getPrice().multiply(new BigDecimal("1.10"))));
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Gets the stock transactions.
     * @return The stock transactions.
     */
    public Map<String, StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    // Getters and Setters
    public void setStockTransactions(Map<String, StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }
}

/**
 * Represents a stock transaction with details.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private BigDecimal price;
    private BigDecimal commission;
    private BigDecimal totalCost;

    /**
     * Constructs a stock transaction with details.
     * @param ticker The stock ticker.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @param commission The commission for the transaction.
     * @param totalCost The total cost of the transaction.
     */
public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, BigDecimal price, BigDecimal commission, BigDecimal totalCost) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
        this.totalCost = totalCost;
    }

    /**
     * Gets the total cost of the transaction.
     * @return The total cost of the transaction.
     */
    public BigDecimal getTotalCost() {
        return totalCost;
    }

    /**
     * Gets the commission for the transaction.
     * @return The commission for the transaction.
     */
    public BigDecimal getCommission() {
        return commission;
    }

    /**
     * Gets the quantity of stocks.
     * @return The quantity of stocks.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Gets the price per stock.
     * @return The price per stock.
     */
    public BigDecimal getPrice() {
        return price;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:34: 错误: 找不到符号
        if (account != null && account.getBalance().compareTo(BigDecimal.ZERO) == 0 && account.getStockTransactions().isEmpty()) {
                                                                                              ^
  符号:   方法 getStockTransactions()
  位置: 类型为Account的变量 account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:147: 错误: balance 在 Account 中是 private 访问控制
        balance = balance.add(dailyInterest);
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:147: 错误: balance 在 Account 中是 private 访问控制
        balance = balance.add(dailyInterest);
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:187: 错误: balance 在 Account 中是 private 访问控制
            balance = balance.subtract(totalAmount);
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:187: 错误: balance 在 Account 中是 private 访问控制
            balance = balance.subtract(totalAmount);
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:202: 错误: 无法取消引用int
            value = value.add(transaction.getQuantity().multiply(transaction.getPrice().multiply(new BigDecimal("1.10"))));
                                                       ^
6 个错误
正在将 javac 参数打印到：C:\Users\37116\AppData\Local\Temp\javac.20250629_235107.args
=== END COMPILE LOG ===*/
