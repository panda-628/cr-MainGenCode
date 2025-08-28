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
     */
    public void addAccount(Account account) {
        if (!accounts.contains(account)) {
            accounts.add(account);
            account.setCustomer(this); // Maintain bidirectional relationship
        }
    }

    /**
     * Removes an account from the customer's account list.
     * @param accountId The ID of the account to be removed.
     * @return True if the account was successfully removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account account = findAccountById(accountId);
        if (account != null && account.getBalance().compareTo(BigDecimal.ZERO) == 0 && account.getTransactionCount() == 0) {
            accounts.remove(account);
            account.setCustomer(null); // Break bidirectional relationship
            return true;
        }
        return false;
    }

    /**
     * Finds an account by its ID.
     * @param accountId The ID of the account to find.
     * @return The account if found, null otherwise.
     */
    private Account findAccountById(String accountId) {
        return accounts.stream()
                .filter(account -> account.getAccountId().equals(accountId))
                .findFirst()
                .orElse(null);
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
}

/**
 * Abstract base class for all account types.
 */
abstract class Account {
    private String accountId;
    private BigDecimal balance;
    private Customer customer;

public Account() {
    }
    public Account(String accountId, BigDecimal balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
     */
    public boolean deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 && amount.compareTo(new BigDecimal("1000000")) <= 0) {
            balance = balance.add(amount);
            return true;
        }
        return false;
    }

    // Abstract method for subclasses to implement specific behaviors
    public abstract int getTransactionCount();

    // Getters and Setters
    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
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
}

/**
 * Represents a savings account with an interest rate.
 */
class SavingsAccount extends Account {
    private BigDecimal interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String accountId, BigDecimal balance, BigDecimal interestRate) {
        super(accountId, balance);
        this.interestRate = interestRate;
    }

    /**
     * Calculates and updates the daily interest to the balance.
     */
    public void updateDailyInterest() {
        BigDecimal dailyInterest = getBalance().multiply(interestRate).divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
        setBalance(getBalance().add(dailyInterest));
    }

    @Override
    public int getTransactionCount() {
        return 0; // No transactions in savings account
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
 * Represents an investment account for buying stocks.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String accountId, BigDecimal balance) {
        super(accountId, balance);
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
        BigDecimal stockCost = price.multiply(new BigDecimal(quantity));
        BigDecimal commission = stockCost.multiply(new BigDecimal("0.1"));
        BigDecimal totalCost = stockCost.add(commission);

        if (getBalance().compareTo(totalCost) >= 0) {
            setBalance(getBalance().subtract(totalCost));
            transactions.add(new StockTransaction(ticker, quantity, price));
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the investment account, including balance and stock values.
     */
    public BigDecimal calculateInvestmentValue() {
        BigDecimal stockValue = transactions.stream()
                .map(transaction -> transaction.getQuantity().multiply(transaction.getPrice().multiply(new BigDecimal("1.1"))))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return getBalance().add(stockValue).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public int getTransactionCount() {
        return transactions.size();
    }

    // Getters and Setters
    public List<StockTransaction> getTransactions() {
        return transactions;
    }
}

/**
 * Represents a single stock transaction.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private BigDecimal price;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, BigDecimal price) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}

/**
 * Represents the bank system.
 */
 class BankSystem {
    private List<Customer> customers;

    public BankSystem() {
        this.customers = new ArrayList<>();
    }

    /**
     * Adds a new customer to the bank system.
     * @param customer The customer to add.
     */
    public void addCustomer(Customer customer) {
        if (!customers.contains(customer)) {
            customers.add(customer);
        }
    }

    /**
     * Finds a customer by name.
     * @param name The name of the customer to find.
     * @return The customer if found, null otherwise.
     */
    public Customer findCustomerByName(String name) {
        return customers.stream()
                .filter(customer -> customer.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    // Getters and Setters
    public List<Customer> getCustomers() {
        return customers;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:29:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample8\src\FJC.java:206: 错误: 无法取消引用int
                .map(transaction -> transaction.getQuantity().multiply(transaction.getPrice().multiply(new BigDecimal("1.1"))))
                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R139_BankSystem_sample8\src\FJC.java:207: 错误: 不兼容的类型: 方法引用无效
                .reduce(BigDecimal.ZERO, BigDecimal::add);
                                         ^
    对于add(Object,Object), 找不到合适的方法
        方法 BigDecimal.add(BigDecimal,MathContext)不适用
          (参数不匹配; Object无法转换为BigDecimal)
        方法 BigDecimal.add(long,long)不适用
          (参数不匹配; Object无法转换为long)
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误
=== END COMPILE LOG ===*/
