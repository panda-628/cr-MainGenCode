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

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    /**
     * Adds a savings account to the customer.
     * @param id The unique ID of the savings account.
     * @return true if the account was successfully added, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(id))) {
            return false; // Account ID must be unique
        }
        SavingAccount account = new SavingAccount(id);
        accounts.add(account);
        return true;
    }

    /**
     * Adds an investment account to the customer.
     * @param id The unique ID of the investment account.
     * @return true if the account was successfully added, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(id))) {
            return false; // Account ID must be unique
        }
        InvestmentAccount account = new InvestmentAccount(id);
        accounts.add(account);
        return true;
    }

    /**
     * Removes a savings account from the customer.
     * @param id The ID of the savings account to remove.
     * @return true if the account was successfully removed, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        return removeAccount(id, SavingAccount.class);
    }

    /**
     * Removes an investment account from the customer.
     * @param id The ID of the investment account to remove.
     * @return true if the account was successfully removed, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        return removeAccount(id, InvestmentAccount.class);
    }

    private boolean removeAccount(String id, Class<? extends Account> type) {
        Account account = accounts.stream()
                .filter(acc -> acc.getId().equals(id) && type.isInstance(acc))
                .findFirst()
                .orElse(null);

        if (account == null || account.getBalance() > 0 || (account instanceof InvestmentAccount && !((InvestmentAccount) account).getTransactions().isEmpty())) {
            return false; // Cannot remove account with balance or transactions
        }

        accounts.remove(account);
        return true;
    }

    public List<Account> getAccounts() {
        return accounts;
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
}

/**
 * Abstract base class for all types of accounts.
 */
public abstract class Account {
    private String id;
    private BigDecimal balance;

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
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        BigDecimal depositAmount = BigDecimal.valueOf(amount);
        if (depositAmount.compareTo(BigDecimal.ZERO) <= 0 || depositAmount.compareTo(BigDecimal.valueOf(1000000)) > 0) {
            return false; // Amount must be positive and within the limit
        }
        balance = balance.add(depositAmount);
        return true;
    }

    public abstract AccountType getType();
}

/**
 * Represents a savings account.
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
     * Calculates the daily interest for the savings account.
     * @return The daily interest amount.
     */
    public BigDecimal calculateDailyInterest() {
        BigDecimal dailyInterest = getBalance().multiply(interestRate).divide(BigDecimal.valueOf(360), 2, RoundingMode.HALF_UP);
        setBalance(getBalance().add(dailyInterest));
        return dailyInterest;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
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

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        BigDecimal stockCost = BigDecimal.valueOf(quantity).multiply(BigDecimal.valueOf(price));
        BigDecimal commission = stockCost.multiply(BigDecimal.valueOf(0.1)); // 10% commission
        BigDecimal totalCost = stockCost.add(commission);

        if (totalCost.compareTo(getBalance()) > 0) {
            return false; // Insufficient balance
        }

        setBalance(getBalance().subtract(totalCost));
        addTransaction(stockSymbol, quantity, price, commission.doubleValue());
        return true;
    }

    private void addTransaction(String stockSymbol, int quantity, double price, double commission) {
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
        transactions.add(transaction);
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the account, including balance and stock value.
     */
    public BigDecimal calculateValue() {
        BigDecimal stockValue = transactions.stream()
                .map(transaction -> BigDecimal.valueOf(transaction.getQuantity())
                        .multiply(BigDecimal.valueOf(transaction.getPrice()))
                        .multiply(BigDecimal.valueOf(1.1))) // 1.1 times purchase price
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return getBalance().add(stockValue).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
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

    public StockTransaction(String stock, int quantity, double price, double commission) {
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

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
}

/**
 * Enum representing the type of account.
 */
 enum AccountType {
    SAVINGS,
    INVESTMENT
}
/*=== COMPILE LOG ===
2025-07-02 15:34:48
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R139_BankSystem_sample7\src\FJC.java:104: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R139_BankSystem_sample7\src\FJC.java:72: 错误: 二元运算符 '>' 的操作数类型错误
        if (account == null || account.getBalance() > 0 || (account instanceof InvestmentAccount && !((InvestmentAccount) account).getTransactions().isEmpty())) {
                                                    ^
  第一个类型:  BigDecimal
  第二个类型: int
2 个错误
=== END COMPILE LOG ===*/
