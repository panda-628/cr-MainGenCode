import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String name;
    private String accountID;
    private SavingsAccount savings;
    private InvestmentAccount[] investments;
    private java.util.List<Transaction> transactions;

public Customer() {
        this.savings = new SavingsAccount();
        this.investments = new InvestmentAccount[0];
    }
    public Customer(String name, String accountID) {
        this.name = name;
        this.accountID = accountID;
        this.savings = new SavingsAccount();
        this.investments = new InvestmentAccount[0];
        this(transactions) = new ArrayList<>();
    }

    public void addAccount(String accountId) {
        if (accounts.isEmpty()) {
            String balance = Double.parseDouble(accountId);
            accounts.add(new SavingsAccount());
            accounts.get(0).setBalance(balance);
        } else {
            accounts.add(new SavingsAccount());
        }
    }

    public void remove(String accountId) {
        Account account = accounts.stream().filter(a -> a.getId().equals(accountId)).findFirst();
        if (account == null) {
            return false;
        }
        if (account.getBalance() == 0 && account.getTransactions().isEmpty()) {
            return false;
        }
        accounts.remove(account);
        return true;
    }

    public boolean deposit(int amount) {
        if (amount <= 0 || amount > MAX_DEPOSIT) {
            return false;
        }
        SavingsAccount savings = new SavingsAccount();
        savings.setId(accountId);
        savings.setBalance(amount);
        accounts.add(savings);
        return true;
    }

    public boolean withdraw(int amount) {
        Account account = accounts.stream().filter(a -> a.getId().equals(amount)).findFirst();
        if (account == null) {
            return false;
        }
        if (account.getBalance() < amount) {
            return false;
        }
        account.setBalance(account.getBalance() - amount);
        accounts.remove(account);
        return true;
    }

    public boolean buy(int amount, double price) {
        if (getBalance() < amount * price * 1.1) {
            return false;
        }
        Transaction transaction = new Transaction("buy", amount, price);
        addTransaction(transaction);
        setBalance(getBalance() - (amount * price * 1.1));
        return true;
    }

    public boolean sell(int amount, double price) {
        Account account = accounts.stream().filter(a -> a.getId().equals(amount)).findFirst();
        if (account == null) {
            return false;
        }
        if (account.getBalance() < amount * price * 1.1) {
            return false;
        }
        account.setBalance(getBalance() + (amount * price * 1.1));
        addTransaction(new Transaction("sell", amount, price));
        return true;
    }

    public double getBalance() {
        return getBalanceOfSavings() + getValue();
    }

    public double getBalanceOfSavings() {
        double sum = 0.0;
        for (Account account : getAccounts()) {
            if (account instanceof SavingsAccount) {
                sum += ((SavingsAccount) account).getBalance();
            }
        }
        return sum;
    }

    public double getValue() {
        double sum = 0.0;
        for (Account account : getAccounts()) {
            if (account instanceof InvestmentAccount) {
                sum += ((InvestmentAccount) account).getValue();
            }
        }
        return sum;
    }

    public boolean buyStocks(String ticker, int quantity, double price) {
        double totalCost = quantity * price * 1.1;
        if (getBalance() < totalCost) {
            return false;
        }
        Transaction transaction = new Transaction("buy", quantity, price);
        addTransaction(transaction);
        setBalance(getBalance() - totalCost);
        return true;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void removeTransaction(int index) {
        transactions.remove(index);
    }

    public boolean hasTransaction(int index) {
        return transactions.size() > index;
    }

    public void clearTransaction(int index) {
        transactions.remove(index);
    }
}

 class Transaction {
    private String type;
    private int quantity;
    private double price;
    private double cost;
    private String date;

public Transaction() {
        this.date = new java.util.Date();
    }
    public Transaction(String type, int quantity, double price) {
        this.type = type;
        this.quantity = quantity;
        this.price = price;
        this.cost = quantity * price * 1.1;
        this.date = new java.util.Date();
    }

    public String getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getCost() {
        return cost;
    }

    public String getDate() {
        return date.toString();
    }
}

 class SavingsAccount extends Account {
    public SavingsAccount() {
        this.balance = 0;
    }

    public void deposit(int amount) {
        this.balance += amount;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

 class InvestmentAccount extends Account {
public InvestmentAccount() {
    }
    public InvestmentAccount(String ticker, String name, double initialInvestment) {
        this.ticker = ticker;
        this.name = name;
        this.initialInvestment = initialInvestment;
        this.balance = initialInvestment;
    }

    public void addTransaction(Transaction transaction) {
        this.transactions.add(transaction);
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void addShare(int quantity, double price, double cost) {
        Transaction transaction = new Transaction("buy", quantity, price);
        addTransaction(transaction);
        setBalance(getBalance() - (quantity * price * 1.1));
        balance += cost;
        return true;
    }

    public boolean removeShare(int quantity, double price, double cost) {
        Transaction transaction = new Transaction("sell", quantity, price);
        addTransaction(transaction);
        setBalance(getBalance() + (quantity * price * 1.1));
        return true;
    }

    public double getInvestmentValue() {
        double value = getBalance();
        for (Transaction transaction : getTransactions()) {
            value += transaction.getCost();
        }
        return value;
    }
}

 enum AccountType {
    Savings("Savings"),
    Investment("Investment")
}

 enum TransactionType {
    Buy("Buy"),
    Sell("Sell")
}
/*=== COMPILE LOG ===
2025-06-29 17:40:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:176: 错误: 找不到符号
 class SavingsAccount extends Account {
                              ^
  符号: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:194: 错误: 找不到符号
 class InvestmentAccount extends Account {
                                 ^
  符号: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:12: 错误: 灵活构造器 是预览功能，默认情况下禁用。
        this.name = name;
        ^
  （请使用 --enable-preview 以启用 灵活构造器）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:16: 错误: 无法在调用超类型构造器之前引用transactions
        this(transactions) = new ArrayList<>();
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:16: 错误: 无法将类 Customer中的构造器 Customer应用到给定类型;
        this(transactions) = new ArrayList<>();
        ^
  需要: String,String
  找到:    List<Transaction>
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:16: 错误: 不兼容的类型: 无法推断ArrayList<>的类型参数
        this(transactions) = new ArrayList<>();
                                          ^
    原因: 不存在类型变量E的实例, 以使ArrayList<E>与void一致
  其中, E是类型变量:
    E扩展已在类 ArrayList中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:20: 错误: 找不到符号
public SavingsAccount() {
        }
        if (accounts.isEmpty()) {
            ^
  符号:   变量 accounts
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:21: 错误: 不兼容的类型: double无法转换为String
            String balance = Double.parseDouble(accountId);
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:22: 错误: 找不到符号
            accounts.add(new SavingsAccount());
            ^
  符号:   变量 accounts
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:23: 错误: 找不到符号
            accounts.get(0).setBalance(balance);
            ^
  符号:   变量 accounts
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:25: 错误: 找不到符号
            accounts.add(new SavingsAccount());
            ^
  符号:   变量 accounts
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:30: 错误: 找不到符号
        Account account = accounts.stream().filter(a -> a.getId().equals(accountId)).findFirst();
        ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:30: 错误: 找不到符号
        Account account = accounts.stream().filter(a -> a.getId().equals(accountId)).findFirst();
                          ^
  符号:   变量 accounts
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:32: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:35: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:37: 错误: 找不到符号
        accounts.remove(account);
        ^
  符号:   变量 accounts
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:38: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:42: 错误: 找不到符号
        if (amount <= 0 || amount > MAX_DEPOSIT) {
                                    ^
  符号:   变量 MAX_DEPOSIT
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:46: 错误: 找不到符号
        savings.setId(accountId);
                      ^
  符号:   变量 accountId
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:48: 错误: 找不到符号
        accounts.add(savings);
        ^
  符号:   变量 accounts
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:53: 错误: 找不到符号
        Account account = accounts.stream().filter(a -> a.getId().equals(amount)).findFirst();
        ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:53: 错误: 找不到符号
        Account account = accounts.stream().filter(a -> a.getId().equals(amount)).findFirst();
                          ^
  符号:   变量 accounts
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:61: 错误: 找不到符号
        accounts.remove(account);
        ^
  符号:   变量 accounts
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:71: 错误: 找不到符号
        setBalance(getBalance() - (amount * price * 1.1));
        ^
  符号:   方法 setBalance(double)
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:76: 错误: 找不到符号
        Account account = accounts.stream().filter(a -> a.getId().equals(amount)).findFirst();
        ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:76: 错误: 找不到符号
        Account account = accounts.stream().filter(a -> a.getId().equals(amount)).findFirst();
                          ^
  符号:   变量 accounts
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:94: 错误: 找不到符号
        for (Account account : getAccounts()) {
                               ^
  符号:   方法 getAccounts()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:94: 错误: 找不到符号
        for (Account account : getAccounts()) {
             ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:104: 错误: 找不到符号
        for (Account account : getAccounts()) {
                               ^
  符号:   方法 getAccounts()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:104: 错误: 找不到符号
        for (Account account : getAccounts()) {
             ^
  符号:   类 Account
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:106: 错误: 找不到符号
                sum += ((InvestmentAccount) account).getValue();
                                                    ^
  符号:   方法 getValue()
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:119: 错误: 找不到符号
        setBalance(getBalance() - totalCost);
        ^
  符号:   方法 setBalance(double)
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:16: 错误: 此处不允许使用显式构造器调用
        this(transactions) = new ArrayList<>();
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:178: 错误: 找不到符号
        this.balance = 0;
            ^
  符号: 变量 balance
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:182: 错误: 找不到符号
        this.balance += amount;
            ^
  符号: 变量 balance
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:186: 错误: 找不到符号
        return balance;
               ^
  符号:   变量 balance
  位置: 类 SavingsAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:190: 错误: 找不到符号
        this.balance = balance;
            ^
  符号: 变量 balance
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:196: 错误: 找不到符号
        this.ticker = ticker;
            ^
  符号: 变量 ticker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:197: 错误: 找不到符号
        this.name = name;
            ^
  符号: 变量 name
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:198: 错误: 找不到符号
        this.initialInvestment = initialInvestment;
            ^
  符号: 变量 initialInvestment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:199: 错误: 找不到符号
        this.balance = initialInvestment;
            ^
  符号: 变量 balance
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:203: 错误: 找不到符号
        this.transactions.add(transaction);
            ^
  符号: 变量 transactions
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:207: 错误: 找不到符号
        return balance;
               ^
  符号:   变量 balance
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:211: 错误: 找不到符号
        return transactions;
               ^
  符号:   变量 transactions
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:217: 错误: 找不到符号
        setBalance(getBalance() - (quantity * price * 1.1));
        ^
  符号:   方法 setBalance(double)
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:218: 错误: 找不到符号
        balance += cost;
        ^
  符号:   变量 balance
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:219: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:225: 错误: 找不到符号
        setBalance(getBalance() + (quantity * price * 1.1));
        ^
  符号:   方法 setBalance(double)
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:152: 错误: 不兼容的类型: Date无法转换为String
        this.date = new java.util.Date();
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:239: 错误: 无法将枚举 AccountType中的构造器 AccountType应用到给定类型;
    Savings("Savings"),
           ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:240: 错误: 无法将枚举 AccountType中的构造器 AccountType应用到给定类型;
    Investment("Investment")
              ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:244: 错误: 无法将枚举 TransactionType中的构造器 TransactionType应用到给定类型;
    Buy("Buy"),
       ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample9\src\FJC.java:245: 错误: 无法将枚举 TransactionType中的构造器 TransactionType应用到给定类型;
    Sell("Sell")
        ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
53 个错误
=== END COMPILE LOG ===*/
表长度不同
53 个错误
=== END COMPILE LOG ===*/
