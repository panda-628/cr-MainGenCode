import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class MusicalStore {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    // Getters and Setters

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Double value representing total revenue rounded to 2 decimal places. Return 0.00 if there are no rentals.
     */
public MusicalStore() {
    }
    public double calculateTotalRevenue() {
        double totalRevenue = 0.00;
        for (Rental rental : rentals) {
            totalRevenue += rental.getPrice();
        }
        return totalRevenue;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return List of customers with overdue tapes.
     */
    public List<Customer> findCustomersWithOverdueTapes() {
        List<Customer> overdueCustomers = new ArrayList<>();
        Date currentDate = new Date();
        for (Rental rental : rentals) {
            if (rental.getDueDate().before(currentDate)) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers;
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
     * @return Double value representing the average price if there are rentals. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        double totalPrice = 0.0;
        int count = 0;
        for (Rental rental : rentals) {
            totalPrice += rental.getPrice();
            count++;
        }
        if (count > 0) {
            return totalPrice / count;
        } else {
            return 0.0;
        }
    }

    /**
     * Find tapes requested by most customers.
     * @return List of tapes requested by most customers. Return an empty list when no requests exist.
     */
    public List<Tape> findTapesRequestedByMostCustomers() {
        // Logic to find tapes requested by most customers
        return new ArrayList<>();
    }
}

 class Tape {
    private String title;
    private String artist;
    private boolean rented;

    // Getters and Setters
public Tape() {
    }
}

 class Customer {
    private String name;
    private String address;

    // Getters and Setters
public Customer() {
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private Date dueDate;
    private double price;

    // Getters and Setters
public Rental() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample2\src\FJC.java:19: 错误: 找不到符号
            totalRevenue += rental.getPrice();
                                  ^
  符号:   方法 getPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample2\src\FJC.java:32: 错误: 找不到符号
            if (rental.getDueDate().before(currentDate)) {
                      ^
  符号:   方法 getDueDate()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample2\src\FJC.java:33: 错误: 找不到符号
                overdueCustomers.add(rental.getCustomer());
                                           ^
  符号:   方法 getCustomer()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample2\src\FJC.java:46: 错误: 找不到符号
            if (!tape.isRented()) {
                     ^
  符号:   方法 isRented()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample2\src\FJC.java:61: 错误: 找不到符号
            totalPrice += rental.getPrice();
                                ^
  符号:   方法 getPrice()
  位置: 类型为Rental的变量 rental
5 个错误
=== END COMPILE LOG ===*/
