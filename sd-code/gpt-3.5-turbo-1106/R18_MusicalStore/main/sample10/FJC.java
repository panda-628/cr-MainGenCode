import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Class representing a musical store.
 */
 class MusicalStore {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    // Constructor
    public MusicalStore() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    // Getter and setter methods for tapes, customers, and rentals

    /**
     * Calculate total revenue from all rentals for the store.
     * @return Double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.00;
        for (Rental rental : rentals) {
            totalRevenue += rental.getRentalPrice();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;  // rounding to 2 decimal places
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
                String notification = "Customer " + rental.getCustomer().getName() + " has an overdue tape.";
                overdueNotifications.add(notification);
            }
        }
        return overdueNotifications;
    }

    /**
     * Determine the number of available tapes.
     * @return Number of available tapes.
     */
    public int getNumberOfAvailableTapes() {
        int availableTapes = 0;
        for (Tape tape : tapes) {
            if (!tape.isRented()) {
                availableTapes++;
            }
        }
        return availableTapes;
    }

    /**
     * Calculate the average rental price for the store.
     * @return Double value representing the average price if there are rentals.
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
        // Logic to find tapes requested by most customers
    }
}

/**
 * Class representing a musical tape.
 */
 class Tape {
    private String title;
    private boolean rented;

    // Getter and setter methods for title and rented

    // Other methods as needed
public Tape() {
    }
}

/**
 * Class representing a customer.
 */
 class Customer {
    private String name;
    private String address;

    // Getter and setter methods for name and address

    // Other methods as needed
public Customer() {
    }
}

/**
 * Class representing a rental.
 */
 class Rental {
    private Customer customer;
    private Tape tape;
    private double rentalPrice;
    private Date dueDate;
    private boolean returned;

    // Getter and setter methods for customer, tape, rentalPrice, dueDate, and returned

    // Other methods as needed
public Rental() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample10\src\FJC.java:29: 错误: 找不到符号
            totalRevenue += rental.getRentalPrice();
                                  ^
  符号:   方法 getRentalPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample10\src\FJC.java:42: 错误: 找不到符号
            if (!rental.isReturned() && rental.getDueDate().before(currentDate)) {
                       ^
  符号:   方法 isReturned()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample10\src\FJC.java:42: 错误: 找不到符号
            if (!rental.isReturned() && rental.getDueDate().before(currentDate)) {
                                              ^
  符号:   方法 getDueDate()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample10\src\FJC.java:43: 错误: 找不到符号
                String notification = "Customer " + rental.getCustomer().getName() + " has an overdue tape.";
                                                          ^
  符号:   方法 getCustomer()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample10\src\FJC.java:57: 错误: 找不到符号
            if (!tape.isRented()) {
                     ^
  符号:   方法 isRented()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample10\src\FJC.java:74: 错误: 找不到符号
            totalRentalPrice += rental.getRentalPrice();
                                      ^
  符号:   方法 getRentalPrice()
  位置: 类型为Rental的变量 rental
6 个错误
=== END COMPILE LOG ===*/
