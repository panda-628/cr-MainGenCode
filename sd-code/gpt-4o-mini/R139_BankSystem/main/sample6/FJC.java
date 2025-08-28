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

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    /**
     * Adds an account to the customer.
     * @param account The account to be added.
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }

    /**
     * Removes an account by its ID.
     * @param accountId The unique ID of the account to remove.
     * @return true if the account was successfully removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        for (Account account : accounts) {
            if (account.getId().equals(accountId) && account.getBalance() == 0 && account.getTransactions().isEmpty()) {
                accounts.remove(account);
                return true;
            }
        }
        return false;
    }
}

/**
 * Abstract class representing a bank account.
 */
abstract class Account {
    private String id;
    private double balance;

public Account() {
        this.balance = 0;
    }
    public Account(String id) {
        this.id = id;
        this.balance = 0;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }
}

/**
 * Represents a savings account in the bank system.
 */
class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, double interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Calculates and adds daily interest to the account balance.
     * @return The updated balance after adding daily interest.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (getBalance() * interestRate) / 360;
        // Round to two decimal places
        dailyInterest = Math.round(dailyInterest * 100.0) / 100.0;
        deposit(dailyInterest);
        return getBalance();
    }
}

/**
 * Represents an investment account in the bank system.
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

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param ticker The stock ticker.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return true if the stock transaction was successful, false otherwise.
     */
    public boolean buyStocks(String ticker, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.10; // 10% commission
        if (getBalance() >= (cost + commission)) {
            deposit(-1 * (cost + commission)); // Deduct total cost and commission
            transactions.add(new StockTransaction(ticker, quantity, price));
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value, including account balance and stock values.
     */
    public double calculateTotalValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            double currentStockValue = transaction.getQuantity() * (transaction.getPrice() * 1.1);
            totalValue += currentStockValue;
        }
        return Math.round(totalValue * 100.0) / 100.0; // Round to two decimal places
    }
}

/**
 * Represents a stock transaction for the investment account.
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
2025-06-30 09:42:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R139_BankSystem_sample6\src\FJC.java:45: 错误: 找不到符号
            if (account.getId().equals(accountId) && account.getBalance() == 0 && account.getTransactions().isEmpty()) {
                                                                                         ^
  符号:   方法 getTransactions()
  位置: 类型为Account的变量 account
1 个错误
=== END COMPILE LOG ===*/
