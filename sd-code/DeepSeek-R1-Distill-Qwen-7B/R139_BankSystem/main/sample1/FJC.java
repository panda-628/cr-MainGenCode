package bank_system;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

 class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

public Customer() {
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void addAccount(int accountId, Account account) {
        this.accounts.add(account);
    }

    public boolean removeAccount(int accountId) {
        for (Account acc : accounts) {
            if (acc.getId() == accountId) {
                if (acc.getBalance() == 0 || acc.getStocks().isEmpty()) {
                    acc.remove();
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    // Getters and Setters for name and address
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}

 class Account {
    private int id;
    private double balance;
    private String type;
    private double interestRate;

public Account() {
    }
    public Account(int id, String type, double balance, double interestRate) {
        this.id = id;
        this.type = type;
        this.balance = balance;
        this.interestRate = interestRate;
    }

    public void addAccount(int accountId, Account account) {
        this.accounts.add(account);
    }

    public boolean removeAccount(int accountId) {
        Account acc = (Account) this.accounts.get(this.accounts.indexOf(this.accounts.getAccountId() == accountId));
        if (acc.getBalance() == 0 || acc.getStocks().isEmpty()) {
            acc.remove();
            return true;
        } else {
            return false;
        }
    }

    // Getters and Setters for id, type, balance, interestRate
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }
}

 class InvestmentAccount extends Account {
    private Map<String, Map<String, Stock>> stocks = new HashMap<>();

public InvestmentAccount() {
    }
    public InvestmentAccount(int id, double balance, double interestRate) {
        super(id, "investment", balance, interestRate);
    }

    public void addStock(String stockType, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double total = cost + commission;
        if (getBalance() >= total) {
            setBalance(getBalance() - total);
            stocks.computeIfAbsent(stockType, k -> new HashMap<>());
            Map.Entry<String, Map<String, Stock>> entry = stocks.entrySet().computeIfAbsent(stockType, v -> new HashMap<>());
            entry.computeIfAbsent(price, k -> new Stock(k, quantity));
            return true;
        } else {
            return false;
        }
    }

    public boolean buyStock(String stockType, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double total = cost + commission;
        if (getBalance() >= total) {
            setBalance(getBalance() - total);
            addStock(stockType, quantity, price);
            return true;
        } else {
            return false;
        }
    }

    // Getters for stocks and balance
    public Map<String, Map<String, Stock>> getStocks() { return stocks; }
    public double getBalance() { return super.getBalance(); }
}

 class SavingsAccount extends Account {
public SavingsAccount() {
    }
    public double getInterestRate() { return super.getInterestRate(); }

    public void calculateDailyInterest() {
        double interest = getBalance() * getInterestRate() / 360;
        setBalance(getBalance() + interest);
        // Ensure balance is rounded to 2 decimal places
        setBalance(roundToTwoDecimals(getBalance() + interest));
    }

    private double roundToTwoDecimals(double value) {
        return Math.round(value * 100) / 100.0;
    }

    public boolean removeAccount(int accountId) {
        Account acc = (Account) this.accounts.get(this.accounts.indexOf(this.accounts.getAccountId() == accountId));
        if (acc.getBalance() == 0 || acc.getStocks().isEmpty()) {
            acc.remove();
            return true;
        } else {
            return false;
        }
    }
}

 class Stock {
    private String ticker;
    private int quantity;

public Stock() {
    }
    public Stock(String ticker, int quantity) {
        this.ticker = ticker;
        this.quantity = quantity;
    }

    public String getTicker() { return ticker; }
    public void setTicker(String ticker) { this.ticker = ticker; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}

 class InvestmentValueCalculator {
public InvestmentValueCalculator() {
    }
    public double calculateInvestmentValue() {
        double totalStockValue = 0;
        for (Map.Entry<String, Map<String, Stock>> stockEntry : getStocks().entrySet()) {
            for (Map.Entry<String, Stock> stock : stockEntry.getValue().entrySet()) {
                totalStockValue += stock.getQuantity() * stock.ticker;
            }
        }
        return getBalance() + (totalStockValue > 0 ? totalStockValue : 0);
    }
}

// Example usage:
// Customer customer = new Customer("John Doe", "123 Main St");
// Account savings = new Account(1, "savings", 10000, 0.05);
// SavingsAccount savingsAccount = new SavingsAccount(savings);
// SavingsAccount savingsAccount = savingsAccount.calculateDailyInterest();
// // ...
/*=== COMPILE LOG ===
2025-06-29 17:38:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:25: 错误: 找不到符号
                if (acc.getBalance() == 0 || acc.getStocks().isEmpty()) {
                                                ^
  符号:   方法 getStocks()
  位置: 类型为Account的变量 acc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:26: 错误: 找不到符号
                    acc.remove();
                       ^
  符号:   方法 remove()
  位置: 类型为Account的变量 acc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:57: 错误: 找不到符号
        this.accounts.add(account);
            ^
  符号: 变量 accounts
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:61: 错误: 找不到符号
        Account acc = (Account) this.accounts.get(this.accounts.indexOf(this.accounts.getAccountId() == accountId));
                                    ^
  符号: 变量 accounts
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:61: 错误: 找不到符号
        Account acc = (Account) this.accounts.get(this.accounts.indexOf(this.accounts.getAccountId() == accountId));
                                                                            ^
  符号: 变量 accounts
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:61: 错误: 找不到符号
        Account acc = (Account) this.accounts.get(this.accounts.indexOf(this.accounts.getAccountId() == accountId));
                                                      ^
  符号: 变量 accounts
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:62: 错误: 找不到符号
        if (acc.getBalance() == 0 || acc.getStocks().isEmpty()) {
                                        ^
  符号:   方法 getStocks()
  位置: 类型为Account的变量 acc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:63: 错误: 找不到符号
            acc.remove();
               ^
  符号:   方法 remove()
  位置: 类型为Account的变量 acc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:95: 错误: 找不到符号
            Map.Entry<String, Map<String, Stock>> entry = stocks.entrySet().computeIfAbsent(stockType, v -> new HashMap<>());
                                                                           ^
  符号:   方法 computeIfAbsent(String,(v)->new H[...]p<>())
  位置: 接口 Set<Entry<String,Map<String,Stock>>>
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:96: 错误: 找不到符号
            entry.computeIfAbsent(price, k -> new Stock(k, quantity));
                 ^
  符号:   方法 computeIfAbsent(double,(k)->new S[...]tity))
  位置: 类型为Entry<String,Map<String,Stock>>的变量 entry
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:97: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:99: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:121: 错误: 无法将类 Account中的构造器 Account应用到给定类型;
 class SavingsAccount extends Account {
 ^
  需要: int,String,double,double
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:136: 错误: 找不到符号
        Account acc = (Account) this.accounts.get(this.accounts.indexOf(this.accounts.getAccountId() == accountId));
                                    ^
  符号: 变量 accounts
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:136: 错误: 找不到符号
        Account acc = (Account) this.accounts.get(this.accounts.indexOf(this.accounts.getAccountId() == accountId));
                                                                            ^
  符号: 变量 accounts
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:136: 错误: 找不到符号
        Account acc = (Account) this.accounts.get(this.accounts.indexOf(this.accounts.getAccountId() == accountId));
                                                      ^
  符号: 变量 accounts
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:137: 错误: 找不到符号
public SavingsAccount() {
        }
        if (acc.getBalance() == 0 || acc.getStocks().isEmpty()) {
                                        ^
  符号:   方法 getStocks()
  位置: 类型为Account的变量 acc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:138: 错误: 找不到符号
            acc.remove();
               ^
  符号:   方法 remove()
  位置: 类型为Account的变量 acc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:164: 错误: 找不到符号
        for (Map.Entry<String, Map<String, Stock>> stockEntry : getStocks().entrySet()) {
                                                                ^
  符号:   方法 getStocks()
  位置: 类 InvestmentValueCalculator
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:166: 错误: 找不到符号
                totalStockValue += stock.getQuantity() * stock.ticker;
                                        ^
  符号:   方法 getQuantity()
  位置: 类型为Entry<String,Stock>的变量 stock
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:166: 错误: 找不到符号
                totalStockValue += stock.getQuantity() * stock.ticker;
                                                              ^
  符号:   变量 ticker
  位置: 类型为Entry<String,Stock>的变量 stock
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:169: 错误: 找不到符号
        return getBalance() + (totalStockValue > 0 ? totalStockValue : 0);
               ^
  符号:   方法 getBalance()
  位置: 类 InvestmentValueCalculator
22 个错误
=== END COMPILE LOG ===*/
