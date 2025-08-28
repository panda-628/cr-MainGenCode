import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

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
     * Adds a new savings account with the specified ID to the customer's accounts.
     * @param ID Unique identifier for the new account
     * @return true if account added successfully, false if ID exists
     */
    public boolean addSavingAccount(String ID) {
        if (accounts.stream().anyMatch(a -> a.getId().equals(ID))) return false;
        accounts.add(new SavingAccount(ID));
        return true;
    }

    /**
     * Adds a new investment account with the specified ID to the customer's accounts.
     * @param ID Unique identifier for the new account
     * @return true if account added successfully, false if ID exists
     */
    public boolean addInvestmentAccount(String ID) {
        if (accounts.stream().anyMatch(a -> a.getId().equals(ID))) return false;
        accounts.add(new InvestmentAccount(ID));
        return true;
    }

    /**
     * Removes a savings account if balance is zero
     * @param ID Account ID to remove
     * @return true if removed successfully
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
     * Removes an investment account if balance is zero and no transactions
     * @param ID Account ID to remove
     * @return true if removed successfully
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
}

enum AccountType { SAVING, INVESTMENT }

abstract class Account {
    private String id;
    private double balance;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public abstract AccountType getType();

    /**
     * Deposits money into account with validation checks
     * @param amount Positive amount ≤ $1,000,000
     * @return true if deposit successful
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) return false;
        balance += amount;
        return true;
    }
}

class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        setId(id);
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVING;
    }

    /**
     * Calculates and adds daily interest to balance
     */
    public void calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100) / 100.0;
        setBalance(getBalance() + interest);
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions = new ArrayList<>();

    public InvestmentAccount(String id) {
        setId(id);
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<StockTransaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }

    /**
     * Buys stocks with commission validation
     * @param stockSymbol Stock identifier
     * @param quantity Positive quantity
     * @param price Current stock price
     * @return true if transaction successful
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double total = cost + commission;
        
        if (total > getBalance()) return false;
        
        setBalance(getBalance() - total);
        StockTransaction transaction = new StockTransaction();
        transaction.setStock(stockSymbol);
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transaction.setCommission(commission);
        transactions.add(transaction);
        return true;
    }

    /**
     * Calculates total account value including stock positions
     * @return Total value rounded to two decimals
     */
    public double calculateValue() {
        if (transactions.isEmpty()) return 0.0;
        
        double stockValue = transactions.stream()
            .mapToDouble(t -> t.getQuantity() * t.getPrice() * 1.1)
            .sum();
        double total = getBalance() + stockValue;
        return Math.round(total * 100) / 100.0;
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
2025-06-27 13:02:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
