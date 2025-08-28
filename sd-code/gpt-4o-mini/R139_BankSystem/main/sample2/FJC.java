import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

// Customer class representing a bank customer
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

    public boolean addAccount(Account account) {
        if (account != null && !accounts.contains(account)) {
            accounts.add(account);
            return true;
        }
        return false;
    }

    public boolean removeAccount(String accountId) {
        Account accountToRemove = null;
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                accountToRemove = account;
                break;
            }
        }

        if (accountToRemove != null && accountToRemove.getBalance().compareTo(BigDecimal.ZERO) == 0 && accountToRemove.getStockTransactions().isEmpty()) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }
}

// Abstract Account class
abstract class Account {
    protected String id;
    protected BigDecimal balance;

public Account() {
        this.balance = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }
    public Account(String id) {
        this.id = id;
        this.balance = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    public String getId() {
        return id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public abstract boolean deposit(BigDecimal amount);
}

// SavingsAccount class extending Account
class SavingsAccount extends Account {
    private BigDecimal interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, BigDecimal interestRate) {
        super(id);
        this.interestRate = interestRate.setScale(4, RoundingMode.HALF_UP);
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public boolean deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 && amount.compareTo(new BigDecimal("1000000")) <= 0) {
            balance = balance.add(amount);
            return true;
        }
        return false;
    }

    /**
     * Calculate the daily interest and update the balance.
     */
    public void calculateDailyInterest() {
        BigDecimal dailyInterest = balance.multiply(interestRate).divide(new BigDecimal("360"), RoundingMode.HALF_UP);
        balance = balance.add(dailyInterest.setScale(2, RoundingMode.HALF_UP));
    }
}

// InvestmentAccount class extending Account
class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions;

public InvestmentAccount() {
        this.stockTransactions = new ArrayList<>();
    }
    public InvestmentAccount(String id) {
        super(id);
        this.stockTransactions = new ArrayList<>();
    }

    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    @Override
    public boolean deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 && amount.compareTo(new BigDecimal("1000000")) <= 0) {
            balance = balance.add(amount);
            return true;
        }
        return false;
    }

    /**
     * Buy stocks and update the investment account balance.
     * @param ticker the stock ticker symbol
     * @param quantity the number of stocks to buy
     * @param price the price per stock
     * @return true if the transaction was successful, false otherwise
     */
    public boolean buyStocks(String ticker, int quantity, BigDecimal price) {
        BigDecimal stockCost = price.multiply(BigDecimal.valueOf(quantity));
        BigDecimal commission = stockCost.multiply(new BigDecimal("0.10"));

        if (balance.compareTo(stockCost.add(commission)) >= 0) {
            balance = balance.subtract(stockCost.add(commission));
            stockTransactions.add(new StockTransaction(ticker, quantity, price));
            return true;
        }
        return false;
    }

    /**
     * Calculate the total value of the investment account.
     * @return the total value of the investment account
     */
    public BigDecimal calculateTotalValue() {
        BigDecimal totalValue = balance;

        for (StockTransaction transaction : stockTransactions) {
            BigDecimal currentValue = transaction.getQuantity()
                    .multiply(transaction.getPrice().multiply(new BigDecimal("1.10")));
            totalValue = totalValue.add(currentValue);
        }

        return totalValue.setScale(2, RoundingMode.HALF_UP);
    }
}

// StockTransaction class representing a stock transaction
class StockTransaction {
    private String ticker;
    private int quantity;
    private BigDecimal price;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, BigDecimal price) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price.setScale(2, RoundingMode.HALF_UP);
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
2025-06-30 09:42:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R139_BankSystem_sample2\src\FJC.java:55: 错误: 找不到符号
        if (accountToRemove != null && accountToRemove.getBalance().compareTo(BigDecimal.ZERO) == 0 && accountToRemove.getStockTransactions().isEmpty()) {
                                                                                                                      ^
  符号:   方法 getStockTransactions()
  位置: 类型为Account的变量 accountToRemove
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R139_BankSystem_sample2\src\FJC.java:169: 错误: 无法取消引用int
                    .multiply(transaction.getPrice().multiply(new BigDecimal("1.10")));
                    ^
2 个错误
=== END COMPILE LOG ===*/
