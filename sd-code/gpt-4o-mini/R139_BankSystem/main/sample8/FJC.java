import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the bank system.
 */
class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

public Customer() {
        this.accounts = new ArrayList<>();
    }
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

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    /**
     * Adds an account to the customer's account list.
     * @param account The account to be added.
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }

    /**
     * Removes an account from the customer's account list by ID.
     * @param accountId The ID of the account to remove.
     * @return true if the account was successfully removed, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                if (account.getBalance() == 0 && account instanceof InvestmentAccount 
                    && ((InvestmentAccount) account).getStocks().isEmpty()) {
                    accounts.remove(account);
                    return true;
                }
                break;
            }
        }
        return false;
    }
}

/**
 * Represents a bank account.
 */
abstract class Account {
    private String id;
    private double balance;

public Account() {
        this.balance = 0.0;
    }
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

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            this.balance += amount;
            return true;
        }
        return false;
    }
}

/**
 * Represents a savings account with interest.
 */
class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String id, double interestRate) {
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
     * Calculates and adds daily interest to the balance.
     */
    public void calculateDailyInterest() {
        double dailyInterest = (getBalance() * interestRate) / 360;
        setBalance(Math.round((getBalance() + dailyInterest) * 100.0) / 100.0);
    }
}

/**
 * Represents an investment account where stocks can be bought.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> stocks;

public InvestmentAccount() {
        this.stocks = new ArrayList<>();
    }
    public InvestmentAccount(String id) {
        super(id);
        this.stocks = new ArrayList<>();
    }

    public List<StockTransaction> getStocks() {
        return stocks;
    }

    public void setStocks(List<StockTransaction> stocks) {
        this.stocks = stocks;
    }

    /**
     * Buys stocks and saves the transaction record.
     * @param ticker The stock ticker symbol.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction was successful, false otherwise.
     */
    public boolean buyStocks(String ticker, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.1;
        
        if (getBalance() >= (totalCost + commission)) {
            setBalance(getBalance() - (totalCost + commission));
            stocks.add(new StockTransaction(ticker, quantity, price));
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return The total value of the account including stocks, or 0 if no stocks have been bought.
     */
    public double calculateValue() {
        if (stocks.isEmpty()) {
            return 0;
        }
        double totalValue = getBalance();
        for (StockTransaction transaction : stocks) {
            totalValue += transaction.getQuantity() * transaction.getPurchasePrice() * 1.1;
        }
        return Math.round(totalValue * 100.0) / 100.0;
    }
}

/**
 * Represents a stock transaction.
 */
class StockTransaction {
    private String ticker;
    private int quantity;
    private double purchasePrice;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double purchasePrice) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:59:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
