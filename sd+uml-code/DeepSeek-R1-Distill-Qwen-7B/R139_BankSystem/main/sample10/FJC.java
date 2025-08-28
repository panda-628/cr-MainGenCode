import java.util.ArrayList;
import java.util.List;

 interface AccountType {
 enum Value {
        SAVING("Saving"),
        INVESTMENT("Investment");
    }
}

public abstract class Account {
    private String id;
    private double balance;

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);

    public String getId() { return id; }
    public double getBalance() { return balance; }
 enum Type { SAVING, INVESTMENT }
    public Type getType() { return Type.SAVING; }

    public abstract void setBalance(double balance);
}

 enum AccountType { SAVING("Saving"), INVESTMENT("Investment"); }

 class Customer {
    private List<Account> accounts;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    public void addSavingAccount(String id) {
        int count = accounts.size();
        String accountId = "SA-" + count;
        SavingAccount newAccount = new SavingAccount();
        newAccount.setId(accountId);
        newAccount.setBalance(0.0);
        newAccount.setInterestRate(0.0);
        if (accounts.contains(newAccount)) {
            throw new IllegalStateException("Account with this ID already exists.");
        }
        newAccount.setCustomer(this);
        this.accounts.add(newAccount);
    }

    public void removeSavingAccount(String id) {
        Account account = accounts.stream()
            .filter(a -> a.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Account not found."));
        if (account != null) {
            accounts.remove(account);
        }
    }

    public void addInvestmentAccount(String id) {
        int count = accounts.size();
        String accountId = "AI-" + count;
        InvestmentAccount newAccount = new InvestmentAccount();
        newAccount.setId(accountId);
        newAccount.setBalance(0.0);
        newAccount.setTransactions(new ArrayList<>());
        if (accounts.contains(newAccount)) {
            throw new IllegalStateException("Account with this ID already exists.");
        }
        newAccount.setCustomer(this);
        this.accounts.add(newAccount);
    }

    public void removeInvestmentAccount(String id) {
        Account account = accounts.stream()
            .filter(a -> a.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Account not found."));
        if (account != null) {
            accounts.remove(account);
        }
    }
}

 class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount() {
        this.setInterestRate(0.0);
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    public double getInterestRate() { return interestRate; }

    public double calculateDailyInterest() {
        double interest = balance * interestRate / 360;
        return Math.round(interest * 100) / 100.0;
    }

    public void deposit(double amount) {
        if (amount <= 0 || amount > 1e6) {
            return;
        }
        double newBalance = balance + amount;
        setBalance(newBalance);
        if (getType() == AccountType.SAVING) {
            double interest = newBalance * getInterestRate() / 360;
            setBalance(newBalance + interest);
        }
    }

    public void withdraw(double amount) {
        if (amount > getBalance()) {
            return;
        }
        setBalance(balance - amount);
    }
}

 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(List<StockTransaction> transactions, double balance) {
        this.transactions = transactions;
        this.balance = balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0 || amount > 1e6) {
            return;
        }
        setBalance(balance + amount);
    }

    public void withdraw(double amount) {
        if (amount > getBalance()) {
            return;
        }
        setBalance(balance - amount);
    }

    public void addTransaction(StockTransaction transaction) {
        transactions.add(transaction);
    }

    public double calculateValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            double value = transaction.getQuantity() * transaction.getPrice() * 1.1;
            totalValue += value;
        }
        return totalValue;
    }

    public void setInterestRate(double rate) {
        super.setInterestRate(rate);
    }
}

 class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    public StockTransaction(String stock, int quantity, double price, double commission) {
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

    public String getStock() { return stock; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public double getCommission() { return commission; }

    public void setStock(String stock) { this.stock = stock; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }
    public void setCommission(double commission) { this.commission = commission; }
}
/*=== COMPILE LOG ===
2025-06-29 03:11:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:11: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:26: 错误: 类重复: AccountType
 enum AccountType { SAVING("Saving"), INVESTMENT("Investment"); }
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:6: 错误: 无法将枚举 Value中的构造器 Value应用到给定类型;
        SAVING("Saving"),
              ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:7: 错误: 无法将枚举 Value中的构造器 Value应用到给定类型;
        INVESTMENT("Investment");
                  ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:32: 错误: 找不到符号
        this.name = name;
            ^
  符号: 变量 name
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:33: 错误: 找不到符号
        this.address = address;
            ^
  符号: 变量 address
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:41: 错误: 找不到符号
        newAccount.setId(accountId);
                  ^
  符号:   方法 setId(String)
  位置: 类型为SavingAccount的变量 newAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:47: 错误: 找不到符号
        newAccount.setCustomer(this);
                  ^
  符号:   方法 setCustomer(Customer)
  位置: 类型为SavingAccount的变量 newAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:64: 错误: 无法将类 InvestmentAccount中的构造器 InvestmentAccount应用到给定类型;
        InvestmentAccount newAccount = new InvestmentAccount();
                                       ^
  需要: List<StockTransaction>,double
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:65: 错误: 找不到符号
        newAccount.setId(accountId);
                  ^
  符号:   方法 setId(String)
  位置: 类型为InvestmentAccount的变量 newAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:67: 错误: 找不到符号
        newAccount.setTransactions(new ArrayList<>());
                  ^
  符号:   方法 setTransactions(ArrayList<Object>)
  位置: 类型为InvestmentAccount的变量 newAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:71: 错误: 找不到符号
        newAccount.setCustomer(this);
                  ^
  符号:   方法 setCustomer(Customer)
  位置: 类型为InvestmentAccount的变量 newAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:86: 错误: SavingAccount不是抽象的, 并且未覆盖Account中的抽象方法setBalance(double)
 class SavingAccount extends Account {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:100: 错误: balance 在 Account 中是 private 访问控制
        double interest = balance * interestRate / 360;
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:108: 错误: balance 在 Account 中是 private 访问控制
        double newBalance = balance + amount;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:110: 错误: 找不到符号
        if (getType() == AccountType.SAVING) {
                                    ^
  符号:   变量 SAVING
  位置: 接口 AccountType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:120: 错误: balance 在 Account 中是 private 访问控制
        setBalance(balance - amount);
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:129: 错误: balance 在 Account 中是 private 访问控制
        this.balance = balance;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:133: 错误: balance 在 Account 中是 private 访问控制
        this.balance = balance;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:140: 错误: balance 在 Account 中是 private 访问控制
        setBalance(balance + amount);
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:147: 错误: balance 在 Account 中是 private 访问控制
        setBalance(balance - amount);
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample10\src\FJC.java:164: 错误: 找不到符号
        super.setInterestRate(rate);
             ^
  符号: 方法 setInterestRate(double)
22 个错误
=== END COMPILE LOG ===*/
