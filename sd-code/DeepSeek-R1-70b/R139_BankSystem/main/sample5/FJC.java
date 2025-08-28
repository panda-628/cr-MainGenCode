import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents a customer with a name, address, and their accounts.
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
     * Adds an account to the customer's list of accounts.
     * @param account the account to add
     * @return true if the account was added successfully
     */
    public boolean addAccount(Account account) {
        if (account != null && !accounts.contains(account)) {
            accounts.add(account);
            return true;
        }
        return false;
    }

    /**
     * Removes an account from the customer's list of accounts if eligible.
     * @param account the account to remove
     * @return true if the account was removed successfully
     */
    public boolean removeAccount(Account account) {
        if (account != null && accounts.contains(account)) {
            if (account.getBalance().compareTo(BigDecimal.ZERO) == 0) {
                if (account instanceof InvestmentAccount) {
                    InvestmentAccount investmentAccount = (InvestmentAccount) account;
                    if (investmentAccount.getTransactions().isEmpty()) {
                        accounts.remove(account);
                        return true;
                    }
                } else {
                    accounts.remove(account);
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Abstract class representing a bank account with basic functionality.
 */
abstract class Account {
    private String id;
    private BigDecimal balance;
    private Customer customer;

public Account() {
        this.balance = BigDecimal.ZERO;
    }
    public Account(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.balance = BigDecimal.ZERO;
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

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Deposits money into the account if the amount is valid.
     * @param amount the amount to deposit
     * @return true if the deposit was successful
     */
    public boolean deposit(BigDecimal amount) {
        if (amount != null && amount.compareTo(BigDecimal.ZERO) > 0 && amount.compareTo(BigDecimal.valueOf(1000000)) <= 0) {
            this.balance = this.balance.add(amount);
            return true;
        }
        return false;
    }
}

/**
 * Represents a savings account with interest calculation capabilities.
 */
class SavingsAccount extends Account {
    private BigDecimal interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, Customer customer, BigDecimal interestRate) {
        super(id, customer);
        this.interestRate = interestRate;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates and adds the daily interest to the account balance.
     */
    public void calculateDailyInterest() {
        if (interestRate != null && interestRate.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal interest = getBalance().multiply(interestRate).divide(BigDecimal.valueOf(360), 2, BigDecimal.ROUND_HALF_UP);
            this.balance = this.balance.add(interest);
        }
    }
}

/**
 * Represents an investment account that can hold stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, Customer customer) {
        super(id, customer);
        this.transactions = new ArrayList<>();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<StockTransaction> transactions) {
        this.transactions = transactions;
    }

    /**
     * Buys stocks and updates the account balance if the transaction is possible.
     * @param ticker the stock ticker symbol
     * @param quantity the number of stocks to buy
     * @param price the price per stock
     * @return true if the transaction was successful
     */
    public boolean buyStock(String ticker, int quantity, BigDecimal price) {
        if (ticker != null && !ticker.isEmpty() && quantity > 0 && price != null && price.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal cost = BigDecimal.valueOf(quantity).multiply(price);
            BigDecimal commission = cost.multiply(BigDecimal.valueOf(0.1));
            BigDecimal total = cost.add(commission);

            if (getBalance().compareTo(total) >= 0) {
                this.balance = this.balance.subtract(total);
                StockTransaction transaction = new StockTransaction(ticker, quantity, price, LocalDate.now());
                transactions.add(transaction);
                return true;
            }
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account including stocks.
     * @return the total value of the account
     */
    public BigDecimal calculateValue() {
        BigDecimal totalValue = this.balance;
        for (StockTransaction transaction : transactions) {
            BigDecimal currentValue = BigDecimal.valueOf(transaction.getQuantity()).multiply(transaction.getPrice().multiply(BigDecimal.valueOf(1.1)));
            totalValue = totalValue.add(currentValue);
        }
        return totalValue.setScale(2, BigDecimal.ROUND_HALF_UP);
    }
}

/**
 * Represents a stock transaction with details about the purchase.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private BigDecimal price;
    private LocalDate date;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, BigDecimal price, LocalDate date) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.date = date;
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

    public LocalDate getDate() {
        return date;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:20:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample5\src\FJC.java:158: 错误: balance 在 Account 中是 private 访问控制
            this.balance = this.balance.add(interest);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample5\src\FJC.java:158: 错误: balance 在 Account 中是 private 访问控制
            this.balance = this.balance.add(interest);
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample5\src\FJC.java:196: 错误: balance 在 Account 中是 private 访问控制
                this.balance = this.balance.subtract(total);
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample5\src\FJC.java:196: 错误: balance 在 Account 中是 private 访问控制
                this.balance = this.balance.subtract(total);
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample5\src\FJC.java:210: 错误: balance 在 Account 中是 private 访问控制
        BigDecimal totalValue = this.balance;
                                    ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample5\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
5 个错误
=== END COMPILE LOG ===*/
