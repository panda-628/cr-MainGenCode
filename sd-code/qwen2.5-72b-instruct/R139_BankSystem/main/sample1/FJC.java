import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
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
     * Adds an account to the customer.
     * @param account The account to add.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addAccount(Account account) {
        if (account == null || accounts.contains(account)) {
            return false;
        }
        accounts.add(account);
        account.setCustomer(this); // Maintain back-reference
        return true;
    }

    /**
     * Removes an account from the customer if it has no balance or transactions.
     * @param accountId The ID of the account to remove.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = accounts.stream()
                .filter(acc -> acc.getId().equals(accountId))
                .findFirst()
                .orElse(null);

        if (accountToRemove == null || accountToRemove.getBalance().compareTo(BigDecimal.ZERO) != 0 ||
                (accountToRemove instanceof InvestmentAccount && !((InvestmentAccount) accountToRemove).getTransactions().isEmpty())) {
            return false;
        }

        accounts.remove(accountToRemove);
        accountToRemove.setCustomer(null); // Remove back-reference
        return true;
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
    private String id;
    private BigDecimal balance;
    private Customer customer;

public Account() {
        this.balance = BigDecimal.ZERO;
    }
    public Account(String id) {
        this.id = id;
        this.balance = BigDecimal.ZERO;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
     */
    public boolean deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0 || amount.compareTo(new BigDecimal("1000000")) > 0) {
            return false;
        }
        balance = balance.add(amount);
        return true;
    }

    // Getters and Setters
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
}

/**
 * Represents a savings account with an interest rate.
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
     * Calculates and applies daily interest to the account balance.
     * @return True if the interest was applied successfully, false otherwise.
     */
    public boolean applyDailyInterest() {
        BigDecimal dailyInterest = getBalance().multiply(interestRate)
                .divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
        setBalance(getBalance().add(dailyInterest));
        return true;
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
 * Represents an investment account with stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id) {
        super(id);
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
        if (quantity <= 0 || price.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        BigDecimal stockCost = price.multiply(new BigDecimal(quantity));
        BigDecimal commission = stockCost.multiply(new BigDecimal("0.1"));
        BigDecimal totalCost = stockCost.add(commission);

        if (getBalance().compareTo(totalCost) < 0) {
            return false;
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
        if (transactions.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal stockValue = transactions.stream()
                .map(tx -> tx.getPrice().multiply(new BigDecimal("1.1")).multiply(new BigDecimal(tx.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return getBalance().add(stockValue).setScale(2, RoundingMode.HALF_UP);
    }

    // Getters and Setters
    public List<StockTransaction> getTransactions() {
        return transactions;
    }
}

/**
 * Represents a stock transaction record.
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
2025-06-29 09:44:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
