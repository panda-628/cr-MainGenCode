import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a customer in the bank system.
 */
class Customer {
    private String name;
    private String address;
    private Map<String, Account> accounts;

public Customer() {
        this.accounts = new HashMap<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void addAccount(Account account) {
        accounts.put(account.getId(), account);
    }

    public boolean removeAccount(String accountId) {
        Account account = accounts.get(accountId);
        if (account != null && account.getBalance() == 0 && account.getTransactions().isEmpty()) {
            accounts.remove(accountId);
            return true;
        }
        return false;
    }

    public Account getAccount(String accountId) {
        return accounts.get(accountId);
    }
}

/**
 * Represents a generic bank account.
 */
abstract class Account {
    private String id;
    private double balance;

public Account() {
    }
    public Account(String id, double initialBalance) {
        this.id = id;
        this.balance = initialBalance;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }

    public abstract List<StockTransaction> getTransactions();
}

/**
 * Represents a savings account with interest calculation.
 */
class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, double initialBalance, double interestRate) {
        super(id, initialBalance);
        this.interestRate = interestRate;
    }

    /**
     * Calculate and update daily interest to the balance.
     * Daily interest is calculated as balance * interest rate / 360.
     */
    public void applyDailyInterest() {
        double dailyInterest = Math.round(getBalance() * interestRate / 360 * 100.0) / 100.0;
        deposit(dailyInterest);
    }

    @Override
    public List<StockTransaction> getTransactions() {
        return new ArrayList<>(); // No transactions for savings account
    }
}

/**
 * Represents an investment account for stocks.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, double initialBalance) {
        super(id, initialBalance);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buy stocks and update the investment account balance.
     * The transaction is recorded if there is enough balance.
     * @param ticker The stock ticker.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction is saved successfully, false otherwise.
     */
    public boolean buyStocks(String ticker, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.10; // 10% commission
        if (getBalance() >= (totalCost + commission)) {
            deposit(-(totalCost + commission)); // Deduct total cost + commission
            transactions.add(new StockTransaction(ticker, quantity, price));
            return true;
        }
        return false;
    }

    /**
     * Calculate the total value of the investment account.
     * @return The total account value including balance and stock values.
     */
    public double calculateAccountValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * transaction.getPrice() * 1.1; // 1.1 times purchase price
        }
        return Math.round(totalValue * 100.0) / 100.0; // Keep two decimal places
    }

    @Override
    public List<StockTransaction> getTransactions() {
        return transactions;
    }
}

/**
 * Represents a stock transaction in the investment account.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private double price;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double price) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
    }

    public String getTicker() {
        return ticker;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:59:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
