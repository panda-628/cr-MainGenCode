/**
 * A bank system contains data on customers (identified by name and address) and their accounts. 
 * Each account has a unique id, a balance and there are 2 type of accounts: one for savings which offers an interest rate.
 * Each savings account is specified individually when it is opened. The other for investments, used to buy stocks. 
 * Stocks are bought at a certain quantity for a certain price (ticker) and the bank applies commission on stock orders. 
 * Customers can buy the same stock multiple times. The commission is 10% of the cost of each stock transaction. Customers need to pay commission when buying stocks.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    /**
     * Add a savings account for the customer.
     * @param ID The ID of the savings account to be added.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addSavingAccount(String ID) {
        // Method implementation
    }

    /**
     * Add an investment account for the customer.
     * @param ID The ID of the investment account to be added.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addInvestmentAccount(String ID) {
        // Method implementation
    }

    /**
     * Remove an investment account for the customer.
     * @param ID The ID of the investment account to be removed.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInvestmentAccount(String ID) {
        // Method implementation
    }

    /**
     * Remove a savings account for the customer.
     * @param ID The ID of the savings account to be removed.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeSavingAccount(String ID) {
        // Method implementation
    }
}

abstract class Account {
    private String id;
    private double balance;

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    /**
     * Deposit money into the account and update the balance.
     * @param amount The amount to be deposited.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean deposit(double amount) {
        // Method implementation
    }
}

class SavingAccount extends Account {
    private double interestRate;

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }

    /**
     * Calculate the daily interest of the savings account and update the balance.
     * @return The daily interest calculated.
     */
    public double calculateDailyInterest() {
        // Method implementation
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    /**
     * Buy stocks and update the investment account balance. Save the transaction records.
     * @param stockSymbol The symbol of the stock to be bought.
     * @param quantity The quantity of stocks to be bought.
     * @param price The price of each stock.
     * @return True if save the transaction records successfully, false otherwise.
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        // Method implementation
    }

    /**
     * Calculate the value of the investment account, including the account balance and the total value of stocks.
     * @return The calculated value of the investment account.
     */
    public double calculateValue() {
        // Method implementation
    }

    /**
     * Add a stock transaction to the list of transactions.
     * @param quantity The quantity of stocks in the transaction.
     * @param price The price of each stock in the transaction.
     */
    public void addTransaction(int quantity, double price) {
        // Method implementation
    }
}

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
/*=== COMPILE LOG ===
2025-06-29 04:18:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R139_BankSystem_sample8\src\FJC.java:11: 错误: 找不到符号
    private List<Account> accounts;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R139_BankSystem_sample8\src\FJC.java:93: 错误: 找不到符号
    private List<StockTransaction> transactions;
            ^
  符号:   类 List
  位置: 类 InvestmentAccount
2 个错误
=== END COMPILE LOG ===*/
