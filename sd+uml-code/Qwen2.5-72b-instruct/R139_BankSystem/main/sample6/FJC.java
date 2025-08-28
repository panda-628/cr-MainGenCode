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
     * @param ID The unique ID of the savings account.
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
     * @param ID The unique ID of the investment account.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        for (Account account : accounts) {
            if (account.getId().equals(ID) && account instanceof InvestmentAccount) {
                InvestmentAccount invAccount = (InvestmentAccount) account;
                if (invAccount.getBalance() == 0 && invAccount.getTransactions().isEmpty()) {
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
 * Abstract base class for all account types.
 */
abstract class Account {
    private String id;
    private double balance;

    public Account(String id) {
        this.id = id;
        this.balance = 0;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
     * @throws IllegalArgumentException If the amount is invalid.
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
 * Represents an investment account for buying stocks.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The symbol of the stock to buy.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return True if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;

        if (getBalance() < totalCost) {
            return false;
        }

        setBalance(getBalance() - totalCost);
        addTransaction(quantity, price, commission, stockSymbol);
        return true;
    }

    /**
     * Adds a stock transaction to the account.
     * @param quantity The number of stocks bought.
     * @param price The price per stock.
     * @param commission The commission charged.
     * @param stockSymbol The symbol of the stock.
     */
    private void addTransaction(int quantity, double price, double commission, String stockSymbol) {
        StockTransaction transaction = new StockTransaction();
        transaction.setStock(stockSymbol);
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transaction.setCommission(commission);
        transactions.add(transaction);
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the account, including balance and stock value.
     */
    public double calculateValue() {
        double stockValue = 0;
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
/*=== COMPILE LOG ===
2025-07-02 15:34:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
