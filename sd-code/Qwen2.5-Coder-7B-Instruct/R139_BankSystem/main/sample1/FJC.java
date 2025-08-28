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

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public boolean removeAccount(String accountId) {
        Account accountToRemove = accounts.stream()
                .filter(account -> account.getId().equals(accountId))
                .findFirst()
                .orElse(null);

        if (accountToRemove != null && accountToRemove.getBalance().compareTo(BigDecimal.ZERO) == 0 && accountToRemove.getTransactions().isEmpty()) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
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
}

/**
 * Represents a generic bank account with an account ID and balance.
 */
abstract class Account {
    private String id;
    private BigDecimal balance;
    private List<Transaction> transactions;

public Account() {
        this.balance = BigDecimal.ZERO;
        this.transactions = new ArrayList<>();
    }
    public Account(String id) {
        this.id = id;
        this.balance = BigDecimal.ZERO;
        this.transactions = new ArrayList<>();
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 && amount.compareTo(new BigDecimal("1000000")) <= 0) {
            balance = balance.add(amount);
        }
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Represents a savings account with an interest rate and calculates daily interest.
 */
class SavingsAccount extends Account {
    private BigDecimal interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, BigDecimal interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    public BigDecimal calculateDailyInterest() {
        BigDecimal dailyInterest = balance.multiply(interestRate).divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
        balance = balance.add(dailyInterest);
        return dailyInterest;
    }

    // Getters and setters
    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }
}

/**
 * Represents an investment account where stocks can be bought and sold, with a commission applied to each transaction.
 */
class InvestmentAccount extends Account {
    private List<Stock> stocks;

public InvestmentAccount() {
        this.stocks = new ArrayList<>();
    }
    public InvestmentAccount(String id) {
        super(id);
        this.stocks = new ArrayList<>();
    }

    public boolean buyStock(Stock stock, BigDecimal quantity, BigDecimal price) {
        BigDecimal stockCost = quantity.multiply(price);
        BigDecimal commission = stockCost.multiply(new BigDecimal("0.10"));
        BigDecimal totalCost = stockCost.add(commission);

        if (balance.compareTo(totalCost) >= 0) {
            balance = balance.subtract(totalCost);
            stocks.add(new Stock(stock.getTicker(), stock.getPrice(), quantity));
            transactions.add(new Transaction(stock, quantity, price, commission));
            return true;
        }
        return false;
    }

    public BigDecimal calculateAccountValue() {
        BigDecimal totalValue = BigDecimal.ZERO;
        for (Stock stock : stocks) {
            totalValue = totalValue.add(stock.getValue());
        }
        return totalValue.add(balance);
    }

    // Getters and setters
    public List<Stock> getStocks() {
        return stocks;
    }

    public void setStocks(List<Stock> stocks) {
        this.stocks = stocks;
    }
}

/**
 * Represents a stock with a ticker, price, and number of shares.
 */
class Stock {
    private String ticker;
    private BigDecimal price;
    private BigDecimal quantity;

public Stock() {
    }
    public Stock(String ticker, BigDecimal price, BigDecimal quantity) {
        this.ticker = ticker;
        this.price = price;
        this.quantity = quantity;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getValue() {
        return quantity.multiply(price.multiply(new BigDecimal("1.10")));
    }
}

/**
 * Represents a stock transaction with details such as stock, quantity, price, and commission.
 */
class Transaction {
    private Stock stock;
    private BigDecimal quantity;
    private BigDecimal price;
    private BigDecimal commission;

public Transaction() {
    }
    public Transaction(Stock stock, BigDecimal quantity, BigDecimal price, BigDecimal commission) {
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

    // Getters and setters
    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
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

    public BigDecimal getCommission() {
        return commission;
    }

    public void setCommission(BigDecimal commission) {
        this.commission = commission;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:120: 错误: balance 在 Account 中是 private 访问控制
        BigDecimal dailyInterest = balance.multiply(interestRate).divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:121: 错误: balance 在 Account 中是 private 访问控制
        balance = balance.add(dailyInterest);
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:121: 错误: balance 在 Account 中是 private 访问控制
        balance = balance.add(dailyInterest);
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:151: 错误: balance 在 Account 中是 private 访问控制
        if (balance.compareTo(totalCost) >= 0) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:152: 错误: balance 在 Account 中是 private 访问控制
            balance = balance.subtract(totalCost);
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:152: 错误: balance 在 Account 中是 private 访问控制
            balance = balance.subtract(totalCost);
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:154: 错误: transactions 在 Account 中是 private 访问控制
            transactions.add(new Transaction(stock, quantity, price, commission));
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:165: 错误: balance 在 Account 中是 private 访问控制
        return totalValue.add(balance);
                              ^
8 个错误
=== END COMPILE LOG ===*/
