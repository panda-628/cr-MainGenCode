import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

enum AccountType {
    SAVINGS, INVESTMENT
}

abstract class Account {
    private String id;
    private double balance;

    /**
     * Retrieves the unique identifier of the account.
     * @return the account ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the account.
     * @param id the account ID to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the current balance of the account.
     * @return the account balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Sets the balance of the account.
     * @param balance the balance to set
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Gets the type of the account (SAVINGS or INVESTMENT).
     * @return the account type
     */
    public abstract AccountType getType();

    /**
     * Deposits the specified amount into the account.
     * The amount must be positive and not exceed the maximum single deposit limit of $1,000,000.
     * @param amount the amount to deposit
     * @return true if the deposit was successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1_000_000) {
            balance += amount;
            return true;
        }
        return false;
    }
}

class SavingAccount extends Account {
    private double interestRate;

    /**
     * Retrieves the interest rate of the savings account.
     * @return the interest rate
     */
    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Sets the interest rate of the savings account.
     * @param interestRate the interest rate to set
     */
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }

    /**
     * Calculates the daily interest for the savings account and updates the balance.
     * The daily interest is calculated as (balance * interestRate) / 360, rounded to two decimal places.
     * This method should be called once per day at 23:59:59.
     * @return the amount of daily interest added to the balance
     */
    public double calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100.0) / 100.0;
        setBalance(getBalance() + interest);
        return interest;
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions = new ArrayList<>();

    /**
     * Retrieves the list of stock transactions for the investment account.
     * @return the list of stock transactions
     */
    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Sets the list of stock transactions for the investment account.
     * @param transactions the list of transactions to set
     */
    public void setTransactions(List<StockTransaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }

    /**
     * Buys a stock by creating a transaction record. Checks if the account balance is sufficient to cover
     * the cost of the stocks and the 10% commission. If sufficient, deducts the total cost (including commission)
     * from the balance and records the transaction.
     * @param stockSymbol the ticker symbol of the stock
     * @param quantity the number of shares to buy
     * @param price the price per share at the time of purchase
     * @return true if the transaction was successful, false otherwise
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double total = cost + commission;

        if (getBalance() >= total) {
            setBalance(getBalance() - total);
            StockTransaction transaction = new StockTransaction();
            transaction.setStock(stockSymbol);
            transaction.setQuantity(quantity);
            transaction.setPrice(price);
            transaction.setCommission(commission);
            transactions.add(transaction);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account, which includes the current balance and the total
     * value of all stock transactions. Each stock's value is computed as quantity multiplied by 1.1 times the purchase price.
     * @return the total value of the account, rounded to two decimal places. Returns 0 if there are no transactions.
     */
    public double calculateValue() {
        double stockValue = transactions.stream()
                .mapToDouble(t -> t.getQuantity() * (t.getPrice() * 1.1))
                .sum();
        double total = getBalance() + stockValue;
        return Math.round(total * 100.0) / 100.0;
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

class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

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

    /**
     * Adds a new savings account with the specified ID if it does not already exist.
     * @param ID the unique ID for the new savings account
     * @return true if the account was added, false if the ID is already in use
     */
    public boolean addSavingAccount(String ID) {
        for (Account acc : accounts) {
            if (acc.getId().equals(ID)) {
                return false;
            }
        }
        SavingAccount sa = new SavingAccount();
        sa.setId(ID);
        accounts.add(sa);
        return true;
    }

    /**
     * Adds a new investment account with the specified ID if it does not already exist.
     * @param ID the unique ID for the new investment account
     * @return true if the account was added, false if the ID is already in use
     */
    public boolean addInvestmentAccount(String ID) {
        for (Account acc : accounts) {
            if (acc.getId().equals(ID)) {
                return false;
            }
        }
        InvestmentAccount ia = new InvestmentAccount();
        ia.setId(ID);
        accounts.add(ia);
        return true;
    }

    /**
     * Removes an existing savings account with the specified ID if it has a zero balance.
     * @param ID the ID of the savings account to remove
     * @return true if the account was removed, false otherwise
     */
    public boolean removeSavingAccount(String ID) {
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account acc = iterator.next();
            if (acc instanceof SavingAccount && acc.getId().equals(ID)) {
                if (acc.getBalance() == 0) {
                    iterator.remove();
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Removes an existing investment account with the specified ID if it has a zero balance and no transactions.
     * @param ID the ID of the investment account to remove
     * @return true if the account was removed, false otherwise
     */
    public boolean removeInvestmentAccount(String ID) {
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account acc = iterator.next();
            if (acc instanceof InvestmentAccount && acc.getId().equals(ID)) {
                InvestmentAccount ia = (InvestmentAccount) acc;
                if (ia.getBalance() == 0 && ia.getTransactions().isEmpty()) {
                    iterator.remove();
                    return true;
                }
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:00:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
