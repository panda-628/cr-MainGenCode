import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat;

 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Constructor to initialize customer details.
     * @param name The customer's name.
     * @param address The customer's address.
     */
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    /**
     * Adds a saving account to the customer's list of accounts.
     * @param id The unique ID of the saving account.
     * @return true if the account is successfully added, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        if (accounts.stream().noneMatch(account -> account.getId().equals(id))) {
            accounts.add(new SavingAccount(id));
            return true;
        }
        return false;
    }

    /**
     * Adds an investment account to the customer's list of accounts.
     * @param id The unique ID of the investment account.
     * @return true if the account is successfully added, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        if (accounts.stream().noneMatch(account -> account.getId().equals(id))) {
            accounts.add(new InvestmentAccount(id));
            return true;
        }
        return false;
    }

    /**
     * Removes a saving account from the customer's list of accounts.
     * @param id The unique ID of the saving account.
     * @return true if the account is successfully removed, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        Account accountToRemove = accounts.stream()
                .filter(account -> account.getId().equals(id))
                .filter(account -> account.getBalance() == 0 && account instanceof SavingAccount)
                .findFirst()
                .orElse(null);
        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }

    /**
     * Removes an investment account from the customer's list of accounts.
     * @param id The unique ID of the investment account.
     * @return true if the account is successfully removed, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        Account accountToRemove = accounts.stream()
                .filter(account -> account.getId().equals(id))
                .filter(account -> account.getBalance() == 0 && account instanceof InvestmentAccount)
                .findFirst()
                .orElse(null);
        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }
}

abstract class Account {
    private String id;
    private double balance;

    /**
     * Constructor to initialize account details.
     * @param id The unique ID of the account.
     */
    public Account(String id) {
        this.id = id;
        this.balance = 0;
    }

    /**
     * Getter for account ID.
     * @return The ID of the account.
     */
    public String getId() {
        return id;
    }

    /**
     * Getter for account balance.
     * @return The balance of the account.
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Abstract method to deposit money into the account.
     * @param amount The amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     */
    public abstract boolean deposit(double amount);
}

class SavingAccount extends Account {
    private double interestRate;

    /**
     * Constructor to initialize saving account details.
     * @param id The unique ID of the saving account.
     */
    public SavingAccount(String id) {
        super(id);
        this.interestRate = 0.01; // Example interest rate
    }

    /**
     * Getter for interest rate.
     * @return The interest rate of the account.
     */
    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Setter for interest rate.
     * @param rate The interest rate to set.
     */
    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculates daily interest and updates the balance.
     * @return The daily interest calculated.
     */
    public double calculateDailyInterest() {
        double interest = getBalance() * getInterestRate() / 360;
        balance += interest;
        return interest;
    }

    /**
     * Deposits money into the saving account.
     * @param amount The amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     */
    @Override
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    /**
     * Constructor to initialize investment account details.
     * @param id The unique ID of the investment account.
     */
    public InvestmentAccount(String id) {
        super(id);
        this.transactions = new ArrayList<>();
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param stockSymbol The stock symbol.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @return true if the transaction is successful, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double totalCost = quantity * price;
        double commission = totalCost * 0.1;
        double totalAmount = totalCost + commission;
        if (getBalance() >= totalAmount) {
            addTransaction(quantity, price);
            balance -= totalAmount;
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account.
     * @return The total value of the investment account.
     */
    public double calculateValue() {
        double value = 0;
        for (StockTransaction transaction : transactions) {
            value += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return value;
    }

    /**
     * Adds a stock transaction to the account.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     */
    public void addTransaction(int quantity, double price) {
        transactions.add(new StockTransaction(quantity, price, price * quantity * 0.1));
    }

    /**
     * Deposits money into the investment account.
     * @param amount The amount to deposit.
     * @return true if the deposit is successful, false otherwise.
     */
    @Override
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }
}

class StockTransaction {
    private String stock;
    private int quantity;
    private double price;
    private double commission;

    /**
     * Constructor to initialize stock transaction details.
     * @param quantity The quantity of stocks.
     * @param price The price per stock.
     * @param commission The commission for the transaction.
     */
    public StockTransaction(int quantity, double price, double commission) {
        this.stock = "AAPL"; // Example stock symbol
        this.quantity = quantity;
        this.price = price;
        this.commission = commission;
    }

    /**
     * Getter for stock symbol.
     * @return The stock symbol.
     */
    public String getStock() {
        return stock;
    }

    /**
     * Setter for stock symbol.
     * @param stock The stock symbol to set.
     */
    public void setStock(String stock) {
        this.stock = stock;
    }

    /**
     * Getter for quantity of stocks.
     * @return The quantity of stocks.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Setter for quantity of stocks.
     * @param quantity The quantity of stocks to set.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Getter for price per stock.
     * @return The price per stock.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Setter for price per stock.
     * @param price The price per stock to set.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Getter for commission.
     * @return The commission for the transaction.
     */
    public double getCommission() {
        return commission;
    }

    /**
     * Setter for commission.
     * @param commission The commission to set.
     */
    public void setCommission(double commission) {
        this.commission = commission;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:29:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:155: 错误: balance 在 Account 中是 private 访问控制
        balance += interest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:167: 错误: balance 在 Account 中是 private 访问控制
            balance += amount;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:199: 错误: balance 在 Account 中是 private 访问控制
            balance -= totalAmount;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample2\src\FJC.java:234: 错误: balance 在 Account 中是 private 访问控制
            balance += amount;
            ^
4 个错误
=== END COMPILE LOG ===*/
