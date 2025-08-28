import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String name;
    private String address;
    private List<Account> accounts;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<Account> getAccounts() { return accounts; }

    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void addSavingAccount(String id) {
        SavingAccount savingAccount = new SavingAccount(id);
        savingAccount.setCustomer(this);
        accounts.add(savingAccount);
    }
    public void addInvestmentAccount(String id) {
        InvestmentAccount investmentAccount = new InvestmentAccount(id);
        investmentAccount.setCustomer(this);
        accounts.add(investmentAccount);
    }
    public boolean removeSavingAccount(String id) {
        Account account = accounts.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
        if (account == null || account.getBalance() <= 0 || account.getTransactions().size() == 0) {
            account.setCustomer(null);
            accounts.remove(account);
            return true;
        }
        return false;
    }
    public boolean removeInvestmentAccount(String id) {
        Account account = accounts.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
        if (account == null || account.getBalance() <= 0 || account.getTransactions().size() == 0) {
            account.setCustomer(null);
            accounts.remove(account);
            return true;
        }
        return false;
    }
}

public abstract class Account {
    private String id;
    private double balance;
    private AccountType type;

    public Account(String id, double balance, AccountType type) {
        this.id = id;
        this.balance = balance;
        this.type = type;
    }

    public String getId() { return id; }
    public double getBalance() { return balance; }
    public AccountType getType() { return type; }
}

enum AccountType {
    SAVING,
    INVESTMENT
}

 class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id, double balance, AccountType type, double interestRate) {
        super(id, balance, type);
        this.interestRate = interestRate;
    }

    public void setInterestRate(double rate) { this.interestRate = rate; }
    public double getInterestRate() { return interestRate; }
}

 class InvestmentAccount extends Account {
    private List<StockTransaction> transactions;

    public InvestmentAccount(String id, double balance, AccountType type, List<StockTransaction> transactions) {
        super(id, balance, type);
        this(transactions);
    }

    public void setTransactions(List<StockTransaction> transactions) { this.transactions = transactions; }
    public List<StockTransaction> getTransactions() { return transactions; }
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

    public String getStock() { return stock; }
    public String getQuantity() { return Integer.toString(quantity); }
    public double getPrice() { return price; }
    public double getCommission() { return commission; }
    public void setStock(String stock) { this.stock = stock; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }
    public void setCommission(double commission) { this.commission = commission; }
}

 class Customer * extends Object {
    // Additional methods for Customer can be added here if needed
}

 class Account * extends Object {
    // Additional methods for Account can be added here if needed
}

 class InvestmentAccount * extends Object {
    // Additional methods for InvestmentAccount can be added here if needed
}
/*=== COMPILE LOG ===
2025-06-29 03:10:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample6\src\FJC.java:125: 错误: 需要'{'
 class Customer * extends Object {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample6\src\FJC.java:129: 错误: 需要'{'
 class Account * extends Object {
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R139_BankSystem_sample6\src\FJC.java:133: 错误: 需要'{'
 class InvestmentAccount * extends Object {
                        ^
3 个错误
=== END COMPILE LOG ===*/
