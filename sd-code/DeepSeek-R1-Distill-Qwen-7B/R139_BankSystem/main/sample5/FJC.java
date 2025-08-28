import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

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

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public boolean removeAccount(String id) {
        Account account = accounts.stream().filter(a -> a.getId().equals(id)).findFirst();
        if (account == null) {
            return false;
        }

        if (account.getType() == "savings") {
            if (account.getBalance() == 0 && account.getTransactions().isEmpty()) {
                accounts.remove(account);
                return true;
            }
        } else {
            if (account.getBalance() == 0 && account.getTransactions().isEmpty()) {
                accounts.remove(account);
                return true;
            }
        }

        return false;
    }

    public boolean deposit(int amount) {
        Account savings = getSavingsAccount();
        if (savings != null && amount > 0 && amount <= 1000000) {
            savings.setBalance(savings.getBalance() + amount);
            return true;
        }
        return false;
    }

    public boolean buyStocks(int shares, String ticker, double price) {
        double commission = 0.1 * (shares * price);
        double totalCost = shares * price + commission;

        Account investment = getInvestmentAccount();
        if (investment != null && investment.getBalance() >= totalCost) {
            investment.setBalance(investment.getBalance() - totalCost);
            investment.addTransaction(shares, ticker, price, new java.util.Date());
            return true;
        }
        return false;
    }

    public double calculateInvestmentValue() {
        double total = 0;

        Account savings = getSavingsAccount();
        if (savings != null) {
            total += savings.getBalance();
        }

        Account investment = getInvestmentAccount();
        if (investment != null) {
            for (Transaction t : investment.getTransactions()) {
                total += t.getShares() * t.getTickerPrice() * 1.1;
            }
        }

        return Math.round(total * 100) / 100.0;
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
}

 class Account {
    private String id;
    private String type;
    private double balance;
    private double interestRate;
    private List<Transaction> transactions;

public Account() {
        this.transactions = new ArrayList<>();
    }
    public Account(String id, String type, double balance, double interestRate) {
        this.id = id;
        this.type = type;
        this.balance = balance;
        this.interestRate = interestRate;
        this.transactions = new ArrayList<>();
    }

    public void addTransaction(int shares, String ticker, double price, java.util.Date date) {
        transactions.add(new Transaction(shares, ticker, price, date));
    }

    public void setBalance(double newBalance) {
        this.balance = newBalance;
    }

    public double getBalance() {
        return balance;
    }

    public String getType() {
        return type;
    }

    public void addInterest() {
        if (type.equals("savings")) {
            double interest = balance * interestRate / 360;
            balance += interest;
        }
    }

    @Override
    public java.util.List<Account> getTransactions() {
        return transactions;
    }

    @Override
    public boolean equals(String other) {
        if (this == other) return true;
        if (other == null) return false;
        Account otherAccount = (Account) other;
        if (id != otherAccount.getId()) return false;
        if (type != otherAccount.getType()) return false;
        if (balance != otherAccount.getBalance()) return false;
        if (transactions.size() != otherAccount.getTransactions().size()) return false;
        for (int i = 0; i < transactions.size(); i++) {
            Transaction thisTrans = transactions.get(i);
            Transaction otherTrans = otherAccount.getTransactions().get(i);
            if (!thisTrans.equals(otherTrans)) return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return String.format(
            "Account ID: %s, Type: %s, Balance: %.2f", id, type, balance);
    }
}

 class Transaction {
    private int shares;
    private String ticker;
    private double price;
    private java.util.Date date;

public Transaction() {
    }
    public Transaction(int shares, String ticker, double price, java.util.Date date) {
        this.shares = shares;
        this.ticker = ticker;
        this.price = price;
        this.date = date;
    }

    @Override
    public String toString() {
        return String.format(
            "Transaction: %d shares of %s at %.2f, Date: %s", shares, ticker, price, date);
    }

    public double getShares() {
        return shares;
    }

    public String getTicker() {
        return ticker;
    }

    public double getPrice() {
        return price;
    }

    public java.util.Date getDate() {
        return date;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:39:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:22: 错误: 找不到符号
        Account account = accounts.stream().filter(a -> a.getId().equals(id)).findFirst();
                                                         ^
  符号:   方法 getId()
  位置: 类型为Account的变量 a
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:22: 错误: 不兼容的类型: Optional<Account>无法转换为Account
        Account account = accounts.stream().filter(a -> a.getId().equals(id)).findFirst();
                                                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:43: 错误: 找不到符号
        Account savings = getSavingsAccount();
                          ^
  符号:   方法 getSavingsAccount()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:55: 错误: 找不到符号
        Account investment = getInvestmentAccount();
                             ^
  符号:   方法 getInvestmentAccount()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:67: 错误: 找不到符号
        Account savings = getSavingsAccount();
                          ^
  符号:   方法 getSavingsAccount()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:72: 错误: 找不到符号
        Account investment = getInvestmentAccount();
                             ^
  符号:   方法 getInvestmentAccount()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:74: 错误: 不兼容的类型: Account无法转换为Transaction
            for (Transaction t : investment.getTransactions()) {
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:75: 错误: 找不到符号
                total += t.getShares() * t.getTickerPrice() * 1.1;
                                          ^
  符号:   方法 getTickerPrice()
  位置: 类型为Transaction的变量 t
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:133: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:135: 错误: 不兼容的类型: List<Transaction>无法转换为List<Account>
        return transactions;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:138: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:140: 错误: 不可比较的类型: Account和String
        if (this == other) return true;
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:142: 错误: 不兼容的类型: String无法转换为Account
        Account otherAccount = (Account) other;
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:143: 错误: 找不到符号
        if (id != otherAccount.getId()) return false;
                              ^
  符号:   方法 getId()
  位置: 类型为Account的变量 otherAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample5\src\FJC.java:149: 错误: 不兼容的类型: Account无法转换为Transaction
            Transaction otherTrans = otherAccount.getTransactions().get(i);
                                                                       ^
15 个错误
=== END COMPILE LOG ===*/
