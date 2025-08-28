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
     * Adds a savings account to the customer's accounts.
     * @param id The unique ID of the account.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        SavingAccount account = new SavingAccount(id);
        return accounts.add(account);
    }

    /**
     * Adds an investment account to the customer's accounts.
     * @param id The unique ID of the account.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        InvestmentAccount account = new InvestmentAccount(id);
        return accounts.add(account);
    }

    /**
     * Removes an investment account from the customer's accounts.
     * @param id The ID of the account to remove.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        return accounts.removeIf(account -> account.getId().equals(id) && account.getType() == AccountType.INVESTMENT);
    }

    /**
     * Removes a savings account from the customer's accounts.
     * @param id The ID of the account to remove.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        return accounts.removeIf(account -> account.getId().equals(id) && account.getType() == AccountType.SAVINGS);
    }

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
}

abstract class Account {
    protected String id;
    protected double balance;
    protected AccountType type;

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

    public AccountType getType() {
        return type;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        this.balance += amount;
        return true;
    }
}

enum AccountType {
    SAVINGS,
    INVESTMENT
}

class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
        this.type = AccountType.SAVINGS;
        this.interestRate = 0.0;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates the daily interest and adds it to the balance.
     * @return The calculated daily interest.
     */
    public double calculateDailyInterest() {
        double interest = this.balance * interestRate / 360;
        this.balance += interest;
        return interest;
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.type = AccountType.INVESTMENT;
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The symbol of the stock.
     * @param quantity The number of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.1;
        double total = totalCost + commission;

        if (this.balance < total) {
            return false;
        }

        this.balance -= total;

        StockTransaction transaction = new StockTransaction();
        transaction.setStock(stockSymbol);
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transaction.setCommission(commission);

        this.transactions.add(transaction);
        return true;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value including balance and stock value.
     */
    public double calculateValue() {
        double totalValue = this.balance;
        for (StockTransaction transaction : transactions) {
            double currentValue = transaction.getQuantity() * (transaction.getPrice() * 1.1);
            totalValue += currentValue;
        }
        return Math.round(totalValue * 100) / 100.0;
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    private void addTransaction(StockTransaction transaction) {
        this.transactions.add(transaction);
    }
}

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
2025-06-28 16:54:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
