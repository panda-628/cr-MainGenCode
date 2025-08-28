import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a customer of the musical store.
 */
class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Get overdue rentals for this customer.
     * @return List of overdue rentals.
     */
    public List<Rental> getOverdueRentals() {
        return rentals.stream()
            .filter(Rental::isOverdue)
            .collect(Collectors.toList());
    }
}

/**
 * Represents a musical tape available for rent.
 */
class Tape {
    private String title;
    private double dailyPrice;
    private boolean isAvailable;
    private int requests;

public Tape() {
        this.isAvailable = true;
        this.requests = 0;
    }
    public Tape(String title, double dailyPrice) {
        this.title = title;
        this.dailyPrice = dailyPrice;
        this.isAvailable = true;
        this.requests = 0;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void markAsRented() {
        this.isAvailable = false;
        this.requests++;
    }

    public void markAsAvailable() {
        this.isAvailable = true;
    }

    public int getRequests() {
        return requests;
    }
}

/**
 * Represents a rental transaction for a tape.
 */
class Rental {
    private Customer customer;
    private Tape tape;
    private Date rentalDate;
    private Date dueDate;

public Rental() {
    }
    public Rental(Customer customer, Tape tape, Date rentalDate, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    /**
     * Checks if the rental is overdue.
     * @return true if overdue, false otherwise.
     */
    public boolean isOverdue() {
        return new Date().after(dueDate);
    }
}

/**
 * Represents the store assistant who handles tape requests.
 */
class StoreAssistant {
    private List<Tape> tapes;

public StoreAssistant() {
    }
    public StoreAssistant(List<Tape> tapes) {
        this.tapes = tapes;
    }

    /**
     * Checks the availability of a requested tape.
     * @param tape The tape to check.
     * @return true if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(Tape tape) {
        return tape.isAvailable();
    }

    /**
     * Records a rental by updating the rental list.
     * @param customer The customer renting the tape.
     * @param tape The tape being rented.
     * @return A message indicating the rental status.
     */
    public String recordRental(Customer customer, Tape tape) {
        if (!checkTapeAvailability(tape)) {
            return "Tape is not available for rental.";
        }
        Date rentalDate = new Date();
        Date dueDate = new Date(rentalDate.getTime() + (7 * 24 * 60 * 60 * 1000)); // 1 week rental
        Rental rental = new Rental(customer, tape, rentalDate, dueDate);
        customer.addRental(rental);
        tape.markAsRented();
        return "Rental recorded successfully.";
    }

    /**
     * Generates overdue notifications for customers with overdue rentals.
     * @return List of overdue notifications, or null if none exist.
     */
    public List<String> generateOverdueNotifications() {
        List<String> notifications = new ArrayList<>();
        for (Tape tape : tapes) {
            for (Rental rental : tape.getCustomersRentals()) {
                if (rental.isOverdue()) {
                    notifications.add("Overdue notice for " + rental.getCustomer().getName() + " for tape " + tape.getTitle());
                }
            }
        }
        return notifications.isEmpty() ? null : notifications;
    }
}

/**
 * Represents store management which manages operations in the store.
 */
class StoreManagement {
    private List<Rental> rentals;

public StoreManagement() {
    }
    public StoreManagement(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Calculate total revenue from all rentals.
     * @return Total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
            .mapToDouble(rental -> rental.getTape().getDailyPrice())
            .reduce(0.0, (a, b) -> a + b)
            .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate average rental price of all rentals.
     * @return Average rental price rounded to 2 decimal places or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        return rentals.isEmpty() ? 0.0 : calculateTotalRevenue() / rentals.size();
    }

    /**
     * Find tapes requested by most customers.
     * @return List of tapes with the highest number of requests.
     */
    public List<Tape> findMostRequestedTapes() {
        int maxRequests = tapes.stream().mapToInt(Tape::getRequests).max().orElse(0);
        return tapes.stream()
            .filter(tape -> tape.getRequests() == maxRequests)
            .collect(Collectors.toList());
    }
}

/**
 * Represents store administration which generates reports.
 */
class StoreAdministration {
    private List<Rental> rentals;

public StoreAdministration() {
    }
    public StoreAdministration(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Produce a rental report.
     * @return A summary of rentals.
     */
    public String produceRentalReport() {
        StringBuilder report = new StringBuilder();
        report.append("Rental Report:\n");
        for (Rental rental : rentals) {
            report.append("Customer: " + rental.getCustomer().getName() + ", Tape: " + rental.getTape().getTitle() + ", Due Date: " + rental.getDueDate() + "\n");
        }
        return report.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:40:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample6\src\FJC.java:190: 错误: 找不到符号
            for (Rental rental : tape.getCustomersRentals()) {
                                     ^
  符号:   方法 getCustomersRentals()
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample6\src\FJC.java:218: 错误: 找不到符号
            .setScale(2, RoundingMode.HALF_UP);
                         ^
  符号:   变量 RoundingMode
  位置: 类 StoreManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample6\src\FJC.java:218: 错误: 无法取消引用double
            .setScale(2, RoundingMode.HALF_UP);
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample6\src\FJC.java:234: 错误: 找不到符号
        int maxRequests = tapes.stream().mapToInt(Tape::getRequests).max().orElse(0);
                          ^
  符号:   变量 tapes
  位置: 类 StoreManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample6\src\FJC.java:235: 错误: 找不到符号
        return tapes.stream()
               ^
  符号:   变量 tapes
  位置: 类 StoreManagement
5 个错误
=== END COMPILE LOG ===*/
