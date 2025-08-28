import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bank customer with a name, address, and accounts.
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
     * Adds an account to the customer's list of accounts.
     * @param account The account to add.
     */
    public void addAccount(Account account) {
        accounts.add(account);
        account.setCustomer(this); // Establish bidirectional relationship
    }

    /**
     * Removes an account if it has no balance or stock transactions.
     * @param accountId The ID of the account to remove.
     * @return True if the account was removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = null;
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                if (account.getBalance().compareTo(BigDecimal.ZERO) == 0 && 
                    !(account instanceof InvestmentAccount && !((InvestmentAccount) account).getTransactions().isEmpty())) {
                    accountToRemove = account;
                    break;
                }
            }
        }
        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
            accountToRemove.setCustomer(null); // Break bidirectional relationship
            return true;
        }
        return false;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Account> getAccounts() { return accounts; }
}

/**
 * Abstract base class for all account types.
 */
public abstract class Account {
    private String id;
    private BigDecimal balance;
    private Customer customer;

public Account() {
    }
    public Account(String id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit is successful, false otherwise.
     */
    public boolean deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 && amount.compareTo(new BigDecimal("1000000")) <= 0) {
            balance = balance.add(amount);
            return true;
        }
        return false;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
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
     * Calculates and updates the daily interest at 23:59:59.
     * Daily interest = balance * interest rate / 360.
     */
    public void calculateDailyInterest() {
        BigDecimal dailyInterest = getBalance()
                .multiply(interestRate)
                .divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
        setBalance(getBalance().add(dailyInterest));
    }

    // Getters and Setters
    public BigDecimal getInterestRate() { return interestRate; }
    public void setInterestRate(BigDecimal interestRate) { this.interestRate = interestRate; }
}

/**
 * Represents an investment account for buying stocks.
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
     * Buys stocks and updates the investment account balance.
     * @param ticker The stock ticker.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction is successful, false otherwise.
     */
    public boolean buyStock(String ticker, int quantity, BigDecimal price) {
        BigDecimal stockCost = price.multiply(new BigDecimal(quantity));
        BigDecimal commission = stockCost.multiply(new BigDecimal("0.1"));
        BigDecimal totalCost = stockCost.add(commission);

        if (getBalance().compareTo(totalCost) >= 0) {
            setBalance(getBalance().subtract(totalCost));
            transactions.add(new StockTransaction(ticker, quantity, price, commission));
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value, including balance and stock values.
     */
    public BigDecimal calculateInvestmentValue() {
        BigDecimal stockValue = BigDecimal.ZERO;
        for (StockTransaction transaction : transactions) {
            BigDecimal marketPrice = transaction.getPrice().multiply(new BigDecimal("1.1"));
            stockValue = stockValue.add(marketPrice.multiply(new BigDecimal(transaction.getQuantity())));
        }
        return getBalance().add(stockValue).setScale(2, RoundingMode.HALF_UP);
    }

    // Getters and Setters
    public List<StockTransaction> getTransactions() { return transactions; }
}

/**
 * Represents a single stock transaction.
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

    // Getters and Setters
    public String getTicker() { return ticker; }
    public void setTicker(String ticker) { this.ticker = ticker; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public BigDecimal getCommission() { return commission; }
    public void setCommission(BigDecimal commission) { this.commission = commission; }
}
/*=== COMPILE LOG ===
2025-06-29 09:29:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample9\src\FJC.java:64: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Account() {
}
