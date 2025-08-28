/**
 * Represents a customer with a name, address, and list of accounts.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Adds a new saving account to the customer.
     * @param ID The unique ID of the account.
     * @return true if the account was successfully added, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        if (accounts == null) {
            accounts = new ArrayList<>();
        }
        for (Account account : accounts) {
            if (account.getId().equals(ID)) {
                return false;
            }
        }
        accounts.add(new SavingAccount(ID));
        return true;
    }

    /**
     * Adds a new investment account to the customer.
     * @param ID The unique ID of the account.
     * @return true if the account was successfully added, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        if (accounts == null) {
            accounts = new ArrayList<>();
        }
        for (Account account : accounts) {
            if (account.getId().equals(ID)) {
                return false;
            }
        }
        accounts.add(new InvestmentAccount(ID));
        return true;
    }

    /**
     * Removes an investment account from the customer.
     * @param ID The unique ID of the account.
     * @return true if the account was successfully removed, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        if (accounts == null) {
            return false;
        }
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account account = iterator.next();
            if (account.getId().equals(ID) && account.getType() == AccountType.INVESTMENT) {
                if (account.getBalance() == 0 && account instanceof InvestmentAccount && ((InvestmentAccount) account).getTransactions().isEmpty()) {
                    iterator.remove();
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /**
     * Removes a saving account from the customer.
     * @param ID The unique ID of the account.
     * @return true if the account was successfully removed, false otherwise.
     */
    public boolean removeSavingAccount(String ID) {
        if (accounts == null) {
            return false;
        }
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account account = iterator.next();
            if (account.getId().equals(ID) && account.getType() == AccountType.SAVING) {
                if (account.getBalance() == 0) {
                    iterator.remove();
                    return true;
                }
                return false;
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
    }

    /**
     * Gets the account ID.
     * @return The account ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the current balance of the account.
     * @return The current balance.
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Gets the type of the account.
     * @return The type of the account.
     */
    public abstract AccountType getType();

    /**
     * Deposits a specified amount into the account.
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
 * Enum representing the type of bank account.
 */
enum AccountType {
    SAVING, INVESTMENT
}

/**
 * Represents a savings account with an interest rate.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
    }

    /**
     * Gets the interest rate of the savings account.
     * @return The interest rate.
     */
    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Sets the interest rate of the savings account.
     * @param rate The interest rate to set.
     */
    public void setInterestRate(double rate) {
        interestRate = rate;
    }

    /**
     * Calculates the daily interest and updates the balance.
     * @return The daily interest.
     */
    public double calculateDailyInterest() {
        double dailyInterest = balance * interestRate / 360;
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
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Gets the list of stock transactions.
     * @return The list of stock transactions.
     */
    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return true if the purchase was successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;
        if (balance >= totalCost) {
            balance -= totalCost;
            transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account.
     * @return The value of the investment account.
     */
    public double calculateValue() {
        if (transactions.isEmpty()) {
            return 0;
        }
        double totalValue = 0;
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * (1.1 * transaction.getPrice());
        }
        return totalValue;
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

    /**
     * Gets the stock symbol.
     * @return The stock symbol.
     */
    public String getStock() {
        return stock;
    }

    /**
     * Sets the stock symbol.
     * @param stock The stock symbol to set.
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
     * @param quantity The quantity of stocks to set.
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
     * @param price The price per stock to set.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the commission for the transaction.
     * @return The commission.
     */
    public double getCommission() {
        return commission;
    }

    /**
     * Sets the commission for the transaction.
     * @param commission The commission to set.
     */
    public void setCommission(double commission) {
        this.commission = commission;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:29:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:7: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:192: 错误: 找不到符号
    private List<StockTransaction> transactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:203: 错误: 找不到符号
    public List<StockTransaction> getTransactions() {
           ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:16: 错误: 找不到符号
            accounts = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:34: 错误: 找不到符号
            accounts = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:54: 错误: 找不到符号
        Iterator<Account> iterator = accounts.iterator();
        ^
  符号:   类 Iterator
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:77: 错误: 找不到符号
        Iterator<Account> iterator = accounts.iterator();
        ^
  符号:   类 Iterator
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:177: 错误: balance 在 Account 中是 private 访问控制
        double dailyInterest = balance * interestRate / 360;
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:178: 错误: balance 在 Account 中是 private 访问控制
        balance += dailyInterest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:196: 错误: 找不到符号
        this.transactions = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:218: 错误: balance 在 Account 中是 private 访问控制
        if (balance >= totalCost) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample10\src\FJC.java:219: 错误: balance 在 Account 中是 private 访问控制
            balance -= totalCost;
            ^
12 个错误
=== END COMPILE LOG ===*/
