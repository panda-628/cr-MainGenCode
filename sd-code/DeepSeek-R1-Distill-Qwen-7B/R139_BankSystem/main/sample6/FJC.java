import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Represents a customer with personal information and accounts.
 */
 class Customer {
    private String name;
    private String address;
    private Map<Account> accounts = new HashMap<>();

public Customer() {
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
    }

    /**
     * Gets the customer's name.
     * @param name the name of the customer
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the customer's name.
     * @param name the name of the customer
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the customer's address.
     * @param address the address of the customer
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the customer's address.
     * @param address the address of the customer
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Adds an account to the customer.
     * @param account the account to be added
     */
    public void addAccount(Account account) {
        accounts.put(account.getId(), account);
    }

    /**
     * Removes an account from the customer.
     * @param accountId the ID of the account to be removed
     */
    public boolean removeAccount(int accountId) {
        if (!accounts.containsKey(accountId)) {
            return false;
        }
        Account removed = accounts.get(accountId);
        accounts.remove(accountId);
        return true;
    }

    /**
     * Returns all available accounts (with balance > 0).
     * @return a list of available accounts
     */
    public List<Account> getAvailableAccounts() {
        List<Account> available = new ArrayList<>();
        for (Account acc : accounts.values()) {
            if (acc.getBalance() > 0) {
                available.add(acc);
            }
        }
        return available;
    }
}

/**
 * Represents an account with specific details and balance.
 */
 class Account {
    private String id;
    private String type;
    private double balance;
    private Customer customer;
    private Map<Account> transactions = new HashMap<>();

public Account() {
        this.balance = 0.0;
    }
    public Account(String id, String type, Customer customer) {
        this.id = id;
        this.type = type;
        this.customer = customer;
        this.balance = 0.0;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Map<Account> getTransactions() {
        return transactions;
    }

    public void setTransactions(Map<Account> transactions) {
        this.transactions = transactions;
    }

    /**
     * Adds a transaction to the account.
     * @param transaction the new transaction
     */
    public boolean addTransaction(Transaction transaction) {
        transactions.put(transaction.getId(), transaction);
        return true;
    }

    /**
     * Removes a transaction from the account.
     * @param accountId the ID of the transaction to be removed
     */
    public boolean removeTransaction(int accountId) {
        if (!transactions.containsKey(accountId)) {
            return false;
        }
        Account removed = transactions.get(accountId);
        transactions.remove(accountId);
        return true;
    }
}

/**
 * Represents a savings account with interest.
 */
 class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, String customerName, String address, double balance, double interestRate) {
        super(id, "savings", customer);
        this.balance = balance;
        this.interestRate = interestRate;
    }

    /**
     * Calculates the daily interest.
     * @param balance the current balance
     * @param interestRate the annual interest rate
     * @return the updated balance after adding interest
     */
    public double calculateDailyInterest() {
        double interest = balance * interestRate / 360;
        balance += interest;
        return balance;
    }

    /**
     * Updates the balance after calculating daily interest at 23:59:59.
     * @param date the current date
     */
    public void updateInterest-nightly() {
        String formattedDate = "23:59:59";
        // Implementation for updating interest at the correct time
        // This would typically involve a clock mechanism
        // For simplicity, we'll assume the method is called correctly
        double interest = balance * interestRate / 360;
        balance += interest;
        return balance;
    }
}

/**
 * Represents an investment account with stock transactions.
 */
 class InvestmentAccount extends Account {
    private Map<String, double[]> stockTransactions;

public InvestmentAccount() {
        this.stockTransactions = new HashMap<>();
    }
    public InvestmentAccount(String id, String customerName, String address, double balance) {
        super(id, "investment", customer);
        this.balance = balance;
        this.stockTransactions = new HashMap<>();
    }

    public Map<String, double[]> getStockTransactions() {
        return stockTransactions;
    }

    public void addStockTransaction(String stockId, double quantity, double price) {
        double commission = (quantity * price) * 0.1;
        double totalCost = quantity * price + commission;
        if (balance >= totalCost) {
            balance -= totalCost;
            stockTransactions.put(stockId, new double[]{quantity, price});
            return true;
        }
        return false;
    }

    public boolean removeStockTransaction(int stockId) {
        if (!stockTransactions.containsKey(stockId)) {
            return false;
        }
        double[] details = stockTransactions.get(stockId);
        if (details != null) {
            double[] newDetails = new double[details.length];
            Arrays.fill(newDetails, details);
            stockTransactions.remove(stockId);
            return true;
        }
        return false;
    }

    public double getValue() {
        if (stockTransactions.isEmpty()) {
            return balance;
        }
        double totalStockValue = 0.0;
        for (double[] transaction : stockTransactions.values()) {
            double quantity = transaction[0];
            double price = transaction[1];
            double marketPrice = price * 1.1;
            totalStockValue += quantity * marketPrice;
        }
        return balance + totalStockValue;
    }
}

/**
 * Represents a transaction for buying stocks.
 */
 class StockTransaction {
    private String stockId;
    private double quantity;
    private double price;

public StockTransaction() {
    }
    public StockTransaction(String stockId, double quantity, double price) {
        this.stockId = stockId;
        this.quantity = quantity;
        this.price = price;
    }

    public String getStockId() {
        return stockId;
    }

    public void setStockId(String stockId) {
        this.stockId = stockId;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:38:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample6\src\FJC.java:188: 错误: 需要'('
    public void updateInterest-nightly() {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample6\src\FJC.java:188: 错误: 方法声明无效; 需要返回类型
    public void updateInterest-nightly() {
                               ^
2 个错误
=== END COMPILE LOG ===*/
