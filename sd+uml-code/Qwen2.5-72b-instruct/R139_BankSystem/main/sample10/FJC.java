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

    /**
     * Adds a savings account to the customer's list of accounts.
     * @param ID The unique ID of the savings account.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        for (Account account : accounts) {
            if (account.getId().equals(ID)) {
                return false; // Account ID must be unique
            }
        }
        accounts.add(new SavingAccount(ID));
        return true;
    }

    /**
     * Adds an investment account to the customer's list of accounts.
     * @param ID The unique ID of the investment account.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        for (Account account : accounts) {
            if (account.getId().equals(ID)) {
                return false; // Account ID must be unique
            }
        }
        accounts.add(new InvestmentAccount(ID));
        return true;
    }

    /**
     * Removes a savings account if it has no balance or transactions.
     * @param ID The ID of the savings account to remove.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeSavingAccount(String ID) {
        for (Account account : accounts) {
            if (account.getId().equals(ID) && account.getBalance() == 0) {
                accounts.remove(account);
                return true;
            }
        }
        return false;
    }

    /**
     * Removes an investment account if it has no balance or transactions.
     * @param ID The ID of the investment account to remove.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        for (Account account : accounts) {
            if (account.getId().equals(ID) && account.getBalance() == 0 && 
                account instanceof InvestmentAccount && ((InvestmentAccount) account).getTransactions().isEmpty()) {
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

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }
}

/**
 * Abstract base class for all types of accounts.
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

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            this.balance += amount;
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
        this.interestRate = 0.0;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates the daily interest for the savings account.
     * @return The daily interest rounded to two decimal places.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (getBalance() * interestRate) / 360;
        return Math.round(dailyInterest * 100.0) / 100.0;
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

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;

        if (getBalance() >= totalCost) {
            setBalance(getBalance() - totalCost);
            addTransaction(quantity, price);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value rounded to two decimal places.
     */
    public double calculateValue() {
        double stockValue = 0.0;
        for (StockTransaction transaction : transactions) {
            stockValue += transaction.getQuantity() * (transaction.getPrice() * 1.1);
        }
        return Math.round((getBalance() + stockValue) * 100.0) / 100.0;
    }

    /**
     * Adds a stock transaction to the account.
     * @param quantity The number of stocks bought.
     * @param price The price per stock.
     */
    public void addTransaction(int quantity, double price) {
        StockTransaction transaction = new StockTransaction();
        transaction.setStock("STOCK");
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transaction.setCommission(quantity * price * 0.1);
        transactions.add(transaction);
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
    SAVINGS, INVESTMENT
}
/*=== COMPILE LOG ===
2025-07-02 15:34:39
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R139_BankSystem_sample15\src\FJC.java:148: 错误: SavingAccount不是抽象的, 并且未覆盖Account中的抽象方法getType()
class SavingAccount extends Account {
^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R139_BankSystem_sample15\src\FJC.java:177: 错误: InvestmentAccount不是抽象的, 并且未覆盖Account中的抽象方法getType()
class InvestmentAccount extends Account {
^
2 个错误
=== END COMPILE LOG ===*/
