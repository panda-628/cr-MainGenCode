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

    public List<Account> getAccounts() {
        return accounts;
    }

    public boolean addAccount(Account account) {
        if (account != null) {
            accounts.add(account);
            return true;
        }
        return false;
    }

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
    }
    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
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
}

/**
 * Represents a savings account with interest rate functionality.
 */
class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    /**
     * Calculate the daily interest and update balance.
     * Daily interest = balance * interest rate / 360
     * @return true if interest is applied successfully
     */
    public boolean applyDailyInterest() {
        double dailyInterest = Math.round((getBalance() * interestRate / 360) * 100.0) / 100.0;
        return deposit(dailyInterest);
    }
}

/**
 * Represents an investment account that handles stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

public InvestmentAccount() {
        this.transactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, double balance) {
        super(id, balance);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buy stocks and update balance.
     * @param ticker The stock ticker symbol
     * @param quantity The number of stocks to buy
     * @param price The price per stock
     * @return true if the transaction is successful
     */
    public boolean buyStocks(String ticker, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.10;
        double totalExpense = totalCost + commission;

        if (getBalance() >= totalExpense) {
            transactions.add(new StockTransaction(ticker, quantity, price));
            deposit(-totalExpense); // Deduct from balance
            return true;
        }
        return false;
    }

    /**
     * Calculate the total value of the investment account.
     * @return The total value including balance and stocks, or 0 if no transactions
     */
    public double calculateTotalValue() {
        if (transactions.isEmpty()) {
            return 0;
        }

        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * (transaction.getPrice() * 1.1);
        }
        return Math.round(totalValue * 100.0) / 100.0;
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }
}

/**
 * Represents a stock transaction.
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
2025-06-30 09:42:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R139_BankSystem_sample5\src\FJC.java:32: 错误: 找不到符号
            if (account.getId().equals(accountId) && account.getBalance() == 0 && account.getTransactions().isEmpty()) {
                                                                                         ^
  符号:   方法 getTransactions()
  位置: 类型为Account的变量 account
1 个错误
=== END COMPILE LOG ===*/
