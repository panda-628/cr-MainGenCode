import java.util.Date;
import java.util.List;

 class MusicalStore {
    private List<Customer> customers;
    private List<Tape> tapes;
    private List<Rental> rentals;
    private double totalRevenue;

    // Getter and setter for customers, tapes, rentals, and totalRevenue

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Double value representing total revenue rounded to 2 decimal places. Return 0.00 if there are no rentals.
     */
public MusicalStore() {
    }
    public double calculateTotalRevenue() {
        // Method implementation
        // Calculate total revenue from all rentals
        return totalRevenue;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return List of overdue notifications for each overdue rental. Returns null (not an empty list) when no overdue rentals exist.
     */
    public List<String> findOverdueCustomers() {
        // Method implementation
        // Find customers with overdue tapes and create notifications
        return null;
    }

    /**
     * Determine the number of available tapes.
     * @return Number of available tapes. Returns 0 when no tapes are available.
     */
    public int determineAvailableTapes() {
        // Method implementation
        // Determine the number of available tapes
        return tapes.size();
    }

    /**
     * Calculate the average rental price for a store.
     * @return Double value representing the average price if there are rentals. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        // Method implementation
        // Calculate the average rental price
        return 0.0;
    }

    /**
     * Find tapes requested by most customers.
     * @return List of tapes requested by most customers. Return an empty list (not null) when no requests exist.
     */
    public List<Tape> findTapesRequestedByMostCustomers() {
        // Method implementation
        // Find tapes requested by most customers
        return null;
    }
}

 class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

    // Getter and setter for name, address, and rentals

public Customer() {
    }
    public void requestTape(Tape tape) {
        // Method implementation
        // Customer requests a tape
    }
}

 class Tape {
    private String title;
    private double rentalPrice;
    private boolean available;

    // Getter and setter for title, rentalPrice, and available

public Tape() {
    }
    public double getRentalPrice() {
        // Method implementation
        // Get the rental price of the tape
        return rentalPrice;
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private Date dueDate;
    private boolean returned;

    // Getter and setter for customer, tape, dueDate, and returned

public Rental() {
    }
    public void returnTape() {
        // Method implementation
        // Customer returns the tape
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:15:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
