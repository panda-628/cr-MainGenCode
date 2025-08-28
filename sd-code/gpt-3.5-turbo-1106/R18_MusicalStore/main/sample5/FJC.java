import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class MusicalStore {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;
    
    // Getter and setter methods for tapes, customers, and rentals
    
    /**
     * Calculate total revenue from all rentals for a store.
     * @return Double value representing total revenue rounded to 2 decimal places.
     */
public MusicalStore() {
    }
    public double calculateTotalRevenue() {
        double totalRevenue = 0.00;
        for (Rental rental : rentals) {
            totalRevenue += rental.getRentalPrice();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }
    
    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return List of overdue notifications for each overdue rental.
     */
    public List<String> findOverdueTapes() {
        List<String> overdueNotifications = new ArrayList<>();
        Date currentDate = new Date();
        for (Rental rental : rentals) {
            if (!rental.isReturned() && rental.getDueDate().before(currentDate)) {
                String notification = "Overdue notice for tape " + rental.getTape().getTitle() + " sent to customer " + rental.getCustomer().getName();
                overdueNotifications.add(notification);
            }
        }
        return overdueNotifications;
    }
    
    /**
     * Determine the number of available tapes.
     * @return Number of available tapes.
     */
    public int determineAvailableTapes() {
        int availableTapes = 0;
        for (Tape tape : tapes) {
            if (!tape.isRented()) {
                availableTapes++;
            }
        }
        return availableTapes;
    }
    
    /**
     * Calculate the average rental price for a store.
     * @return Double value representing the average rental price if there are rentals.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalRentalPrice = 0.0;
        for (Rental rental : rentals) {
            totalRentalPrice += rental.getRentalPrice();
        }
        return totalRentalPrice / rentals.size();
    }
    
    /**
     * Find tapes requested by most customers.
     * @return List of tapes with the highest number of customer requests.
     */
    public List<Tape> findTapesRequestedByMostCustomers() {
        List<Tape> mostRequestedTapes = new ArrayList<>();
        int maxRequests = 0;
        for (Tape tape : tapes) {
            if (tape.getCustomerRequests() > maxRequests) {
                mostRequestedTapes.clear();
                mostRequestedTapes.add(tape);
                maxRequests = tape.getCustomerRequests();
            } else if (tape.getCustomerRequests() == maxRequests) {
                mostRequestedTapes.add(tape);
            }
        }
        return mostRequestedTapes;
    }
}

 class Tape {
    private String title;
    private boolean rented;
    private int customerRequests;
    
    // Getter and setter methods for title, rented, and customerRequests
    
    // Other methods and fields as needed
public Tape() {
    }
}

 class Customer {
    private String name;
    private String address;
    
    // Getter and setter methods for name and address
    
    // Other methods and fields as needed
public Customer() {
    }
}

 class Rental {
    private Tape tape;
    private Customer customer;
    private Date dueDate;
    private double rentalPrice;
    private boolean returned;
    
    // Getter and setter methods for tape, customer, dueDate, rentalPrice, and returned
    
    // Other methods and fields as needed
public Rental() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample5\src\FJC.java:19: 错误: 找不到符号
            totalRevenue += rental.getRentalPrice();
                                  ^
  符号:   方法 getRentalPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample5\src\FJC.java:32: 错误: 找不到符号
            if (!rental.isReturned() && rental.getDueDate().before(currentDate)) {
                       ^
  符号:   方法 isReturned()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample5\src\FJC.java:32: 错误: 找不到符号
            if (!rental.isReturned() && rental.getDueDate().before(currentDate)) {
                                              ^
  符号:   方法 getDueDate()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample5\src\FJC.java:33: 错误: 找不到符号
                String notification = "Overdue notice for tape " + rental.getTape().getTitle() + " sent to customer " + rental.getCustomer().getName();
                                                                         ^
  符号:   方法 getTape()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample5\src\FJC.java:33: 错误: 找不到符号
                String notification = "Overdue notice for tape " + rental.getTape().getTitle() + " sent to customer " + rental.getCustomer().getName();
                                                                                                                              ^
  符号:   方法 getCustomer()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample5\src\FJC.java:47: 错误: 找不到符号
            if (!tape.isRented()) {
                     ^
  符号:   方法 isRented()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample5\src\FJC.java:64: 错误: 找不到符号
            totalRentalPrice += rental.getRentalPrice();
                                      ^
  符号:   方法 getRentalPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample5\src\FJC.java:77: 错误: 找不到符号
            if (tape.getCustomerRequests() > maxRequests) {
                    ^
  符号:   方法 getCustomerRequests()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample5\src\FJC.java:80: 错误: 找不到符号
                maxRequests = tape.getCustomerRequests();
                                  ^
  符号:   方法 getCustomerRequests()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample5\src\FJC.java:81: 错误: 找不到符号
            } else if (tape.getCustomerRequests() == maxRequests) {
                           ^
  符号:   方法 getCustomerRequests()
  位置: 类型为Tape的变量 tape
10 个错误
=== END COMPILE LOG ===*/
