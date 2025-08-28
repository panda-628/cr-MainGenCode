import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer of the bank.
 */
 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    public boolean addSavingAccount(String ID) {
        // Method implementation
    }

    public boolean addInvestmentAccount(String ID) {
        // Method implementation
    }

    public boolean removeInvestmentAccount(String ID) {
        // Method implementation
    }

    public boolean removeSavingAccount(String ID) {
        // Method implementation
    }
}

/**
 * Represents an abstract account in the bank.
 */
abstract class Account {
    private String id;
    private double balance;

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public abstract AccountType getType();

    public boolean deposit(double amount) {
        // Method implementation
    }
}

/**
 * Represents a savings account in the bank.
 */
class SavingAccount extends Account {
    private double interestRate;

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double rate) {
        // Method implementation
    }

    public double calculateDailyInterest() {
        // Method implementation
    }
}

/**
 * Represents an investment account in the bank.
 */
class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public boolean buyStock(String stockSymbol, int quantity, double price) {
        // Method implementation
    }

    public double calculateValue() {
        // Method implementation
    }

    public void addTransaction(int quantity, double price) {
        // Method implementation
    }
}

/**
 * Represents a stock transaction in the bank.
 */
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
2025-06-29 04:18:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R139_BankSystem_sample5\src\FJC.java:44: 错误: 找不到符号
    public abstract AccountType getType();
                    ^
  符号:   类 AccountType
  位置: 类 Account
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R139_BankSystem_sample5\src\FJC.java:54: 错误: SavingAccount不是抽象的, 并且未覆盖Account中的抽象方法getType()
class SavingAccount extends Account {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R139_BankSystem_sample5\src\FJC.java:73: 错误: InvestmentAccount不是抽象的, 并且未覆盖Account中的抽象方法getType()
class InvestmentAccount extends Account {
^
3 个错误
=== END COMPILE LOG ===*/
