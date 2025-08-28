package banking_system;

import java.text.Decimal;
import java.util.ArrayList;
import java.util.List;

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

    // Getters and Setters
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

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account[] getAccounts() {
        return accounts.toArray(new Account[0]);
    }

    public Account[] getAccounts() {
        return accounts.toArray(new Account[0]);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    public Account[] getAccounts() {
        return accounts.toArray(new Account[0]);
    }
}

 class Account {
    private String id;
    private double balance;
    private boolean isSavings;
    private Customer owner;

public Account() {
    }
    public Account(String id, double balance, boolean isSavings, Customer owner) {
        this.id = id;
        this.balance = balance;
        this.isSavings = isSavings;
        this.owner = owner;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isSavings() {
        return isSavings;
    }

    public void setIsSavings(boolean isSavings) {
        this.isSavings = isSavings;
    }

    public Customer getPasswordHolder() {
        return owner;
    }

    public void setPasswordHolder(Customer customer) {
        this.owner = customer;
    }
}

 class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, double balance, boolean isSavings, Customer owner) {
        super(id, balance, true, owner);
        this.interestRate = isSavings ? 0.05 / 365 : 0;
    }

    // Getters and Setters inherited

    @Override
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        balance += amount;
        return true;
    }

    @Override
    public void calculateDailyInterest() {
        if (balance > 0) {
            double interest = balance * interestRate / 360;
            balance += interest;
            // Update balance at 23:59:59
            // No need to handle time here as it's a simulation
            return true;
        }
        return false;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        // Example usage
        Customer customer = new Customer("John Doe", "123 Main St");
        Account savings = new SavingsAccount("SA1", 10000, true, customer);
        System.out.println(customer.getAccounts().size()); // Should print 1
        customer.addAccount(savings);
        System.out.println(customer.getAccounts().size()); // Should print 2
        savings.deposit(5000);
        System.out.println(savings.getBalance()); // Should print 15000
    }
}

 class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions = new ArrayList<>();

public InvestmentAccount() {
    }
    public InvestmentAccount(String id, double balance, boolean isInvestment, Customer owner) {
        super(id, balance, isInvestment, owner);
    }

    // Getters and Setters inherited

    public void buyStocks(int quantity, String ticker, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;

        if (balance >= totalCost) {
            balance -= totalCost;
            stockTransactions.add(new StockTransaction(quantity, price, ticker));
            return true;
        } else {
            return false;
        }
    }

    public void calculateInvestmentValue() {
        double totalStockValue = 0;
        for (StockTransaction transaction : stockTransactions) {
            totalStockValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return balance + totalStockValue;
    }

    public static void main(String[] args) {
        // Example usage
        Customer customer = new Customer("Jane Smith", "456 Ave");
        InvestmentAccount investment = new InvestmentAccount("IA1", 100000, true, customer);
        System.out.println(investment.getBalance()); // Should print 100000
        investment.buyStocks(100, "AAPL", 50);
        System.out.println(investment.getBalance()); // Should print 100000 - 100*50*1.1 = 99000
        System.out.println(investment.calculateInvestmentValue()); // Should print 99000 + (100*50*1.1) = 99000 + 5500 = 104500
    }
}

 interface StockTransaction {
    int getQuantity();
    double getPrice();
}

/**
 * Represents a stock transaction.
 */
 class StockTransaction implements Comparable<StockTransaction> {
    private int quantity;
    private double price;
    private String ticker;

    public StockTransaction(int quantity, double price, String ticker) {
        this.quantity = quantity;
        this.price = price;
        this.ticker = ticker;
    }

    @Override
    public int compareTo(StockTransaction other) {
        return Integer.compare(this.quantity, other.quantity);
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:38:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:199: 错误: 类重复: banking_system.StockTransaction
 class StockTransaction implements Comparable<StockTransaction> {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:3: 错误: 找不到符号
import java.text.Decimal;
                ^
  符号:   类 Decimal
  位置: 程序包 java.text
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:42: 错误: 已在类 Customer中定义了方法 getAccounts()
    public Account[] getAccounts() {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:50: 错误: 已在类 Customer中定义了方法 getAccounts()
    public Account[] getAccounts() {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:111: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:116: 错误: balance 在 Account 中是 private 访问控制
        balance += amount;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:120: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:122: 错误: balance 在 Account 中是 private 访问控制
        if (balance > 0) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:123: 错误: balance 在 Account 中是 private 访问控制
            double interest = balance * interestRate / 360;
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:124: 错误: balance 在 Account 中是 private 访问控制
            balance += interest;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:127: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:129: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:134: 错误: balance 在 Account 中是 private 访问控制
        return balance;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:141: 错误: 找不到符号
        System.out.println(customer.getAccounts().size()); // Should print 1
                                                 ^
  符号:   方法 size()
  位置: 类 Account[]
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:143: 错误: 找不到符号
        System.out.println(customer.getAccounts().size()); // Should print 2
                                                 ^
  符号:   方法 size()
  位置: 类 Account[]
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:144: 错误: 找不到符号
        savings.deposit(5000);
               ^
  符号:   方法 deposit(int)
  位置: 类型为Account的变量 savings
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:163: 错误: balance 在 Account 中是 private 访问控制
        if (balance >= totalCost) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:164: 错误: balance 在 Account 中是 private 访问控制
            balance -= totalCost;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:165: 错误: StockTransaction是抽象的; 无法实例化
            stockTransactions.add(new StockTransaction(quantity, price, ticker));
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:166: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:168: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:177: 错误: 不兼容的类型: 意外的返回值
        return balance + totalStockValue;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:177: 错误: balance 在 Account 中是 private 访问控制
        return balance + totalStockValue;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample3\src\FJC.java:187: 错误: 此处不允许使用 '空' 类型
        System.out.println(investment.calculateInvestmentValue()); // Should print 99000 + (100*50*1.1) = 99000 + 5500 = 104500
                                                              ^
24 个错误
=== END COMPILE LOG ===*/
