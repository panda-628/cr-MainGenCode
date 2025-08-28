import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with a name, address, and multiple accounts.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

    /**
     * Adds a new saving account to the customer's list of accounts.
     * @param id The unique ID for the saving account.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(id))) {
            return false;
        }
        accounts.add(new SavingAccount(id));
        return true;
    }

    /**
     * Adds a new investment account to the customer's list of accounts.
     * @param id The unique ID for the investment account.
     * @return True if the account was added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(id))) {
            return false;
        }
        accounts.add(new InvestmentAccount(id));
        return true;
    }

    /**
     * Removes a saving account from the customer's list of accounts.
     * @param id The unique ID of the saving account to remove.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        return removeAccount(id, AccountType.SAVING);
    }

    /**
     * Removes an investment account from the customer's list of accounts.
     * @param id The unique ID of the investment account to remove.
     * @return True if the account was removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        return removeAccount(id, AccountType.INVESTMENT);
    }

    private boolean removeAccount(String id, AccountType type) {
        Account accountToRemove = accounts.stream()
                .filter(account -> account.getId().equals(id) && account.getType() == type)
                .findFirst()
                .orElse(null);
        if (accountToRemove != null && accountToRemove.getBalance() == 0 && accountToRemove.getTransactions().isEmpty()) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }
}

/**
 * Represents an abstract account with a unique ID and a balance.
 */
abstract class Account {
    private String id;
    private double balance;

    public Account(String id) {
        this.id = id;
    }

    /**
     * Gets the account ID.
     * @return The account ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the account balance.
     * @return The account balance.
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Gets the account type.
     * @return The account type.
     */
    public abstract AccountType getType();

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return True if the deposit was successful, false otherwise.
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
 * Represents a saving account with an interest rate.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
    }

    /**
     * Gets the interest rate.
     * @return The interest rate.
     */
    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Sets the interest rate.
     * @param rate The new interest rate.
     */
    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculates and updates the daily interest for this account.
     * @return The daily interest amount.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (balance * interestRate) / 360;
        balance += dailyInterest;
        return dailyInterest;
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVING;
    }
}

/**
 * Represents an investment account with stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions = new ArrayList<>();

    public InvestmentAccount(String id) {
        super(id);
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return True if the stock was bought successfully, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        if (balance >= stockCost + commission) {
            balance -= stockCost + commission;
            addTransaction(quantity, price, commission);
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account.
     * @return The value of the investment account.
     */
    public double calculateValue() {
        return transactions.stream()
                .mapToDouble(transaction -> transaction.getQuantity() * transaction.getPrice() * 1.1)
                .sum();
    }

    /**
     * Adds a stock transaction to this account.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @param commission The commission for the transaction.
     */
    public void addTransaction(int quantity, double price, double commission) {
        transactions.add(new StockTransaction(quantity, price, commission));
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }
}

/**
 * Represents a transaction for stocks.
 */
class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    public StockTransaction(int quantity, double price, double commission) {
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

    /**
     * Gets the stock symbol.
     * @return The stock symbol.
     */
    public String getStock() {
        return stock;
    }

    /**
     * Sets the stock symbol.
     * @param stock The new stock symbol.
     */
    public void setStock(String stock) {
        this.stock = stock;
    }

    /**
     * Gets the quantity of stocks.
     * @return The quantity of stocks.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of stocks.
     * @param quantity The new quantity of stocks.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the price per stock.
     * @return The price per stock.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price per stock.
     * @param price The new price per stock.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the commission for the transaction.
     * @return The commission for the transaction.
     */
    public double getCommission() {
        return commission;
    }

    /**
     * Sets the commission for the transaction.
     * @param commission The new commission for the transaction.
     */
    public void setCommission(double commission) {
        this.commission = commission;
    }
}

/**
 * Enumerates the types of accounts.
 */
enum AccountType {
    SAVING,
    INVESTMENT
}
/*=== COMPILE LOG ===
2025-06-28 21:29:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample5\src\FJC.java:62: 错误: 找不到符号
        if (accountToRemove != null && accountToRemove.getBalance() == 0 && accountToRemove.getTransactions().isEmpty()) {
                                                                                           ^
  符号:   方法 getTransactions()
  位置: 类型为Account的变量 accountToRemove
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample5\src\FJC.java:148: 错误: balance 在 Account 中是 private 访问控制
        double dailyInterest = (balance * interestRate) / 360;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample5\src\FJC.java:149: 错误: balance 在 Account 中是 private 访问控制
        balance += dailyInterest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample5\src\FJC.java:179: 错误: balance 在 Account 中是 private 访问控制
        if (balance >= stockCost + commission) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample5\src\FJC.java:180: 错误: balance 在 Account 中是 private 访问控制
            balance -= stockCost + commission;
            ^
5 个错误
=== END COMPILE LOG ===*/
