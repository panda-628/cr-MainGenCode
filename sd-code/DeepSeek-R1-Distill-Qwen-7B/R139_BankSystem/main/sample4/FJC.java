package bankSystem;

import java.text.DecimalFormat;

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

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Account> getAccounts() { return accounts; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public boolean removeAccount(int accountId) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getId() == accountId) {
                accounts.remove(i);
                if (accounts.isEmpty()) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}

 class Account {
    private int id;
    private double balance;
    private String type;
    private List<Transaction> transactions;

public Account() {
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }
    public Account(int id, String type) {
        this.id = id;
        this.type = type;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public List<Transaction> getTransactions() { return transactions; }
    public void addTransaction(Transaction transaction) { this.transactions.add(transaction); }
}

 class Transaction {
    private int stockId;
    private int quantity;
    private double price;
    private String date;

public Transaction() {
        this.date = new java.util.Date().toString();
    }
    public Transaction(int stockId, int quantity, double price) {
        this.stockId = stockId;
        this.quantity = quantity;
        this.price = price;
        this.date = new java.util.Date().toString();
    }

    // Getters and Setters
    public int getStockId() { return stockId; }
    public void setStockId(int stockId) { this.stockId = stockId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

 class Customer {
    // Additional methods for Customer
public Customer() {
    }
    public void calculateInvestmentValue() {
        // Calculate total value of investments
        double totalStockValue = 0.0;
        for (Transaction t : getTransactions()) {
            double currentPrice = getPrice() * 1.1;
            totalStockValue += t.getQuantity() * currentPrice;
        }
        double totalInvestment = getBalance() + totalStockValue;
        setBalance(totalInvestment);
    }
}

 class Account {
    // Additional methods for Account
public Account() {
    }
    public void calculateDailyInterest() {
        double interest = balance * getInterestRate() / 360;
        if (interest > 0) {
            balance += interest;
            setBalance(balance);
        }
    }

    public double getInterestRate() {
        return 0.0; // Default interest rate
    }
}

 class Transaction {
public Transaction() {
    }
    public void setPrice(int price) {
        if (price < 0) {
            setPrice(0.0);
        }
    }
}

// Example helper method for formatting numbers
private static DecimalFormat df = new DecimalFormat("#0.00");
/*=== COMPILE LOG ===
2025-06-29 17:37:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample4\src\FJC.java:126: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
private static DecimalFormat df = new DecimalFormat("#0.00");
               ^
  （请使用 --enable-preview 以启用 隐式声明的类）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample4\src\FJC.java:1: 错误: 隐式声明的类不应有程序包声明
package bankSystem;
^
2 个错误
=== END COMPILE LOG ===*/
