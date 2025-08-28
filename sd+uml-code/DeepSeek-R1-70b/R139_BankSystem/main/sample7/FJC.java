// Define the AccountType enumeration
enum AccountType {
    SAVING,
    INVESTMENT
}

// StockTransaction class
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

    public String getStock() { return stock; }
    public void setStock(String stock) { this.stock = stock; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getCommission() { return commission; }
    public void setCommission(double commission) { this.commission = commission; }
}

// Abstract Account class
abstract class Account {
    protected String id;
    protected double balance;

    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public String getId() { return id; }
    public double getBalance() { return balance; }
    public abstract AccountType getType();

    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        balance += amount;
        return true;
    }
}

// SavingAccount class
class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    public AccountType getType() { return AccountType.SAVING; }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    /**
     * Calculate daily interest and update balance
     * @return the calculated daily interest
     */
    public double calculateDailyInterest() {
        double interest = balance * interestRate / 360;
        interest = Math.round(interest * 100) / 100.0;
        balance += interest;
        return interest;
    }
}

// InvestmentAccount class
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id, double balance) {
        super(id, balance);
        this.transactions = new ArrayList<>();
    }

    public AccountType getType() { return AccountType.INVESTMENT; }

    /**
     * Buy stocks and record transaction
     * @param stockSymbol stock symbol
     * @param quantity number of stocks
     * @param price price per stock
     * @return true if successful
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = 0.1 * cost;
        double total = cost + commission;

        if (balance < total) {
            return false;
        }

        StockTransaction transaction = new StockTransaction(stockSymbol, quantity, price, commission);
        transactions.add(transaction);
        balance -= total;
        return true;
    }

    /**
     * Calculate total value of investment account
     * @return total value including balance and stock value
     */
    public double calculateValue() {
        double totalValue = balance;
        for (StockTransaction transaction : transactions) {
            totalValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        return Math.round(totalValue * 100) / 100.0;
    }

    public void addTransaction(int quantity, double price) {
        double commission = 0.1 * quantity * price;
        StockTransaction transaction = new StockTransaction("", quantity, price, commission);
        transactions.add(transaction);
    }
}

// Customer class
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
     * Add a saving account to the customer
     * @param id account ID
     * @return true if added successfully
     */
    public boolean addSavingAccount(String id) {
        for (Account account : accounts) {
            if (account.getId().equals(id)) {
                return false;
            }
        }
        Account newAccount = new SavingAccount(id, 0.0, 0.0);
        accounts.add(newAccount);
        return true;
    }

    /**
     * Add an investment account to the customer
     * @param id account ID
     * @return true if added successfully
     */
    public boolean addInvestmentAccount(String id) {
        for (Account account : accounts) {
            if (account.getId().equals(id)) {
                return false;
            }
        }
        Account newAccount = new InvestmentAccount(id, 0.0);
        accounts.add(newAccount);
        return true;
    }

    /**
     * Remove a saving account from the customer
     * @param id account ID
     * @return true if removed successfully
     */
    public boolean removeSavingAccount(String id) {
        Account accountToRemove = null;
        for (Account account : accounts) {
            if (account.getId().equals(id) && account.getType() == AccountType.SAVING) {
                if (account.getBalance() == 0) {
                    accountToRemove = account;
                    break;
                }
            }
        }
        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }

    /**
     * Remove an investment account from the customer
     * @param id account ID
     * @return true if removed successfully
     */
    public boolean removeInvestmentAccount(String id) {
        Account accountToRemove = null;
        for (Account account : accounts) {
            if (account.getId().equals(id) && account.getType() == AccountType.INVESTMENT) {
                InvestmentAccount investmentAccount = (InvestmentAccount) account;
                if (investmentAccount.transactions.isEmpty() && account.getBalance() == 0) {
                    accountToRemove = account;
                    break;
                }
            }
        }
        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:34:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample7\src\FJC.java:82: 错误: 找不到符号
    private List<StockTransaction> transactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample7\src\FJC.java:136: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample7\src\FJC.java:86: 错误: 找不到符号
        this.transactions = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample7\src\FJC.java:141: 错误: 找不到符号
        this.accounts = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample7\src\FJC.java:208: 错误: transactions 在 InvestmentAccount 中是 private 访问控制
                if (investmentAccount.transactions.isEmpty() && account.getBalance() == 0) {
                                     ^
5 个错误
=== END COMPILE LOG ===*/
