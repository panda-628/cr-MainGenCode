import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

 class Store {
    private List<Tape> tapes;
    private List<Tape> availableTapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    public Store() {
        this.tapes = new ArrayList<>();
        this.availableTapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        if (tape != null && !tape.isRented()) {
            tapes.add(tape);
            availableTapes.add(tape);
        }
    }

    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public List<Tape> getAvailableTapes() {
        return availableTapes;
    }

    public void setAvailableTapes(List<Tape> availableTapes) {
        this.availableTapes = availableTapes;
    }

    public void processCustomerRequest(Customer customer, Tape tape) {
        if (tape.isAvailable()) {
            availableTapes.remove(tape);
            Date currentDate = new Date();
            Rental rental = new Rental(customer, tape, currentDate, null);
            Rentals.add(rental);
            tape.incrementRequestCount();
            customer.addRequest(tape);
        }
    }

    public double getTotalRevenue() {
        double total = 0.0;
        for (Rental rental : Rentals) {
            if (rental.getCheckOutDate() != null) {
                total += rental.getPrice();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public List<Rental> findOverdueNotifications() {
        List<Rental> notifications = new ArrayList<>();
        for (Rental rental : Rentals) {
            if (rental.getCheckOutDate() != null && 
                rental.getDueDate() < rental.getCheckOutDate()) {
                notifications.add(rental);
            }
        }
        return notifications;
    }

    public List<Tape> findMostRequestedTapes() {
        Map<String, Integer> countMap = new HashMap<>();
        for (Customer customer : Customers) {
            for (Tape tape : customer.getRequestedTapes()) {
                String title = tape.getTitle();
                countMap.put(title, countMap.getOrDefault(title, 0) + 1);
            }
        }
        List<Tape> sortedTapes = new ArrayList<>();
        for (Tape tape : tapes) {
            String title = tape.getTitle();
            int count = countMap.getOrDefault(title, 0);
            sortedTapes.add(new MyPair<>(count, tape));
        }
        Collections.sort(sortedTapes, new Comparator<MyPair>() {
            @Override
            public int compare(MyPair<?> a, MyPair<?> b) {
                return b.count - a.count;
            }
        });
        List<Tape> result = new ArrayList<>();
        for (MyPair pair : sortedTapes) {
            result.add(pair.tape);
        }
        return result;
    }

 class MyPair implements Comparable<MyPair> {
        private int count;
        private Tape tape;

        public MyPair(int count, Tape tape) {
            this.count = count;
            this.tape = tape;
        }

        @Override
        public int compareTo(MyPair other) {
            return Integer.compare(other.count, this.count);
        }
    }
}

 class Customer {
    private List<Tape> requestedTapes;
    private String name;

public Customer() {
    }
    public Customer(String name) {
        this.name = name;
        requestedTapes = new ArrayList<>();
    }

    public void addRequest(Tape tape) {
        requestedTapes.add(tape);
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

    public int getRequestCount() {
        return requestedTapes.size();
    }

    public void incrementRequestCount() {
        requestedTapes.add(new Tape(null, null, null, null, null, null, null));
    }
}

 class Tape {
    private String title;
    private int duration;
    private double price;
    private Date dueDate;
    private boolean isRented;

public Tape() {
        this.isRented = false;
    }
    public Tape(String title, int duration, double price, Date dueDate) {
        this.title = title;
        this.duration = duration;
        this.price = price;
        this.dueDate = dueDate;
        this.isRented = false;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public double getPrice() {
        return price;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void markAsRented(Rental rental) {
        isRented = true;
    }

    public boolean isAvailable() {
        return !isRented;
    }

    public void incrementRequestCount() {
        isRented = false;
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private Date checkInDate;
    private Date checkOutDate;

public Rental() {
    }
    public Rental(Customer customer, Tape tape, Date checkInDate, Date checkOutDate) {
        this.customer = customer;
        this.tape = tape;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }

    public Date getCheckInDate() {
        return checkInDate;
    }

    public Date getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(Date checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
}

 class CustomerRequest {
public CustomerRequest() {
    }
    public static void main(String[] args) {
        // Example usage
        // Create store
        Store store = new Store();
        
        // Add some tapes
        store.addTape(new Tape("Tape 1", 5, 10.0, new Date(2023, 1, 15)));
        store.addTape(new Tape("Tape 2", 10, 15.0, new Date(2023, 1, 10)));
        
        // Add customer
        Customer customer = new Customer("John");
        
        // Request tapes
        store.processCustomerRequest(customer, store.getTapes().get(0));
        store.processCustomerRequest(customer, store.getTapes().get(1));
        
        // Get total revenue
        double totalRevenue = store.getTotalRevenue();
        System.out.println("Total Revenue: " + totalRevenue);
        
        // Get overdue notifications
        List<Rental> notifications = store.findOverdueNotifications();
        System.out.println("Overdue Notifications: " + notifications);
        
        // Get most requested tapes
        List<Tape> mostRequested = store.findMostRequestedTapes();
        System.out.println("Most Requested Tapes: " + mostRequested);
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:00:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:206: 错误: 找不到符号
    private Date checkInDate;
            ^
  符号:   类 Date
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:207: 错误: 找不到符号
    private Date checkOutDate;
            ^
  符号:   类 Date
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:209: 错误: 找不到符号
    public Rental(Customer customer, Tape tape, Date checkInDate, Date checkOutDate) {
                                                ^
  符号:   类 Date
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:209: 错误: 找不到符号
    public Rental(Customer customer, Tape tape, Date checkInDate, Date checkOutDate) {
                                                                  ^
  符号:   类 Date
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:224: 错误: 找不到符号
    public Date getCheckInDate() {
           ^
  符号:   类 Date
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:228: 错误: 找不到符号
    public Date getCheckOutDate() {
           ^
  符号:   类 Date
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:232: 错误: 找不到符号
    public void setCheckOutDate(Date checkOutDate) {
                                ^
  符号:   类 Date
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:163: 错误: 找不到符号
    private Date dueDate;
            ^
  符号:   类 Date
  位置: 类 Tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:166: 错误: 找不到符号
    public Tape(String title, int duration, double price, Date dueDate) {
                                                          ^
  符号:   类 Date
  位置: 类 Tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:186: 错误: 找不到符号
    public Date getDueDate() {
           ^
  符号:   类 Date
  位置: 类 Tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:24: 错误: 找不到符号
        if (tape != null && !tape.isRented()) {
                                 ^
  符号:   方法 isRented()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:49: 错误: 找不到符号
            Date currentDate = new Date();
            ^
  符号:   类 Date
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:49: 错误: 找不到符号
            Date currentDate = new Date();
                                   ^
  符号:   类 Date
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:51: 错误: 找不到符号
            Rentals.add(rental);
            ^
  符号:   变量 Rentals
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:59: 错误: 找不到符号
        for (Rental rental : Rentals) {
                             ^
  符号:   变量 Rentals
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:61: 错误: 找不到符号
                total += rental.getPrice();
                               ^
  符号:   方法 getPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:69: 错误: 找不到符号
        for (Rental rental : Rentals) {
                             ^
  符号:   变量 Rentals
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:71: 错误: 找不到符号
                rental.getDueDate() < rental.getCheckOutDate()) {
                      ^
  符号:   方法 getDueDate()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:79: 错误: 找不到符号
        Map<String, Integer> countMap = new HashMap<>();
                                            ^
  符号:   类 HashMap
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:80: 错误: 找不到符号
        for (Customer customer : Customers) {
                                 ^
  符号:   变量 Customers
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:90: 错误: 无法推断Store.MyPair的类型参数
            sortedTapes.add(new MyPair<>(count, tape));
                                      ^
  原因: 无法将 '<>' 与非泛型类Store.MyPair一起使用
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:92: 错误: 找不到符号
        Collections.sort(sortedTapes, new Comparator<MyPair>() {
                                          ^
  符号:   类 Comparator
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:94: 错误: 类型Store.MyPair不带有参数
            public int compare(MyPair<?> a, MyPair<?> b) {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:94: 错误: 类型Store.MyPair不带有参数
            public int compare(MyPair<?> a, MyPair<?> b) {
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:93: 错误: 方法不会覆盖或实现超类型的方法
            @Override
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:99: 错误: 不兼容的类型: Tape无法转换为Store.MyPair
        for (MyPair pair : sortedTapes) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:155: 错误: 无法将类 Tape中的构造器 Tape应用到给定类型;
        requestedTapes.add(new Tape(null, null, null, null, null, null, null));
                           ^
  需要: String,int,double,Date
  找到:    <空值>,<空值>,<空值>,<空值>,<空值>,<空值>,<空值>
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:244: 错误: 找不到符号
        store.addTape(new Tape("Tape 1", 5, 10.0, new Date(2023, 1, 15)));
                                                      ^
  符号:   类 Date
  位置: 类 CustomerRequest
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample1\src\FJC.java:245: 错误: 找不到符号
        store.addTape(new Tape("Tape 2", 10, 15.0, new Date(2023, 1, 10)));
                                                       ^
  符号:   类 Date
  位置: 类 CustomerRequest
29 个错误
=== END COMPILE LOG ===*/
