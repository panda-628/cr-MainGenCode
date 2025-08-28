import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with accounts.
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
     * Adds a saving account to the customer.
     * @param id The ID of the saving account.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        if (accounts.stream().anyMatch(acc -> acc.getId().equals(id))) {
            return false;
        }
        accounts.add(new SavingAccount(id));
        return true;
    }

    /**
     * Adds an investment account to the customer.
     * @param id The ID of the investment account.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        if (accounts.stream().anyMatch(acc -> acc.getId().equals(id))) {
            return false;
        }
        accounts.add(new InvestmentAccount(id));
        return true;
    }

    /**
     * Removes an investment account from the customer if balance is zero.
     * @param id The ID of the investment account.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        Account account = accounts.stream()
                .filter(acc -> acc.getId().equals(id) && acc.getBalance() == 0)
                .findFirst()
                .orElse(null);
        if (account != null) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    /**
     * Removes a saving account from the customer if balance is zero.
     * @param id The ID of the saving account.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        Account account = accounts.stream()
                .filter(acc -> acc.getId().equals(id) && acc.getBalance() == 0)
                .findFirst()
                .orElse(null);
        if (account != null) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    // Getters and setters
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
}

/**
 * Represents an abstract account.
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
     * Deposits money into the account if the amount is positive and does not exceed the limit.
     * @param amount The amount to deposit.
     * @return true if the deposit was successful, false otherwise.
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
 * Represents a saving account.
 */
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

    /**
     * Calculates daily interest and updates the balance.
     * @return The calculated daily interest.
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
 * Represents an investment account.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param stockSymbol The symbol of the stock.
     * @param quantity The quantity of the stock to buy.
     * @param price The price per stock.
     * @return true if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;
        if (balance >= totalCost) {
            balance -= totalCost;
            addTransaction(quantity, price, commission);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total value of stocks in the investment account.
     * @return The total value of stocks.
     */
    public double calculateValue() {
        double totalValue = 0.0;
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return BigDecimal.valueOf(totalValue).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    private void addTransaction(int quantity, double price, double commission) {
        StockTransaction transaction = new StockTransaction();
        transaction.setStock("TICKER"); // Placeholder for actual ticker symbol logic
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transaction.setCommission(commission);
        transactions.add(transaction);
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
 * Enum representing the type of account.
 */
enum AccountType {
    SAVING,
    INVESTMENT
}
/*=== COMPILE LOG ===
2025-06-28 21:29:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample3\src\FJC.java:173: 错误: balance 在 Account 中是 private 访问控制
        double dailyInterest = (balance * interestRate) / 360;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample3\src\FJC.java:174: 错误: balance 在 Account 中是 private 访问控制
        balance += dailyInterest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample3\src\FJC.java:206: 错误: balance 在 Account 中是 private 访问控制
        if (balance >= totalCost) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample3\src\FJC.java:207: 错误: balance 在 Account 中是 private 访问控制
            balance -= totalCost;
            ^
4 个错误
=== END COMPILE LOG ===*/
