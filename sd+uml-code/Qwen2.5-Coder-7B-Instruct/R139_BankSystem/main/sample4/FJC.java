/**
 * Represents a customer with a name, address, and a list of accounts.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Adds a saving account to the customer's accounts list.
     * @param ID The unique ID of the saving account.
     * @return true if the account is added successfully, false if the account ID is already used.
     */
    public boolean addSavingAccount(String ID) {
        if (getAccountByID(ID) != null) return false;
        accounts.add(new SavingAccount(ID));
        return true;
    }

    /**
     * Adds an investment account to the customer's accounts list.
     * @param ID The unique ID of the investment account.
     * @return true if the account is added successfully, false if the account ID is already used.
     */
    public boolean addInvestmentAccount(String ID) {
        if (getAccountByID(ID) != null) return false;
        accounts.add(new InvestmentAccount(ID));
        return true;
    }

    /**
     * Removes an investment account from the customer's accounts list.
     * @param ID The unique ID of the investment account to be removed.
     * @return true if the account is removed successfully, false if the account does not exist or has a non-zero balance.
     */
    public boolean removeInvestmentAccount(String ID) {
        Account account = getAccountByID(ID);
        if (account != null && account instanceof InvestmentAccount && ((InvestmentAccount) account).getTransactions().isEmpty()) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    /**
     * Removes a saving account from the customer's accounts list.
     * @param ID The unique ID of the saving account to be removed.
     * @return true if the account is removed successfully, false if the account does not exist or has a non-zero balance.
     */
    public boolean removeSavingAccount(String ID) {
        Account account = getAccountByID(ID);
        if (account != null && account instanceof SavingAccount && account.getBalance() == 0) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    /**
     * Retrieves an account by its ID.
     * @param ID The unique ID of the account.
     * @return The account if found, null otherwise.
     */
    private Account getAccountByID(String ID) {
        for (Account account : accounts) {
            if (account.getId().equals(ID)) {
                return account;
            }
        }
        return null;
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
 * Represents an abstract account with a unique ID and balance.
 */
public abstract class Account {
    private String id;
    private double balance;

    /**
     * Retrieves the account ID.
     * @return The unique ID of the account.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the account ID.
     * @param id The unique ID of the account.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the account balance.
     * @return The current balance of the account.
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Sets the account balance.
     * @param balance The new balance of the account.
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Retrieves the account type.
     * @return The type of the account (SavingAccount or InvestmentAccount).
     */
    public abstract AccountType getType();

    /**
     * Deposits a specified amount into the account.
     * @param amount The amount to be deposited.
     * @return true if the deposit is successful, false if the amount is non-positive or exceeds the maximum deposit limit.
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) return false;
        balance += amount;
        return true;
    }
}

/**
 * Represents a saving account with a unique ID, balance, and interest rate.
 */
 class SavingAccount extends Account {
    private double interestRate;

    /**
     * Retrieves the interest rate of the savings account.
     * @return The interest rate of the savings account.
     */
    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Sets the interest rate of the savings account.
     * @param rate The new interest rate of the savings account.
     */
    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Retrieves the account type.
     * @return The type of the account (SavingAccount).
     */
    @Override
    public AccountType getType() {
        return AccountType.SAVING;
    }

    /**
     * Calculates the daily interest of the savings account.
     * @return The calculated daily interest.
     */
    public double calculateDailyInterest() {
        return Math.round((balance * interestRate / 360) * 100.0) / 100.0;
    }
}

/**
 * Represents an investment account with a unique ID, balance, and stock transactions.
 */
 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    /**
     * Adds a stock transaction to the investment account.
     * @param quantity The quantity of stocks bought.
     * @param price The price per stock.
     */
    public void addTransaction(int quantity, double price) {
        transactions.add(new StockTransaction(quantity, price));
    }

    /**
     * Retrieves the account type.
     * @return The type of the account (InvestmentAccount).
     */
    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }

    /**
     * Calculates the value of the investment account.
     * @return The total value of the investment account.
     */
    public double calculateValue() {
        double totalValue = balance;
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return Math.round(totalValue * 100.0) / 100.0;
    }

    /**
     * Buys stocks in the investment account and updates the account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return true if the stock is bought successfully, false if the account balance is insufficient.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        double totalCost = stockCost + commission;
        if (balance >= totalCost) {
            addTransaction(quantity, price);
            balance -= totalCost;
            return true;
        }
        return false;
    }

    // Getters and setters
    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<StockTransaction> transactions) {
        this.transactions = transactions;
    }
}

/**
 * Represents a stock transaction with a stock symbol, quantity, price, and commission.
 */
 class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    /**
     * Constructs a new stock transaction.
     * @param quantity The quantity of stocks bought.
     * @param price The price per stock.
     */
    public StockTransaction(int quantity, double price) {
        this.quantity = quantity;
        this.price = price;
        this.commission = quantity * price * 0.1;
    }

    /**
     * Retrieves the stock symbol.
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
     * Retrieves the quantity of stocks bought.
     * @return The quantity of stocks bought.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of stocks bought.
     * @param quantity The new quantity of stocks bought.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Retrieves the price per stock.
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
     * Retrieves the commission for the stock transaction.
     * @return The commission for the stock transaction.
     */
    public double getCommission() {
        return commission;
    }

    /**
     * Sets the commission for the stock transaction.
     * @param commission The new commission for the stock transaction.
     */
    public void setCommission(double commission) {
        this.commission = commission;
    }
}

/**
 * Enumerates the different types of accounts.
 */
 enum AccountType {
    SAVING,
    INVESTMENT
}
/*=== COMPILE LOG ===
2025-06-28 21:29:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:102: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:7: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:90: 错误: 找不到符号
    public List<Account> getAccounts() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:94: 错误: 找不到符号
    public void setAccounts(List<Account> accounts) {
                            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:200: 错误: 找不到符号
    private List<StockTransaction> transactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:252: 错误: 找不到符号
    public List<StockTransaction> getTransactions() {
           ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:256: 错误: 找不到符号
    public void setTransactions(List<StockTransaction> transactions) {
                                ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:16: 错误: 无法将类 SavingAccount中的构造器 SavingAccount应用到给定类型;
        accounts.add(new SavingAccount(ID));
                     ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:27: 错误: 无法将类 InvestmentAccount中的构造器 InvestmentAccount应用到给定类型;
        accounts.add(new InvestmentAccount(ID));
                     ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:192: 错误: balance 在 Account 中是 private 访问控制
        return Math.round((balance * interestRate / 360) * 100.0) / 100.0;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:225: 错误: balance 在 Account 中是 private 访问控制
        double totalValue = balance;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:243: 错误: balance 在 Account 中是 private 访问控制
        if (balance >= totalCost) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:245: 错误: balance 在 Account 中是 private 访问控制
            balance -= totalCost;
            ^
13 个错误
=== END COMPILE LOG ===*/
