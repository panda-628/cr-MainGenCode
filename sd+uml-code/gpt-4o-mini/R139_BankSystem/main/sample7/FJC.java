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

    public boolean addSavingAccount(String ID) {
        SavingAccount account = new SavingAccount(ID);
        accounts.add(account);
        return true;
    }

    public boolean addInvestmentAccount(String ID) {
        InvestmentAccount account = new InvestmentAccount(ID);
        accounts.add(account);
        return true;
    }

    public boolean removeInvestmentAccount(String ID) {
        for (Account account : accounts) {
            if (account instanceof InvestmentAccount && account.getId().equals(ID)) {
                if (account.getBalance() == 0 && ((InvestmentAccount) account).getTransactions().isEmpty()) {
                    accounts.remove(account);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean removeSavingAccount(String ID) {
        for (Account account : accounts) {
            if (account instanceof SavingAccount && account.getId().equals(ID)) {
                if (account.getBalance() == 0) {
                    accounts.remove(account);
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Abstract class representing a bank account.
 */
abstract class Account {
    protected String id;
    protected double balance;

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
        if (amount > 0 && amount <= 1000000) {
            this.balance += amount;
            return true;
        }
        return false;
    }
}

/**
 * Represents a savings account with an interest rate.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
        this.interestRate = 0.0;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculates the daily interest for the savings account.
     * @return The amount of daily interest calculated.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (balance * interestRate) / 360;
        balance += Math.round(dailyInterest * 100.0) / 100.0; // Update balance
        return dailyInterest;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }
}

/**
 * Represents an investment account for buying stocks.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = 0.1 * totalCost;

        if (balance >= (totalCost + commission)) {
            balance -= (totalCost + commission);
            addTransaction(quantity, price);
            return true;
        }
        return false;
    }

    public double calculateValue() {
        double totalValue = balance;
        for (StockTransaction transaction : transactions) {
            double marketPrice = transaction.getPrice() * 1.1; // 10% increase
            totalValue += transaction.getQuantity() * marketPrice;
        }
        return Math.round(totalValue * 100.0) / 100.0; // Keep two decimal places
    }

    public void addTransaction(int quantity, double price) {
        transactions.add(new StockTransaction(stockSymbol, quantity, price));
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }
}

/**
 * Represents a stock transaction.
 */
class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    public StockTransaction(String stock, int quantity, double price) {
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
        this.commission = 0.1 * (quantity * price);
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
 * Enum representing account types.
 */
enum AccountType {
    SAVINGS,
    INVESTMENT
}
/*=== COMPILE LOG ===
2025-06-30 14:01:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R139_BankSystem_sample7\src\FJC.java:154: 错误: 找不到符号
        transactions.add(new StockTransaction(stockSymbol, quantity, price));
                                              ^
  符号:   变量 stockSymbol
  位置: 类 InvestmentAccount
1 个错误
=== END COMPILE LOG ===*/
