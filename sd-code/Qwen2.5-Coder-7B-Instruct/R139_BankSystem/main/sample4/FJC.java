/**
 * Represents a bank customer with a name and address.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Constructs a customer with the given name and address.
     * @param name The customer's name.
     * @param address The customer's address.
     */
public Customer() {
        this.accounts = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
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

    /**
     * Adds an account to the customer.
     * @param account The account to add.
     * @return true if the account was added successfully, false otherwise.
     */
    public boolean addAccount(Account account) {
        if (!accounts.contains(account)) {
            accounts.add(account);
            return true;
        }
        return false;
    }

    /**
     * Removes an account from the customer.
     * @param accountId The ID of the account to remove.
     * @return true if the account was removed successfully, false otherwise.
     */
    public boolean removeAccount(String accountId) {
        Account accountToRemove = accounts.stream()
                .filter(account -> account.getId().equals(accountId))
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
 * Represents a generic bank account with a balance.
 */
public abstract class Account {
    private String id;
    private double balance;
    private List<Transaction> transactions;

    /**
     * Constructs an account with the given ID and initial balance.
     * @param id The account ID.
     * @param balance The initial balance.
     */
public Account() {
        this.transactions = new ArrayList<>();
    }
    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    // Getters and setters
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

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    /**
     * Deposits money into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit was successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            transactions.add(new Transaction("Deposit", amount));
            return true;
        }
        return false;
    }

    /**
     * Withdraws money from the account.
     * @param amount The amount to withdraw.
     * @return true if the withdrawal was successful, false otherwise.
     */
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", amount));
            return true;
        }
        return false;
    }
}

/**
 * Represents a savings bank account with an interest rate.
 */
 class SavingsAccount extends Account {
    private double interestRate;

    /**
     * Constructs a savings account with the given ID, initial balance, and interest rate.
     * @param id The account ID.
     * @param balance The initial balance.
     * @param interestRate The interest rate.
     */
public SavingsAccount() {
    }
    public SavingsAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    // Getters and setters
    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates and adds daily interest to the account balance.
     */
    public void calculateDailyInterest() {
        double interest = balance * interestRate / 360;
        balance += interest;
        transactions.add(new Transaction("Interest", interest));
    }
}

/**
 * Represents an investment bank account.
 */
 class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions;

    /**
     * Constructs an investment account with the given ID and initial balance.
     * @param id The account ID.
     * @param balance The initial balance.
     */
public InvestmentAccount() {
        this.stockTransactions = new ArrayList<>();
    }
    public InvestmentAccount(String id, double balance) {
        super(id, balance);
        this.stockTransactions = new ArrayList<>();
    }

    // Getters and setters
    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    public void setStockTransactions(List<StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }

    /**
     * Buys stocks with the given price and quantity, and updates the account balance.
     * @param ticker The stock ticker.
     * @param quantity The quantity of stocks to buy.
     * @param price The price per stock.
     * @return true if the transaction was successful, false otherwise.
     */
    public boolean buyStock(String ticker, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.1;
        double totalAmount = totalCost + commission;
        if (balance >= totalAmount) {
            balance -= totalAmount;
            stockTransactions.add(new StockTransaction(ticker, quantity, price, commission));
            transactions.add(new Transaction("Stock Purchase", totalAmount));
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account, including the account balance and the total value of stocks.
     * @return The value of the investment account.
     */
    public double calculateAccountValue() {
        double value = balance;
        for (StockTransaction transaction : stockTransactions) {
            value += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return value;
    }
}

/**
 * Represents a transaction on an account.
 */
 class Transaction {
    private String type;
    private double amount;

    /**
     * Constructs a transaction with the given type and amount.
     * @param type The type of transaction (e.g., "Deposit", "Withdrawal", "Interest", "Stock Purchase").
     * @param amount The amount of the transaction.
     */
public Transaction() {
    }
    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }

    // Getters and setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}

/**
 * Represents a stock transaction on an investment account.
 */
 class StockTransaction {
    private String ticker;
    private int quantity;
    private double price;
    private double commission;

    /**
     * Constructs a stock transaction with the given ticker, quantity, price, and commission.
     * @param ticker The stock ticker.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @param commission The commission for the transaction.
     */
public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double price, double commission) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

    // Getters and setters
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
/*=== COMPILE LOG ===
2025-06-29 23:51:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:79: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:7: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:37: 错误: 找不到符号
public Account() {
    }
    public List<Account> getAccounts() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:41: 错误: 找不到符号
    public void setAccounts(List<Account> accounts) {
                            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:82: 错误: 找不到符号
    private List<Transaction> transactions;
            ^
  符号:   类 List
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:112: 错误: 找不到符号
    public List<Transaction> getTransactions() {
           ^
  符号:   类 List
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:116: 错误: 找不到符号
    public void setTransactions(List<Transaction> transactions) {
                                ^
  符号:   类 List
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:189: 错误: 找不到符号
    private List<StockTransaction> stockTransactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:202: 错误: 找不到符号
    public List<StockTransaction> getStockTransactions() {
           ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:206: 错误: 找不到符号
    public void setStockTransactions(List<StockTransaction> stockTransactions) {
                                     ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:17: 错误: 找不到符号
        this.accounts = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:92: 错误: 找不到符号
        this.transactions = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:179: 错误: balance 在 Account 中是 private 访问控制
        double interest = balance * interestRate / 360;
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:180: 错误: balance 在 Account 中是 private 访问控制
        balance += interest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:181: 错误: transactions 在 Account 中是 private 访问控制
        transactions.add(new Transaction("Interest", interest));
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:198: 错误: 找不到符号
        this.stockTransactions = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:221: 错误: balance 在 Account 中是 private 访问控制
        if (balance >= totalAmount) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:222: 错误: balance 在 Account 中是 private 访问控制
            balance -= totalAmount;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:224: 错误: transactions 在 Account 中是 private 访问控制
            transactions.add(new Transaction("Stock Purchase", totalAmount));
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample4\src\FJC.java:235: 错误: balance 在 Account 中是 private 访问控制
        double value = balance;
                       ^
20 个错误
=== END COMPILE LOG ===*/
