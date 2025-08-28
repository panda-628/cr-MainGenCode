import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a musical tape in the store.
 */
class Tape {
    private int id;
    private String name;
    private double rentalPrice;
    private boolean isAvailable;

public Tape() {
        this.isAvailable = true;
    }
    public Tape(int id, String name, double rentalPrice) {
        this.id = id;
        this.name = name;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getRentalPrice() { return rentalPrice; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}

/**
 * Represents a customer of the store.
 */
class Customer {
    private int id;
    private String name;
    private String address;

public Customer() {
    }
    public Customer(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
}

/**
 * Represents a rental of a tape by a customer.
 */
class Rental {
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean isReturned;

public Rental() {
        this.returnDate = null;
        this.isReturned = false;
    }
    public Rental(Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.isReturned = false;
    }

    // Getters and Setters
    public Tape getTape() { return tape; }
    public Customer getCustomer() { return customer; }
    public LocalDate getRentalDate() { return rentalDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isReturned() { return isReturned; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public void setReturned(boolean returned) { isReturned = returned; }
}

/**
 * Represents the musical store with its inventory and operations.
 */
class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addTape(Tape tape) { tapes.add(tape); }
    public void addCustomer(Customer customer) { customers.add(customer); }
    public void addRental(Rental rental) { rentals.add(rental); }

    public List<Tape> getTapes() { return tapes; }
    public List<Customer> getCustomers() { return customers; }
    public List<Rental> getRentals() { return rentals; }

    public List<Tape> getAvailableTapes() {
        List<Tape> available = new ArrayList<>();
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                available.add(tape);
            }
        }
        return available;
    }
}

/**
 * Represents a store assistant who manages tape requests and rentals.
 */
class StoreAssistant {
    private Store store;

public StoreAssistant() {
    }
    public StoreAssistant(Store store) {
        this.store = store;
    }

    /**
     * Processes a customer's tape request.
     * @param customer The requesting customer.
     * @param tapeId  The ID of the requested tape.
     * @return A message indicating the result of the request.
     */
    public String processTapeRequest(Customer customer, int tapeId) {
        for (Tape tape : store.getTapes()) {
            if (tape.getId() == tapeId && tape.isAvailable()) {
                if (tape.isAvailable()) {
                    tape.setAvailable(false);
                    LocalDate dueDate = LocalDate.now().plusWeeks(2);
                    Rental rental = new Rental(tape, customer, LocalDate.now(), dueDate);
                    store.addRental(rental);
                    return "Tape rented successfully. Due date: " + dueDate;
                }
            }
        }
        return "Tape is currently unavailable.";
    }

    /**
     * Calculates the total revenue from all rentals.
     * @return The total revenue rounded to two decimal places.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : store.getRentals()) {
            if (!rental.isReturned()) {
                total += rental.getTape().getRentalPrice();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue tapes.
     * @return A list of customers with overdue rentals, or null if none.
     */
    public List<Customer> findOverdueRentals() {
        List<Customer> overdueCustomers = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Rental rental : store.getRentals()) {
            if (!rental.isReturned() && rental.getDueDate().isBefore(today)) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Counts the number of available tapes in the store.
     * @return The count of available tapes.
     */
    public int countAvailableTapes() {
        return store.getAvailableTapes().size();
    }

    /**
     * Calculates the average rental price of tapes.
     * @return The average price, or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        List<Rental> rentals = store.getRentals();
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getRentalPrice();
        }
        return total / rentals.size();
    }

    /**
     * Finds the tapes most frequently requested by customers.
     * @return A list of the most requested tapes.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (Rental rental : store.getRentals()) {
            Tape tape = rental.getTape();
            requestCount.put(tape, requestCount.getOrDefault(tape, 0) + 1);
        }
        if (requestCount.isEmpty()) {
            return new ArrayList<>();
        }
        int maxRequests = 0;
        for (int count : requestCount.values()) {
            if (count > maxRequests) {
                maxRequests = count;
            }
        }
        List<Tape> mostRequested = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
            if (entry.getValue() == maxRequests) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }

    private boolean isBeforeToday(LocalDate date) {
        return date.isBefore(LocalDate.now());
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:46:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
