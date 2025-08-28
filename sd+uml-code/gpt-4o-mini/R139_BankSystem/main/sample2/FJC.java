import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the bank system.
 */
class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    /**
     * Adds a saving account for the customer.
     * @param ID the unique ID of the saving account.
     * @return true if the account is added successfully, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        SavingAccount newAccount = new SavingAccount(ID);
        accounts.add(newAccount);
        return true;
    }

    /**
     * Adds an investment account for the customer.
     * @param ID the unique ID of the investment account.
     * @return true if the account is added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        InvestmentAccount newAccount = new InvestmentAccount(ID);
        accounts.add(newAccount);
        return true;
    }

    /**
     * Removes an investment account by its ID.
     * @param ID the unique ID of the investment account to remove.
     * @return true if the account is removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        return removeAccount(ID);
    }

    /**
     * Removes a saving account by its ID.
     * @param ID the unique ID of the saving account to remove.
     * @return true if the account is removed successfully, false otherwise.
     */
    public boolean removeSavingAccount(String ID) {
        return removeAccount(ID);
    }

    private boolean removeAccount(String ID) {
        for (Account account : accounts) {
            if (account.getId().equals(ID)) {
                if (account.getBalance() == 0 && !(account instanceof InvestmentAccount && ((InvestmentAccount) account).hasTransactions())) {
                    accounts.remove(account);
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Abstract class representing a bank account.
 */
abstract class Account {
    private String id;
    private double balance;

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

    public abstract AccountType getType();

    /**
     * Deposits an amount into the account.
     * @param amount the amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }
}

/**
 * Represents a saving account with interest.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
        this.interestRate = 0.01; // default interest rate
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculates daily interest and updates the balance.
     * @return the calculated daily interest.
     */
    public double calculateDailyInterest() {
        double dailyInterest = getBalance() * interestRate / 360;
        dailyInterest = Math.round(dailyInterest * 100.0) / 100.0; // keeping two decimals
        deposit(dailyInterest);
        return dailyInterest;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }
}

/**
 * Represents an investment account for buying stocks.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param stockSymbol the symbol of the stock.
     * @param quantity the quantity of stocks to buy.
     * @param price the price of each stock.
     * @return true if the stock purchase is successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        if (getBalance() >= (stockCost + commission)) {
            StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
            transactions.add(transaction);
            deposit(-(stockCost + commission)); // Deduct cost and commission from balance
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of the investment account.
     * @return the total value of the investment account.
     */
    public double calculateValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            double currentPrice = transaction.getPrice() * 1.1; // Assuming current price is 10% higher
            totalValue += transaction.getQuantity() * currentPrice;
        }
        return Math.round(totalValue * 100.0) / 100.0; // keeping two decimals
    }

    /**
     * Checks if there are any transactions in the investment account.
     * @return true if there are transactions, false otherwise.
     */
    public boolean hasTransactions() {
        return !transactions.isEmpty();
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }
}

/**
 * Represents a stock transaction.
 */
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

/**
 * Enum representing account types.
 */
enum AccountType {
    SAVINGS,
    INVESTMENT
}
/*=== COMPILE LOG ===
2025-06-30 14:30:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
