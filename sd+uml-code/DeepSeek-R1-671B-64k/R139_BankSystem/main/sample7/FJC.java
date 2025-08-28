import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Customer {
    private String name;
    private String address;
    private List<Account> accounts = new ArrayList<>();

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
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
     * Adds a new savings account with the specified ID if the ID is unique.
     * @param ID the unique identifier for the savings account
     * @return true if the account was added successfully, false otherwise
     */
    public boolean addSavingAccount(String ID) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(ID))) {
            return false;
        }
        SavingAccount account = new SavingAccount(ID);
        accounts.add(account);
        return true;
    }

    /**
     * Adds a new investment account with the specified ID if the ID is unique.
     * @param ID the unique identifier for the investment account
     * @return true if the account was added successfully, false otherwise
     */
    public boolean addInvestmentAccount(String ID) {
        if (accounts.stream().anyMatch(account -> account.getId().equals(ID))) {
            return false;
        }
        InvestmentAccount account = new InvestmentAccount(ID);
        accounts.add(account);
        return true;
    }

    /**
     * Removes a savings account with the specified ID if it has zero balance.
     * @param ID the ID of the savings account to remove
     * @return true if the account was removed successfully, false otherwise
     */
    public boolean removeSavingAccount(String ID) {
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account account = iterator.next();
            if (account instanceof SavingAccount && account.getId().equals(ID)) {
                if (account.getBalance() == 0) {
                    iterator.remove();
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /**
     * Removes an investment account with the specified ID if it has zero balance and no transactions.
     * @param ID the ID of the investment account to remove
     * @return true if the account was removed successfully, false otherwise
     */
    public boolean removeInvestmentAccount(String ID) {
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            Account account = iterator.next();
            if (account instanceof InvestmentAccount && account.getId().equals(ID)) {
                InvestmentAccount ia = (InvestmentAccount) account;
                if (ia.getBalance() == 0 && ia.getTransactions().isEmpty()) {
                    iterator.remove();
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}

abstract class Account {
    private String id;
    private double balance;

    public Account(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Deposits the specified amount into the account.
     * @param amount the amount to deposit, must be positive and not exceed $1,000,000
     * @return true if the deposit is successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 1_000_000) {
            return false;
        }
        balance += amount;
        return true;
    }

    public abstract String getType();
}

class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String id) {
        super(id);
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /**
     * Calculates the daily interest and updates the account balance.
     * @return the amount of daily interest added
     */
    public double calculateDailyInterest() {
        double interest = getBalance() * interestRate / 360;
        interest = Math.round(interest * 100) / 100.0;
        setBalance(getBalance() + interest);
        return interest;
    }

    @Override
    public String getType() {
        return "SAVING";
    }
}

class InvestmentAccount extends Account {
    private List<StockTransaction> transactions = new ArrayList<>();

    public InvestmentAccount(String id) {
        super(id);
    }

    public List<StockTransaction> getTransactions() {
        return transactions;
    }

    /**
     * Attempts to buy stocks and records the transaction if successful.
     * @param stockSymbol the symbol of the stock being purchased
     * @param quantity the number of shares to buy
     * @param price the price per share
     * @return true if the transaction is successful and recorded, false otherwise
     */
    public boolean buyStock(String stockSymbol, int quantity, double price) {
        double cost = quantity * price;
        double commission = cost * 0.1;
        double totalCost = cost + commission;

        if (getBalance() < totalCost) {
            return false;
        }

        setBalance(getBalance() - totalCost);

        StockTransaction transaction = new StockTransaction();
        transaction.setStock(stockSymbol);
        transaction.setQuantity(quantity);
        transaction.setPrice(price);
        transaction.setCommission(commission);
        transactions.add(transaction);

        return true;
    }

    /**
     * Calculates the current value of the investment account.
     * @return the total value of the account rounded to two decimal places
     */
    public double calculateValue() {
        if (transactions.isEmpty()) {
            return 0.0;
        }

        double stockValue = transactions.stream()
            .mapToDouble(t -> t.getQuantity() * t.getPrice() * 1.1)
            .sum();

        double total = getBalance() + stockValue;
        return Math.round(total * 100) / 100.0;
    }

    @Override
    public String getType() {
        return "INVESTMENT";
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
2025-06-27 13:01:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
