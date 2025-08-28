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

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    /**
     * Adds a saving account to the customer.
     * @param id The unique ID of the account.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        SavingAccount account = new SavingAccount(id);
        account.setCustomer(this);
        return accounts.add(account);
    }

    /**
     * Adds an investment account to the customer.
     * @param id The unique ID of the account.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        InvestmentAccount account = new InvestmentAccount(id);
        account.setCustomer(this);
        return accounts.add(account);
    }

    /**
     * Removes a saving account from the customer.
     * @param id The unique ID of the account.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        return removeAccount(id, SavingAccount.class);
    }

    /**
     * Removes an investment account from the customer.
     * @param id The unique ID of the account.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        return removeAccount(id, InvestmentAccount.class);
    }

    private boolean removeAccount(String id, Class<? extends Account> type) {
        Account account = findAccountById(id, type);
        if (account != null && account.canBeRemoved()) {
            return accounts.remove(account);
        }
        return false;
    }

    private <T extends Account> T findAccountById(String id, Class<T> type) {
        for (Account account : accounts) {
            if (type.isInstance(account) && account.getId().equals(id)) {
                return type.cast(account);
            }
        }
        return null;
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
    protected String id;
    protected BigDecimal balance;
    protected Customer customer;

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

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1_000_000) {
            return false;
        }
        balance = balance.add(BigDecimal.valueOf(amount));
        return true;
    }

    /**
     * Checks if the account can be removed.
     * @return True if the account can be removed, false otherwise.
     */
    public boolean canBeRemoved() {
        return balance.compareTo(BigDecimal.ZERO) == 0;
    }
}

/**
 * Represents a saving account.
 */
 class SavingAccount extends Account {
    private BigDecimal interestRate;

    public SavingAccount(String id) {
        super(id);
        this.interestRate = BigDecimal.ZERO;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = BigDecimal.valueOf(rate);
    }

    /**
     * Calculates daily interest and updates the balance.
     * @return The calculated daily interest.
     */
    public BigDecimal calculateDailyInterest() {
        BigDecimal dailyInterest = balance.multiply(interestRate).divide(BigDecimal.valueOf(360), 2, RoundingMode.HALF_UP);
        balance = balance.add(dailyInterest);
        return dailyInterest;
    }
}

/**
 * Represents an investment account.
 */
 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        BigDecimal stockCost = BigDecimal.valueOf(quantity).multiply(BigDecimal.valueOf(price));
        BigDecimal commission = stockCost.multiply(BigDecimal.valueOf(0.1));
        BigDecimal totalCost = stockCost.add(commission);

        if (balance.compareTo(totalCost) < 0) {
            return false;
        }

        balance = balance.subtract(totalCost);
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission.doubleValue());
        transaction.setAccount(this);
        transactions.add(transaction);
        return true;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the account.
     */
    public BigDecimal calculateValue() {
        BigDecimal stockValue = BigDecimal.ZERO;
        for (StockTransaction transaction : transactions) {
            BigDecimal marketPrice = BigDecimal.valueOf(transaction.getPrice()).multiply(BigDecimal.valueOf(1.1));
            stockValue = stockValue.add(marketPrice.multiply(BigDecimal.valueOf(transaction.getQuantity())));
        }
        return balance.add(stockValue).setScale(2, RoundingMode.HALF_UP);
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
    private String stock;
    private int quantity;
    private double price;
    private double commission;
    private InvestmentAccount account;

    public StockTransaction(String stock, int quantity, double price, double commission) {
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

    // Getters and Setters
    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getCommission() {
        return commission;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }

    public InvestmentAccount getAccount() {
        return account;
    }

    public void setAccount(InvestmentAccount account) {
        this.account = account;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:34:49
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R139_BankSystem_sample8\src\FJC.java:106: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
1 个错误
=== END COMPILE LOG ===*/
