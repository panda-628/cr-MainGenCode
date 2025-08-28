import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a customer with a name, address, and multiple accounts.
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
     * Adds an account to the customer.
     *
     * @param account The account to add.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addAccount(Account account) {
        if (!accounts.contains(account)) {
            accounts.add(account);
            return true;
        }
        return false;
    }

    /**
     * Removes an account from the customer.
     *
     * @param accountId The ID of the account to remove.
     * @return true if the account was removed successfully, false otherwise.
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

    /**
     * Gets a list of all accounts for the customer.
     *
     * @return List of accounts.
     */
    public List<Account> getAccounts() {
        return accounts;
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
}

/**
 * Represents a bank account with a unique ID and a balance.
 */
abstract class Account {
    private String id;
    private BigDecimal balance;

public Account() {
        this.balance = BigDecimal.ZERO;
    }
    public Account(String id) {
        this.id = id;
        this.balance = BigDecimal.ZERO;
    }

    /**
     * Deposits money into the account.
     *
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
     * Subtracts money from the account balance.
     *
     * @param amount The amount to subtract.
     * @return true if the subtraction was successful, false otherwise.
     */
    public boolean subtractBalance(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 && balance.compareTo(amount) >= 0) {
            balance = balance.subtract(amount);
            return true;
        }
        return false;
    }

    /**
     * Gets the current balance of the account.
     *
     * @return The current balance.
     */
    public BigDecimal getBalance() {
        return balance;
    }

    /**
     * Gets the unique ID of the account.
     *
     * @return The account ID.
     */
    public String getId() {
        return id;
    }

    // Getters and Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}

/**
 * Represents a savings account with a unique ID, balance, and interest rate.
 */
class SavingsAccount extends Account {
    private BigDecimal interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, BigDecimal interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    /**
     * Calculates and adds daily interest to the account balance.
     */
    public void calculateDailyInterest() {
        BigDecimal dailyInterest = balance.multiply(interestRate).divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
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
 * Represents an investment account with a unique ID, balance, and stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions;

public InvestmentAccount() {
        this.stockTransactions = new ArrayList<>();
    }
    public InvestmentAccount(String id) {
        super(id);
        this.stockTransactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the account balance.
     *
     * @param ticker        The stock ticker.
     * @param quantity      The number of stocks to buy.
     * @param purchasePrice The purchase price per stock.
     * @return true if the stock was bought successfully, false otherwise.
     */
    public boolean buyStock(String ticker, int quantity, BigDecimal purchasePrice) {
        BigDecimal stockCost = stockCost(quantity, purchasePrice);
        BigDecimal commission = commission(stockCost);
        BigDecimal totalCost = stockCost.add(commission);

        if (balance.compareTo(totalCost) >= 0) {
            balance = balance.subtract(totalCost);
            stockTransactions.add(new StockTransaction(ticker, quantity, purchasePrice, new Date()));
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account.
     *
     * @return The value of the investment account.
     */
    public BigDecimal calculateInvestmentValue() {
        return stockTransactions.stream()
                .map(stock -> stock.getQuantity().multiply(stock.getPurchasePrice().multiply(new BigDecimal("1.1"))))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculates the stock cost for a given quantity and purchase price.
     *
     * @param quantity      The number of stocks.
     * @param purchasePrice The purchase price per stock.
     * @return The stock cost.
     */
    private BigDecimal stockCost(int quantity, BigDecimal purchasePrice) {
        return quantity.multiply(purchasePrice);
    }

    /**
     * Calculates the commission for a given stock cost.
     *
     * @param stockCost The stock cost.
     * @return The commission.
     */
    private BigDecimal commission(BigDecimal stockCost) {
        return stockCost.multiply(new BigDecimal("0.1")).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Gets a list of stock transactions.
     *
     * @return List of stock transactions.
     */
    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    // Getters and Setters
    public void setStockTransactions(List<StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }
}

/**
 * Represents a stock transaction with a ticker, quantity, purchase price, and transaction date.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private BigDecimal purchasePrice;
    private Date transactionDate;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, BigDecimal purchasePrice, Date transactionDate) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
        this.transactionDate = transactionDate;
    }

    /**
     * Gets the details of the stock transaction.
     *
     * @return A string containing the transaction details.
     */
    public String getTransactionDetails() {
        return "Ticker: " + ticker + ", Quantity: " + quantity + ", Purchase Price: " + purchasePrice + ", Transaction Date: " + transactionDate;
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

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:47: 错误: 找不到符号
        if (accountToRemove != null && accountToRemove.getBalance().compareTo(BigDecimal.ZERO) == 0 && accountToRemove.getStockTransactions().isEmpty()) {
                                                                                                                      ^
  符号:   方法 getStockTransactions()
  位置: 类型为Account的变量 accountToRemove
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:164: 错误: balance 在 Account 中是 private 访问控制
        BigDecimal dailyInterest = balance.multiply(interestRate).divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:165: 错误: balance 在 Account 中是 private 访问控制
        balance = balance.add(dailyInterest);
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:165: 错误: balance 在 Account 中是 private 访问控制
        balance = balance.add(dailyInterest);
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:202: 错误: balance 在 Account 中是 private 访问控制
        if (balance.compareTo(totalCost) >= 0) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:203: 错误: balance 在 Account 中是 private 访问控制
            balance = balance.subtract(totalCost);
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:203: 错误: balance 在 Account 中是 private 访问控制
            balance = balance.subtract(totalCost);
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:217: 错误: 无法取消引用int
                .map(stock -> stock.getQuantity().multiply(stock.getPurchasePrice().multiply(new BigDecimal("1.1"))))
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:218: 错误: 不兼容的类型: 方法引用无效
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                                         ^
    对于add(Object,Object), 找不到合适的方法
        方法 BigDecimal.add(BigDecimal,MathContext)不适用
          (参数不匹配; Object无法转换为BigDecimal)
        方法 BigDecimal.add(long,long)不适用
          (参数不匹配; Object无法转换为long)
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:230: 错误: 无法取消引用int
        return quantity.multiply(purchasePrice);
                       ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
10 个错误
=== END COMPILE LOG ===*/
