// Customer class manages customer data and accounts
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    // Getters and setters for customer properties
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void addSavingAccount(String id) {
        // Adds a new saving account with the given ID
        SavingAccount saving = new SavingAccount();
        saving.setId(id);
        saving.setInterestRate(0.0); // Default interest rate
        this.accounts.add(saving);
    }

    public void addInvestmentAccount(String id) {
        // Adds a new investment account with the given ID
        InvestmentAccount inv = new InvestmentAccount();
        inv.setId(id);
        this.accounts.add(inv);
    }

    public void removeSavingAccount(String id) {
        // Removes a saving account by ID if it exists
        Account acc = findAccountById(this, id, Account.class);
        if (acc != null && acc.getBalance() > 0) {
            this.accounts.remove(acc);
        }
    }

    public void removeInvestmentAccount(String id) {
        // Removes an investment account by ID if it exists
        Account acc = findAccountById(this, id, Account.class);
        if (acc != null && acc.getBalance() > 0) {
            this.accounts.remove(acc);
        }
    }

    // Helper method to find an account by ID
    private Account findAccountById(Customer owner, String id, Class<Account> type) {
        for (Account acc : type.getMethods("accounts").get(0).getActualParameters().get(0).getValues().stream().filter(p -> p.getName().equals("id")).findFirst()) {
            if (acc.getId().equals(id)) {
                return owner.getAccounts().stream().filter(a -> a.getId().equals(id)).findFirst();
            }
        }
        return null;
    }

    public boolean isAvailable(String id) {
        // Checks if an account is available (balance > 0)
        return findAccountById(this, id, Account.class) != null && findAccountById(this, id, Account.class).getBalance() > 0;
    }
}

// Abstract Account class provides base functionality for both saving and investment accounts
public abstract class Account {
    private String id;
    private double balance;

    // Getters and setters for account properties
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

    // Abstract deposit method
    abstract boolean deposit(double amount);

    // Abstract calculate daily interest method
    abstract double calculateDailyInterest();

    // Abstract calculate value method
    abstract double calculateValue();

    // Abstract add transaction method
    abstract void addTransaction(int quantity, double price);

    // Abstract set interest rate method
    public abstract void setInterestRate(double rate);
}

// SavingAccount class extends Account and provides specific functionality for savings accounts
 class SavingAccount extends Account {
    private double interestRate;

    // Getters and setters for saving account properties
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double calculateDailyInterest() {
        // Calculates daily interest based on interest rate
        return balance * interestRate / 360;
    }

    public boolean deposit(double amount) {
        // Implements deposit method
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        throw new IllegalArgumentException("Invalid deposit amount");
    }

    public boolean addTransaction(int quantity, double price) {
        // Adds a transaction to saving account (not implemented as saving accounts don't hold stocks)
        throw new UnsupportedOperationException("Saving accounts do not support transactions");
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }
}

// InvestmentAccount class extends Account and provides specific functionality for investment accounts
 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    // Getters and setters for investment account properties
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

    public void addTransaction(int quantity, double price) {
        // Adds a new transaction to investment account
        StockTransaction transaction = new StockTransaction();
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transaction.setCommission(price * 0.1);
        transactions.add(transaction);
    }

    public boolean deposit(double amount) {
        // Implements deposit method
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        throw new IllegalArgumentException("Invalid deposit amount");
    }

    public void setInterestRate(double rate) {
        // Not applicable to investment accounts
        super().setInterestRate(rate);
    }

    public double calculateValue() {
        // Calculates the total value of investments
        double totalStockValue = 0.0;
        for (StockTransaction transaction : transactions) {
            double currentPrice = transaction.getStock().equals(transaction.getStock()) ? transaction.getPrice() : 0.0;
            totalStockValue += currentPrice * 1.1 * transaction.getQuantity();
        }
        return totalStockValue;
    }

    public double calculateDailyInterest() {
        // Calculates daily interest for investment account
        double interest = balance * getInterestRate() / 360;
        return interest;
    }
}

// StockTransaction class represents a stock transaction with details
 class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    // Getters and setters for stock transaction properties
    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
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

    public double getCommission() {
        return commission;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:10:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:76: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:5: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:16: 错误: 找不到符号
    public List<Account> getAccounts() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:161: 错误: 已在类 SavingAccount中定义了方法 setInterestRate(double)
    public void setInterestRate(double rate) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:168: 错误: 找不到符号
    private List<StockTransaction> transactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:61: 错误: 无法将类 Class<T>中的方法 getMethods应用到给定类型;
        for (Account acc : type.getMethods("accounts").get(0).getActualParameters().get(0).getValues().stream().filter(p -> p.getName().equals("id")).findFirst()) {
                               ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
  其中, T是类型变量:
    T扩展已在类 Class中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:114: 错误: SavingAccount不是抽象的, 并且未覆盖Account中的抽象方法addTransaction(int,double)
 class SavingAccount extends Account {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:156: 错误: SavingAccount中的addTransaction(int,double)无法覆盖Account中的addTransaction(int,double)
    public boolean addTransaction(int quantity, double price) {
                   ^
  返回类型boolean与void不兼容
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:119: 错误: id 在 Account 中是 private 访问控制
        return id;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:123: 错误: id 在 Account 中是 private 访问控制
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:135: 错误: balance 在 Account 中是 private 访问控制
        return balance;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:139: 错误: balance 在 Account 中是 private 访问控制
        this.balance = balance;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:144: 错误: balance 在 Account 中是 private 访问控制
        return balance * interestRate / 360;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:150: 错误: balance 在 Account 中是 private 访问控制
            balance += amount;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:172: 错误: id 在 Account 中是 private 访问控制
        return id;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:176: 错误: id 在 Account 中是 private 访问控制
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:180: 错误: balance 在 Account 中是 private 访问控制
        return balance;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:184: 错误: balance 在 Account 中是 private 访问控制
        this.balance = balance;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:199: 错误: balance 在 Account 中是 private 访问控制
            balance += amount;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:207: 错误: 无法取消引用void
        super().setInterestRate(rate);
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:222: 错误: balance 在 Account 中是 private 访问控制
        double interest = balance * getInterestRate() / 360;
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:222: 错误: 找不到符号
        double interest = balance * getInterestRate() / 360;
                                    ^
  符号:   方法 getInterestRate()
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:207: 错误: 显式构造器调用只能出现在构造器主体中
        super().setInterestRate(rate);
             ^
23 个错误
=== END COMPILE LOG ===*/
