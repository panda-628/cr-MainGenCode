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
     * Adds a savings account to the customer's account list.
     * @param ID The unique ID of the savings account.
     * @return true if the account is added successfully, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        SavingAccount newAccount = new SavingAccount(ID);
        accounts.add(newAccount);
        return true;
    }

    /**
     * Adds an investment account to the customer's account list.
     * @param ID The unique ID of the investment account.
     * @return true if the account is added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        InvestmentAccount newAccount = new InvestmentAccount(ID);
        accounts.add(newAccount);
        return true;
    }

    /**
     * Removes an investment account if it has no balance or transactions.
     * @param ID The unique ID of the investment account.
     * @return true if the account is removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        InvestmentAccount accountToRemove = null;
        for (Account account : accounts) {
            if (account instanceof InvestmentAccount && account.getId().equals(ID)) {
                accountToRemove = (InvestmentAccount) account;
                break;
            }
        }
        if (accountToRemove != null && accountToRemove.getBalance() == 0 && accountToRemove.getTransactions().isEmpty()) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }

    /**
     * Removes a savings account if it has no balance.
     * @param ID The unique ID of the savings account.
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
}

/**
 * Abstract class representing a bank account.
 */
abstract class Account {
    private String id;
    private double balance;

    public Account(String id) {
        this.id = id;
        this.balance = 0;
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

    public abstract String getType();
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
     * Calculates the daily interest and updates the balance.
     * @return The calculated daily interest.
     */
    public double calculateDailyInterest() {
        double dailyInterest = getBalance() * interestRate / 360;
        dailyInterest = Math.round(dailyInterest * 100.0) / 100.0; // Keep two decimal places
        deposit(dailyInterest); // Update balance with daily interest
        return dailyInterest;
    }

    @Override
    public String getType() {
        return "Saving";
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
     * @param price The purchase price of the stock.
     * @return true if the stock is bought successfully, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.10; // 10% commission
        double totalExpense = totalCost + commission;

        if (getBalance() >= totalExpense) {
            deposit(-totalExpense); // Deduct total expense from balance
            addTransaction(stockSymbol, quantity, price);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the investment account, including stocks.
     */
    public double calculateValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            double stockValue = transaction.getQuantity() * transaction.getPrice() * 1.1; // 10% increase
            totalValue += stockValue;
        }
        return Math.round(totalValue * 100.0) / 100.0; // Keep two decimal places
    }

    /**
     * Adds a stock transaction to the investment account.
     * @param stock The stock symbol.
     * @param quantity The quantity of stocks.
     * @param price The price of the stock.
     */
    public void addTransaction(String stock, int quantity, double price) {
        StockTransaction transaction = new StockTransaction(stock, quantity, price);
        transactions.add(transaction);
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    @Override
    public String getType() {
        return "Investment";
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
/*=== COMPILE LOG ===
2025-06-30 14:36:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
