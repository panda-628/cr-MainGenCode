import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a customer in the banking system.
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
     * Adds a savings account to the customer's accounts.
     * @param account the savings account to add
     * @return true if the account was added successfully
     */
    public boolean addAccount(Account account) {
        return accounts.add(account);
    }

    /**
     * Removes an account from the customer's accounts if it's a savings account and meets removal conditions.
     * @param accountId the ID of the account to remove
     * @return true if the account was removed successfully
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = accounts.stream()
                .filter(account -> account.getId().equals(accountId))
                .findFirst()
                .orElse(null);

        if (accountToRemove == null) {
            return false;
        }

        if (accountToRemove.getBalance() != 0) {
            return false;
        }

        if (accountToRemove instanceof InvestmentAccount) {
            InvestmentAccount investmentAccount = (InvestmentAccount) accountToRemove;
            if (!investmentAccount.getTransactions().isEmpty()) {
                return false;
            }
        }

        return accounts.remove(accountToRemove);
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Account> getAccounts() { return new ArrayList<>(accounts); }
}

/**
 * Abstract class representing a bank account.
 */
abstract class Account {
    private String id;
    private double balance;
    private AccountType type;

    public Account(String id, AccountType type) {
        this.id = id;
        this.type = type;
        this.balance = 0.0;
    }

    /**
     * Deposits money into the account if the amount is valid.
     * @param amount the amount to deposit
     * @return true if the deposit was successful
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        balance += amount;
        return true;
    }

    // Getters and setters
    public String getId() { return id; }
    public double getBalance() { return balance; }
    public AccountType getType() { return type; }
}

/**
 * Enum for account types.
 */
enum AccountType {
    SAVINGS,
    INVESTMENT
}

/**
 * Represents a savings account with interest calculation.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id, double interestRate) {
        super(id, AccountType.SAVINGS);
        this.interestRate = interestRate;
    }

    /**
     * Calculates the daily interest and updates the balance.
     * @return the calculated interest amount
     */
    public double calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100.0) / 100.0;
        balance += interest;
        return interest;
    }

    // Getters and setters
    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }
}

/**
 * Represents an investment account with stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id, AccountType.INVESTMENT);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks if the account balance is sufficient.
     * @param stockSymbol the stock symbol
     * @param quantity the number of stocks to buy
     * @param price the price per stock
     * @return true if the transaction was successful
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.1;
        double total = totalCost + commission;

        if (getBalance() < total) {
            return false;
        }

        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
        transactions.add(transaction);
        balance -= total;
        return true;
    }

    /**
     * Calculates the total value of the investment account including stocks.
     * @return the total value
     */
    public double calculateValue() {
        double totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            double currentValue = transaction.getPrice() * 1.1 * transaction.getQuantity();
            totalValue += currentValue;
        }
        return Math.round(totalValue * 100.0) / 100.0;
    }

    // Getters and setters
    public List<StockTransaction> getTransactions() { return new ArrayList<>(transactions); }
    public void addTransaction(StockTransaction transaction) { transactions.add(transaction); }
}

/**
 * Represents a stock transaction with commission details.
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
2025-06-28 16:34:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample8\src\FJC.java:124: 错误: balance 在 Account 中是 private 访问控制
        balance += interest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample8\src\FJC.java:162: 错误: balance 在 Account 中是 private 访问控制
        balance -= total;
        ^
2 个错误
=== END COMPILE LOG ===*/
