import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bank customer.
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
     * Adds a savings account to the customer's account list.
     * @param ID The unique ID of the savings account.
     * @return True if the account was successfully added, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        if (findAccountByID(ID) == null) {
            SavingAccount account = new SavingAccount(ID);
            accounts.add(account);
            return true;
        }
        return false;
    }

    /**
     * Adds an investment account to the customer's account list.
     * @param ID The unique ID of the investment account.
     * @return True if the account was successfully added, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        if (findAccountByID(ID) == null) {
            InvestmentAccount account = new InvestmentAccount(ID);
            accounts.add(account);
            return true;
        }
        return false;
    }

    /**
     * Removes a savings account from the customer's account list.
     * @param ID The unique ID of the savings account.
     * @return True if the account was successfully removed, false otherwise.
     */
    public boolean removeSavingAccount(String ID) {
        Account account = findAccountByID(ID);
        if (account instanceof SavingAccount && account.getBalance() == 0) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    /**
     * Removes an investment account from the customer's account list.
     * @param ID The unique ID of the investment account.
     * @return True if the account was successfully removed, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        Account account = findAccountByID(ID);
        if (account instanceof InvestmentAccount && account.getBalance() == 0 && ((InvestmentAccount) account).getTransactions().isEmpty()) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    private Account findAccountByID(String ID) {
        for (Account account : accounts) {
            if (account.getId().equals(ID)) {
                return account;
            }
        }
        return null;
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
 * Abstract base class for bank accounts.
 */
abstract class Account {
    private String id;
    private double balance;

    public Account(String id) {
        this.id = id;
        this.balance = 0.0;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
     * @throws IllegalArgumentException If the amount is negative or exceeds the maximum deposit limit.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        this.balance += amount;
        return true;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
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

    /**
     * Calculates the daily interest and updates the balance.
     * @return The calculated daily interest.
     */
    public double calculateDailyInterest() {
        double dailyInterest = Math.round((getBalance() * interestRate / 360) * 100.0) / 100.0;
        setBalance(getBalance() + dailyInterest);
        return dailyInterest;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}

/**
 * Represents an investment account with stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double totalCost = cost + commission;

        if (totalCost > getBalance()) {
            return false;
        }

        setBalance(getBalance() - totalCost);
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
        transactions.add(transaction);
        return true;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value, including the balance and stock values.
     */
    public double calculateValue() {
        double stockValue = 0.0;
        for (StockTransaction transaction : transactions) {
            stockValue += transaction.getQuantity() * (transaction.getPrice() * 1.1);
        }
        return Math.round((getBalance() + stockValue) * 100.0) / 100.0;
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<StockTransaction> transactions) {
        this.transactions = transactions;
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
/*=== COMPILE LOG ===
2025-07-02 15:34:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
