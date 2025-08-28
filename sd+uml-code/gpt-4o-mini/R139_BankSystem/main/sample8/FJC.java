import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer of the bank with a name, address, and associated accounts.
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
     * @param ID The unique ID for the savings account.
     * @return true if the account is added successfully, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        SavingAccount account = new SavingAccount(ID);
        accounts.add(account);
        return true;
    }

    /**
     * Adds an investment account for the customer.
     * @param ID The unique ID for the investment account.
     * @return true if the account is added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        InvestmentAccount account = new InvestmentAccount(ID);
        accounts.add(account);
        return true;
    }

    /**
     * Removes an investment account by its ID if it has no balance or transactions.
     * @param ID The unique ID of the investment account to remove.
     * @return true if the account is removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        for (Account account : accounts) {
            if (account instanceof InvestmentAccount && account.getId().equals(ID)) {
                InvestmentAccount investmentAccount = (InvestmentAccount) account;
                if (investmentAccount.getBalance() == 0 && investmentAccount.getTransactions().isEmpty()) {
                    accounts.remove(account);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Removes a savings account by its ID if it has no balance.
     * @param ID The unique ID of the savings account to remove.
     * @return true if the account is removed successfully, false otherwise.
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

    // Getters and Setters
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

    /**
     * Deposits a specified amount into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     */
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
        this.interestRate = 0.02; // Example interest rate
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculates and applies daily interest to the balance.
     * @return The amount of daily interest added to the balance.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (getBalance() * interestRate) / 360;
        deposit(dailyInterest); // Adding interest to balance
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
     * Buys stocks and updates the investment account balance.
     * @param stockSymbol The symbol of the stock to buy.
     * @param quantity The number of stocks to buy.
     * @param price The purchase price per stock.
     * @return true if the stock was bought successfully, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.10; // 10% commission
        double totalCost = stockCost + commission;

        if (getBalance() >= totalCost) {
            deposit(-totalCost); // Deducting total cost from balance
            addTransaction(quantity, price);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value, including the account balance and stocks, or 0 if no transactions exist.
     */
    public double calculateValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * transaction.getPrice() * 1.1; // Value at 1.1 times purchase price
        }
        return totalValue == 0 ? 0 : Math.round(totalValue * 100.0) / 100.0; // Keeping two decimal places
    }

    /**
     * Adds a stock transaction to the account.
     * @param quantity The number of stocks bought.
     * @param price The purchase price per stock.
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

// Enum for Account Types
enum AccountType {
    SAVINGS, INVESTMENT
}
/*=== COMPILE LOG ===
2025-06-30 14:01:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R139_BankSystem_sample8\src\FJC.java:209: 错误: 找不到符号
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price);
                                                            ^
  符号:   变量 stockSymbol
  位置: 类 InvestmentAccount
1 个错误
=== END COMPILE LOG ===*/
