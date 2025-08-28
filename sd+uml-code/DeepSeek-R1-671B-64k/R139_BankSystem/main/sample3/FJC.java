import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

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
        return new ArrayList<>(accounts);
    }

    public boolean addSavingAccount(String ID) {
        if (findAccountById(ID) != null) return false;
        SavingAccount account = new SavingAccount(ID);
        account.setCustomer(this);
        accounts.add(account);
        return true;
    }

    public boolean addInvestmentAccount(String ID) {
        if (findAccountById(ID) != null) return false;
        InvestmentAccount account = new InvestmentAccount(ID);
        account.setCustomer(this);
        accounts.add(account);
        return true;
    }

    public boolean removeSavingAccount(String ID) {
        Account account = findAccountById(ID);
        if (account instanceof SavingAccount && account.getBalance() == 0) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    public boolean removeInvestmentAccount(String ID) {
        Account account = findAccountById(ID);
        if (account instanceof InvestmentAccount) {
            InvestmentAccount ia = (InvestmentAccount) account;
            if (ia.getBalance() == 0 && ia.getTransactions().isEmpty()) {
                accounts.remove(account);
                return true;
            }
        }
        return false;
    }

    private Account findAccountById(String id) {
        for (Account acc : accounts) {
            if (acc.getId().equals(id)) return acc;
        }
        return null;
    }
}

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

    protected void setBalance(double balance) {
        this.balance = Math.round(balance * 100) / 100.0;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public abstract AccountType getType();
    public abstract boolean deposit(double amount);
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
        return AccountType.SAVINGS;
    }

    @Override
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1_000_000) return false;
        setBalance(getBalance() + amount);
        return true;
    }

    /**
     * Calculates and applies daily interest to the savings account balance.
     * Daily interest = (balance * interest rate) / 360, rounded to two decimal places.
     * @return Calculated interest amount added to balance
     */
    public double calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100) / 100.0;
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
        return new ArrayList<>(transactions);
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }

    @Override
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1_000_000) return false;
        setBalance(getBalance() + amount);
        return true;
    }

    /**
     * Executes stock purchase transaction including commission calculation.
     * @param stockSymbol Ticker symbol of the stock
     * @param quantity Number of shares to purchase
     * @param price Price per share at time of purchase
     * @return true if transaction succeeds, false if insufficient funds
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double totalCost = cost + commission;

        if (totalCost > getBalance()) return false;

        setBalance(getBalance() - totalCost);
        transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
        return true;
    }

    /**
     * Calculates total account value including current balance and stock positions.
     * Stock value = Σ(quantity * 1.1 * purchase price)
     * @return Total value rounded to two decimals, 0 if no transactions exist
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
    private String stockSymbol;
    private int quantity;
    private double price;
    private double commission;

    public StockTransaction(String stockSymbol, int quantity, double price, double commission) {
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getCommission() {
        return commission;
    }

    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:01:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
