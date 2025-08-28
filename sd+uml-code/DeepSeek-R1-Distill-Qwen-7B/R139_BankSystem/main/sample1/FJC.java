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

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void addSavingAccount(String id) {
        SavingsAccount savings = new SavingsAccount();
        savings.setId(id);
        this.accounts.add(savings);
    }

    public void addInvestmentAccount(String id) {
        InvestmentAccount investment = new InvestmentAccount();
        investment.setId(id);
        this.accounts.add(investment);
    }

    public void removeSavingAccount(String id) {
        for (Account a : this.accounts) {
            if (a.getId().equals(id) && a.getBalance() > 0) {
                this.accounts.remove(a);
                return;
            }
        }
    }

    public void removeInvestmentAccount(String id) {
        for (Account a : this.accounts) {
            if (a.getId().equals(id) && a.getBalance() != 0 || a.getTransactions().isEmpty()) {
                this.accounts.remove(a);
                return;
            }
        }
    }

    public List<Account> getAvailableAccounts() {
        List<Account> available = new ArrayList<>();
        for (Account a : this.accounts) {
            if (a.getBalance() > 0) {
                available.add(a);
            }
        }
        return available;
    }
}

 class SavingsAccount extends Account {
    private double balance;

    public SavingsAccount() {
        this.balance = 0.0;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double calculateDailyInterest() {
        if (balance > 0 && interestRate > 0) {
            double interest = balance * interestRate / 360;
            interest = Math.round(interest * 100) / 100.0;
            balance += interest;
            return interest;
        } else {
            return 0.0;
        }
    }
}

 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount() {
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
        this.type = AccountType.Investment;
    }

    public void addTransaction(String stockSymbol, int quantity, double price) {
        double commission = quantity * price * 0.1;
        double totalCost = quantity * price + commission;
        if (balance >= totalCost) {
            balance -= totalCost;
            transactions.add(new StockTransaction(this, stockSymbol, quantity, price, commission));
            return true;
        } else {
            return false;
        }
    }

    public boolean buyStock(String stockSymbol, int quantity, double price) {
        return addTransaction(stockSymbol, quantity, price);
    }

    public double getBalance() {
        return super.getBalance();
    }

    public double calculateValue() {
        double totalValue = super.getBalance();
        for (StockTransaction transaction : transactions) {
            double value = transaction.getQuantity() * transaction.getPrice() * 1.1;
            totalValue += value;
        }
        totalValue = Math.round(totalValue * 100) / 100.0;
        return totalValue;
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
2025-06-29 03:10:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:7: 错误: 找不到符号
    private List<Account> accounts;
                 ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:23: 错误: 找不到符号
    public List<Account> getAccounts() {
                ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:57: 错误: 找不到符号
    public List<Account> getAvailableAccounts() {
                ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:68: 错误: 找不到符号
 class SavingsAccount extends Account {
                              ^
  符号: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:95: 错误: 找不到符号
 class InvestmentAccount extends Account {
                                 ^
  符号: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:29: 错误: 找不到符号
        savings.setId(id);
               ^
  符号:   方法 setId(String)
  位置: 类型为SavingsAccount的变量 savings
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:35: 错误: 找不到符号
        investment.setId(id);
                  ^
  符号:   方法 setId(String)
  位置: 类型为InvestmentAccount的变量 investment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:40: 错误: 找不到符号
        for (Account a : this.accounts) {
             ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:49: 错误: 找不到符号
        for (Account a : this.accounts) {
             ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:58: 错误: 找不到符号
        List<Account> available = new ArrayList<>();
             ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:59: 错误: 找不到符号
        for (Account a : this.accounts) {
             ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:76: 错误: 找不到符号
        this.interestRate = rate;
            ^
  符号: 变量 interestRate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:80: 错误: 找不到符号
        return interestRate;
               ^
  符号:   变量 interestRate
  位置: 类 SavingsAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:84: 错误: 找不到符号
        if (balance > 0 && interestRate > 0) {
                           ^
  符号:   变量 interestRate
  位置: 类 SavingsAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:85: 错误: 找不到符号
            double interest = balance * interestRate / 360;
                                        ^
  符号:   变量 interestRate
  位置: 类 SavingsAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:99: 错误: 找不到符号
        this.balance = 0.0;
            ^
  符号: 变量 balance
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:101: 错误: 找不到符号
        this.type = AccountType.Investment;
            ^
  符号: 变量 type
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:101: 错误: 找不到符号
        this.type = AccountType.Investment;
                    ^
  符号:   变量 AccountType
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:107: 错误: 找不到符号
        if (balance >= totalCost) {
            ^
  符号:   变量 balance
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:108: 错误: 找不到符号
            balance -= totalCost;
            ^
  符号:   变量 balance
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:109: 错误: 无法将类 StockTransaction中的构造器 StockTransaction应用到给定类型;
            transactions.add(new StockTransaction(this, stockSymbol, quantity, price, commission));
                             ^
  需要: String,int,double,double
  找到:    InvestmentAccount,String,int,double,double
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:110: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:112: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:117: 错误: 不兼容的类型: void无法转换为boolean
        return addTransaction(stockSymbol, quantity, price);
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:121: 错误: 找不到符号
        return super.getBalance();
               ^
  符号:   变量 super
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample1\src\FJC.java:125: 错误: 找不到符号
        double totalValue = super.getBalance();
                            ^
  符号:   变量 super
  位置: 类 InvestmentAccount
26 个错误
=== END COMPILE LOG ===*/
