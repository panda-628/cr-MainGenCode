// Define the AccountType enum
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

// Abstract Account class
abstract class Account {
    protected String id;
    protected double balance;
    protected AccountType type;

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public AccountType getType() {
        return type;
    }

    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1_000_000) {
            return false;
        }
        this.balance += amount;
        return true;
    }

    protected Account(String id, AccountType type) {
        this.id = id;
        this.type = type;
        this.balance = 0.0;
    }
}

// SavingsAccount extends Account
class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String id) {
        super(id, AccountType.SAVING);
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public boolean deposit(double amount) {
        if (super.deposit(amount)) {
            return true;
        }
        return false;
    }

    /**
     * Calculate daily interest and update balance.
     * @return The calculated daily interest.
     */
    public double calculateDailyInterest() {
        double interest = this.balance * this.interestRate / 360;
        interest = Math.round(interest * 100.0) / 100.0;
        this.balance += interest;
        return interest;
    }
}

// InvestmentAccount extends Account
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id) {
        super(id, AccountType.INVESTMENT);
        this.transactions = new ArrayList<>();
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Buy stocks and update account balance.
     * @param stockSymbol Stock ticker symbol.
     * @param quantity Number of stocks to buy.
     * @param price Price per stock.
     * @return True if transaction is successful.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double total = cost + commission;

        if (total > this.balance) {
            return false;
        }

        this.balance -= total;

        StockTransaction tx = new StockTransaction();
        tx.setStock(stockSymbol);
        tx.setQuantity(quantity);
        tx.setPrice(price);
        tx.setCommission(commission);
        this.transactions.add(tx);

        return true;
    }

    /**
     * Calculate the total value of the investment account.
     * @return Total value including balance and stock value.
     */
    public double calculateValue() {
        if (this.transactions.isEmpty()) {
            return 0.0;
        }
        double totalStocks = 0.0;
        for (StockTransaction tx : transactions) {
            totalStocks += tx.getQuantity() * (tx.getPrice() * 1.1);
        }
        double totalValue = this.balance + totalStocks;
        totalValue = Math.round(totalValue * 100.0) / 100.0;
        return totalValue;
    }

    @Override
    public boolean deposit(double amount) {
        if (super.deposit(amount)) {
            return true;
        }
        return false;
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

    /**
     * Add a savings account.
     * @param id Unique account ID.
     * @return True if added successfully.
     */
    public boolean addSavingAccount(String id) {
        for (Account a : accounts) {
            if (a.getId().equals(id)) {
                return false;
            }
        }
        SavingsAccount account = new SavingsAccount(id);
        accounts.add(account);
        return true;
    }

    /**
     * Add an investment account.
     * @param id Unique account ID.
     * @return True if added successfully.
     */
    public boolean addInvestmentAccount(String id) {
        for (Account a : accounts) {
            if (a.getId().equals(id)) {
                return false;
            }
        }
        InvestmentAccount account = new InvestmentAccount(id);
        accounts.add(account);
        return true;
    }

    /**
     * Remove a saving account if balance is zero.
     * @param id Account ID to remove.
     * @return True if removed successfully.
     */
    public boolean removeSavingAccount(String id) {
        Account toRemove = null;
        for (Account a : accounts) {
            if (a.getId().equals(id) && a.getType() == AccountType.SAVING) {
                toRemove = a;
                break;
            }
        }
        if (toRemove == null || toRemove.getBalance() != 0) {
            return false;
        }
        accounts.remove(toRemove);
        return true;
    }

    /**
     * Remove an investment account if balance is zero and no transactions.
     * @param id Account ID to remove.
     * @return True if removed successfully.
     */
    public boolean removeInvestmentAccount(String id) {
        InvestmentAccount toRemove = null;
        for (Account a : accounts) {
            if (a.getId().equals(id) && a.getType() == AccountType.INVESTMENT) {
                toRemove = (InvestmentAccount) a;
                break;
            }
        }
        if (toRemove == null) {
            return false;
        }
        if (toRemove.getBalance() == 0 && toRemove.getTransactions().isEmpty()) {
            accounts.remove(toRemove);
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:35:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample4\src\FJC.java:118: 错误: 找不到符号
    private List<StockTransaction> transactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample4\src\FJC.java:125: 错误: 找不到符号
    public List<StockTransaction> getTransactions() {
           ^
  符号:   类 List
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample4\src\FJC.java:187: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample4\src\FJC.java:211: 错误: 找不到符号
    public List<Account> getAccounts() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample4\src\FJC.java:122: 错误: 找不到符号
        this.transactions = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 InvestmentAccount
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R139_BankSystem_sample4\src\FJC.java:192: 错误: 找不到符号
        this.accounts = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Customer
6 个错误
=== END COMPILE LOG ===*/
