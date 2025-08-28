import java.util.Date;
import java.util.List;

 class MusicalStore {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    // Getters and setters for tapes, customers, and rentals

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Total revenue rounded to 2 decimal places.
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
    public List<OverdueNotification> findOverdueCustomers() {
        List<OverdueNotification> overdueNotifications = new ArrayList<>();
        Date currentDate = new Date();
        for (Rental rental : rentals) {
            if (rental.getDueDate().before(currentDate)) {
                Customer customer = rental.getCustomer();
                overdueNotifications.add(new OverdueNotification(customer, rental.getTape()));
            }
        }
        return overdueNotifications;
    }

    /**
     * Determine the number of available tapes.
     * @return Number of available tapes.
     */
    public int getAvailableTapesCount() {
        int availableTapesCount = 0;
        for (Tape tape : tapes) {
            if (!tape.isRented()) {
                availableTapesCount++;
            }
        }
        return availableTapesCount;
    }

    /**
     * Calculate the average rental price for a store.
     * @return Average rental price.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        } else {
            double totalRentalPrice = 0.0;
            for (Rental rental : rentals) {
                totalRentalPrice += rental.getRentalPrice();
            }
            return totalRentalPrice / rentals.size();
        }
    }

    /**
     * Find tapes requested by most customers.
     * @return List of tapes requested by most customers.
     */
    public List<Tape> findMostRequestedTapes() {
        // Logic to find tapes requested by most customers
    }
}

 class Tape {
    private String title;
    private boolean rented;

    // Getters and setters for title and rented

    // Other methods and fields
public Tape() {
    }
}

 class Customer {
    private String name;
    private String address;

    // Getters and setters for name and address

    // Other methods and fields
public Customer() {
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private Date dueDate;
    private double rentalPrice;

    // Getters and setters for customer, tape, dueDate, and rentalPrice

    // Other methods and fields
public Rental() {
    }
}

 class OverdueNotification {
    private Customer customer;
    private Tape tape;
    private Date notificationDate;

    // Getters and setters for customer, tape, and notificationDate

    // Other methods and fields
public OverdueNotification() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample9\src\FJC.java:18: 错误: 找不到符号
            totalRevenue += rental.getRentalPrice();
                                  ^
  符号:   方法 getRentalPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample9\src\FJC.java:28: 错误: 找不到符号
        List<OverdueNotification> overdueNotifications = new ArrayList<>();
                                                             ^
  符号:   类 ArrayList
  位置: 类 MusicalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample9\src\FJC.java:31: 错误: 找不到符号
            if (rental.getDueDate().before(currentDate)) {
                      ^
  符号:   方法 getDueDate()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample9\src\FJC.java:32: 错误: 找不到符号
                Customer customer = rental.getCustomer();
                                          ^
  符号:   方法 getCustomer()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample9\src\FJC.java:33: 错误: 找不到符号
                overdueNotifications.add(new OverdueNotification(customer, rental.getTape()));
                                                                                 ^
  符号:   方法 getTape()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample9\src\FJC.java:46: 错误: 找不到符号
            if (!tape.isRented()) {
                     ^
  符号:   方法 isRented()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample9\src\FJC.java:63: 错误: 找不到符号
                totalRentalPrice += rental.getRentalPrice();
                                          ^
  符号:   方法 getRentalPrice()
  位置: 类型为Rental的变量 rental
7 个错误
=== END COMPILE LOG ===*/
