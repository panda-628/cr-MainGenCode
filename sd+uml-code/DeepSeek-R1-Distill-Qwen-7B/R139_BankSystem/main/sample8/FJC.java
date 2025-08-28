import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    public void addSavingAccount(String id) {
        SavingAccount saving = new SavingAccount();
        saving.setId(id);
        saving.setBalance(0);
        saving.setType(SavingAccount.class);
        accounts.add(saving);
    }

    public void addInvestmentAccount(String id) {
        InvestmentAccount investment = new InvestmentAccount();
        investment.setId(id);
        investment.setBalance(0);
        investment.setType(InvestmentAccount.class);
        accounts.add(investment);
    }

    public boolean removeSavingAccount(String id) {
        for (int i = 0; i < accounts.size(); i++) {
            Account saving = accounts.get(i);
            if (saving.getId().equals(id)) {
                if (saving.getBalance() == 0 || saving.getTransactions().isEmpty()) {
                    accounts.remove(i);
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public boolean removeInvestmentAccount(String id) {
        for (int i = 0; i < accounts.size(); i++) {
            Account investment = accounts.get(i);
            if (investment.getId().equals(id)) {
                if (investment.getBalance() == 0 || investment.getTransactions().isEmpty()) {
                    accounts.remove(i);
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}

public abstract class Account {
    private String id;
    private double balance;
    private double interestRate;

    public Account(String id) {
        this.id = id;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            double oldBalance = getBalance();
            setBalance(oldBalance + amount);
            return true;
        }
        return false;
    }

    public abstract void calculateDailyInterest();
}

 class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount() {
        super();
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    @Override
    public void calculateDailyInterest() {
        double interest = getBalance() * getInterestRate() / 360;
        interest = Math.round(interest * 100) / 100.0;
        setBalance(getBalance() + interest);
        return interest;
    }
}

 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount() {
        super();
        transactions = new ArrayList<>();
    }

    public void buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;

        if (getBalance() >= totalCost) {
            StockTransaction transaction = new StockTransaction();
            transaction.setStock(stockSymbol);
            transaction.setQuantity(quantity);
            transaction.setPrice(price);
            transaction.setCommission(commission);

            addTransaction(transaction);
            setBalance(getBalance() - totalCost);
            return true;
        }
        return false;
    }

    @Override
    public double calculateValue() {
        if (transactions.isEmpty()) {
            return 0.0;
        }
        double totalStocksValue = 0.0;
        for (StockTransaction transaction : transactions) {
            totalStocksValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        double accountValue = getBalance() + totalStocksValue;
        accountValue = Math.round(accountValue * 100) / 100.0;
        return accountValue;
    }
}

 class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    public StockTransaction() {
        this.stock = "";
        this.quantity = 0;
        this.price = 0.0;
        this.commission = 0.0;
    }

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
2025-06-29 03:11:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:60: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:19: 错误: 找不到符号
        saving.setType(SavingAccount.class);
              ^
  符号:   方法 setType(Class<SavingAccount>)
  位置: 类型为SavingAccount的变量 saving
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:27: 错误: 找不到符号
        investment.setType(InvestmentAccount.class);
                  ^
  符号:   方法 setType(Class<InvestmentAccount>)
  位置: 类型为InvestmentAccount的变量 investment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:35: 错误: 找不到符号
                if (saving.getBalance() == 0 || saving.getTransactions().isEmpty()) {
                                                      ^
  符号:   方法 getTransactions()
  位置: 类型为Account的变量 saving
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:49: 错误: 找不到符号
                if (investment.getBalance() == 0 || investment.getTransactions().isEmpty()) {
                                                              ^
  符号:   方法 getTransactions()
  位置: 类型为Account的变量 investment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:109: 错误: 无法将类 Account中的构造器 Account应用到给定类型;
        super();
        ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:125: 错误: 不兼容的类型: 意外的返回值
        return interest;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:129: 错误: InvestmentAccount不是抽象的, 并且未覆盖Account中的抽象方法calculateDailyInterest()
 class InvestmentAccount extends Account {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:133: 错误: 无法将类 Account中的构造器 Account应用到给定类型;
        super();
        ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:149: 错误: 找不到符号
            addTransaction(transaction);
            ^
  符号:   方法 addTransaction(StockTransaction)
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:151: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:153: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample8\src\FJC.java:156: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
13 个错误
=== END COMPILE LOG ===*/
