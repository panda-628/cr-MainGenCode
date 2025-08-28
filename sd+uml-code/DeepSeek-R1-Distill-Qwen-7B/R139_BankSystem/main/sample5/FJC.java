import java.util.ArrayList;
import java.util.List;

 enum AccountType {
    SAVING,
    INVESTMENT
}

 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }

    public void addSavingAccount(String id) {
        SavingAccount saving = new SavingAccount();
        saving.setId(id);
        saving.setBalance(0);
        saving.setType(SAVING);
        this.accounts.add(saving);
    }

    public void addInvestmentAccount(String id) {
        InvestmentAccount investment = new InvestmentAccount();
        investment.setId(id);
        investment.setBalance(0);
        investment.setType(INVESTMENT);
        this.accounts.add(investment);
    }

    public boolean removeSavingAccount(String id) {
        Account account = findAccountById(this.accounts, id);
        if (account != null) {
            if (account.getBalance() == 0 || account.getTransactions().isEmpty()) {
                this.accounts.remove(account);
                return true;
            }
        }
        return false;
    }

    public boolean removeInvestmentAccount(String id) {
        Account account = findAccountById(this.accounts, id);
        if (account != null) {
            if (account.getBalance() == 0 || account.getTransactions().isEmpty()) {
                this.accounts.remove(account);
                return true;
            }
        }
        return false;
    }

    private Account findAccountById(List<Account> accounts, String id) {
        for (Account a : accounts) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }
}

 class Account {
    private String id;
    private double balance;
    private AccountType type;

    public Account(String id, double balance, AccountType type) {
        this.id = id;
        this.balance = balance;
        this.type = type;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public AccountType getType() { return type; }
    public void setType(AccountType type) { this.type = type; }
}

 class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id, double balance, AccountType type) {
        super(id, balance, type);
        this.interestRate = 0.0;
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double rate) { this.interestRate = rate; }

    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }

    public void calculateDailyInterest() {
        balance += balance * interestRate / 360;
    }
}

 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id, double balance, AccountType type) {
        super(id, balance, type);
        transactions = new ArrayList<>();
    }

    public void deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }

    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double commission = price * 0.1;
        double totalCost = quantity * price + commission;
        if (balance >= totalCost) {
            balance -= totalCost;
            transaction.add(new StockTransaction(stockSymbol, quantity, price, commission));
            return true;
        } else {
            return false;
        }
    }

    public double calculateValue() {
        double totalStockValue = 0.0;
        for (StockTransaction transaction : transactions) {
            totalStockValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return balance + totalStockValue;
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
    public void setStock(String stock) { this.stock = stock; }
    public String getQuantity() { return String.valueOf(quantity); }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getCommission() { return commission; }
    public void setCommission(double commission) { this.commission = commission; }
}
/*=== COMPILE LOG ===
2025-06-29 03:10:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:26: 错误: 无法将类 SavingAccount中的构造器 SavingAccount应用到给定类型;
        SavingAccount saving = new SavingAccount();
                               ^
  需要: String,double,AccountType
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:29: 错误: 找不到符号
        saving.setType(SAVING);
                       ^
  符号:   变量 SAVING
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:34: 错误: 无法将类 InvestmentAccount中的构造器 InvestmentAccount应用到给定类型;
        InvestmentAccount investment = new InvestmentAccount();
                                       ^
  需要: String,double,AccountType
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:37: 错误: 找不到符号
        investment.setType(INVESTMENT);
                           ^
  符号:   变量 INVESTMENT
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:44: 错误: 找不到符号
            if (account.getBalance() == 0 || account.getTransactions().isEmpty()) {
                                                    ^
  符号:   方法 getTransactions()
  位置: 类型为Account的变量 account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:55: 错误: 找不到符号
            if (account.getBalance() == 0 || account.getTransactions().isEmpty()) {
                                                    ^
  符号:   方法 getTransactions()
  位置: 类型为Account的变量 account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:105: 错误: balance 在 Account 中是 private 访问控制
            balance += amount;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:112: 错误: balance 在 Account 中是 private 访问控制
        balance += balance * interestRate / 360;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:112: 错误: balance 在 Account 中是 private 访问控制
        balance += balance * interestRate / 360;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:126: 错误: balance 在 Account 中是 private 访问控制
            balance += amount;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:127: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:129: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:135: 错误: balance 在 Account 中是 private 访问控制
        if (balance >= totalCost) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:136: 错误: balance 在 Account 中是 private 访问控制
            balance -= totalCost;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:137: 错误: 找不到符号
            transaction.add(new StockTransaction(stockSymbol, quantity, price, commission));
            ^
  符号:   变量 transaction
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:147: 错误: 二元运算符 '*' 的操作数类型错误
            totalStockValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
                                                         ^
  第一个类型:  String
  第二个类型: double
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:149: 错误: balance 在 Account 中是 private 访问控制
        return balance + totalStockValue;
               ^
17 个错误
=== END COMPILE LOG ===*/
