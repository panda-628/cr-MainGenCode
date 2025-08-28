package bank system;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with their personal information and accounts.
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
        @Override
        return name;
    }

    public String getAddress() {
        @Override
        return address;
    }

    public void addAccount(int accountId, Account account) {
        @Override
        accounts.add(account);
    }

    public Account[] getAccounts() {
        @Override
        return accounts.toArray(new Account[0]);
    }

    public void removeAccount(int accountId) {
        @Override
        for (Account acc : accounts) {
            if (acc.getId() == accountId) {
                accounts.remove(acc);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents an account opened by a customer.
 */
 class Account {
    private int id;
    private double balance;
    private String type; // "savings" or "investment"

public Account() {
    }
    public Account(int id, double balance, String type) {
        this.id = id;
        this.balance = balance;
        this.type = type;
    }

    public int getId() {
        @Override
        return id;
    }

    public double getBalance() {
        @Override
        return balance;
    }

    public String getType() {
        @Override
        return type;
    }

    public void setBalance(double newBalance) {
        @Override
        this.balance = newBalance;
    }

    public boolean isSavings() {
        @Override
        return type.equals("savings");
    }

    public void addTransaction(double amount) {
        @Override
        this.balance += amount;
    }
}

/**
 * Represents a transaction involving the purchase of stocks.
 */
 class InvestmentTransaction {
    private Account account;
    private String ticker;
    private int quantity;
    private double price;
    private double cost;

public InvestmentTransaction() {
    }
    public InvestmentTransaction(Account account, String ticker, int quantity, double price) {
        this.account = account;
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.cost = calculateCostAndCommission(quantity, price);
    }

    public Account getAccount() {
        @Override
        return account;
    }

    public String getTicker() {
        @Override
        return ticker;
    }

    public int getQuantity() {
        @Override
        return quantity;
    }

    public double getPrice() {
        @Override
        return price;
    }

    public double getCost() {
        @Override
        return cost;
    }

    private double calculateCostAndCommission(int quantity, double price) {
        @Override
        double cost = quantity * price;
        cost += cost * 0.10; // 10% commission
        return cost;
    }

    public List<InvestmentTransaction> getAllTransactions() {
        @Override
        return new ArrayList<>();
    }
}

/**
 * Calculates the daily interest for a savings account.
 */
 class DailyInterestCalculator {
    private Account account;

public DailyInterestCalculator() {
    }
    public DailyInterestCalculator(Account account) {
        this.account = account;
    }

    public void calculateDailyInterest() {
        @Override
        double interest = account.getBalance() * account.getType().equals("savings")
                * 0.0002739726; // 1/360
        account.setBalance(account.getBalance() + interest);
    }
}

/**
 * Calculates the investment value of an account.
 */
 class InvestmentValueCalculator {
    private Account account;

public InvestmentValueCalculator() {
    }
    public InvestmentValueCalculator(Account account) {
        this.account = account;
    }

    public double calculateInvestmentValue() {
        @Override
        double totalStocksValue = 0;
        if (account.getType().equals("investment")) {
            for (InvestmentTransaction transaction : account.getAllTransactions()) {
                totalStocksValue += transaction.getQuantity() * (transaction.price * 1.1);
            }
        }
        return account.getBalance() + totalStocksValue;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:37:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:1: 错误: 需要';'
package bank system;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:23: 错误: 非法的类型开始
        return name;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:28: 错误: 非法的类型开始
        return address;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:33: 错误: 需要<标识符>
        accounts.add(account);
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:33: 错误: 不是语句
        accounts.add(account);
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:33: 错误: 需要';'
        accounts.add(account);
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:38: 错误: 非法的类型开始
        return accounts.toArray(new Account[0]);
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:43: 错误: 非法的类型开始
        for (Account acc : accounts) {
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:69: 错误: 非法的类型开始
        return id;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:74: 错误: 非法的类型开始
        return balance;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:79: 错误: 非法的类型开始
        return type;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:84: 错误: 非法的类型开始
        this.balance = newBalance;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:84: 错误: 需要';'
        this.balance = newBalance;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:89: 错误: 非法的类型开始
        return type.equals("savings");
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:94: 错误: 非法的类型开始
        this.balance += amount;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:94: 错误: 需要';'
        this.balance += amount;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:118: 错误: 非法的类型开始
        return account;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:123: 错误: 非法的类型开始
        return ticker;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:128: 错误: 非法的类型开始
        return quantity;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:133: 错误: 非法的类型开始
        return price;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:138: 错误: 非法的类型开始
        return cost;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:150: 错误: 非法的类型开始
        return new ArrayList<>();
        ^
22 个错误
=== END COMPILE LOG ===*/
