import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

enum AccountType {
    SAVING,
    INVESTMENT
}

abstract class Account {
    private String id;
    private double balance;
    private Customer customer;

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
     * Deposits the specified amount into the account.
     * @param amount The amount to deposit (must be positive and ≤ $1,000,000)
     * @return true if deposit succeeds, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1_000_000) {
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

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVING;
    }

    /**
     * Calculates daily interest and updates balance.
     * @return The added interest amount (rounded to 2 decimals)
     */
    public double calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360.0;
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
     * Buys stock after validating sufficient balance for cost + 10% commission.
     * @param stockSymbol Stock identifier
     * @param quantity Number of shares
     * @param price Price per share
     * @return true if transaction succeeds
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double total = cost + commission;
        
        if (getBalance() < total) return false;
        
        setBalance(getBalance() - total);
        StockTransaction transaction = new StockTransaction();
        transaction.setStock(stockSymbol);
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transaction.setCommission(commission);
        transaction.setInvestmentAccount(this);
        transactions.add(transaction);
        return true;
    }

    /**
     * Calculates total account value (balance + stock value).
     * @return Total value (0 if no transactions) rounded to 2 decimals
     */
    public double calculateValue() {
        if (transactions.isEmpty()) return 0.0;
        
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
    private InvestmentAccount investmentAccount;

    public String getStock() { return stock; }
    public void setStock(String stock) { this.stock = stock; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getCommission() { return commission; }
    public void setCommission(double commission) { this.commission = commission; }
    public InvestmentAccount getInvestmentAccount() { return investmentAccount; }
    public void setInvestmentAccount(InvestmentAccount investmentAccount) { this.investmentAccount = investmentAccount; }
}

class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<Account> getAccounts() { return accounts; }

    /**
     * Adds a new savings account with unique ID.
     * @param id Account ID
     * @return true if added successfully
     */
    public boolean addSavingAccount(String id) {
        return addAccount(id, SavingAccount.class, () -> new SavingAccount(id));
    }

    /**
     * Adds a new investment account with unique ID.
     * @param id Account ID
     * @return true if added successfully
     */
    public boolean addInvestmentAccount(String id) {
        return addAccount(id, InvestmentAccount.class, () -> new InvestmentAccount(id));
    }

    private <T extends Account> boolean addAccount(String id, Class<T> type, java.util.function.Supplier<T> constructor) {
        if (accounts.stream().anyMatch(a -> a.getId().equals(id))) return false;
        T account = constructor.get();
        account.setCustomer(this);
        accounts.add(account);
        return true;
    }

    /**
     * Removes a savings account if balance is zero.
     * @param id Account ID
     * @return true if removed successfully
     */
    public boolean removeSavingAccount(String id) {
        return removeAccount(id, SavingAccount.class, acc -> acc.getBalance() == 0);
    }

    /**
     * Removes an investment account if balance is zero and no transactions.
     * @param id Account ID
     * @return true if removed successfully
     */
    public boolean removeInvestmentAccount(String id) {
        return removeAccount(id, InvestmentAccount.class, 
            acc -> acc.getBalance() == 0 && ((InvestmentAccount)acc).getTransactions().isEmpty());
    }

    private <T extends Account> boolean removeAccount(String id, Class<T> type, Predicate<T> condition) {
        Optional<T> account = accounts.stream()
            .filter(a -> type.isInstance(a) && a.getId().equals(id))
            .map(type::cast)
            .findFirst();
        
        if (account.isPresent() && condition.test(account.get())) {
            accounts.remove(account.get());
            account.get().setCustomer(null);
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:01:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
