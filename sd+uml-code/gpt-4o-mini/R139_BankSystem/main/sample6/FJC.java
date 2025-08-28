import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the bank system with multiple accounts.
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
        SavingAccount account = new SavingAccount(ID);
        accounts.add(account);
        return true;
    }

    /**
     * Adds an investment account for the customer.
     * @param ID The unique ID of the investment account.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        InvestmentAccount account = new InvestmentAccount(ID);
        accounts.add(account);
        return true;
    }

    /**
     * Removes a savings account by ID if it has no balance or transactions.
     * @param ID The unique ID of the savings account to remove.
     * @return true if the account was removed successfully, false otherwise.
     */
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

    /**
     * Removes an investment account by ID if it has no balance or transactions.
     * @param ID The unique ID of the investment account to remove.
     * @return true if the account was removed successfully, false otherwise.
     */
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
}

/**
 * Abstract class representing a generic bank account.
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

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit. Must be positive and <= $1,000,000.
     * @return true if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }
}

/**
 * Represents a savings account with interest.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
        this.interestRate = 0.05; // Default interest rate
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculates and applies the daily interest to the balance.
     * @return The daily interest calculated.
     */
    public double calculateDailyInterest() {
        double dailyInterest = getBalance() * interestRate / 360;
        // Assuming we update the balance here
        deposit(dailyInterest);
        return dailyInterest;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }
}

/**
 * Represents an investment account where stocks can be bought.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param stockSymbol The ticker symbol of the stock.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return true if the stock was bought successfully, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.10; // 10% commission
        double totalAmount = totalCost + commission;

        if (getBalance() >= totalAmount) {
            addTransaction(quantity, price);
            deposit(-totalAmount); // Deduct total cost including commission
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of stocks including the balance. Returns 0 if there are no transactions.
     */
    public double calculateValue() {
        double totalValue = getBalance();
        if (transactions.isEmpty()) {
            return 0;
        }
        for (StockTransaction transaction : transactions) {
            double currentPrice = transaction.getPrice() * 1.1; // 10% increase in value
            totalValue += transaction.getQuantity() * currentPrice;
        }
        return totalValue;
    }

    /**
     * Adds a stock transaction to the account's record.
     * @param quantity The quantity of stocks bought.
     * @param price The price at which the stocks were bought.
     */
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
 * Represents a stock transaction record.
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
        this.commission = price * quantity * 0.10; // Commission is 10%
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
 * Enum to represent the types of accounts.
 */
enum AccountType {
    SAVINGS,
    INVESTMENT
}
/*=== COMPILE LOG ===
2025-06-30 14:01:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R139_BankSystem_sample6\src\FJC.java:200: 错误: 找不到符号
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price);
                                                            ^
  符号:   变量 stockSymbol
  位置: 类 InvestmentAccount
1 个错误
=== END COMPILE LOG ===*/
