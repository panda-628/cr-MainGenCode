import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with a list of accounts.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

    /**
     * Adds a savings account to the customer.
     * @param ID The ID of the account.
     * @return true if the account is added successfully, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(ID))) {
            return false;
        }
        accounts.add(new SavingAccount(ID));
        return true;
    }

    /**
     * Adds an investment account to the customer.
     * @param ID The ID of the account.
     * @return true if the account is added successfully, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(ID))) {
            return false;
        }
        accounts.add(new InvestmentAccount(ID));
        return true;
    }

    /**
     * Removes an investment account from the customer.
     * @param ID The ID of the account.
     * @return true if the account is removed successfully, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        Account account = accounts.stream()
                .filter(a -> a.getId().equals(ID) && a.getType() == AccountType.INVESTMENT)
                .findFirst()
                .orElse(null);
        if (account != null && account.getBalance() == 0 && account instanceof InvestmentAccount) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    /**
     * Removes a savings account from the customer.
     * @param ID The ID of the account.
     * @return true if the account is removed successfully, false otherwise.
     */
    public boolean removeSavingAccount(String ID) {
        Account account = accounts.stream()
                .filter(a -> a.getId().equals(ID) && a.getType() == AccountType.SAVINGS)
                .findFirst()
                .orElse(null);
        if (account != null && account.getBalance() == 0 && account instanceof SavingAccount) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    // Getters and Setters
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
 * Represents an abstract Account with an ID and a balance.
 */
abstract class Account {
    private String id;
    private double balance;

    public Account(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public abstract AccountType getType();

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        balance += amount;
        return true;
    }
}

/**
 * Represents a SavingsAccount with an interest rate.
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

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }

    /**
     * Calculates the daily interest and updates the balance.
     * @return The calculated daily interest.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (balance * interestRate) / 360;
        balance += dailyInterest;
        return dailyInterest;
    }

    @Override
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        balance += amount;
        return true;
    }
}

/**
 * Represents an InvestmentAccount with a list of stock transactions.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions = new ArrayList<>();

    public InvestmentAccount(String id) {
        super(id);
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @return true if the stock purchase is successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;

        if (balance < totalCost) {
            return false;
        }

        balance -= totalCost;
        addTransaction(quantity, price, commission);
        return true;
    }

    /**
     * Calculates the value of the investment account.
     * @return The value of the investment account.
     */
    public double calculateValue() {
        return transactions.stream()
                .mapToDouble(t -> t.getQuantity() * t.getPrice() * 1.1)
                .sum();
    }

    /**
     * Adds a stock transaction to the list.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @param commission The commission for the transaction.
     */
    public void addTransaction(int quantity, double price, double commission) {
        transactions.add(new StockTransaction(quantity, price, commission));
    }

    @Override
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        balance += amount;
        return true;
    }
}

/**
 * Represents a stock transaction with details.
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
    SAVINGS,
    INVESTMENT
}
/*=== COMPILE LOG ===
2025-06-28 21:29:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:163: 错误: balance 在 Account 中是 private 访问控制
        double dailyInterest = (balance * interestRate) / 360;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:164: 错误: balance 在 Account 中是 private 访问控制
        balance += dailyInterest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:173: 错误: balance 在 Account 中是 private 访问控制
        balance += amount;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:205: 错误: balance 在 Account 中是 private 访问控制
        if (balance < totalCost) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:209: 错误: balance 在 Account 中是 private 访问控制
        balance -= totalCost;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample9\src\FJC.java:239: 错误: balance 在 Account 中是 private 访问控制
        balance += amount;
        ^
6 个错误
=== END COMPILE LOG ===*/
