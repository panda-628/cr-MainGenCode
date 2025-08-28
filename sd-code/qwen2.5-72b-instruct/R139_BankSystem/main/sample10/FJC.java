import java.math.BigDecimal;
import java.math.RoundingMode;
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
     * Adds an account to the customer's account list.
     * @param account The account to be added.
     * @return True if the account was successfully added, false otherwise.
     */
    public boolean addAccount(Account account) {
        if (account == null || accounts.stream().anyMatch(acc -> acc.getId().equals(account.getId()))) {
            return false; // Account is null or already exists
        }
        accounts.add(account);
        return true;
    }

    /**
     * Removes an account from the customer's account list.
     * @param accountId The ID of the account to be removed.
     * @return True if the account was successfully removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account account = accounts.stream()
                .filter(acc -> acc.getId().equals(accountId))
                .findFirst()
                .orElse(null);

        if (account == null || account.getBalance().compareTo(BigDecimal.ZERO) != 0 || account.hasTransactions()) {
            return false; // Account has balance or transactions
        }
        return accounts.remove(account);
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
}

/**
 * Abstract base class for all account types.
 */
public abstract class Account {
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
     * Checks if the account has any transactions.
     * @return True if there are transactions, false otherwise.
     */
    public boolean hasTransactions() {
        return false; // Default implementation for non-investment accounts
    }
}

/**
 * Represents a savings account with an interest rate.
 */
 class SavingsAccount extends Account {
    private BigDecimal interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, BigDecimal balance, BigDecimal interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    /**
     * Calculates and applies daily interest to the account balance.
     */
    public void applyDailyInterest() {
        BigDecimal dailyInterest = getBalance().multiply(interestRate)
                .divide(BigDecimal.valueOf(360), 2, RoundingMode.HALF_UP);
        setBalance(getBalance().add(dailyInterest));
    }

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
    private List<StockTransaction> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, BigDecimal balance) {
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
    public boolean buyStocks(String ticker, int quantity, BigDecimal price) {
        BigDecimal stockCost = price.multiply(BigDecimal.valueOf(quantity));
        BigDecimal commission = stockCost.multiply(BigDecimal.valueOf(0.1));
        BigDecimal totalCost = stockCost.add(commission);

        if (getBalance().compareTo(totalCost) < 0) {
            return false; // Insufficient balance
        }

        setBalance(getBalance().subtract(totalCost));
        transactions.add(new StockTransaction(ticker, quantity, price, commission));
        return true;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the account, including balance and stock values.
     */
    public BigDecimal calculateInvestmentValue() {
        BigDecimal stockValue = transactions.stream()
                .map(transaction -> transaction.getPrice()
                        .multiply(BigDecimal.valueOf(transaction.getQuantity()))
                        .multiply(BigDecimal.valueOf(1.1)))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return getBalance().add(stockValue).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public boolean hasTransactions() {
        return !transactions.isEmpty();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<StockTransaction> transactions) {
        this.transactions = transactions;
    }
}

/**
 * Represents a stock transaction.
 */
 class StockTransaction {
    private String ticker;
    private int quantity;
    private BigDecimal price;
    private BigDecimal commission;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, BigDecimal price, BigDecimal commission) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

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
2025-06-29 09:29:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample10\src\FJC.java:78: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Account() {
}
