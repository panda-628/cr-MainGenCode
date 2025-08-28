import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the bank system.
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

    public boolean addSavingAccount(String id) {
        SavingAccount savingAccount = new SavingAccount(id);
        accounts.add(savingAccount);
        return true;
    }

    public boolean addInvestmentAccount(String id) {
        InvestmentAccount investmentAccount = new InvestmentAccount(id);
        accounts.add(investmentAccount);
        return true;
    }

    public boolean removeInvestmentAccount(String id) {
        for (Account account : accounts) {
            if (account instanceof InvestmentAccount && account.getId().equals(id)) {
                if (account.getBalance() == 0 && ((InvestmentAccount) account).getTransactions().isEmpty()) {
                    accounts.remove(account);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean removeSavingAccount(String id) {
        for (Account account : accounts) {
            if (account instanceof SavingAccount && account.getId().equals(id)) {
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

    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }

    public abstract AccountType getType();
}

/**
 * Represents a savings account in the bank system.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
        this.interestRate = 0.0; // Default interest rate
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculate the daily interest based on the balance and interest rate.
     * @return The daily interest amount rounded to two decimal places.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (getBalance() * interestRate) / 360;
        deposit(Math.round(dailyInterest * 100.0) / 100.0); // Update balance with interest
        return dailyInterest;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }
}

/**
 * Represents an investment account in the bank system.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buy stocks and update the investment account balance.
     * @param stockSymbol The symbol of the stock to buy.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction is successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1; // 10% commission
        if (getBalance() >= (stockCost + commission)) {
            addTransaction(quantity, price);
            deposit(-(stockCost + commission)); // Deduct cost and commission
            return true;
        }
        return false;
    }

    public double calculateValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * transaction.getPrice() * 1.1; // Current price is 1.1 times purchase price
        }
        return Math.round(totalValue * 100.0) / 100.0; // Round to two decimal places
    }

    public void addTransaction(int quantity, double price) {
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price);
        transactions.add(transaction);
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
 * Represents a stock transaction in the investment account.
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
        this.commission = price * quantity * 0.1; // 10% commission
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
 * Enum representing the type of account.
 */
enum AccountType {
    SAVINGS,
    INVESTMENT
}
/*=== COMPILE LOG ===
2025-06-30 14:01:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R139_BankSystem_sample4\src\FJC.java:159: 错误: 找不到符号
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price);
                                                            ^
  符号:   变量 stockSymbol
  位置: 类 InvestmentAccount
1 个错误
=== END COMPILE LOG ===*/
