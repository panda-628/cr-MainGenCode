import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat;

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
     * Adds a new savings account to the customer's account list.
     * @param id The ID of the new savings account.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addSavingAccount(String id) {
        Account account = new SavingsAccount(id, 0.0, 0.01); // Example interest rate
        accounts.add(account);
        return true;
    }

    /**
     * Adds a new investment account to the customer's account list.
     * @param id The ID of the new investment account.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addInvestmentAccount(String id) {
        Account account = new InvestmentAccount(id);
        accounts.add(account);
        return true;
    }

    /**
     * Removes an investment account from the customer's account list if it has no balance and no stock transactions.
     * @param id The ID of the investment account to remove.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeInvestmentAccount(String id) {
        Account account = null;
        for (Account acc : accounts) {
            if (acc.getId().equals(id) && acc.getBalance() == 0) {
                account = acc;
                break;
            }
        }
        if (account != null) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    /**
     * Removes a savings account from the customer's account list if it has no balance.
     * @param id The ID of the savings account to remove.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeSavingAccount(String id) {
        Account account = null;
        for (Account acc : accounts) {
            if (acc.getId().equals(id) && acc.getBalance() == 0) {
                account = acc;
                break;
            }
        }
        if (account != null) {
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

abstract class Account {
    private String id;
    private double balance;

    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public abstract AccountType getType();

    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 1000000) {
            balance += amount;
            return true;
        }
        return false;
    }

    // Getters and Setters
    public void setBalance(double balance) {
        this.balance = balance;
    }
}

enum AccountType {
    SAVINGS, INVESTMENT
}

class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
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

    public double calculateDailyInterest() {
        double dailyInterest = (balance * interestRate) / 360;
        balance += dailyInterest;
        return dailyInterest;
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id, 0.0);
        this.transactions = new ArrayList<>();
    }

    @Override
    public AccountType getType() {
        return AccountType.INVESTMENT;
    }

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

    public double calculateValue() {
        double totalValue = balance;
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * (transaction.getPrice() * 1.1);
        }
        return totalValue;
    }

    private void addTransaction(int quantity, double price, double commission) {
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
        transactions.add(transaction);
    }
}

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
/*=== COMPILE LOG ===
2025-06-28 21:29:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:163: 错误: balance 在 Account 中是 private 访问控制
        double dailyInterest = (balance * interestRate) / 360;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:164: 错误: balance 在 Account 中是 private 访问控制
        balance += dailyInterest;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:185: 错误: balance 在 Account 中是 private 访问控制
        if (balance >= stockCost + commission) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:186: 错误: balance 在 Account 中是 private 访问控制
            balance -= stockCost + commission;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:194: 错误: balance 在 Account 中是 private 访问控制
        double totalValue = balance;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample8\src\FJC.java:202: 错误: 找不到符号
        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
                                                            ^
  符号:   变量 stockSymbol
  位置: 类 InvestmentAccount
6 个错误
=== END COMPILE LOG ===*/
