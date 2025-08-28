package bankingSystem;

import java.util.ArrayList;
import java.util.List;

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

    public void addAccount(String accountId, Account account) {
        this.accounts.add(account);
        account.setCustomer(this);
        return true;
    }

    public boolean removeAccount(String accountId) {
        Account account = this.accounts.stream()
                .filter(a -> a.getId().equals(accountId))
                .findFirst()
                .orElse(null);
        if (account != null) {
            this.accounts.remove(account);
            account.setCustomer(null);
            return true;
        }
        return false;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    @Override
    public String toString() {
        return String.format("Customer: %s, Address: %s", name, address);
    }
}

 class Account {
    private String id;
    private double balance;
    private String type;
    private List<Transaction> transactions;

public Account() {
        this.transactions = new ArrayList<>();
    }
    public Account(String id, double balance, String type) {
        this.id = id;
        this.balance = balance;
        this.type = type;
        this.transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void removeTransaction(String transactionId) {
        transaction = this.transactions.stream()
                .filter(t -> t.getId().equals(transactionId))
                .findFirst()
                .orElse(null);
        if (transaction != null) {
            this.transactions.remove(transaction);
            return true;
        }
        return false;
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

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public String toString() {
        return String.format("Account ID: %s, Balance: %.2f, Type: %s", id, balance, type);
    }
}

 class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, double balance, double interestRate) {
        super(id, balance, "savings");
        this.interestRate = interestRate;
    }

    @Override
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean calculateDailyInterest() {
        if (balance == 0) {
            return false;
        }
        double interest = balance * interestRate / 360;
        int roundedInterest = (int) (Math.round(interest * 100)) / 100;
        if (roundedInterest == 0) {
            return false;
        }
        balance += roundedInterest;
        return true;
    }

    @Override
    public void toString() {
        return String.format("Savings Account ID: %s, Balance: %.2f", id, balance);
    }
}

 class InvestmentAccount extends Account {
    private List<Transaction> stockTransactions;

public InvestmentAccount() {
        this.stockTransactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, double balance) {
        super(id, balance, "investment");
        this.stockTransactions = new ArrayList<>();
    }

    public void addStockTransaction(Transaction transaction) {
        stockTransactions.add(transaction);
        return true;
    }

    public boolean removeStockTransaction(String transactionId) {
        transaction = this.stockTransactions.stream()
                .filter(t -> t.getId().equals(transactionId))
                .findFirst()
                .orElse(null);
        if (transaction != null) {
            this.stockTransactions.remove(transaction);
            return true;
        }
        return false;
    }

    public List<Transaction> getStockTransactions() {
        return stockTransactions;
    }

    public void setStockTransactions(List<Transaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }

    @Override
    public void toString() {
        return String.format("Investment Account ID: %s, Balance: %.2f", id, getBalance());
    }
}

 class Transaction {
    private String accountId;
    private String ticker;
    private int shares;
    private double price;
    private String date;

public Transaction() {
    }
    public Transaction(String accountId, String ticker, int shares, double price, String date) {
        this.accountId = accountId;
        this.ticker = ticker;
        this.shares = shares;
        this.price = price;
        this.date = date;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public void setShares(int shares) {
        this.shares = shares;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return String.format("Transaction: Account ID: %s, Ticker: %s, Shares: %d, Price: %.2f, Date: %s", 
                accountId, ticker, shares, price, date);
    }
}

 class Calculation {
public Calculation() {
    }
    public static double calculateInterest(double balance, double interestRate) {
        return balance * interestRate / 360;
    }

    public static boolean validateDeposit(String accountType, double amount) {
        if (amount > 1000000) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        return true;
    }

    public static double getRoundedValue(double value) {
        return Math.round(value * 100) / 100.0;
    }

    public static double calculateStockCost(int shares, double price) {
        return shares * price;
    }

    public static double calculateCommission(double stockCost) {
        return stockCost * 0.1;
    }

    public static void applyDeposit(String accountType, double amount, Account account) {
        double newBalance = account.getBalance() + amount;
        account.setBalance(newBalance);
    }

    public static void applyStockTransaction(String ticker, int shares, double price, Account account) {
        double stockCost = calculateStockCost(shares, price);
        double commission = calculateCommission(stockCost);
        double totalCost = stockCost + commission;
        account.addTransaction(new Transaction(account.getId(), ticker, shares, price, new Date()));
        account.setBalance(account.getBalance() - totalCost);
    }

    public static double calculateInvestmentValue(InvestmentAccount investmentAccount) {
        double totalStockValue = 0.0;
        for (Transaction transaction : investmentAccount.getStockTransactions()) {
            double stockValue = transaction.getShares() * (transaction.getPrice() * 1.1);
            totalStockValue += stockValue;
        }
        return investmentAccount.getBalance() + totalStockValue;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:38:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:19: 错误: 找不到符号
        account.setCustomer(this);
               ^
  符号:   方法 setCustomer(Customer)
  位置: 类型为Account的变量 account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:20: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:30: 错误: 找不到符号
            account.setCustomer(null);
                   ^
  符号:   方法 setCustomer(<空值>)
  位置: 类型为Account的变量 account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:68: 错误: 找不到符号
        transaction = this.transactions.stream()
        ^
  符号:   变量 transaction
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:69: 错误: 找不到符号
                .filter(t -> t.getId().equals(transactionId))
                              ^
  符号:   方法 getId()
  位置: 类型为Transaction的变量 t
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:72: 错误: 找不到符号
        if (transaction != null) {
            ^
  符号:   变量 transaction
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:73: 错误: 找不到符号
            this.transactions.remove(transaction);
                                     ^
  符号:   变量 transaction
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:74: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:76: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:125: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:135: 错误: balance 在 Account 中是 private 访问控制
        if (balance == 0) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:138: 错误: balance 在 Account 中是 private 访问控制
        double interest = balance * interestRate / 360;
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:143: 错误: balance 在 Account 中是 private 访问控制
        balance += roundedInterest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:148: 错误: SavingsAccount中的toString()无法覆盖Account中的toString()
    public void toString() {
                ^
  返回类型void与String不兼容
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:147: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:149: 错误: 不兼容的类型: 意外的返回值
        return String.format("Savings Account ID: %s, Balance: %.2f", id, balance);
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:149: 错误: id 在 Account 中是 private 访问控制
        return String.format("Savings Account ID: %s, Balance: %.2f", id, balance);
                                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:149: 错误: balance 在 Account 中是 private 访问控制
        return String.format("Savings Account ID: %s, Balance: %.2f", id, balance);
                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:163: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:167: 错误: 找不到符号
        transaction = this.stockTransactions.stream()
        ^
  符号:   变量 transaction
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:168: 错误: 找不到符号
                .filter(t -> t.getId().equals(transactionId))
                              ^
  符号:   方法 getId()
  位置: 类型为Transaction的变量 t
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:171: 错误: 找不到符号
        if (transaction != null) {
            ^
  符号:   变量 transaction
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:172: 错误: 找不到符号
            this.stockTransactions.remove(transaction);
                                          ^
  符号:   变量 transaction
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:187: 错误: InvestmentAccount中的toString()无法覆盖Account中的toString()
    public void toString() {
                ^
  返回类型void与String不兼容
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:186: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:188: 错误: 不兼容的类型: 意外的返回值
        return String.format("Investment Account ID: %s, Balance: %.2f", id, getBalance());
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:188: 错误: id 在 Account 中是 private 访问控制
        return String.format("Investment Account ID: %s, Balance: %.2f", id, getBalance());
                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:270: 错误: 找不到符号
        account.addTransaction(new Transaction(account.getId(), ticker, shares, price, new Date()));
                                                                                           ^
  符号:   类 Date
  位置: 类 Calculation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:277: 错误: 找不到符号
            double stockValue = transaction.getShares() * (transaction.getPrice() * 1.1);
                                           ^
  符号:   方法 getShares()
  位置: 类型为Transaction的变量 transaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:277: 错误: 找不到符号
            double stockValue = transaction.getShares() * (transaction.getPrice() * 1.1);
                                                                      ^
  符号:   方法 getPrice()
  位置: 类型为Transaction的变量 transaction
30 个错误
=== END COMPILE LOG ===*/
