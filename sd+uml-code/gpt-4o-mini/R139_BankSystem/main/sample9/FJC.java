import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer of the bank.
 */
class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    public boolean addSavingAccount(String ID, double interestRate) {
        SavingAccount account = new SavingAccount(ID, interestRate);
        accounts.add(account);
        return true;
    }

    public boolean addInvestmentAccount(String ID) {
        InvestmentAccount account = new InvestmentAccount(ID);
        accounts.add(account);
        return true;
    }

    public boolean removeInvestmentAccount(String ID) {
        return removeAccount(ID, InvestmentAccount.class);
    }

    public boolean removeSavingAccount(String ID) {
        return removeAccount(ID, SavingAccount.class);
    }

    private boolean removeAccount(String ID, Class<? extends Account> accountType) {
        for (Account account : accounts) {
            if (account.getId().equals(ID) && account.getBalance() == 0 && account.getType() == accountType) {
                accounts.remove(account);
                return true;
            }
        }
        return false;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}

/**
 * Abstract class representing a bank account.
 */
abstract class Account {
    private String id;
    private double balance;

    public Account(String id) {
        this.id = id;
        this.balance = 0.0;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public abstract AccountType getType();

    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        this.balance += amount;
        return true;
    }
}

/**
 * Class representing a savings account with interest.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id, double interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    public double calculateDailyInterest() {
        double dailyInterest = getBalance() * interestRate / 360;
        // Update balance with daily interest
        double newBalance = Math.round((getBalance() + dailyInterest) * 100.0) / 100.0;
        return newBalance;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }
}

/**
 * Class representing an investment account.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.10; // 10% commission
        if (getBalance() >= totalCost + commission) {
            this.balance -= (totalCost + commission);
            addTransaction(quantity, price, commission);
            return true;
        }
        return false;
    }

    public double calculateValue() {
        if (transactions.isEmpty()) {
            return 0;
        }
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            double currentPrice = transaction.getPrice() * 1.1; // 10% increase
            totalValue += transaction.getQuantity() * currentPrice;
        }
        return Math.round(totalValue * 100.0) / 100.0;
    }

    public void addTransaction(int quantity, double price, double commission) {
        transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }
}

/**
 * Class representing a stock transaction.
 */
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

/**
 * Enumeration for account types.
 */
enum AccountType {
    SAVINGS,
    INVESTMENT
}
/*=== COMPILE LOG ===
2025-06-30 14:01:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R139_BankSystem_sample9\src\FJC.java:40: 错误: 不可比较的类型: AccountType和Class<CAP#1>
            if (account.getId().equals(ID) && account.getBalance() == 0 && account.getType() == accountType) {
                                                                                             ^
  其中, CAP#1是新类型变量:
    CAP#1从? extends Account的捕获扩展Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R139_BankSystem_sample9\src\FJC.java:148: 错误: balance 在 Account 中是 private 访问控制
            this.balance -= (totalCost + commission);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R139_BankSystem_sample9\src\FJC.java:168: 错误: 找不到符号
        transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
                                              ^
  符号:   变量 stockSymbol
  位置: 类 InvestmentAccount
3 个错误
=== END COMPILE LOG ===*/
