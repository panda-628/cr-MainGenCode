class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    public boolean addAccount(Account account) {
        if (account != null) {
            this.accounts.add(account);
            return true;
        }
        return false;
    }

    public boolean removeAccount(String accountId) {
        return this.accounts.removeIf(account -> account.getId().equals(accountId));
    }
}

abstract class Account {
    private String id;
    private double balance;

    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            this.balance += amount;
            return true;
        }
        return false;
    }
}

class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    public double calculateDailyInterest() {
        double interest = super.getBalance() * interestRate / 360;
        interest = Math.round(interest * 100.0) / 100.0;
        super.deposit(interest);
        return interest;
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id, double balance) {
        super(id, balance);
        this.transactions = new ArrayList<>();
    }

    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.1;
        double requiredAmount = totalCost + commission;

        if (super.getBalance() >= requiredAmount) {
            super.deposit(-requiredAmount);
            StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
            this.transactions.add(transaction);
            return true;
        }
        return false;
    }

    public double calculateValue() {
        double balance = super.getBalance();
        double stockValue = this.transactions.stream().mapToDouble(transaction -> 
            transaction.getQuantity() * (transaction.getPrice() * 1.1)).sum();
        return Math.round((balance + stockValue) * 100.0) / 100.0;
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

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getCommission() {
        return commission;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:33:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample5\src\FJC.java:4: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample5\src\FJC.java:68: 错误: 找不到符号
    private List<StockTransaction> transactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample5\src\FJC.java:9: 错误: 找不到符号
        this.accounts = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample5\src\FJC.java:72: 错误: 找不到符号
        this.transactions = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 InvestmentAccount
4 个错误
=== END COMPILE LOG ===*/
