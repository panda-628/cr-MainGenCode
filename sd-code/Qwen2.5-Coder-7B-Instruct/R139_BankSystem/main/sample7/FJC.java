import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with a name and address.
 */
 class Customer {
    private String name;
    private String address;

    /**
     * Constructor for Customer.
     * @param name Customer's name
     * @param address Customer's address
     */
public Customer() {
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
    }

    /**
     * Getter for name.
     * @return Customer's name
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for name.
     * @param name Customer's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for address.
     * @return Customer's address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Setter for address.
     * @param address Customer's address
     */
    public void setAddress(String address) {
        this.address = address;
    }
}

/**
 * Represents a bank account with a unique ID, balance, and type.
 */
public abstract class Account {
    private String id;
    private BigDecimal balance;

    /**
     * Constructor for Account.
     * @param id Account ID
     * @param balance Account balance
     */
public Account() {
    }
    public Account(String id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

    /**
     * Getter for ID.
     * @return Account ID
     */
    public String getId() {
        return id;
    }

    /**
     * Setter for ID.
     * @param id Account ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Getter for balance.
     * @return Account balance
     */
    public BigDecimal getBalance() {
        return balance;
    }

    /**
     * Setter for balance.
     * @param balance Account balance
     */
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    /**
     * Adds an account.
     * @param account Account to add
     * @return True if successful, false otherwise
     */
    public boolean addAccount(Account account) {
        // Implement logic to add account
        return true;
    }

    /**
     * Removes an account if it has no balance or transactions.
     * @param account Account to remove
     * @return True if successful, false otherwise
     */
    public boolean removeAccount(Account account) {
        // Implement logic to remove account
        return true;
    }
}

/**
 * Represents a savings account with an interest rate.
 */
 class SavingsAccount extends Account {
    private BigDecimal interestRate;

    /**
     * Constructor for SavingsAccount.
     * @param id Account ID
     * @param balance Account balance
     * @param interestRate Interest rate
     */
public SavingsAccount() {
    }
    public SavingsAccount(String id, BigDecimal balance, BigDecimal interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    /**
     * Getter for interest rate.
     * @return Interest rate
     */
    public BigDecimal getInterestRate() {
        return interestRate;
    }

    /**
     * Setter for interest rate.
     * @param interestRate Interest rate
     */
    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates daily interest and updates the balance.
     */
    public void calculateDailyInterest() {
        BigDecimal dailyInterest = getBalance().multiply(interestRate).divide(new BigDecimal("360"), 2, RoundingMode.HALF_UP);
        setBalance(getBalance().add(dailyInterest));
    }
}

/**
 * Represents an investment account with stock transactions.
 */
 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions = new ArrayList<>();

    /**
     * Constructor for InvestmentAccount.
     * @param id Account ID
     * @param balance Account balance
     */
public InvestmentAccount() {
    }
    public InvestmentAccount(String id, BigDecimal balance) {
        super(id, balance);
    }

    /**
     * Getter for transactions.
     * @return List of stock transactions
     */
    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Setter for transactions.
     * @param transactions List of stock transactions
     */
    public void setTransactions(List<StockTransaction> transactions) {
        this.transactions = transactions;
    }

    /**
     * Buys stocks and updates the investment account balance.
     * @param ticker Stock ticker
     * @param quantity Stock quantity
     * @param purchasePrice Stock purchase price
     * @return True if successful, false otherwise
     */
    public boolean buyStocks(String ticker, int quantity, BigDecimal purchasePrice) {
        BigDecimal stockCost = new BigDecimal(quantity).multiply(purchasePrice);
        BigDecimal commission = stockCost.multiply(new BigDecimal("0.1"));
        if (getBalance().compareTo(stockCost.add(commission)) >= 0) {
            BigDecimal newBalance = getBalance().subtract(stockCost.add(commission));
            setBalance(newBalance);
            transactions.add(new StockTransaction(ticker, quantity, purchasePrice, commission));
            return true;
        }
        return false;
    }

    /**
     * Calculates the value of the investment account.
     * @return Investment value
     */
    public BigDecimal calculateInvestmentValue() {
        if (transactions.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal totalValue = getBalance();
        for (StockTransaction transaction : transactions) {
            BigDecimal currentMarketPrice = transaction.getPurchasePrice().multiply(new BigDecimal("1.1"));
            totalValue = totalValue.add(transaction.getQuantity().multiply(currentMarketPrice));
        }
        return totalValue.setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a stock transaction.
 */
 class StockTransaction {
    private String ticker;
    private int quantity;
    private BigDecimal purchasePrice;
    private BigDecimal commission;

    /**
     * Constructor for StockTransaction.
     * @param ticker Stock ticker
     * @param quantity Stock quantity
     * @param purchasePrice Stock purchase price
     * @param commission Transaction commission
     */
public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, BigDecimal purchasePrice, BigDecimal commission) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
        this.commission = commission;
    }

    /**
     * Getter for ticker.
     * @return Stock ticker
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Setter for ticker.
     * @param ticker Stock ticker
     */
    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    /**
     * Getter for quantity.
     * @return Stock quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Setter for quantity.
     * @param quantity Stock quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Getter for purchase price.
     * @return Stock purchase price
     */
    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    /**
     * Setter for purchase price.
     * @param purchasePrice Stock purchase price
     */
    public void setPurchasePrice(BigDecimal purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    /**
     * Getter for commission.
     * @return Transaction commission
     */
    public BigDecimal getCommission() {
        return commission;
    }

    /**
     * Setter for commission.
     * @param commission Transaction commission
     */
    public void setCommission(BigDecimal commission) {
        this.commission = commission;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:59: 错误: 类 Account 是公共的, 应在名为 Account.java 的文件中声明
public abstract class Account {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R139_BankSystem_sample7\src\FJC.java:229: 错误: 无法取消引用int
            totalValue = totalValue.add(transaction.getQuantity().multiply(currentMarketPrice));
                                                                 ^
2 个错误
=== END COMPILE LOG ===*/
public Account() {
}
