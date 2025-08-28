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
        SavingAccount newAccount = new SavingAccount(id);
        newAccount.setCustomer(this);
        accounts.add(newAccount);
    }

    public void addInvestmentAccount(String id) {
        InvestmentAccount newAccount = new InvestmentAccount(id);
        newAccount.setCustomer(this);
        accounts.add(newAccount);
    }

    public boolean removeSavingAccount(String id) {
        for (Account newAccount : accounts) {
            if (newAccount.getId().equals(id)) {
                newAccount.setCustomer(null);
                accounts.remove(newAccount);
                return true;
            }
        }
        return false;
    }

    public boolean removeInvestmentAccount(String id) {
        for (Account newAccount : accounts) {
            if (newAccount.getId().equals(id)) {
                newAccount.setCustomer(null);
                accounts.remove(newAccount);
                return true;
            }
        }
        return false;
    }

    // Getters and setters for the customer's details
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Getters for accounts
    public List<Account> getAccounts() {
        return accounts;
    }

    public void removeAccounts(String id) {
        for (Account newAccount : accounts) {
            if (newAccount.getId().equals(id)) {
                newAccount.setCustomer(null);
                accounts.remove(newAccount);
                return;
            }
        }
        // If not found, do nothing
    }
}

public abstract class Account {
    private String id;

    public Account(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public abstract boolean deposit(double amount);

    public abstract double getBalance();

    public abstract void setBalance(double balance);
}

 class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
    }

    public void setInterestRate(double rate) {
        interestRate = rate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double calculateDailyInterest() {
        return balance * interestRate / 360;
    }
}

 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
    }

    public void deposit(double amount) {
        if (amount <= 0 || amount > 1e6) {
            return false;
        }
        balance += amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public String getCustomer() {
        return customer.toString();
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double total = stockCost + commission;

        if (balance >= total) {
            transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
            balance -= total;
            return true;
        } else {
            return false;
        }
    }

    public double calculateValue() {
        if (transactions.isEmpty()) {
            return Math.round(balance * 100) / 100.0;
        }
        double totalStockValue = 0.0;
        for (StockTransaction transaction : transactions) {
            totalStockValue += transaction.getQuantity() * (transaction.getPrice() * 1.1);
        }
        return Math.round((balance + totalStockValue) * 100) / 100.0;
    }

    public int getTransactionCount() {
        return transactions.size();
    }

    public void addTransaction(StockTransaction transaction) {
        transactions.add(transaction);
    }

    public void removeTransaction(String id) {
        for (StockTransaction t : transactions) {
            if (t.getId().equals(id)) {
                transactions.remove(t);
                return;
            }
        }
    }

    public void setCommission(StockTransaction transaction, double commission) {
        transaction.setCommission(commission);
    }

    public double getCommission(StockTransaction transaction) {
        return transaction.getCommission();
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

    public String getQuantity() {
        return String.valueOf(quantity);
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
2025-06-29 03:10:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:83: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:17: 错误: 找不到符号
        newAccount.setCustomer(this);
                  ^
  符号:   方法 setCustomer(Customer)
  位置: 类型为SavingAccount的变量 newAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:30: 错误: 找不到符号
                newAccount.setCustomer(null);
                          ^
  符号:   方法 setCustomer(<空值>)
  位置: 类型为Account的变量 newAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:41: 错误: 找不到符号
                newAccount.setCustomer(null);
                          ^
  符号:   方法 setCustomer(<空值>)
  位置: 类型为Account的变量 newAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:74: 错误: 找不到符号
                newAccount.setCustomer(null);
                          ^
  符号:   方法 setCustomer(<空值>)
  位置: 类型为Account的变量 newAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:105: 错误: SavingAccount不是抽象的, 并且未覆盖Account中的抽象方法setBalance(double)
 class SavingAccount extends Account {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:121: 错误: 找不到符号
        return balance * interestRate / 360;
               ^
  符号:   变量 balance
  位置: 类 SavingAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:125: 错误: InvestmentAccount不是抽象的, 并且未覆盖Account中的抽象方法setBalance(double)
 class InvestmentAccount extends Account {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:132: 错误: InvestmentAccount中的deposit(double)无法覆盖Account中的deposit(double)
    public void deposit(double amount) {
                ^
  返回类型void与boolean不兼容
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:134: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:136: 错误: 找不到符号
        balance += amount;
        ^
  符号:   变量 balance
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:137: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:141: 错误: 找不到符号
        return balance;
               ^
  符号:   变量 balance
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:145: 错误: 找不到符号
        return customer.toString();
               ^
  符号:   变量 customer
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:149: 错误: 找不到符号
        this.customer = customer;
            ^
  符号: 变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:157: 错误: 找不到符号
        if (balance >= total) {
            ^
  符号:   变量 balance
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:159: 错误: 找不到符号
            balance -= total;
            ^
  符号:   变量 balance
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:160: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:162: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:168: 错误: 找不到符号
            return Math.round(balance * 100) / 100.0;
                              ^
  符号:   变量 balance
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:172: 错误: 二元运算符 '*' 的操作数类型错误
            totalStockValue += transaction.getQuantity() * (transaction.getPrice() * 1.1);
                                                         ^
  第一个类型:  String
  第二个类型: double
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:174: 错误: 找不到符号
        return Math.round((balance + totalStockValue) * 100) / 100.0;
                           ^
  符号:   变量 balance
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample2\src\FJC.java:187: 错误: 找不到符号
            if (t.getId().equals(id)) {
                 ^
  符号:   方法 getId()
  位置: 类型为StockTransaction的变量 t
23 个错误
=== END COMPILE LOG ===*/
