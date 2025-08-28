import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

enum AccountType {
    SAVINGS, INVESTMENT
}

abstract class Account {
    private String id;
    private double balance;

    public Account(String id) {
        this.id = id;
    }

    /**
     * Deposits the specified amount into this account.
     * @param amount The amount to deposit (must be positive and ≤ 1,000,000)
     * @return true if deposit succeeds, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1_000_000) return false;
        balance += amount;
        return true;
    }

    public abstract AccountType getType();

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}

class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
    }

    /**
     * Calculates daily interest and updates balance
     * @return Calculated interest amount rounded to two decimal places
     */
    public double calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100) / 100.0;
        setBalance(getBalance() + interest);
        return interest;
    }

    @Override
    public AccountType getType() { return AccountType.SAVINGS; }
    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }
}

class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    // Getters and setters
    public String getStock() { return stock; }
    public void setStock(String stock) { this.stock = stock; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getCommission() { return commission; }
    public void setCommission(double commission) { this.commission = commission; }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions = new ArrayList<>();

    public InvestmentAccount(String id) {
        super(id);
    }

    /**
     * Purchases stocks with commission validation
     * @param stockSymbol Ticker symbol
     * @param quantity Positive quantity
     * @param price Positive price per share
     * @return true if transaction succeeds
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        if (quantity <= 0 || price <= 0) return false;
        
        double cost = quantity * price;
        double total = cost * 1.1;
        if (getBalance() < total) return false;
        
        setBalance(getBalance() - total);
        
        StockTransaction transaction = new StockTransaction();
        transaction.setStock(stockSymbol);
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transaction.setCommission(cost * 0.1);
        transactions.add(transaction);
        return true;
    }

    /**
     * Calculates total account value including stock appreciation
     * @return Total value rounded to two decimals, 0 if no transactions
     */
    public double calculateValue() {
        if (transactions.isEmpty()) return 0.0;
        
        double stockValue = transactions.stream()
            .mapToDouble(t -> t.getQuantity() * t.getPrice() * 1.1)
            .sum();
        double total = getBalance() + stockValue;
        return Math.round(total * 100) / 100.0;
    }

    public List<StockTransaction> getTransactions() { return transactions; }
    @Override
    public AccountType getType() { return AccountType.INVESTMENT; }
}

class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
    }

    /**
     * Adds savings account with unique ID
     * @param ID Unique account identifier
     * @return Operation success status
     */
    public boolean addSavingAccount(String ID) {
        if (accounts.stream().anyMatch(a -> a.getId().equals(ID))) return false;
        accounts.add(new SavingAccount(ID));
        return true;
    }

    /**
     * Adds investment account with unique ID
     * @param ID Unique account identifier
     * @return Operation success status
     */
    public boolean addInvestmentAccount(String ID) {
        if (accounts.stream().anyMatch(a -> a.getId().equals(ID))) return false;
        accounts.add(new InvestmentAccount(ID));
        return true;
    }

    /**
     * Removes savings account if balance is zero
     * @param ID Account identifier
     * @return Removal success status
     */
    public boolean removeSavingAccount(String ID) {
        Iterator<Account> it = accounts.iterator();
        while (it.hasNext()) {
            Account acc = it.next();
            if (acc instanceof SavingAccount && acc.getId().equals(ID) && acc.getBalance() == 0) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Removes investment account if balance is zero and no transactions
     * @param ID Account identifier
     * @return Removal success status
     */
    public boolean removeInvestmentAccount(String ID) {
        Iterator<Account> it = accounts.iterator();
        while (it.hasNext()) {
            Account acc = it.next();
            if (acc instanceof InvestmentAccount && acc.getId().equals(ID)) {
                InvestmentAccount ia = (InvestmentAccount) acc;
                if (ia.getBalance() == 0 && ia.getTransactions().isEmpty()) {
                    it.remove();
                    return true;
                }
            }
        }
        return false;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Account> getAccounts() { return accounts; }
}