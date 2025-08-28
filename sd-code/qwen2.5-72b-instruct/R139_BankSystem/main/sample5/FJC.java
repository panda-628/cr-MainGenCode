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

public Customer() {
        this.accounts = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    /**
     * Adds an account to the customer's list.
     * @param account The account to add.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addAccount(Account account) {
        if (accounts.stream().anyMatch(a -> a.getAccountId().equals(account.getAccountId()))) {
            return false; // Account ID must be unique
        }
        return accounts.add(account);
    }

    /**
     * Removes an account from the customer's list.
     * @param accountId The ID of the account to remove.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = accounts.stream()
                .filter(a -> a.getAccountId().equals(accountId))
                .findFirst()
                .orElse(null);

        if (accountToRemove == null || accountToRemove.getBalance().compareTo(BigDecimal.ZERO) > 0 ||
                (accountToRemove instanceof InvestmentAccount && !((InvestmentAccount) accountToRemove).getTransactions().isEmpty())) {
            return false; // Cannot remove if balance > 0 or transactions exist
        }
        return accounts.remove(accountToRemove);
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
 * Abstract base class for accounts.
 */
abstract class Account {
    private String accountId;
    private BigDecimal balance;

public Account() {
    }
    public Account(String accountId, BigDecimal balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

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

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
     */
    public boolean deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0 || amount.compareTo(new BigDecimal("1000000")) > 0) {
            return false; // Amount must be positive and within limits
        }
        this.balance = this.balance.add(amount);
        return true;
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

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates and applies daily interest to the account balance.
     * Daily interest = balance * interest rate / 360.
     */
    public void calculateDailyInterest() {
        BigDecimal dailyInterest = getBalance()
                .multiply(interestRate)
                .divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
        setBalance(getBalance().add(dailyInterest));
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
    public InvestmentAccount(String accountId, BigDecimal balance) {
        super(accountId, balance);
        this.transactions = new ArrayList<>();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys stocks and updates the account balance.
     * @param transaction The stock transaction details.
     * @return True if the transaction was successful, false otherwise.
     */
    public boolean buyStock(StockTransaction transaction) {
        BigDecimal cost = transaction.getQuantity().multiply(transaction.getPrice());
        BigDecimal commission = cost.multiply(new BigDecimal("0.1"));
        BigDecimal totalCost = cost.add(commission);

        if (totalCost.compareTo(getBalance()) > 0) {
            return false; // Insufficient balance
        }

        setBalance(getBalance().subtract(totalCost));
        transactions.add(transaction);
        return true;
    }

    /**
     * Calculates the total value of the investment account.
     * Stock value = quantity * price * 1.1.
     * @return The total value of the investment account.
     */
    public BigDecimal calculateInvestmentValue() {
        if (transactions.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal stockValue = transactions.stream()
                .map(t -> t.getQuantity()
                        .multiply(t.getPrice())
                        .multiply(new BigDecimal("1.1")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return getBalance().add(stockValue).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a stock transaction.
 */
class StockTransaction {
    private String ticker;
    private BigDecimal quantity;
    private BigDecimal price;
    private BigDecimal commission;

public StockTransaction() {
    }
    public StockTransaction(String ticker, BigDecimal quantity, BigDecimal price) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.commission = price.multiply(quantity).multiply(new BigDecimal("0.1"));
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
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
2025-06-29 09:45:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
