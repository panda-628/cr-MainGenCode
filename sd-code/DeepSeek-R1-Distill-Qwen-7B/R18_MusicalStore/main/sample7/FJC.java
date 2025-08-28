package com.example.musicalstore;

import java.util.*;

 class Tape {
    private String title;
    private String duration;
    private String dueDate;
    private Integer borrowCount;
    private Integer returnCount;
    private Integer lastReturnDate;
    private Integer lastBorrowDate;

public Tape() {
        this.borrowCount = 0;
        this.returnCount = 0;
        this.lastReturnDate = null;
        this.lastBorrowDate = null;
    }
    public Tape(String title, String duration, String dueDate) {
        this.title = title;
        this.duration = duration;
        this.dueDate = dueDate;
        this.borrowCount = 0;
        this.returnCount = 0;
        this.lastReturnDate = null;
        this.lastBorrowDate = null;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public int getBorrowCount() {
        return borrowCount;
    }

    public void setBorrowCount(int borrowCount) {
        this.borrowCount = borrowCount;
    }

    public int getReturnCount() {
        return returnCount;
    }

    public void setReturnCount(int returnCount) {
        this.returnCount = returnCount;
    }

    public Integer getLastReturnDate() {
        return lastReturnDate;
    }

    public void setLastReturnDate(Integer lastReturnDate) {
        this.lastReturnDate = lastReturnDate;
    }

    public Integer getLastBorrowDate() {
        return lastBorrowDate;
    }

    public void setLastBorrowDate(Integer lastBorrowDate) {
        this.lastBorrowDate = lastBorrowDate;
    }
}

 class Customer {
    private String email;
    private String name;
    private Integer tapesBorrowed;
    private Integer totalBorrowTime;

public Customer() {
        this.tapesBorrowed = 0;
        this.totalBorrowTime = 0;
    }
    public Customer(String email, String name) {
        this.email = email;
        this.name = name;
        this.tapesBorrowed = 0;
        this.totalBorrowTime = 0;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getTapesBorrowed() {
        return tapesBorrowed;
    }

    public void setTapesBorrowed(Integer tapesBorrowed) {
        this.tapesBorrowed = tapesBorrowed;
    }

    public Integer getTotalBorrowTime() {
        return totalBorrowTime;
    }

    public void setTotalBorrowTime(Integer totalBorrowTime) {
        this.totalBorrowTime = totalBorrowTime;
    }
}

 class Transaction {
    private Tape tape;
    private Customer customer;
    private Date borrowDate;
    private Date returnDate;

public Transaction() {
    }
    public Transaction(Tape tape, Customer customer, Date borrowDate, Date returnDate) {
        this.tape = tape;
        this.customer = customer;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }
}

 class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Transaction> transactions;

    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void removeTransaction(Transaction transaction) {
        transactions.remove(transaction);
    }

    public List<Tape> getAllTapes() {
        return tapes;
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public List<Transaction> getAllTransactions() {
        return transactions;
    }

    public double getTotalRevenue() {
        double total = 0.0;
        for (Transaction t : transactions) {
            if (t.getTape() != null) {
                total += t.getTape().getBorrowCount();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public void createOverdueNotifications(List<Tape> tapes) {
        for (Tape tape : tapes) {
            for (Customer customer : getAllCustomers()) {
                if (customer.getTapesBorrowed() > 0 && 
                    tape.getTapeId() == customer.getTapesBorrowed().getTapeId()) &&
                    tape.getReturnDate() == null || 
                    tape.getReturnDate() < tape.getDueDate()) {
                    String message = String.format("Customer %s has an overdue tape: %s", 
                        customer.getName(), tape.getTitle());
                    // Implement notification logic
                }
            }
        }
    }

    public int countAvailableTapes() {
        int count = 0;
        for (Tape tape : getAllTapes()) {
            if (tape.getBorrowCount() == 0) {
                count++;
            }
        }
        return count;
    }

    public double averageRentalPrice() {
        double sum = 0.0;
        int count = 0;
        for (Transaction t : getAllTransactions()) {
            if (t.getTape() != null) {
                sum += t.getTape().getPrice();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public List<Tape> mostRequestedTapes() {
        Map<Tape, Integer> countMap = new HashMap<>();
        for (Customer customer : getAllCustomers()) {
            for (Tape tape : customer.getBorrowedTapes()) {
                countMap.put(tape, countMap.getOrDefault(tape, 0) + 1);
            }
        }
        List<Tape> result = new ArrayList<>();
        if (!countMap.isEmpty()) {
            int maxCount = Collections.max(countMap.values());
            for (Map.Entry<Tape, Integer> entry : countMap.entrySet()) {
                if (entry.getValue() == maxCount) {
                    result.add(entry.getKey());
                }
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:59:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample7\src\FJC.java:234: 错误: 非法的表达式开始
                    tape.getTapeId() == customer.getTapesBorrowed().getTapeId()) &&
                                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample7\src\FJC.java:235: 错误: 不是语句
                    tape.getReturnDate() == null || 
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample7\src\FJC.java:236: 错误: 需要';'
                    tape.getReturnDate() < tape.getDueDate()) {
                                                            ^
3 个错误
=== END COMPILE LOG ===*/
