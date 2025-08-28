import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer of the bank with a name, address, and a list of accounts.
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

    /**
     * Adds a savings account for the customer.
     * @param ID The unique ID of the savings account.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        SavingAccount newAccount = new SavingAccount(ID);
        accounts.add(newAccount);
        return true;
    }

    /**
     * Adds an investment account for the customer.
     * @param ID The unique ID of the investment account.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        InvestmentAccount newAccount = new InvestmentAccount(ID);
        accounts.add(newAccount);
        return true;
    }

    /**
     * Removes an investment account by ID.
     * @param ID The unique ID of the investment account to be removed.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        for (Account account : accounts) {
            if (account instanceof InvestmentAccount && account.getId().equals(ID)) {
                if (account.getBalance() == 0 && ((InvestmentAccount) account).getTransactions().isEmpty()) {
                    accounts.remove(account);
                    return true;
                }
                break;
            }
        }
        return false;
    }

    /**
     * Removes a savings account by ID.
     * @param ID The unique ID of the savings account to be removed.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeSavingAccount(String ID) {
        for (Account account : accounts) {
            if (account instanceof SavingAccount && account.getId().equals(ID)) {
                if (account.getBalance() == 0) {
                    accounts.remove(account);
                    return true;
                }
                break;
            }
        }
        return false;
    }
}

/**
 * Abstract class representing a general account in the bank.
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
 * Represents a savings account with an interest rate.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
        this.interestRate = 0.01; // default interest rate
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculates and returns the daily interest, updating the balance accordingly.
     * @return The calculated daily interest.
     */
    public double calculateDailyInterest() {
        double dailyInterest = getBalance() * interestRate / 360;
        setBalance(getBalance() + Math.round(dailyInterest * 100.0) / 100.0); // keep two decimal places
        return dailyInterest;
    }

    protected void setBalance(double balance) {
        // Method to update balance directly
        super.balance = balance;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }
}

/**
 * Represents an investment account that allows buying stocks.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param stockSymbol The symbol of the stock to buy.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return true if the purchase was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.10; // 10% commission

        if (getBalance() >= totalCost + commission) {
            addTransaction(quantity, price);
            deposit(-(totalCost + commission)); // deduct total cost and commission
            return true;
        }
        return false;
    }

    /**
     * Adds a stock transaction to the investment account.
     * @param quantity The quantity of the stock purchased.
     * @param price The price at which the stock was purchased.
     */
    public void addTransaction(int quantity, double price) {
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, price * quantity * 0.10);
        transactions.add(transaction);
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value including the balance and the value of stocks.
     */
    public double calculateValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * transaction.getPrice() * 1.1; // 1.1 times the purchase price
        }
        return Math.round(totalValue * 100.0) / 100.0; // keep two decimal places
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
 * Represents a stock transaction details.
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
 * Enum for account types.
 */
enum AccountType {
    SAVINGS,
    INVESTMENT;
}
/*=== COMPILE LOG ===
2025-06-30 14:01:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R139_BankSystem_sample5\src\FJC.java:139: 错误: balance 在 Account 中是 private 访问控制
        super.balance = balance;
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R139_BankSystem_sample5\src\FJC.java:184: 错误: 找不到符号
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, price * quantity * 0.10);
                                                            ^
  符号:   变量 stockSymbol
  位置: 类 InvestmentAccount
2 个错误
=== END COMPILE LOG ===*/
