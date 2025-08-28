import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with a name and address.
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
     * Adds an account to the customer.
     * @param account The account to add.
     * @return true if the account is added successfully, false otherwise.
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
     * @param accountId The ID of the account to remove.
     * @return true if the account is removed successfully, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = null;
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                accountToRemove = account;
                break;
            }
        }
        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }
}

/**
 * Represents a bank account with a unique ID and balance.
 */
abstract class Account {
    private String id;
    private BigDecimal balance;

public Account() {
    }
    public Account(String id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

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
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     */
    public boolean deposit(BigDecimal amount) {
        if (amount != null && amount.compareTo(BigDecimal.ZERO) > 0 && amount.compareTo(new BigDecimal("1000000")) <= 0) {
            balance = balance.add(amount);
            return true;
        }
        return false;
    }

    public abstract BigDecimal calculateInterest();
}

/**
 * Represents a savings account with a unique ID, balance, and interest rate.
 */
class SavingsAccount extends Account {
    private BigDecimal interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, BigDecimal balance, BigDecimal interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates the daily interest of the savings account and updates the balance.
     * @return The calculated interest.
     */
    @Override
    public BigDecimal calculateInterest() {
        BigDecimal interest = balance.multiply(interestRate).divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
        balance = balance.add(interest);
        return interest;
    }
}

/**
 * Represents an investment account with a unique ID, balance, and stock transactions.
 */
class InvestmentAccount extends Account {
    private List<Transaction> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, BigDecimal balance) {
        super(id, balance);
        this.transactions = new ArrayList<>();
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param stock The stock to buy.
     * @param quantity The quantity of stocks to buy.
     * @return true if the transaction is successful, false otherwise.
     */
    public boolean buyStock(Stock stock, int quantity) {
        BigDecimal stockCost = stock.getPrice().multiply(new BigDecimal(quantity));
        BigDecimal commission = stockCost.multiply(new BigDecimal("0.1"));
        BigDecimal totalCost = stockCost.add(commission);
        if (balance.compareTo(totalCost) >= 0) {
            balance = balance.subtract(totalCost);
            transactions.add(new Transaction(stock, quantity, totalCost));
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account.
     * @return The value of the investment account.
     */
    public BigDecimal calculateValue() {
        BigDecimal value = BigDecimal.ZERO;
        for (Transaction transaction : transactions) {
            value = value.add(transaction.getStock().getPrice().multiply(new BigDecimal(transaction.getQuantity())));
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a stock with a ticker symbol, purchase price, and current market price.
 */
class Stock {
    private String ticker;
    private BigDecimal purchasePrice;
    private BigDecimal currentMarketPrice;

public Stock() {
    }
    public Stock(String ticker, BigDecimal purchasePrice, BigDecimal currentMarketPrice) {
        this.ticker = ticker;
        this.purchasePrice = purchasePrice;
        this.currentMarketPrice = currentMarketPrice;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public BigDecimal getCurrentMarketPrice() {
        return currentMarketPrice;
    }

    public void setCurrentMarketPrice(BigDecimal currentMarketPrice) {
        this.currentMarketPrice = currentMarketPrice;
    }
}

/**
 * Represents a transaction of buying stocks.
 */
class Transaction {
    private Stock stock;
    private int quantity;
    private BigDecimal cost;

public Transaction() {
    }
    public Transaction(Stock stock, int quantity, BigDecimal cost) {
        this.stock = stock;
        this.quantity = quantity;
        this.cost = cost;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:147: 错误: balance 在 Account 中是 private 访问控制
        BigDecimal interest = balance.multiply(interestRate).divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:148: 错误: balance 在 Account 中是 private 访问控制
        balance = balance.add(interest);
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:148: 错误: balance 在 Account 中是 private 访问控制
        balance = balance.add(interest);
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:156: 错误: InvestmentAccount不是抽象的, 并且未覆盖Account中的抽象方法calculateInterest()
class InvestmentAccount extends Account {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:179: 错误: 找不到符号
        BigDecimal stockCost = stock.getPrice().multiply(new BigDecimal(quantity));
                                    ^
  符号:   方法 getPrice()
  位置: 类型为Stock的变量 stock
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:182: 错误: balance 在 Account 中是 private 访问控制
public InvestmentAccount() {
        }
        if (balance.compareTo(totalCost) >= 0) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:183: 错误: balance 在 Account 中是 private 访问控制
            balance = balance.subtract(totalCost);
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:183: 错误: balance 在 Account 中是 private 访问控制
            balance = balance.subtract(totalCost);
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:197: 错误: 找不到符号
            value = value.add(transaction.getStock().getPrice().multiply(new BigDecimal(transaction.getQuantity())));
                                                    ^
  符号:   方法 getPrice()
  位置: 类 Stock
9 个错误
=== END COMPILE LOG ===*/
