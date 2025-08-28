package musicalstore;

import java.util.*;

 class Store {
    private String name;
    private List<Tape> tapes;
    private List<Rental> rentals;

public Store() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }
    public Store(String name) {
        this.name = name;
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    public List<Tape> getTapes() {
        return tapes;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public double getTotalRevenue() {
        double total = 0.0;
        for (Rental rental : getRentals()) {
            total += rental.getPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public List<Customer> findOverdueCustomers() {
        List<Customer> customers = new ArrayList<>();
        for (Rental rental : getRentals()) {
            if (rental.isOverdue()) {
                if (!customers.contains(rental.getCustomer())) {
                    customers.add(rental.getCustomer());
                }
            }
        }
        return customers;
    }

    public int countAvailableTapes() {
        return tapes.stream().filter(t -> !getRentals().contains(t)).count();
    }

    public double calculateAveragePrice() {
        if (getRentals().isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Rental rental : getRentals()) {
            total += rental.getPrice();
        }
        return total / getRentals().size();
    }

    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> countMap = new HashMap<>();
        for (Customer customer : getCustomers()) {
            for (Tape tape : customer.getTapes()) {
                if (countMap.containsKey(tape)) {
                    countMap.put(tape, countMap.get(tape) + 1);
                } else {
                    countMap.put(tape, 1);
                }
            }
        }
        List<Tape> sortedTapes = new ArrayList<>(countMap.keySet());
        sortedTapes.sort((tape1, tape2) -> {
            int count1 = countMap.get(tape1);
            int count2 = countMap.get(tape2);
            return Integer.compare(count2, count1);
        });
        return sortedTapes;
    }
}

 class Tape {
    private String title;
    private String author;
    private Date dueDate;

public Tape() {
    }
    public Tape(String title, String author, Date dueDate) {
        this.title = title;
        this.author = author;
        this.dueDate = dueDate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDueDate() {
        return dueDate.toString();
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isOverdue(Date currentDate) {
        return currentDate.before(dueDate);
    }

    public String getTitleAndAuthor() {
        return title + " by " + author;
    }
}

 class Rental {
    private Tape tape;
    private Customer customer;
    private Date rentedDate;

public Rental() {
    }
    public Rental(Tape tape, Customer customer, Date rentedDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentedDate = rentedDate;
    }

    public String getTape() {
        return tape.getTitleAndAuthor();
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public String getCustomer() {
        return customer.getName();
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getDate() {
        return rentedDate.toString();
    }

    public void setRentDate(Date rentedDate) {
        this.rentedDate = rentedDate;
    }

    public boolean isOverdue() {
        return getRentDate().before(dueDate);
    }

    public String describe() {
        return "Rental of " + getTape() + " by " + getCustomer() + " on " + getDate();
    }
}

 class Customer {
    private String name;
    private List<Tape> tapes;

public Customer() {
        this.tapes = new ArrayList<>();
    }
    public Customer(String name) {
        this.name = name;
        this.tapes = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    public List<Tape> getTapes() {
        return tapes;
    }

    public Customer(String name, List<Tape> tapes) {
        this.name = name;
        this.tapes = tapes;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:59:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample5\src\FJC.java:51: 错误: 找不到符号
            total += rental.getPrice();
                           ^
  符号:   方法 getPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample5\src\FJC.java:61: 错误: 不兼容的类型: String无法转换为Customer
                    customers.add(rental.getCustomer());
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample5\src\FJC.java:69: 错误: 不兼容的类型: 从long转换到int可能会有损失
        return tapes.stream().filter(t -> !getRentals().contains(t)).count();
                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample5\src\FJC.java:78: 错误: 找不到符号
            total += rental.getPrice();
                           ^
  符号:   方法 getPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample5\src\FJC.java:85: 错误: 找不到符号
        for (Customer customer : getCustomers()) {
                                 ^
  符号:   方法 getCustomers()
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample5\src\FJC.java:184: 错误: 找不到符号
        return getRentDate().before(dueDate);
                                    ^
  符号:   变量 dueDate
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample5\src\FJC.java:184: 错误: 找不到符号
        return getRentDate().before(dueDate);
               ^
  符号:   方法 getRentDate()
  位置: 类 Rental
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
7 个错误
=== END COMPILE LOG ===*/
