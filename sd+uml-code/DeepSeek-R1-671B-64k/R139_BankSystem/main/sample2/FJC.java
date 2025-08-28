import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

enum AccountType {
    SAVING, INVESTMENT
}

abstract class Account {
    private String id;
    private double balance;

    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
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

    public abstract AccountType getType();

    /**
     * Deposits money into the account, updating the balance.
     * The amount must be positive and cannot exceed $1,000,000.
     * @param amount the amount to deposit
     * @return true if the deposit is successful, false if the amount is invalid
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        balance += amount;
        return true;
    }
}

class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates the daily interest for the saving account and updates the balance.
     * The daily interest is computed as (balance * interestRate) / 360, rounded to two decimal places.
     * This method is intended to be called once daily at 23:59:59.
     * @return the amount of interest added to the balance
     */
    public double calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100) / 100.0;
        setBalance(getBalance() + interest);
        return interest;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVING;
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id, double balance) {
        super(id, balance);
        this.transactions = new ArrayList<>();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys a stock with the specified symbol, quantity, and price, deducting the total cost and commission from the account balance.
     * The total cost includes the stock cost (quantity * price) plus a 10% commission.
     * The balance must be sufficient to cover the total cost.
     * @param stockSymbol the symbol of the stock to buy
     * @param quantity the number of shares to buy
     * @param price the price per share
     * @return true if the transaction is successful, false if insufficient balance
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
     * Calculates the total value of the investment account, including the balance and stock holdings.
     * Each stock's value is 1.1 times its purchase price. Returns 0 if there are no stock transactions.
     * @return the total value rounded to two decimal places
     */
    public double calculateValue() {
        if (transactions.isEmpty()) {
            return 0.0;
        }
        double stockValue = 0.0;
        for (StockTransaction t : transactions) {
            stockValue += t.getQuantity() * (t.getPrice() * 1.1);
        }
        double total = getBalance() + stockValue;
        total = Math.round(total * 100) / 100.0;
        return total;
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }
}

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

class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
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

    /**
     * Adds a new saving account with the specified ID and interest rate to the customer's accounts.
     * The account ID must be unique across all accounts of the customer.
     * @param id the unique ID for the new saving account
     * @param interestRate the interest rate for the saving account
     * @return true if the account is added successfully, false if the ID is already in use
     */
    public boolean addSavingAccount(String id, double interestRate) {
        for (Account acc : accounts) {
            if (acc.getId().equals(id)) {
                return false;
            }
        }
        accounts.add(new SavingAccount(id, 0.0, interestRate));
        return true;
    }

    /**
     * Adds a new investment account with the specified ID to the customer's accounts.
     * The account ID must be unique across all accounts of the customer.
     * @param id the unique ID for the new investment account
     * @return true if the account is added successfully, false if the ID is already in use
     */
    public boolean addInvestmentAccount(String id) {
        for (Account acc : accounts) {
            if (acc.getId().equals(id)) {
                return false;
            }
        }
        accounts.add(new InvestmentAccount(id, 0.0));
        return true;
    }

    /**
     * Removes the saving account with the specified ID if its balance is zero.
     * @param id the ID of the saving account to remove
     * @return true if the account is removed successfully, false otherwise
     */
    public boolean removeSavingAccount(String id) {
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account acc = iterator.next();
            if (acc instanceof SavingAccount && acc.getId().equals(id)) {
                if (acc.getBalance() == 0) {
                    iterator.remove();
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    /**
     * Removes the investment account with the specified ID if its balance is zero and there are no stock transactions.
     * @param id the ID of the investment account to remove
     * @return true if the account is removed successfully, false otherwise
     */
    public boolean removeInvestmentAccount(String id) {
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account acc = iterator.next();
            if (acc instanceof InvestmentAccount && acc.getId().equals(id)) {
                InvestmentAccount ia = (InvestmentAccount) acc;
                if (ia.getBalance() == 0 && ia.getTransactions().isEmpty()) {
                    iterator.remove();
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:02:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
