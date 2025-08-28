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
     * Adds a savings account to the customer.
     * @param ID The unique ID of the savings account.
     * @return true if the account is successfully added, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(ID))) {
            return false;
        }
        SavingAccount account = new SavingAccount(ID, 0.0);
        accounts.add(account);
        return true;
    }

    /**
     * Adds an investment account to the customer.
     * @param ID The unique ID of the investment account.
     * @return true if the account is successfully added, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(ID))) {
            return false;
        }
        InvestmentAccount account = new InvestmentAccount(ID, 0.0);
        accounts.add(account);
        return true;
    }

    /**
     * Removes a savings account from the customer.
     * @param ID The unique ID of the savings account to be removed.
     * @return true if the account is successfully removed, false otherwise.
     */
    public boolean removeSavingAccount(String ID) {
        Account account = accounts.stream()
                .filter(a -> a.getId().equals(ID) && a instanceof SavingAccount)
                .findFirst()
                .orElse(null);
        if (account != null && account.getBalance() == 0) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    /**
     * Removes an investment account from the customer.
     * @param ID The unique ID of the investment account to be removed.
     * @return true if the account is successfully removed, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        Account account = accounts.stream()
                .filter(a -> a.getId().equals(ID) && a instanceof InvestmentAccount)
                .findFirst()
                .orElse(null);
        if (account != null && account.getBalance() == 0 && ((InvestmentAccount) account).getTransactions().isEmpty()) {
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
 * Represents an abstract account in the bank system.
 */
abstract class Account {
    private String id;
    private double balance;

    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    /**
     * Gets the unique ID of the account.
     * @return The account ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the current balance of the account.
     * @return The account balance.
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Deposits an amount into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     * @throws IllegalArgumentException if the amount is negative.
     */
    public boolean deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        if (amount > 1000000) {
            throw new IllegalArgumentException("Deposit amount cannot exceed $1000000");
        }
        balance += amount;
        return true;
    }

    /**
     * Gets the type of the account.
     * @return The account type.
     */
    public abstract AccountType getType();
}

/**
 * Represents a savings account in the bank system.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id, double balance) {
        super(id, balance);
        this.interestRate = 0.0; // Default interest rate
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
     * @param rate The new interest rate.
     */
    public void setInterestRate(double rate) {
        this.interestRate = rate;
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

    /**
     * Gets the type of the account.
     * @return The account type.
     */
    @Override
    public AccountType getType() {
        return AccountType.Savings;
    }
}

/**
 * Represents an investment account in the bank system.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id, double balance) {
        super(id, balance);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @return true if the transaction is successful, false otherwise.
     * @throws IllegalArgumentException if the balance is insufficient or commission calculation fails.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.1;
        if (balance < stockCost + commission) {
            throw new IllegalArgumentException("Insufficient balance for stock transaction");
        }
        balance -= stockCost + commission;
        transactions.add(new StockTransaction(stockSymbol, quantity, price, commission));
        return true;
    }

    /**
     * Calculates the total value of the investment account, including stocks.
     * @return The total value of the investment account.
     */
    public double calculateValue() {
        double totalValue = balance;
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return totalValue;
    }

    /**
     * Adds a stock transaction to the account.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @param commission The commission for the transaction.
     */
    public void addTransaction(int quantity, double price, double commission) {
        transactions.add(new StockTransaction(null, quantity, price, commission));
    }

    /**
     * Gets the type of the account.
     * @return The account type.
     */
    @Override
    public AccountType getType() {
        return AccountType.Investment;
    }

    /**
     * Represents the type of an account.
     */
 enum AccountType {
        Savings,
        Investment
    }
}

/**
 * Represents a stock transaction in the bank system.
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
     * @return The commission.
     */
    public double getCommission() {
        return commission;
    }

    /**
     * Sets the commission for the transaction.
     * @param commission The new commission.
     */
    public void setCommission(double commission) {
        this.commission = commission;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:29:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:7: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:94: 错误: 找不到符号
    public List<Account> getAccounts() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:98: 错误: 找不到符号
    public void setAccounts(List<Account> accounts) {
                            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:152: 错误: 找不到符号
    public abstract AccountType getType();
                    ^
  符号:   类 AccountType
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:197: 错误: 找不到符号
    public AccountType getType() {
           ^
  符号:   类 AccountType
  位置: 类 SavingAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:206: 错误: 找不到符号
    private List<StockTransaction> transactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:12: 错误: 找不到符号
        this.accounts = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:70: 错误: 找不到符号
        if (account != null && account.getBalance() == 0 && ((InvestmentAccount) account).getTransactions().isEmpty()) {
                                                                                         ^
  符号:   方法 getTransactions()
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:187: 错误: balance 在 Account 中是 private 访问控制
        double dailyInterest = balance * interestRate / 360;
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:188: 错误: balance 在 Account 中是 private 访问控制
        balance += dailyInterest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:198: 错误: 找不到符号
        return AccountType.Savings;
               ^
  符号:   变量 AccountType
  位置: 类 SavingAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:210: 错误: 找不到符号
        this.transactions = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:224: 错误: balance 在 Account 中是 private 访问控制
        if (balance < stockCost + commission) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:227: 错误: balance 在 Account 中是 private 访问控制
        balance -= stockCost + commission;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:237: 错误: balance 在 Account 中是 private 访问控制
        double totalValue = balance;
                            ^
15 个错误
=== END COMPILE LOG ===*/
