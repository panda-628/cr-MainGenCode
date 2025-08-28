import java.util.*;

 class Customer {
    private final String id;
    private final String name;
    private final String email;
    private List<Tape> requestedTapes = new ArrayList<>();

public Customer() {
    }
    public Customer(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Tape> getRequestedTapes() {
        return requestedTapes;
    }

    public void setRequestedTapes(List<Tape> tapes) {
        this.requestedTapes = tapes;
    }

    /**
     * Checks if the customer has any overdue tapes.
     * @param dueDate the due date for the tape
     * @return true if the tape is overdue, false otherwise
     */
    public boolean isOverdue(String dueDate) {
        for (Rental tapeRntal : getRentals()) {
            if (tapeRntal.getDueDate().compareTo(dueDate) < 0) {
                return true;
            }
        }
        return false;
    }
}

 class Tape {
    private final String id;
    private final String title;
    private final String releaseDate;
    private boolean available;
    private int requestedTapesCount = 0;

public Tape() {
        this.available = true;
    }
    public Tape(String id, String title, String releaseDate) {
        this.id = id;
        this.title = title;
        this.releaseDate = releaseDate;
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void markAvailable() {
        available = true;
    }

    public void markNotAvailable(Rental rental) {
        available = false;
        rental.setTape(releaseDate); // Assuming setTape method exists in Rental
    }

    public int getRequestedTapesCount() {
        return requestedTapesCount;
    }

    public void setRequestedTapesCount(int count) {
        this.requestedTapesCount = count;
    }

    public int getRequestedTapesCount() {
        return requestedTapesCount;
    }
}

 class Rental {
    private final Tape tape;
    private final Customer customer;
    private final Date rentedDate;
    private final Date dueDate;
    private double price;

public Rental() {
    }
    public Rental(Tape tape, Customer customer, Date rentedDate, Date dueDate, double price) {
        this.tape = tape;
        this.customer = customer;
        this.rentedDate = rentedDate;
        this.dueDate = dueDate;
        this.price = price;
    }

    public String getTapeId() {
        return tape.getId();
    }

    public void setTapeId(String tapeId) {
        this.tape = new Tape(tapeId, tape.getTitle(), tape.getReleaseDate());
    }

    public String getCustomer() {
        return customer.getId();
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Date getRentedDate() {
        return rentedDate;
    }

    public void setRentedDate(Date rentedDate) {
        this.rentedDate = rentedDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isRented() {
        return tape != null && customer != null;
    }

    public boolean isAvailable() {
        return tape != null && tape.available;
    }

    public void markAsRented() {
        tape.markNotAvailable(this);
    }

    public void markAsReturned(Tape tape) {
        isAvailable();
        tape = null;
    }

    public String toString() {
        return String.format("Tape %s - Rented until %s, Price: $%.2f", tape.getTitle(), dueDate, price);
    }
}

 class Store {
    private final List<Tape> tapes = new ArrayList<>();
    private final List<Rental> rentals = new ArrayList<>();
    private double totalRevenue = 0.0;
    private int overdueCount = 0;
    private double averagePrice = 0.0;
    private List<Tape> mostRequestedTapes = new ArrayList<>();

    public Store() {
        // Initialize helper fields
        calculateRevenue();
        calculateOverdueNotifications();
        calculateAveragePrice();
        calculateMostRequestedTapes();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
        // Update customer's requested count
        Customer customer = rental.getCustomer();
        customer.setRequestedTapesCount(customer.getRequestedTapesCount() + 1);
        // Update store's revenue and other metrics
        totalRevenue += rental.getPrice();
        calculateOverdueNotifications();
        calculateAveragePrice();
        calculateMostRequestedTapes();
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
        // Notify customer if necessary
        if (rental.getTape() != null) {
            Rental tapeRntal = rental.getTape();
            tapeRntal.markNotAvailable(rental);
            notifyCustomer(tapeRntal.getCustomer());
        }
    }

    public List<Tape> getAvailableTapes() {
        return getTapesNotInRentals();
    }

    public List<Tape> getRentalList() {
        return rentals;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public double getAveragePrice() {
        return averagePrice;
    }

    public List<Tape> getMostRequestedTapes() {
        return mostRequestedTapes;
    }

    private void calculateRevenue() {
        totalRevenue = 0.0;
        for (Rental rental : getRentals()) {
            totalRevenue += rental.getPrice();
        }
        averagePrice = totalRevenue == 0 ? 0.0 : totalRevenue / rentals.size();
    }

    private void calculateOverdueNotifications() {
        overdueCount = 0;
        for (Rental rental : getRentals()) {
            if (rental.getDueDate() < new Date()) { // Assuming current date is today
                overdueCount++;
            }
        }
    }

    private void calculateAveragePrice() {
        if (rentals.isEmpty()) {
            averagePrice = 0.0;
        } else {
            averagePrice = totalRevenue / rentals.size();
        }
    }

    private void calculateMostRequestedTapes() {
        if (getCustomers().isEmpty()) {
            mostRequestedTapes.clear();
            return;
        }

        Map<Tape, Integer> tapeCounts = new HashMap<>();
        for (Customer customer : getCustomers()) {
            int count = customer.getRequestedTapesCount();
            tapeCounts.put(tape, count);
        }

        int maxCount = Integer.MIN_VALUE;
        for (Map.Entry<Tape, Integer> entry : tapeCounts.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
            }
        }

        if (maxCount == Integer.MIN_VALUE) {
            maxCount = 0;
        }

        mostRequestedTapes.clear();
        for (Map.Entry<Tape, Integer> entry : tapeCounts.entrySet()) {
            if (entry.getValue() == maxCount) {
                mostRequestedTapes.add(entry.getKey());
            }
        }
    }

    private void notifyCustomer(Customer customer) {
        // This would typically send an email or generate a notice
        // For this example, we just log the information
        System.out.println("Customer " + customer.getName() + " has an overdue tape: " + customer.getrequestedTapes());
    }

    private List<Customer> getCustomers() {
        List<Customer> customers = new ArrayList<>();
        for (Rental rental : getRentals()) {
            customers.add(rental.getCustomer());
        }
        return customers;
    }

    private List<Tape> getTapesNotInRentals() {
        List<Tape> tapes = new ArrayList<>();
        for (Tape tape : tapes) {
            boolean isRented = false;
            for (Rental rental : getRentals()) {
                if (rental.getTape().equals(tape)) {
                    isRented = true;
                    break;
                }
            }
            if (!isRented) {
                tapes.add(tape);
            }
        }
        return tapes;
    }

    // Getters and Setters for helper fields
    public Customer getCustomer(Customer customer) {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Customer getTape(Tape tape) {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public Date getRentedDate(Date date) {
        return date;
    }

    public void setRentedDate(Date date) {
        this.rentedDate = date;
    }

    public Date getDueDate(Date date) {
        return date;
    }

    public void setDueDate(Date date) {
        this.dueDate = date;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return tape != null && tape.available;
    }

    public void markAsRented() {
        if (tape != null) {
            tape.markNotAvailable(this);
        }
    }

    public void markAsReturned(Tape tape) {
        if (tape != null) {
            isAvailable();
            tape = null;
        }
    }

    public String toString() {
        return String.format("Total Revenue: $%.2f, Overdue Count: %d, Average Price: $%.2f, Most Requested Tapes: %s",
                totalRevenue, overdueCount, averagePrice, mostRequestedTapes.size() > 0 ? mostRequestedTapes.toString() : "None");
    }
}

 class Helper {
public Helper() {
    }
    public static void main(String[] args) {
        // Example usage
        // Create a store
        Store store = new Store();

        // Add some tapes and requests
        Tape tape1 = new Tape("T-001", "The Great Adventure", "2023-01-01");
        Tape tape2 = new Tape("T-002", "Mystery of the Mind", "2023-01-02");
        store.addTape(tape1);
        store.addTape(tape2);

        // Create some customers
        Customer customer1 = new Customer("C-001", "John Doe", "john@example.com");
        Customer customer2 = new Customer("C-002", "Jane Smith", "jane@example.com");
        store.getCustomers().add(customer1);
        store.getCustomers().add(customer2);

        // Request tapes
        customer1.setRequestedTapesCount(0);
        customer1.setRequestedTapesCount(0);
        tape1.markNotAvailable(customer1);
        tape2.markNotAvailable(customer2);

        // Calculate metrics
        System.out.println("Total Revenue: " + store.getTotalRevenue());
        System.out.println("Overdue Count: " + store.overdueCount);
        System.out.println("Average Price: " + store.averagePrice);
        System.out.println("Most Requested Tapes: " + store.getMostRequestedTapes());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:59:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:113: 错误: 已在类 Tape中定义了方法 getRequestedTapesCount()
    public int getRequestedTapesCount() {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:20: 错误: 无法为 final 变量 id 分配值
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:28: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:45: 错误: 找不到符号
        for (Rental tapeRntal : getRentals()) {
                                ^
  符号:   方法 getRentals()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:46: 错误: 不兼容的类型: String无法转换为Date
            if (tapeRntal.getDueDate().compareTo(dueDate) < 0) {
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:73: 错误: 无法为 final 变量 id 分配值
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:81: 错误: 无法为 final 变量 title 分配值
        this.title = title;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:89: 错误: 无法为 final 变量 releaseDate 分配值
        this.releaseDate = releaseDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:102: 错误: 找不到符号
        rental.setTape(releaseDate); // Assuming setTape method exists in Rental
              ^
  符号:   方法 setTape(String)
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:138: 错误: 无法为 final 变量 tape 分配值
        this.tape = new Tape(tapeId, tape.getTitle(), tape.getReleaseDate());
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:146: 错误: 无法为 final 变量 customer 分配值
        this.customer = customer;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:154: 错误: 无法为 final 变量 rentedDate 分配值
        this.rentedDate = rentedDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:162: 错误: 无法为 final 变量 dueDate 分配值
        this.dueDate = dueDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:178: 错误: available 在 Tape 中是 private 访问控制
        return tape != null && tape.available;
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:222: 错误: 不兼容的类型: String无法转换为Customer
        Customer customer = rental.getCustomer();
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:223: 错误: 找不到符号
        customer.setRequestedTapesCount(customer.getRequestedTapesCount() + 1);
                                                ^
  符号:   方法 getRequestedTapesCount()
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:234: 错误: 找不到符号
        if (rental.getTape() != null) {
                  ^
  符号:   方法 getTape()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:235: 错误: 找不到符号
            Rental tapeRntal = rental.getTape();
                                     ^
  符号:   方法 getTape()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:236: 错误: 找不到符号
            tapeRntal.markNotAvailable(rental);
                     ^
  符号:   方法 markNotAvailable(Rental)
  位置: 类型为Rental的变量 tapeRntal
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:237: 错误: 不兼容的类型: String无法转换为Customer
            notifyCustomer(tapeRntal.getCustomer());
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:246: 错误: 不兼容的类型: List<Rental>无法转换为List<Tape>
        return rentals;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:263: 错误: 找不到符号
        for (Rental rental : getRentals()) {
                             ^
  符号:   方法 getRentals()
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:271: 错误: 找不到符号
        for (Rental rental : getRentals()) {
                             ^
  符号:   方法 getRentals()
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:272: 错误: 二元运算符 '<' 的操作数类型错误
            if (rental.getDueDate() < new Date()) { // Assuming current date is today
                                    ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:294: 错误: 找不到符号
            int count = customer.getRequestedTapesCount();
                                ^
  符号:   方法 getRequestedTapesCount()
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:295: 错误: 找不到符号
            tapeCounts.put(tape, count);
                           ^
  符号:   变量 tape
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:320: 错误: 找不到符号
        System.out.println("Customer " + customer.getName() + " has an overdue tape: " + customer.getrequestedTapes());
                                                                                                 ^
  符号:   方法 getrequestedTapes()
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:325: 错误: 找不到符号
        for (Rental rental : getRentals()) {
                             ^
  符号:   方法 getRentals()
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:326: 错误: 不兼容的类型: String无法转换为Customer
            customers.add(rental.getCustomer());
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:335: 错误: 找不到符号
            for (Rental rental : getRentals()) {
                                 ^
  符号:   方法 getRentals()
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:336: 错误: 找不到符号
                if (rental.getTape().equals(tape)) {
                          ^
  符号:   方法 getTape()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:354: 错误: 找不到符号
        this.customer = customer;
            ^
  符号: 变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:358: 错误: 不兼容的类型: Tape无法转换为Customer
        return tape;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:362: 错误: 找不到符号
        this.tape = tape;
            ^
  符号: 变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:370: 错误: 找不到符号
        this.rentedDate = date;
            ^
  符号: 变量 rentedDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:378: 错误: 找不到符号
        this.dueDate = date;
            ^
  符号: 变量 dueDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:382: 错误: 找不到符号
        return price;
               ^
  符号:   变量 price
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:386: 错误: 找不到符号
        this.price = price;
            ^
  符号: 变量 price
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:390: 错误: 找不到符号
        return tape != null && tape.available;
               ^
  符号:   变量 tape
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:390: 错误: 找不到符号
        return tape != null && tape.available;
                               ^
  符号:   变量 tape
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:394: 错误: 找不到符号
        if (tape != null) {
            ^
  符号:   变量 tape
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:395: 错误: 找不到符号
            tape.markNotAvailable(this);
            ^
  符号:   变量 tape
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:427: 错误: getCustomers() 在 Store 中是 private 访问控制
        store.getCustomers().add(customer1);
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:428: 错误: getCustomers() 在 Store 中是 private 访问控制
        store.getCustomers().add(customer2);
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:431: 错误: 找不到符号
        customer1.setRequestedTapesCount(0);
                 ^
  符号:   方法 setRequestedTapesCount(int)
  位置: 类型为Customer的变量 customer1
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:432: 错误: 找不到符号
        customer1.setRequestedTapesCount(0);
                 ^
  符号:   方法 setRequestedTapesCount(int)
  位置: 类型为Customer的变量 customer1
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:433: 错误: 不兼容的类型: Customer无法转换为Rental
        tape1.markNotAvailable(customer1);
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:434: 错误: 不兼容的类型: Customer无法转换为Rental
        tape2.markNotAvailable(customer2);
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:438: 错误: overdueCount 在 Store 中是 private 访问控制
        System.out.println("Overdue Count: " + store.overdueCount);
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample9\src\FJC.java:439: 错误: averagePrice 在 Store 中是 private 访问控制
        System.out.println("Average Price: " + store.averagePrice);
                                                    ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
50 个错误
=== END COMPILE LOG ===*/
