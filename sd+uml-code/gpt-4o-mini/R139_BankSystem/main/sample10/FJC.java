import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer of the bank with accounts.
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
     * @return true if the account is added successfully, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        SavingAccount newAccount = new SavingAccount(ID);
        accounts.add(newAccount);
        return true;
    }

    /**
     * Adds an investment account for the customer.
     * @param ID The unique ID of the investment account.
     * @return true if the account is added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        InvestmentAccount newAccount = new InvestmentAccount(ID);
        accounts.add(newAccount);
        return true;
    }

    /**
     * Removes an investment account by ID.
     * @param ID The unique ID of the investment account to be removed.
     * @return true if the account is removed, false otherwise.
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

    /**
     * Removes a savings account by ID.
     * @param ID The unique ID of the savings account to be removed.
     * @return true if the account is removed, false otherwise.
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
}

/**
 * Abstract base class for bank accounts.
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

    /**
     * Deposits the specified amount into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     * @throws IllegalArgumentException if the amount is not positive or exceeds the limit.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            throw new IllegalArgumentException("Deposit amount must be positive and cannot exceed $1,000,000.");
        }
        balance += amount;
        return true;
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
        this.interestRate = 0.0; // Default interest rate
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculates the daily interest and updates the balance.
     * @return The daily interest calculated.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (getBalance() * interestRate) / 360;
        // Assuming we update the balance at the end of the day
        deposit(dailyInterest);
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

    /**
     * Buys stocks and saves the transaction record.
     * @param stockSymbol The symbol of the stock to buy.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction is successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.10; // 10% commission
        double totalCostWithCommission = totalCost + commission;

        if (getBalance() >= totalCostWithCommission) {
            try {
                deposit(-totalCostWithCommission); // Deduct the total cost including commission
                addTransaction(quantity, price);
                return true;
            } catch (IllegalArgumentException e) {
                return false; // In case of deposit failure
            }
        }
        return false; // Insufficient balance
    }

    /**
     * Adds a stock transaction to the investment account.
     * @param quantity The quantity of stocks bought.
     * @param price The price per stock.
     */
    public void addTransaction(int quantity, double price) {
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price);
        transactions.add(transaction);
    }

    /**
     * Calculates the total value of the investment account including stocks.
     * @return The total value of the account including the balance and stocks.
     */
    public double calculateValue() {
        if (transactions.isEmpty()) {
            return 0.0;
        }
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * (transaction.getPrice() * 1.1); // Current price is 1.1 times the purchase price
        }
        return totalValue;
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
        this.commission = price * quantity * 0.10; // 10% commission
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
2025-06-30 14:01:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R139_BankSystem_sample10\src\FJC.java:189: 错误: 找不到符号
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price);
                                                            ^
  符号:   变量 stockSymbol
  位置: 类 InvestmentAccount
1 个错误
=== END COMPILE LOG ===*/
