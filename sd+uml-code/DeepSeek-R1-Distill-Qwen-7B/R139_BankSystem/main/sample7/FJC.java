package bank_system;

// Customer class manages customer data and accounts
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    // Getters and Setters
    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<Account> getAccounts() { return accounts; }
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }

    // Add and remove accounts
    public boolean addSavingAccount(String id) {
        if (accounts == null) {
            return false;
        }
        Account savingAccount = new SavingAccount();
        savingAccount.setId(id);
        savingAccount.setInterestRate(0.0); // Default interest rate for new accounts
        accounts.add(savingAccount);
        return true;
    }

    public boolean addInvestmentAccount(String id) {
        if (accounts == null) {
            return false;
        }
        Account investmentAccount = new InvestmentAccount();
        investmentAccount.setId(id);
        accounts.add(investmentAccount);
        return true;
    }

    public boolean removeSavingAccount(String id) {
        if (accounts == null || accounts.size() == 0) {
            return false;
        }
        for (Account acc : accounts) {
            if (acc.getId().equals(id)) {
                accounts.remove(acc);
                return true;
            }
        }
        return false;
    }

    public boolean removeInvestmentAccount(String id) {
        if (accounts == null || accounts.size() == 0) {
            return false;
        }
        for (Account acc : accounts) {
            if (acc.getId().equals(id)) {
                accounts.remove(acc);
                return true;
            }
        }
        return false;
    }
}

// Abstract Account class serves as base for saving and investment accounts
public abstract class Account extends Object {
    private String id;
    private double balance;

    // Getters and Setters
    public String getId() { return id; }
    public double getBalance() { return balance; }
    public Object getType() { return null; } // abstract method
    public void setType(Object type) { } // abstract method

    // Deposit method for adding money to the account
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1_000_000) {
            return false;
        }
        balance += amount;
        return true;
    }
}

// SavingAccount class inherits from Account and adds interest calculations
 class SavingAccount extends Account {
    private double interestRate;

    // Getters and Setters
    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    // Calculate daily interest
    public double calculateDailyInterest() {
        if (balance <= 0) {
            return 0.0;
        }
        return Math.round(balance * interestRate / 360 * 100) / 100.0;
    }
}

// InvestmentAccount class manages investments and transactions
 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    // Getters and Setters
    public List<StockTransaction> getTransactions() { return transactions; }
    public void addTransaction(StockTransaction transaction) {
        transactions.add(transaction);
    }

    // Buy stocks method
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        if (balance <= 0) {
            return false;
        }

        double commission = 0.1 * quantity * price;
        double totalCost = quantity * price + commission;

        if (balance >= totalCost) {
            balance -= totalCost;
            StockTransaction transaction = new StockTransaction();
            transaction.setStock(stockSymbol);
            transaction.setQuantity(quantity);
            transaction.setPrice(price);
            transaction.setCommission(commission);
            addTransaction(transaction);
            return true;
        } else {
            return false;
        }
    }

    // Calculate investment value including stocks and balance
    public double calculateValue() {
        double totalStockValue = 0.0;
        for (StockTransaction transaction : transactions) {
            totalStockValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return Math.round((balance + totalStockValue) * 100) / 100.0;
    }
}

// StockTransaction class holds each individual stock transaction
 class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    // Getters and Setters
    public String getStock() { return stock; }
    public void setStock(String stock) { this.stock = stock; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public int getQuantity() { return quantity; }
    public void setPrice(double price) { this.price = price; }
    public void setCommission(double commission) { this.commission = commission; }
    public void setBalance(double balance) { this.balance = balance; }

    // Example method for demonstration
    public String toString() {
        return String.format("Stock: %s, Quantity: %d, Price: %.2f, Commission: %.2f", stock, quantity, price, commission);
    }
}

// Example usage
 class Program {
    public static void main(String[] args) {
        Customer customer = new Customer();
        customer.setName("John Doe");
        customer.setAddress("123 Main St");
        Customer customer2 = new Customer();
        customer2.setName("Jane Smith");
        customer2.setAddress("456 Oak Ave");

        // Add accounts
        customer.addSavingAccount("12345");
        customer.addInvestmentAccount("67890");
        customer2.addSavingAccount("11111");
        customer2.addInvestmentAccount("22222");

        // Example transaction
        InvestmentAccount investment = customer.getAccounts().stream()
                .filter(acc -> acc.getId().equals("67890"))
                .findFirst()
                .orElse(null);
        investment.buyStock("AAPL", 100, 50.0);

        // Calculate value
        double value = investment.calculateValue();
        System.out.println("Investment value: " + value);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:10:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:67: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account extends Object {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:7: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:12: 错误: 找不到符号
    public List<Account> getAccounts() { return accounts; }
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:15: 错误: 找不到符号
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }
                            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:106: 错误: 找不到符号
    private List<StockTransaction> transactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:109: 错误: 找不到符号
    public List<StockTransaction> getTransactions() { return transactions; }
           ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:23: 错误: 找不到符号
        savingAccount.setId(id);
                     ^
  符号:   方法 setId(String)
  位置: 类型为Account的变量 savingAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:24: 错误: 找不到符号
        savingAccount.setInterestRate(0.0); // Default interest rate for new accounts
                     ^
  符号:   方法 setInterestRate(double)
  位置: 类型为Account的变量 savingAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:34: 错误: 找不到符号
        investmentAccount.setId(id);
                         ^
  符号:   方法 setId(String)
  位置: 类型为Account的变量 investmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:97: 错误: balance 在 Account 中是 private 访问控制
        if (balance <= 0) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:100: 错误: balance 在 Account 中是 private 访问控制
        return Math.round(balance * interestRate / 360 * 100) / 100.0;
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:116: 错误: balance 在 Account 中是 private 访问控制
        if (balance <= 0) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:123: 错误: balance 在 Account 中是 private 访问控制
        if (balance >= totalCost) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:124: 错误: balance 在 Account 中是 private 访问控制
            balance -= totalCost;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:141: 错误: 找不到符号
            totalStockValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
                                                                      ^
  符号:   方法 getPrice()
  位置: 类型为StockTransaction的变量 transaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:143: 错误: balance 在 Account 中是 private 访问控制
        return Math.round((balance + totalStockValue) * 100) / 100.0;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample7\src\FJC.java:161: 错误: 找不到符号
    public void setBalance(double balance) { this.balance = balance; }
                                                 ^
  符号: 变量 balance
17 个错误
=== END COMPILE LOG ===*/
