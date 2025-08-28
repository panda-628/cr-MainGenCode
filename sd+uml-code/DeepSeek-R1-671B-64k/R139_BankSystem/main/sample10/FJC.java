import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

enum AccountType {
    SAVING, INVESTMENT
}

class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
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
     * Adds a new savings account with the provided ID to the customer's accounts.
     * @param ID Unique identifier for the savings account
     * @return true if account was added successfully, false if ID already exists
     */
    public boolean addSavingAccount(String ID) {
        for (Account acc : accounts) {
            if (acc.getId().equals(ID)) {
                return false;
            }
        }
        SavingAccount sa = new SavingAccount(ID);
        sa.setCustomer(this);
        accounts.add(sa);
        return true;
    }

    /**
     * Adds a new investment account with the provided ID to the customer's accounts.
     * @param ID Unique identifier for the investment account
     * @return true if account was added successfully, false if ID already exists
     */
    public boolean addInvestmentAccount(String ID) {
        for (Account acc : accounts) {
            if (acc.getId().equals(ID)) {
                return false;
            }
        }
        InvestmentAccount ia = new InvestmentAccount(ID);
        ia.setCustomer(this);
        accounts.add(ia);
        return true;
    }

    /**
     * Removes a savings account with specified ID if balance is zero.
     * @param ID Account ID to remove
     * @return true if removal was successful, false otherwise
     */
    public boolean removeSavingAccount(String ID) {
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account acc = iterator.next();
            if (acc instanceof SavingAccount && acc.getId().equals(ID)) {
                if (acc.getBalance() == 0) {
                    iterator.remove();
                    acc.setCustomer(null);
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /**
     * Removes an investment account with specified ID if balance is zero and no transactions.
     * @param ID Account ID to remove
     * @return true if removal was successful, false otherwise
     */
    public boolean removeInvestmentAccount(String ID) {
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account acc = iterator.next();
            if (acc instanceof InvestmentAccount && acc.getId().equals(ID)) {
                InvestmentAccount ia = (InvestmentAccount) acc;
                if (ia.getBalance() == 0 && ia.getTransactions().isEmpty()) {
                    iterator.remove();
                    acc.setCustomer(null);
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}

abstract class Account {
    private String id;
    private double balance;
    private Customer customer;

    public Account(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public abstract AccountType getType();

    /**
     * Deposits specified amount into account after validating constraints.
     * @param amount Deposit amount (must be positive and ≤ 1,000,000)
     * @return true if deposit succeeded, false otherwise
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

    public SavingAccount(String id) {
        super(id);
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVING;
    }

    /**
     * Calculates daily interest and updates balance.
     * @return Calculated interest amount rounded to two decimals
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

    public InvestmentAccount(String id) {
        super(id);
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }

    /**
     * Purchases stocks after validating sufficient balance and records transaction.
     * @param stockSymbol Stock ticker symbol
     * @param quantity Number of shares to buy
     * @param price Price per share
     * @return true if purchase succeeded, false otherwise
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double total = cost + commission;

        if (getBalance() < total) {
            return false;
        }

        setBalance(getBalance() - total);
        transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
        return true;
    }

    /**
     * Calculates total account value including stocks and balance.
     * @return Total value rounded to two decimals (0 if no transactions)
     */
    public double calculateValue() {
        if (transactions.isEmpty()) {
            return 0.0;
        }

        double stockValue = transactions.stream()
            .mapToDouble(t -> t.getQuantity() * t.getPrice() * 1.1)
            .sum();
        
        double totalValue = getBalance() + Math.round(stockValue * 100.0) / 100.0;
        return Math.round(totalValue * 100.0) / 100.0;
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
/*=== COMPILE LOG ===
2025-06-27 13:01:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
