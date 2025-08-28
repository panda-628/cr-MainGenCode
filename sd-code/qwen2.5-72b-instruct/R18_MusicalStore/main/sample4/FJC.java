import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Represents a musical tape in the store.
 */
class Tape {
    private String id;
    private String title;
    private BigDecimal rentalPrice;
    private boolean isAvailable;
    private int requestCount;

public Tape() {
        this.isAvailable = true;
        this.requestCount = 0;
    }
    public Tape(String id, String title, BigDecimal rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.requestCount = 0;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public BigDecimal getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(BigDecimal rentalPrice) {
        this.rentalPrice = rentalPrice;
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

    /**
     * Increments the request count for the tape.
     */
    public void incrementRequestCount() {
        this.requestCount++;
    }
}

/**
 * Represents a customer in the store.
 */
class Customer {
    private String id;
    private String name;
    private String address;
    private List<Tape> rentedTapes;

public Customer() {
        this.rentedTapes = new ArrayList<>();
    }
    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.rentedTapes = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Tape> getRentedTapes() {
        return Collections.unmodifiableList(rentedTapes);
    }

    /**
     * Adds a tape to the customer's rented tapes list.
     * @param tape The tape to be added.
     */
    public void addRentedTape(Tape tape) {
        rentedTapes.add(tape);
    }

    /**
     * Removes a tape from the customer's rented tapes list.
     * @param tape The tape to be removed.
     */
    public void removeRentedTape(Tape tape) {
        rentedTapes.remove(tape);
    }
}

/**
 * Represents a rental transaction in the store.
 */
class Rental {
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;

public Rental() {
    }
    public Rental(Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
    }

    // Getters
    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    /**
     * Checks if the rental is overdue.
     * @return True if the rental is overdue, false otherwise.
     */
    public boolean isOverdue() {
        return LocalDate.now().isAfter(dueDate);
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

    // Getters
    public List<Tape> getTapes() {
        return Collections.unmodifiableList(tapes);
    }

    public List<Rental> getRentals() {
        return Collections.unmodifiableList(rentals);
    }

    /**
     * Adds a tape to the store.
     * @param tape The tape to be added.
     */
    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Records a rental by updating the rental list and marking the tape as unavailable.
     * @param tape The tape being rented.
     * @param customer The customer renting the tape.
     * @param rentalDate The rental date.
     * @param dueDate The due date.
     */
    public void recordRental(Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        tape.setAvailable(false);
        customer.addRentedTape(tape);
        rentals.add(new Rental(tape, customer, rentalDate, dueDate));
    }

    /**
     * Calculates the total revenue from all rentals for the store.
     * @return A double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        BigDecimal totalRevenue = rentals.stream()
                .map(rental -> rental.getTape().getRentalPrice())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return totalRevenue.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * Finds customers with overdue tapes and creates an overdue notification for each overdue rental.
     * @return A list of overdue rentals, or null if there are no overdue rentals.
     */
    public List<Rental> findOverdueRentals() {
        List<Rental> overdueRentals = rentals.stream()
                .filter(Rental::isOverdue)
                .toList();
        return overdueRentals.isEmpty() ? null : overdueRentals;
    }

    /**
     * Counts the number of available tapes in the store.
     * @return The number of available tapes.
     */
    public int countAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculates the average rental price for the store.
     * @return A double value representing the average rental price, or 0.0 if there are no rentals.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        BigDecimal totalRevenue = rentals.stream()
                .map(rental -> rental.getTape().getRentalPrice())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal average = totalRevenue.divide(BigDecimal.valueOf(rentals.size()), 2, RoundingMode.HALF_UP);
        return average.doubleValue();
    }

    /**
     * Finds tapes requested by the most customers.
     * @return A list of tapes with the highest request count, or an empty list if there are no requests.
     */
    public List<Tape> findMostRequestedTapes() {
        if (tapes.isEmpty()) {
            return Collections.emptyList();
        }
        int maxRequests = tapes.stream()
                .mapToInt(Tape::getRequestCount)
                .max()
                .orElse(0);
        return tapes.stream()
                .filter(tape -> tape.getRequestCount() == maxRequests)
                .toList();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:07:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
