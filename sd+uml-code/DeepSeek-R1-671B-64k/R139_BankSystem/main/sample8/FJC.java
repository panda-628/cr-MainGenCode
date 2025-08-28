import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

enum AccountType {
    SAVINGS, INVESTMENT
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

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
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
     * Deposit funds into the account.
     * @param amount The amount to deposit (must be positive and ≤ $1,000,000)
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

    public SavingAccount(String id, double interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculate and apply daily interest (balance * rate / 360)
     * @return Calculated interest amount (rounded to 2 decimals)
     */
    public double calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100) / 100.0;
        setBalance(getBalance() + interest);
        return interest;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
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

    /**
     * Purchase stocks with commission (10% of transaction cost)
     * @param stockSymbol Stock identifier
     * @param quantity Number of shares
     * @param price Price per share
     * @return true if transaction succeeded, false if insufficient funds
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double total = cost + commission;

        if (total > getBalance()) {
            return false;
        }

        setBalance(getBalance() - total);
        transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
        return true;
    }

    /**
     * Calculate total account value (balance + stock value at 110% purchase price)
     * @return Total value rounded to 2 decimals. Returns 0 if no transactions.
     */
    public double calculateValue() {
        if (transactions.isEmpty()) return 0.0;

        double stockValue = transactions.stream()
            .mapToDouble(t -> t.getQuantity() * (t.getPrice() * 1.1))
            .sum();
        
        double total = getBalance() + Math.round(stockValue * 100) / 100.0;
        return Math.round(total * 100) / 100.0;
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

class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Account> getAccounts() { return accounts; }

    /**
     * Add savings account with unique ID
     * @param id Unique account identifier
     * @param interestRate Annual interest rate
     * @return true if added successfully
     */
    public boolean addSavingAccount(String id, double interestRate) {
        if (hasDuplicateId(id)) return false;
        SavingAccount acc = new SavingAccount(id, interestRate);
        acc.setCustomer(this);
        accounts.add(acc);
        return true;
    }

    /**
     * Add investment account with unique ID
     * @param id Unique account identifier
     * @return true if added successfully
     */
    public boolean addInvestmentAccount(String id) {
        if (hasDuplicateId(id)) return false;
        InvestmentAccount acc = new InvestmentAccount(id);
        acc.setCustomer(this);
        accounts.add(acc);
        return true;
    }

    private boolean hasDuplicateId(String id) {
        return accounts.stream().anyMatch(acc -> acc.getId().equals(id));
    }

    /**
     * Remove savings account if balance is zero
     * @param id Account identifier
     * @return true if removed successfully
     */
    public boolean removeSavingAccount(String id) {
        Iterator<Account> it = accounts.iterator();
        while (it.hasNext()) {
            Account acc = it.next();
            if (acc instanceof SavingAccount && acc.getId().equals(id) && acc.getBalance() == 0) {
                it.remove();
                acc.setCustomer(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Remove investment account if balance is zero and no transactions
     * @param id Account identifier
     * @return true if removed successfully
     */
    public boolean removeInvestmentAccount(String id) {
        Iterator<Account> it = accounts.iterator();
        while (it.hasNext()) {
            Account acc = it.next();
            if (acc instanceof InvestmentAccount && acc.getId().equals(id)) {
                InvestmentAccount ia = (InvestmentAccount) acc;
                if (ia.getBalance() == 0 && ia.getTransactions().isEmpty()) {
                    it.remove();
                    acc.setCustomer(null);
                    return true;
                }
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:02:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
