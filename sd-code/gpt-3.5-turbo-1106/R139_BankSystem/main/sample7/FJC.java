import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A class to represent a customer in the bank system.
 */
 class Customer {
    private String name;
    private String address;
    private Map<Integer, Account> accounts;

public Customer() {
        this.accounts = new HashMap<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new HashMap<>();
    }

    /**
     * Add a new account to the customer's accounts.
     * @param accountId The unique id of the account to be added.
     */
    public void addAccount(int accountId, Account account) {
        accounts.put(accountId, account);
    }

    /**
     * Remove an account from the customer's accounts.
     * @param accountId The unique id of the account to be removed.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeAccount(int accountId) {
        if (accounts.containsKey(accountId)) {
            Account account = accounts.get(accountId);
            if (account.getBalance() == 0 && account.getStockTransactions().isEmpty()) {
                accounts.remove(accountId);
                return true;
            }
        }
        return false;
    }
}

/**
 * A class to represent a bank account.
 */
class Account {
    private int accountId;
    private double balance;
    private List<StockTransaction> stockTransactions;

public Account() {
        this.stockTransactions = new ArrayList<>();
    }
    public Account(int accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
        this.stockTransactions = new ArrayList<>();
    }

    // Getter and setter methods for accountId and balance

    /**
     * Add a stock transaction to the account's stock transactions.
     * @param stockTransaction The stock transaction to be added.
     */
    public void addStockTransaction(StockTransaction stockTransaction) {
        stockTransactions.add(stockTransaction);
    }

    // Other methods as per computational requirements
}

/**
 * A class to represent a stock transaction.
 */
class StockTransaction {
    private String stockTicker;
    private int quantity;
    private double price;

public StockTransaction() {
    }
    public StockTransaction(String stockTicker, int quantity, double price) {
        this.stockTicker = stockTicker;
        this.quantity = quantity;
        this.price = price;
    }

    // Getter and setter methods for stockTicker, quantity, and price
}
/*=== COMPILE LOG ===
2025-06-29 15:06:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample7\src\FJC.java:36: 错误: 找不到符号
            if (account.getBalance() == 0 && account.getStockTransactions().isEmpty()) {
                       ^
  符号:   方法 getBalance()
  位置: 类型为Account的变量 account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R139_BankSystem_sample7\src\FJC.java:36: 错误: 找不到符号
            if (account.getBalance() == 0 && account.getStockTransactions().isEmpty()) {
                                                    ^
  符号:   方法 getStockTransactions()
  位置: 类型为Account的变量 account
2 个错误
=== END COMPILE LOG ===*/
