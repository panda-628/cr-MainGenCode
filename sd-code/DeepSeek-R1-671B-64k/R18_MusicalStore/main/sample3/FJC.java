import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Represents a musical store that manages tapes, rentals, and customer
 * requests.
 */
class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<TapeRequest> tapeRequests = new ArrayList<>();

    /**
     * Adds a tape to the store.
     * 
     * @param tape The tape to be added
     */
public Store() {
    }
    public void addTape(Tape tape) {
        if (tape != null && !tapes.contains(tape)) {
            tapes.add(tape);
        }
    }

    /**
     * Removes a tape from the store.
     * 
     * @param tape The tape to be removed
     */
    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    /**
     * Adds a rental to the store.
     * 
     * @param rental The rental to be added
     */
    public void addRental(Rental rental) {
        if (rental != null && !rentals.contains(rental)) {
            rentals.add(rental);
            rental.getTape().setAvailable(false);
        }
    }

    /**
     * Removes a rental from the store.
     * 
     * @param rental The rental to be removed
     */
    public void removeRental(Rental rental) {
        if (rentals.remove(rental)) {
            rental.getTape().setAvailable(true);
        }
    }

    /**
     * Adds a tape request to the store.
     * 
     * @param tapeRequest The tape request to be added
     */
    public void addTapeRequest(TapeRequest tapeRequest) {
        if (tapeRequest != null && !tapeRequests.contains(tapeRequest)) {
            tapeRequests.add(tapeRequest);
        }
    }

    /**
     * Removes a tape request from the store.
     * 
     * @param tapeRequest The tape request to be removed
     */
    public void removeTapeRequest(TapeRequest tapeRequest) {
        tapeRequests.remove(tapeRequest);
    }

    // Getters and setters
    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<TapeRequest> getTapeRequests() {
        return tapeRequests;
    }

    public void setTapeRequests(List<TapeRequest> tapeRequests) {
        this.tapeRequests = tapeRequests;
    }

    /**
     * Calculate total revenue from all rentals for the store.
     * Sums the price of all rentals and rounds the result to 2 decimal places.
     * 
     * @return A double value representing total revenue rounded to 2 decimal
     *         places.
     *         Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double total = rentals.stream()
                .mapToDouble(Rental::getPrice)
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each
     * overdue rental.
     * Identifies rentals that are unreturned and have a due date strictly before
     * the current date.
     * 
     * @param currentDate The date used to determine overdue status (format:
     *                    yyyy-MM-dd)
     * @return List of OverdueNotice objects for each overdue rental,
     *         or null if no overdue rentals exist.
     */
    public List<OverdueNotice> findOverdueRentals(LocalDate currentDate) {
        List<Rental> overdueRentals = rentals.stream()
                .filter(rental -> !rental.isReturned() && rental.getDueDate().isBefore(currentDate))
                .collect(Collectors.toList());

        if (overdueRentals.isEmpty()) {
            return null;
        }

        return overdueRentals.stream()
                .map(rental -> new OverdueNotice(rental.getCustomer(), rental))
                .collect(Collectors.toList());
    }

    /**
     * Determine the number of available tapes in the store.
     * 
     * @return The count of tapes marked as available. Returns 0 when no tapes are
     *         available.
     */
    public int getAvailableTapesCount() {
        return (int) tapes.stream()
                .filter(Tape::isAvailable)
                .count();
    }

    /**
     * Calculate the average rental price for the store.
     * 
     * @return A double value representing the average rental price.
     *         Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }

        double total = calculateTotalRevenue();
        return Math.round((total / rentals.size()) * 100.0) / 100.0;
    }

    /**
     * Find tapes requested by the most customers.
     * Identifies tape(s) with the highest number of customer requests.
     * 
     * @return List of most requested tapes. Returns an empty list (not null) when
     *         no requests exist.
     */
    public List<Tape> getMostRequestedTapes() {
        if (tapeRequests.isEmpty()) {
            return new ArrayList<>();
        }

        Map<Tape, Long> requestCounts = tapeRequests.stream()
                .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()));

        long maxCount = requestCounts.values().stream()
                .max(Comparator.naturalOrder())
                .orElse(0L);

        return requestCounts.entrySet().stream()
                .filter(entry -> entry.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}

/**
 * Represents a musical tape in the store.
 */
class Tape {
    private String id;
    private String title;
    private double rentalPrice;
    private boolean isAvailable = true;

public Tape() {
    }
    public Tape(String id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Tape tape = (Tape) o;
        return Objects.equals(id, tape.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a customer of the musical store.
 */
class Customer {
    private String id;
    private String name;
    private String address;

public Customer() {
    }
    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Customer customer = (Customer) o;
        return Objects.equals(id, customer.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a rental transaction for a tape.
 */
class Rental {
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double price;

public Rental() {
    }
    public Rental(Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate, double price) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.price = price;
    }

    // Getters and setters
    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isReturned() {
        return returnDate != null;
    }
}

/**
 * Represents a customer request for a specific tape.
 */
class TapeRequest {
    private Tape tape;
    private Customer customer;

public TapeRequest() {
    }
    public TapeRequest(Tape tape, Customer customer) {
        this.tape = tape;
        this.customer = customer;
    }

    // Getters and setters
    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

/**
 * Represents an overdue rental notice for a customer.
 */
class OverdueNotice {
    private Customer customer;
    private Rental rental;

public OverdueNotice() {
    }
    public OverdueNotice(Customer customer, Rental rental) {
        this.customer = customer;
        this.rental = rental;
    }

    // Getters and setters
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Rental getRental() {
        return rental;
    }

    public void setRental(Rental rental) {
        this.rental = rental;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 19:07:35
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
