import java.util.List;

 class MusicalStore {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    // Getter and setter methods for all private fields

    /**
     * Calculate total revenue from all rentals for a store
     * @return total revenue rounded to 2 decimal places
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
     * Find customers with overdue tapes and create an overdue notification for each overdue rental
     * @return List of overdue notifications
     */
    public List<Notification> findOverdueCustomers() {
        List<Notification> overdueNotifications = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.isOverdue()) {
                Notification notification = new Notification(rental.getCustomer(), "Overdue notice for tape: " + rental.getTape().getTitle());
                overdueNotifications.add(notification);
            }
        }
        return overdueNotifications;
    }

    /**
     * Determine the number of available tapes
     * @return Number of available tapes
     */
    public int getAvailableTapesCount() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average rental price for a store
     * @return Average rental price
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
     * Find tapes requested by most customers
     * @return List of tapes with the highest number of customer requests
     */
    public List<Tape> findTapesWithMostRequests() {
        // Implementation logic to find tapes with most requests
    }
}

 class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

    // Getter and setter methods for all private fields
public Customer() {
    }
}

 class Tape {
    private String title;
    private boolean available;
    private double rentalPrice;
    private List<Rental> rentals;

    // Getter and setter methods for all private fields
public Tape() {
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private String dueDate;

    // Getter and setter methods for all private fields

public Rental() {
    }
    public boolean isOverdue() {
        // Implementation logic to check if rental is overdue
    }

    public double getRentalPrice() {
        return tape.getRentalPrice();
    }
}

 class Notification {
    private Customer customer;
    private String message;

    // Getter and setter methods for all private fields
public Notification() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample1\src\FJC.java:27: 错误: 找不到符号
        List<Notification> overdueNotifications = new ArrayList<>();
                                                      ^
  符号:   类 ArrayList
  位置: 类 MusicalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample1\src\FJC.java:30: 错误: 找不到符号
                Notification notification = new Notification(rental.getCustomer(), "Overdue notice for tape: " + rental.getTape().getTitle());
                                                                                                                       ^
  符号:   方法 getTape()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample1\src\FJC.java:30: 错误: 找不到符号
                Notification notification = new Notification(rental.getCustomer(), "Overdue notice for tape: " + rental.getTape().getTitle());
                                                                   ^
  符号:   方法 getCustomer()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample1\src\FJC.java:44: 错误: 找不到符号
            if (tape.isAvailable()) {
                    ^
  符号:   方法 isAvailable()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R18_MusicalStore_sample1\src\FJC.java:104: 错误: 找不到符号
        return tape.getRentalPrice();
                   ^
  符号:   方法 getRentalPrice()
  位置: 类型为Tape的变量 tape
5 个错误
=== END COMPILE LOG ===*/
