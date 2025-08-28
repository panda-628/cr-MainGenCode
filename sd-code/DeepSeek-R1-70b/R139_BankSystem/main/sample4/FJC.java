import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class StockTransaction {
    private String ticker;
    private int quantity;
    private double price;

public StockTransaction() {
    }
    public StockTransaction(String ticker, int quantity, double price) {
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
    }

    public String getTicker() {
        return ticker;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}

abstract class Account {
    private String accountId;
    private double balance;

public Account() {
    }
    public Account(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    public String getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1000000) {
            return false;
        }
        this.balance += amount;
        return true;
    }
}

class SavingsAccount extends Account {
    private double interestRate;

public SavingsAccount() {
    }
    public SavingsAccount(String accountId, double balance, double interestRate) {
        super(accountId, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public void calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100.0) / 100.0;
        this.setBalance(getBalance() + interest);
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> stockTransactions;

public InvestmentAccount() {
        this.stockTransactions = new ArrayList<>();
    }
    public InvestmentAccount(String accountId, double balance) {
        super(accountId, balance);
        this.stockTransactions = new ArrayList<>();
    }

    public List<StockTransaction> getStockTransactions() {
        return stockTransactions;
    }

    public void setStockTransactions(List<StockTransaction> stockTransactions) {
        this.stockTransactions = stockTransactions;
    }

    public boolean buyStock(String ticker, int quantity, double price) {
        if (quantity <= 0 || price <= 0) {
            return false;
        }
        double cost = quantity * price;
        double commission = cost * 0.1;
        double total = cost + commission;

        if (getBalance() < total) {
            return false;
        }

        this.setBalance(getBalance() - total);
        this.stockTransactions.add(new StockTransaction(ticker, quantity, price));
        return true;
    }

    public double calculateValue() {
        if (stockTransactions.isEmpty()) {
            return 0.0;
        }
        double balance = getBalance();
        double stockValue = 0.0;
        for (StockTransaction transaction : stockTransactions) {
            stockValue += transaction.getQuantity() * transaction.getPrice() * 1.1;
        }
        double total = balance + stockValue;
        return Math.round(total * 100.0) / 100.0;
    }
}

class Customer {
    private String name;
    private String address;
    private Map<String, Account> accounts;

public Customer() {
        this.accounts = new HashMap<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.accounts = new HashMap<>();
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

    public Map<String, Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(Map<String, Account> accounts) {
        this.accounts = accounts;
    }

    public boolean addAccount(Account account) {
        if (accounts.containsKey(account.getAccountId())) {
            return false;
        }
        accounts.put(account.getAccountId(), account);
        return true;
    }

    public boolean removeAccount(String accountId) {
        Account account = accounts.get(accountId);
        if (account == null) {
            return false;
        }

        if (account instanceof InvestmentAccount) {
            InvestmentAccount ia = (InvestmentAccount) account;
            if (!ia.getStockTransactions().isEmpty()) {
                return false;
            }
        }

        if (account.getBalance() != 0) {
            return false;
        }

        accounts.remove(accountId);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:33:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
