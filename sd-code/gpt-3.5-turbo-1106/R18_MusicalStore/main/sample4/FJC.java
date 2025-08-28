import java.util.ArrayList;
import java.util.List;

 class MusicalStore {
    private List<Tape> tapes = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    // Getter and setter methods for tapes, rentals, and customers

    /**
     * Calculate total revenue from all rentals for a store.
     *
     * @return Double value representing total revenue rounded to 2 decimal places. Return 0.00 if there are no rentals.
     */
public MusicalStore() {
    }
    public double calculateTotalRevenue() {
        double totalRevenue = 0.00;
        for (Rental rental : rentals) {
            totalRevenue += rental.getRentalPrice();
        }
        return totalRevenue;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     *
     * @return List of overdue notifications for each overdue rental. Return null when no overdue rentals exist.
     */
    public List<OverdueNotification> findOverdueTapes() {
        List<OverdueNotification> overdueNotifications = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.isOverdue()) {
                Customer customer = rental.getCustomer();
                overdueNotifications.add(new OverdueNotification(customer, rental));
            }
        }
        if (overdueNotifications.isEmpty()) {
            return null;
        } else {
            return overdueNotifications;
        }
    }

    /**
     * Determine the number of available tapes.
     *
     * @return Number of available tapes. Returns 0 when no tapes are available.
     */
    public int getAvailableTapesCount() {
        int availableTapes = 0;
        for (Tape tape : tapes) {
            if (!tape.isOnRental()) {
                availableTapes++;
            }
        }
        return availableTapes;
    }

    /**
     * Calculate the average rental price for a store.
     *
     * @return Double value representing the average rental price. Returns 0.0 when no rentals exist.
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
     *
     * @return List of tapes with the highest number of customer requests. Return an empty list when no requests exist.
     */
    public List<Tape> findTapesRequestedByMostCustomers() {
        // Logic to find the tapes requested by most customers
    }
}

 class Tape {
    private String title;
    private boolean onRental;

    // Getter and setter methods for title and onRental
public Tape() {
    }
}

 class Rental {
    private Tape tape;
    private Customer customer;
    private double rentalPrice;
    private String dueDate;

    // Getter and setter methods for tape, customer, rentalPrice, and dueDate

public Rental() {
    }
    public boolean isOverdue() {
        // Logic to check if the rental is overdue
    }
}

 class Customer {
    private String name;
    private String address;

    // Getter and setter methods for name and address
public Customer() {
    }
}

 class OverdueNotification {
    private Customer customer;
    private Rental rental;

    // Getter and setter methods for customer and rental
public OverdueNotification() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample4\src\FJC.java:19: 错误: 找不到符号
            totalRevenue += rental.getRentalPrice();
                                  ^
  符号:   方法 getRentalPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample4\src\FJC.java:33: 错误: 找不到符号
                Customer customer = rental.getCustomer();
                                          ^
  符号:   方法 getCustomer()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample4\src\FJC.java:34: 错误: 无法将类 OverdueNotification中的构造器 OverdueNotification应用到给定类型;
                overdueNotifications.add(new OverdueNotification(customer, rental));
                                         ^
  需要: 没有参数
  找到:    Customer,Rental
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample4\src\FJC.java:52: 错误: 找不到符号
            if (!tape.isOnRental()) {
                     ^
  符号:   方法 isOnRental()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample4\src\FJC.java:70: 错误: 找不到符号
                totalRentalPrice += rental.getRentalPrice();
                                          ^
  符号:   方法 getRentalPrice()
  位置: 类型为Rental的变量 rental
5 个错误
=== END COMPILE LOG ===*/
