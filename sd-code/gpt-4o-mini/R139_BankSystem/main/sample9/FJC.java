import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bank customer with multiple accounts.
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

    public boolean addAccount(Account account) {
        if (account != null && !accounts.contains(account)) {
            accounts.add(account);
            return true;
        }
        return false;
    }

    public boolean removeAccount(String accountId) {
        for (Account account : accounts) {
            if (account.getId().equals(accountId) && account.getBalance() == 0 && account.getTransactionCount() == 0) {
                accounts.remove(account);
                return true;
            }
        }
        return false;
    }
}

/**
 * Abstract base class for all account types.
 */
abstract class Account {
    private String id;
    private double balance;

public Account() {
        this.balance = 0.0;
    }
    public Account(String id) {
        this.id = id;
        this.balance = 0.0;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean deposit(double amount) {
        // To be implemented in subclasses
        return false;
    }
}

/**
 * Represents a savings account with interest calculation.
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

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Deposits money into the savings account.
     * @param amount The amount to deposit.
     * @return True if the deposit is successful, false otherwise.
     */
    @Override
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            setBalance(getBalance() + amount);
            return true;
        }
        return false;
    }

    /**
     * Calculates and updates the daily interest for the savings account.
     * The daily interest is added to the balance at 23:59:59.
     */
    public void calculateDailyInterest() {
        double dailyInterest = Math.round((getBalance() * interestRate / 360) * 100.0) / 100.0;
        setBalance(getBalance() + dailyInterest);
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
    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param ticker The stock ticker symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction is successful, false otherwise.
     */
    public boolean buyStocks(String ticker, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.1;

        if (totalCost + commission <= getBalance()) {
            StockTransaction transaction = new StockTransaction(ticker, quantity, price, commission);
            transactions.add(transaction);
            setBalance(getBalance() - (totalCost + commission));
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value including balance and stock values, or 0 if no transactions exist.
     */
    public double calculateTotalValue() {
        if (transactions.isEmpty()) {
            return 0;
        }
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            double currentPrice = transaction.getPrice() * 1.1; // Simulated current price
            totalValue += currentPrice * transaction.getQuantity();
        }
        return Math.round(totalValue * 100.0) / 100.0;
    }

    public int getTransactionCount() {
        return transactions.size();
    }
}

/**
 * Represents a stock transaction.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private double price;
    private double commission;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double price, double commission) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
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

    public double getCommission() {
        return commission;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:42:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R139_BankSystem_sample9\src\FJC.java:48: 错误: 找不到符号
            if (account.getId().equals(accountId) && account.getBalance() == 0 && account.getTransactionCount() == 0) {
                                                                                         ^
  符号:   方法 getTransactionCount()
  位置: 类型为Account的变量 account
1 个错误
=== END COMPILE LOG ===*/
