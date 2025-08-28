import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        this.rentals.add(rental);
    }
}

/**
 * Represents a musical tape available in the store.
 */
class Tape {
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private int requestCount;

public Tape() {
        this.isAvailable = true;
        this.requestCount = 0;
    }
    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.requestCount = 0;
    }

    public String getTitle() {
        return title;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public int getRequestCount() {
        return requestCount;
    }

    public void incrementRequestCount() {
        this.requestCount++;
    }
}

/**
 * Represents a rental transaction between a customer and a tape.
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

    public Date getDueDate() {
        return dueDate;
    }
}

/**
 * Represents the musical store.
 */
class Store {
    private List<Tape> tapes;
    private List<Rental> rentals;

    public Store() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        this.tapes.add(tape);
    }

    public void recordRental(Rental rental) {
        this.rentals.add(rental);
        rental.getTape().setAvailable(false);
        rental.getTape().incrementRequestCount();
        rental.getCustomer().addRental(rental);
    }

    /**
     * Calculate total revenue from all rentals for the store.
     * @return Double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            totalRevenue += rental.getTape().getRentalPrice();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return List of overdue notifications for each customer. Returns null when no overdue rentals exist.
     */
    public List<String> findOverdueCustomers() {
        List<String> overdueNotifications = new ArrayList<>();
        Date currentDate = new Date();
        for (Rental rental : rentals) {
            if (!rental.getTape().isAvailable() && rental.getDueDate().before(currentDate)) {
                overdueNotifications.add("Overdue notice for: " + rental.getCustomer().getName() + " for tape: " + rental.getTape().getTitle());
            }
        }
        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Determine the number of available tapes.
     * @return Number of available tapes. Returns 0 when no tapes are available.
     */
    public int countAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average rental price for the store.
     * @return Double value representing the average rental price. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrice = 0.0;
        for (Rental rental : rentals) {
            totalPrice += rental.getTape().getRentalPrice();
        }
        return Math.round((totalPrice / rentals.size()) * 100.0) / 100.0;
    }

    /**
     * Find tapes requested by most customers.
     * @return List of tapes with the highest number of customer requests. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        int maxRequests = 0;
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Tape tape : tapes) {
            if (tape.getRequestCount() > maxRequests) {
                maxRequests = tape.getRequestCount();
                mostRequestedTapes.clear();
                mostRequestedTapes.add(tape);
            } else if (tape.getRequestCount() == maxRequests) {
                mostRequestedTapes.add(tape);
            }
        }
        return mostRequestedTapes;
    }
}

/**
 * Represents the store assistant who handles customer requests.
 */
class StoreAssistant {
    private Store store;

public StoreAssistant() {
    }
    public StoreAssistant(Store store) {
        this.store = store;
    }

    /**
     * Check the availability of the requested tape.
     * @param tape The tape to check for availability.
     * @return True if the tape is available for rent, false otherwise.
     */
    public boolean checkTapeAvailability(Tape tape) {
        return tape.isAvailable();
    }

    /**
     * Search for the rental price of the available tape.
     * @param tape The tape to check the rental price for.
     * @return The rental price of the tape if available, or -1 if not available.
     */
    public double searchRentalPrice(Tape tape) {
        return tape.isAvailable() ? tape.getRentalPrice() : -1;
    }
}

/**
 * Represents the store management who handles price changes and new tape submissions.
 */
class StoreManagement {
    private Store store;

public StoreManagement() {
    }
    public StoreManagement(Store store) {
        this.store = store;
    }

    public void submitNewTape(Tape tape) {
        store.addTape(tape);
    }

    public void submitPriceChange(Tape tape, double newPrice) {
        if (store.tapes.contains(tape)) {
            tape.setRentalPrice(newPrice);
        }
    }
}

/**
 * Represents the store administration that produces rental reports.
 */
class StoreAdministration {
    private Store store;

public StoreAdministration() {
    }
    public StoreAdministration(Store store) {
        this.store = store;
    }

    public void produceRentalReport() {
        // Implementation for producing a rental report
    }
}

// Example usage
 class MusicalStoreApp {
public MusicalStoreApp() {
    }
    public static void main(String[] args) {
        Store store = new Store();
        StoreAssistant assistant = new StoreAssistant(store);
        StoreManagement management = new StoreManagement(store);

        Tape tape1 = new Tape("Greatest Hits", 2.99);
        Tape tape2 = new Tape("Classical Favorites", 3.49);

        management.submitNewTape(tape1);
        management.submitNewTape(tape2);

        Customer customer = new Customer("John Doe", "123 Main St");
        Date rentalDate = new Date();
        Date dueDate = new Date(rentalDate.getTime() + 7 * 24 * 60 * 60 * 1000); // One week later

        Rental rental = new Rental(customer, tape1, rentalDate, dueDate);
        store.recordRental(rental);
        
        // Check total revenue
        System.out.println("Total Revenue: $" + store.calculateTotalRevenue());
        
        // Check available tapes
        System.out.println("Available Tapes: " + store.countAvailableTapes());
        
        // Check overdue customers
        System.out.println("Overdue Customers: " + store.findOverdueCustomers());
        
        // Check average rental price
        System.out.println("Average Rental Price: $" + store.calculateAverageRentalPrice());
        
        // Find most requested tapes
        System.out.println("Most Requested Tapes: " + store.findMostRequestedTapes().size());
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:40:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample7\src\FJC.java:259: 错误: tapes 在 Store 中是 private 访问控制
        if (store.tapes.contains(tape)) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample7\src\FJC.java:260: 错误: 找不到符号
            tape.setRentalPrice(newPrice);
                ^
  符号:   方法 setRentalPrice(double)
  位置: 类型为Tape的变量 tape
2 个错误
=== END COMPILE LOG ===*/
