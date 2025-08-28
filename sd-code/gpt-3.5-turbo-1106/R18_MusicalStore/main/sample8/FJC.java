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
     * @return Double value representing total revenue rounded to 2 decimal places. Return 0.00 if there are no rentals.
     */
public MusicalStore() {
    }
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            totalRevenue += rental.getRentalPrice();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return List of overdue notifications for each overdue rental. Returns null when no overdue rentals exist.
     */
    public List<OverdueNotification> findOverdueTapes() {
        List<OverdueNotification> overdueNotifications = new ArrayList<>();
        Date currentDate = new Date();
        for (Rental rental : rentals) {
            if (rental.getDueDate().before(currentDate)) {
                overdueNotifications.add(new OverdueNotification(rental.getCustomer(), rental.getTape()));
            }
        }
        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Determine the number of available tapes.
     * @return Number of available tapes. Returns 0 when no tapes are available.
     */
    public int getAvailableTapesCount() {
        int count = 0;
        for (Tape tape : tapes) {
            if (!tape.isRented()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average rental price for a store.
     * @return Average rental price. Returns 0.0 when no rentals exist.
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
     * @return List of tapes requested by most customers. Returns an empty list when no requests exist.
     */
    public List<Tape> findTapesRequestedByMostCustomers() {
        List<Tape> mostRequestedTapes = new ArrayList<>();
        int maxRequests = 0;
        for (Tape tape : tapes) {
            if (tape.getRequests() > maxRequests) {
                mostRequestedTapes.clear();
                mostRequestedTapes.add(tape);
                maxRequests = tape.getRequests();
            } else if (tape.getRequests() == maxRequests) {
                mostRequestedTapes.add(tape);
            }
        }
        return mostRequestedTapes;
    }
}

 class Tape {
    private String title;
    private String artist;
    private double rentalPrice;
    private boolean rented;
    private int requests;

    // Getter and setter methods for title, artist, rentalPrice, rented, and requests

    // Other methods and fields as needed
public Tape() {
    }
}

 class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

    // Getter and setter methods for name, address, and rentals

    // Other methods and fields as needed
public Customer() {
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private Date dueDate;

    // Getter and setter methods for customer, tape, and dueDate

    // Other methods and fields as needed
public Rental() {
    }
}

 class OverdueNotification {
    private Customer customer;
    private Tape tape;

    // Getter and setter methods for customer and tape

    // Other methods and fields as needed
public OverdueNotification() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample8\src\FJC.java:19: 错误: 找不到符号
            totalRevenue += rental.getRentalPrice();
                                  ^
  符号:   方法 getRentalPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample8\src\FJC.java:32: 错误: 找不到符号
            if (rental.getDueDate().before(currentDate)) {
                      ^
  符号:   方法 getDueDate()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample8\src\FJC.java:33: 错误: 找不到符号
                overdueNotifications.add(new OverdueNotification(rental.getCustomer(), rental.getTape()));
                                                                                             ^
  符号:   方法 getTape()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample8\src\FJC.java:33: 错误: 找不到符号
                overdueNotifications.add(new OverdueNotification(rental.getCustomer(), rental.getTape()));
                                                                       ^
  符号:   方法 getCustomer()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample8\src\FJC.java:46: 错误: 找不到符号
            if (!tape.isRented()) {
                     ^
  符号:   方法 isRented()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample8\src\FJC.java:63: 错误: 找不到符号
            totalRentalPrice += rental.getRentalPrice();
                                      ^
  符号:   方法 getRentalPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample8\src\FJC.java:76: 错误: 找不到符号
            if (tape.getRequests() > maxRequests) {
                    ^
  符号:   方法 getRequests()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample8\src\FJC.java:79: 错误: 找不到符号
                maxRequests = tape.getRequests();
                                  ^
  符号:   方法 getRequests()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample8\src\FJC.java:80: 错误: 找不到符号
            } else if (tape.getRequests() == maxRequests) {
                           ^
  符号:   方法 getRequests()
  位置: 类型为Tape的变量 tape
9 个错误
=== END COMPILE LOG ===*/
