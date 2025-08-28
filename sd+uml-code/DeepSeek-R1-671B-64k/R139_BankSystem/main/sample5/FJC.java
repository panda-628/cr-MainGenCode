import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Account> getAccounts() { return accounts; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }

    /**
     * Adds a new savings account with the specified ID and interest rate.
     * @param id The unique ID for the new account.
     * @param interestRate The interest rate for the savings account.
     * @return true if the account was added successfully, false if the ID already exists.
     */
    public boolean addSavingAccount(String id, double interestRate) {
        if (Account.idExists(id)) return false;
        SavingAccount account = new SavingAccount(id, this, interestRate);
        accounts.add(account);
        return true;
    }

    /**
     * Adds a new investment account with the specified ID.
     * @param id The unique ID for the new account.
     * @return true if the account was added successfully, false if the ID already exists.
     */
    public boolean addInvestmentAccount(String id) {
        if (Account.idExists(id)) return false;
        accounts.add(new InvestmentAccount(id, this));
        return true;
    }

    /**
     * Removes a savings account with the specified ID if balance is zero.
     * @param id The ID of the account to remove.
     * @return true if the account was removed, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        Account account = accounts.stream()
            .filter(a -> a.getId().equals(id) && a instanceof SavingAccount)
            .findFirst().orElse(null);
        
        if (account != null && account.getBalance() == 0) {
            accounts.remove(account);
            Account.releaseId(id);
            return true;
        }
        return false;
    }

    /**
     * Removes an investment account with the specified ID if balance is zero and no transactions exist.
     * @param id The ID of the account to remove.
     * @return true if the account was removed, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        Account account = accounts.stream()
            .filter(a -> a.getId().equals(id) && a instanceof InvestmentAccount)
            .findFirst().orElse(null);
        
        if (account != null) {
            InvestmentAccount ia = (InvestmentAccount) account;
            if (ia.getBalance() == 0 && ia.getTransactions().isEmpty()) {
                accounts.remove(account);
                Account.releaseId(id);
                return true;
            }
        }
        return false;
    }
}

abstract class Account {
    private String id;
    private double balance;
    private Customer owner;
    private static final Set<String> usedIds = new HashSet<>();

    public Account(String id, Customer owner) {
        if (usedIds.contains(id)) throw new IllegalArgumentException("Duplicate account ID");
        this.id = id;
        this.owner = owner;
        usedIds.add(id);
    }

    // ID management
    public static boolean idExists(String id) { return usedIds.contains(id); }
    public static void releaseId(String id) { usedIds.remove(id); }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public Customer getOwner() { return owner; }
    public void setOwner(Customer owner) { this.owner = owner; }

    public abstract AccountType getType();

    /**
     * Deposits funds into the account.
     * @param amount The amount to deposit (must be positive and ≤ $1,000,000).
     * @return true if successful, false for invalid amount.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1_000_000) return false;
        balance += amount;
        return true;
    }
}

class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id, Customer owner, double interestRate) {
        super(id, owner);
        this.interestRate = interestRate;
    }

    // Getters and setters
    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double rate) { interestRate = rate; }

    @Override
    public AccountType getType() { return AccountType.SAVING; }

    /**
     * Calculates and adds daily interest to the balance.
     * Interest formula: (balance * rate) / 360, rounded to two decimals.
     */
    public void calculateDailyInterest() {
        double interest = (getBalance() * interestRate) / 360;
        interest = Math.round(interest * 100) / 100.0;
        setBalance(getBalance() + interest);
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions = new ArrayList<>();

    public InvestmentAccount(String id, Customer owner) {
        super(id, owner);
    }

    // Getters and setters
    public List<StockTransaction> getTransactions() { return transactions; }
    public void setTransactions(List<StockTransaction> transactions) { this.transactions = transactions; }

    @Override
    public AccountType getType() { return AccountType.INVESTMENT; }

    /**
     * Executes a stock purchase transaction with 10% commission.
     * @param stockSymbol The stock ticker symbol.
     * @param quantity The number of shares to buy.
     * @param price The price per share.
     * @return true if successful, false if insufficient funds.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.10;
        double total = cost + commission;

        if (total > getBalance()) return false;

        setBalance(getBalance() - total);
        transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
        return true;
    }

    /**
     * Calculates the total account value (balance + stock value).
     * Stock value: quantity * purchasePrice * 1.10.
     * @return Total value rounded to two decimals. Returns 0 if no transactions.
     */
    public double calculateValue() {
        if (transactions.isEmpty()) return 0.0;

        double stockValue = transactions.stream()
            .mapToDouble(t -> t.getQuantity() * t.getPrice() * 1.10)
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
/*=== COMPILE LOG ===
2025-06-27 13:01:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
