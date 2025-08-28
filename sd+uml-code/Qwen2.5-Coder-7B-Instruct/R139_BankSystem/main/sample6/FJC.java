import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with a list of accounts.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Constructor for Customer.
     * @param name Customer's name.
     * @param address Customer's address.
     */
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    /**
     * Adds a new savings account to the customer.
     * @param id Unique account ID.
     * @return true if the account is successfully added, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        for (Account account : accounts) {
            if (account.getId().equals(id)) {
                return false;
            }
        }
        accounts.add(new SavingAccount(id));
        return true;
    }

    /**
     * Adds a new investment account to the customer.
     * @param id Unique account ID.
     * @return true if the account is successfully added, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        for (Account account : accounts) {
            if (account.getId().equals(id)) {
                return false;
            }
        }
        accounts.add(new InvestmentAccount(id));
        return true;
    }

    /**
     * Removes an investment account from the customer.
     * @param id Unique account ID.
     * @return true if the account is successfully removed, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        for (Account account : accounts) {
            if (account.getId().equals(id) && account instanceof InvestmentAccount) {
                InvestmentAccount invAccount = (InvestmentAccount) account;
                if (invAccount.getBalance() == 0 && invAccount.getTransactions().isEmpty()) {
                    accounts.remove(account);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Removes a savings account from the customer.
     * @param id Unique account ID.
     * @return true if the account is successfully removed, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        for (Account account : accounts) {
            if (account.getId().equals(id) && account instanceof SavingAccount) {
                SavingAccount savAccount = (SavingAccount) account;
                if (savAccount.getBalance() == 0) {
                    accounts.remove(account);
                    return true;
                }
            }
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

    /**
     * Deposits money into the account.
     * @param amount Amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }

    public abstract AccountType getType();
}

/**
 * Enum representing types of accounts.
 */
enum AccountType {
    SAVINGS, INVESTMENT
}

/**
 * Class representing a savings account.
 */
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
        this.interestRate = 0.0;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates and updates the daily interest.
     * @return Daily interest amount.
     */
    public double calculateDailyInterest() {
        double dailyInterest = (balance * interestRate) / 360;
        balance += dailyInterest;
        DecimalFormat df = new DecimalFormat("0.00");
        return Double.parseDouble(df.format(dailyInterest));
    }

    @Override
    public AccountType getType() {
        return AccountType.SAVINGS;
    }
}

/**
 * Class representing an investment account.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the account balance.
     * @param stockSymbol Stock symbol.
     * @param quantity Quantity of stocks.
     * @param price Price per stock.
     * @return true if the transaction is successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double stockCost = quantity * price;
        double commission = stockCost * 0.10;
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
     * @return Value of the investment account.
     */
    public double calculateValue() {
        double value = balance;
        for (StockTransaction transaction : transactions) {
            value += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        DecimalFormat df = new DecimalFormat("0.00");
        return Double.parseDouble(df.format(value));
    }

    /**
     * Adds a stock transaction to the account.
     * @param quantity Quantity of stocks.
     * @param price Price per stock.
     * @param commission Commission for the transaction.
     */
    public void addTransaction(int quantity, double price, double commission) {
        transactions.add(new StockTransaction(null, quantity, price, commission));
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }

    /**
     * Class representing a stock transaction.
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
}
/*=== COMPILE LOG ===
2025-06-28 21:29:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:63: 错误: 找不到符号
                if (invAccount.getBalance() == 0 && invAccount.getTransactions().isEmpty()) {
                                                              ^
  符号:   方法 getTransactions()
  位置: 类型为InvestmentAccount的变量 invAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:183: 错误: balance 在 Account 中是 private 访问控制
        double dailyInterest = (balance * interestRate) / 360;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:184: 错误: balance 在 Account 中是 private 访问控制
        balance += dailyInterest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:218: 错误: balance 在 Account 中是 private 访问控制
        if (balance >= totalCost) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:219: 错误: balance 在 Account 中是 private 访问控制
            balance -= totalCost;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample6\src\FJC.java:231: 错误: balance 在 Account 中是 private 访问控制
        double value = balance;
                       ^
6 个错误
=== END COMPILE LOG ===*/
