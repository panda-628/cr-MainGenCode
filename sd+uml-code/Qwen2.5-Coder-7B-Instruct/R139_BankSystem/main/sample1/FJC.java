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
    private List<Account> accounts = new ArrayList<>();

    /**
     * Adds a new saving account to the customer.
     *
     * @param id The unique ID for the saving account.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(id))) {
            return false;
        }
        accounts.add(new SavingAccount(id));
        return true;
    }

    /**
     * Adds a new investment account to the customer.
     *
     * @param id The unique ID for the investment account.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(id))) {
            return false;
        }
        accounts.add(new InvestmentAccount(id));
        return true;
    }

    /**
     * Removes an investment account from the customer if it has no balance and no transactions.
     *
     * @param id The unique ID for the investment account.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        InvestmentAccount accountToRemove = (InvestmentAccount) accounts.stream()
                .filter(account -> account.getId().equals(id) && account.getBalance() == 0 && account.getTransactions().isEmpty())
                .findFirst()
                .orElse(null);
        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }

    /**
     * Removes a saving account from the customer if it has no balance.
     *
     * @param id The unique ID for the saving account.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        SavingAccount accountToRemove = (SavingAccount) accounts.stream()
                .filter(account -> account.getId().equals(id) && account.getBalance() == 0)
                .findFirst()
                .orElse(null);
        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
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
 * Abstract class representing an account.
 */
abstract class Account {
    private String id;
    private double balance;

    /**
     * Gets the account ID.
     *
     * @return The account ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the account ID.
     *
     * @param id The account ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the account balance.
     *
     * @return The account balance.
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Sets the account balance.
     *
     * @param balance The account balance.
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Deposits money into the account. Checks that the amount is positive and does not exceed the maximum single deposit limit.
     *
     * @param amount The amount to deposit.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        balance += amount;
        return true;
    }

    /**
     * Gets the account type.
     *
     * @return The account type.
     */
    public abstract AccountType getType();
}

/**
 * Enum representing the type of account.
 */
enum AccountType {
    SAVING, INVESTMENT
}

/**
 * Represents a saving account with an interest rate.
 */
class SavingAccount extends Account {
    private double interestRate;

    /**
     * Gets the interest rate.
     *
     * @return The interest rate.
     */
    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Sets the interest rate.
     *
     * @param rate The interest rate.
     */
    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculates the daily interest and updates the balance.
     *
     * @return The daily interest.
     */
    public double calculateDailyInterest() {
        double dailyInterest = balance * interestRate / 360;
        setBalance(getBalance() + dailyInterest);
        return new BigDecimal(dailyInterest).setScale(2, RoundingMode.HALF_UP).doubleValue();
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

    /**
     * Gets the list of stock transactions.
     *
     * @return The list of stock transactions.
     */
    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys stocks and updates the investment account balance. Includes commission calculation.
     *
     * @param stockSymbol The stock symbol.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.10;
        if (balance < stockCost + commission) {
            return false;
        }
        setBalance(getBalance() - stockCost - commission);
        transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
        return true;
    }

    /**
     * Calculates the value of the investment account, including stock transactions.
     *
     * @return The value of the investment account.
     */
    public double calculateValue() {
        double value = 0;
        for (StockTransaction transaction : transactions) {
            value += transaction.getQuantity() * transaction.getPrice() * 1.10;
        }
        return new BigDecimal(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }
}

/**
 * Represents a stock transaction with stock details.
 */
class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    /**
     * Gets the stock symbol.
     *
     * @return The stock symbol.
     */
    public String getStock() {
        return stock;
    }

    /**
     * Sets the stock symbol.
     *
     * @param stock The stock symbol.
     */
    public void setStock(String stock) {
        this.stock = stock;
    }

    /**
     * Gets the quantity of stocks.
     *
     * @return The quantity of stocks.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of stocks.
     *
     * @param quantity The quantity of stocks.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the price per stock.
     *
     * @return The price per stock.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price per stock.
     *
     * @param price The price per stock.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the commission for the transaction.
     *
     * @return The commission.
     */
    public double getCommission() {
        return commission;
    }

    /**
     * Sets the commission for the transaction.
     *
     * @param commission The commission.
     */
    public void setCommission(double commission) {
        this.commission = commission;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:29:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:24: 错误: 无法将类 SavingAccount中的构造器 SavingAccount应用到给定类型;
        accounts.add(new SavingAccount(id));
                     ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:38: 错误: 无法将类 InvestmentAccount中的构造器 InvestmentAccount应用到给定类型;
        accounts.add(new InvestmentAccount(id));
                     ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:50: 错误: 找不到符号
                .filter(account -> account.getId().equals(id) && account.getBalance() == 0 && account.getTransactions().isEmpty())
                                                                                                     ^
  符号:   方法 getTransactions()
  位置: 类型为Account的变量 account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:206: 错误: balance 在 Account 中是 private 访问控制
        double dailyInterest = balance * interestRate / 360;
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:243: 错误: balance 在 Account 中是 private 访问控制
        if (balance < stockCost + commission) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample1\src\FJC.java:247: 错误: 无法将类 StockTransaction中的构造器 StockTransaction应用到给定类型;
        transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
                         ^
  需要: 没有参数
  找到:    String,int,double,double
  原因: 实际参数列表和形式参数列表长度不同
6 个错误
=== END COMPILE LOG ===*/
