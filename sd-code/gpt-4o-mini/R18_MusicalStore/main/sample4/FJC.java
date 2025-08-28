import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a musical tape in the store.
 */
class Tape {
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private Date dueDate;
    private Customer customer;

    // Constructor
public Tape() {
        this.isAvailable = true;
    }
    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

/**
 * Represents a customer in the store.
 */
class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

    // Constructor
public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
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
     * Get overdue rentals for the customer.
     * @return A list of overdue rentals, or null if there are no overdue rentals.
     */
    public List<Rental> getOverdueRentals() {
        List<Rental> overdueRentals = new ArrayList<>();
        Date currentDate = new Date();
        for (Rental rental : rentals) {
            if (rental.getDueDate().before(currentDate) && !rental.isReturned()) {
                overdueRentals.add(rental);
            }
        }
        return overdueRentals.isEmpty() ? null : overdueRentals;
    }
}

/**
 * Represents a rental transaction in the store.
 */
class Rental {
    private Customer customer;
    private Tape tape;
    private Date rentalDate;
    private Date dueDate;
    private boolean isReturned;

    // Constructor
public Rental() {
        this.isReturned = false;
    }
    public Rental(Customer customer, Tape tape, Date rentalDate, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.isReturned = false;
    }

    // Getters and Setters
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isReturned() {
        return isReturned;
    }

    public void setReturned(boolean returned) {
        isReturned = returned;
    }
}

/**
 * Represents the store assistant who manages tape rentals.
 */
class StoreAssistant {
    private List<Tape> tapes;

    // Constructor
    public StoreAssistant() {
        this.tapes = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Check if a requested tape is available for rental.
     * @param title Title of the requested tape.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(String title) {
        for (Tape tape : tapes) {
            if (tape.getTitle().equalsIgnoreCase(title) && tape.isAvailable()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Record a rental by updating the rental list and tape status.
     * @param rental The rental transaction to record.
     */
    public void recordRental(Rental rental) {
        rental.getTape().setAvailable(false);
        rental.getCustomer().addRental(rental);
    }

    /**
     * Calculate the total revenue from all rentals.
     * @return Total revenue rounded to 2 decimal places, or 0.00 if no rentals exist.
     */
    public double calculateTotalRevenue(List<Rental> rentals) {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (!rental.isReturned()) {
                totalRevenue += rental.getTape().getRentalPrice();
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }
}

/**
 * Represents the store management that handles administrative tasks.
 */
class StoreManagement {
    private List<Rental> rentals;

    // Constructor
    public StoreManagement() {
        this.rentals = new ArrayList<>();
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Calculate the average rental price for the store.
     * @return The average rental price, or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getRentalPrice();
        }
        return Math.round((total / rentals.size()) * 100.0) / 100.0;
    }

    /**
     * Find and create overdue notifications for customers with overdue rentals.
     * @return A list of overdue notifications, or null if no overdue rentals exist.
     */
    public List<String> findOverdueNotifications() {
        List<String> notifications = new ArrayList<>();
        Date currentDate = new Date();
        for (Rental rental : rentals) {
            if (rental.getDueDate().before(currentDate) && !rental.isReturned()) {
                String notification = "Overdue notice for " + rental.getCustomer().getName() + 
                                      " for tape " + rental.getTape().getTitle() + 
                                      " due on " + rental.getDueDate();
                notifications.add(notification);
            }
        }
        return notifications.isEmpty() ? null : notifications;
    }

    /**
     * Find tapes that are requested by the most customers.
     * @param tapes All tapes in the store.
     * @return A list of most requested tapes, or an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes(List<Tape> tapes) {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (Rental rental : rentals) {
            requestCount.put(rental.getTape(), requestCount.getOrDefault(rental.getTape(), 0) + 1);
        }
        int maxRequests = 0;
        List<Tape> mostRequested = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
            if (entry.getValue() > maxRequests) {
                mostRequested.clear();
                mostRequested.add(entry.getKey());
                maxRequests = entry.getValue();
            } else if (entry.getValue() == maxRequests) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:08:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
