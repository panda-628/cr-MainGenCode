import java.util.*;
import java.util.stream.Collectors;

/**
 * Class representing a musical tape.
 */
class Tape {
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private List<Customer> requesters;

public Tape() {
        this.isAvailable = true;
        this.requesters = new ArrayList<>();
    }
    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.requesters = new ArrayList<>();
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

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public void addRequester(Customer customer) {
        if (!requesters.contains(customer)) {
            requesters.add(customer);
        }
    }

    public List<Customer> getRequesters() {
        return requesters;
    }
}

/**
 * Class representing a customer.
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
}

/**
 * Class representing a rental transaction.
 */
class Rental {
    private Tape tape;
    private Customer customer;
    private Date rentalDate;
    private Date dueDate;
    private boolean isReturned;

public Rental() {
        this.isReturned = false;
    }
    public Rental(Tape tape, Customer customer, Date rentalDate, Date dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.isReturned = false;
    }

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public boolean isReturned() {
        return isReturned;
    }

    public void returnTape() {
        this.isReturned = true;
    }
}

/**
 * Class representing store management operations.
 */
class StoreManagement {
    private List<Rental> rentals;

    public StoreManagement() {
        this.rentals = new ArrayList<>();
    }

    /**
     * Calculate total revenue from all rentals for the store.
     * @return Double value representing total revenue rounded to 2 decimal places, or 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .filter(rental -> rental.isReturned())
                .mapToDouble(rental -> rental.getTape().getRentalPrice())
                .sum();
    }

    /**
     * Calculate average rental price for the store.
     * @return Double value representing the average price if there are rentals, or 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        return rentals.isEmpty() ? 0.0 : rentals.stream()
                .mapToDouble(rental -> rental.getTape().getRentalPrice())
                .average()
                .orElse(0.0);
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return A list of overdue notifications or null if no overdue rentals exist.
     */
    public List<String> findOverdueCustomers(Date currentDate) {
        List<String> notifications = rentals.stream()
                .filter(rental -> !rental.isReturned() && rental.getDueDate().before(currentDate))
                .map(rental -> "Overdue Notice for " + rental.getCustomer().getName() + " for tape " + rental.getTape().getTitle())
                .collect(Collectors.toList());

        return notifications.isEmpty() ? null : notifications;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }
}

/**
 * Class representing store assistant operations.
 */
class StoreAssistant {
    private List<Tape> tapes;

    public StoreAssistant() {
        this.tapes = new ArrayList<>();
    }

    /**
     * Check the availability of the requested tape.
     * @param tape The tape to check.
     * @return True if available, otherwise false.
     */
    public boolean checkTapeAvailability(Tape tape) {
        return tape.isAvailable();
    }

    /**
     * Search for the rental price of an available tape.
     * @param tape The tape to search for.
     * @return The rental price, or -1.0 if the tape is not available.
     */
    public double searchRentalPrice(Tape tape) {
        return tape.isAvailable() ? tape.getRentalPrice() : -1.0;
    }

    /**
     * Determine the number of available tapes.
     * @return The number of available tapes, or 0 when no tapes are available.
     */
    public int countAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Find tapes requested by the most customers.
     * @return A list of tapes with the highest number of customer requests, or an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Long> tapeRequestCount = new HashMap<>();
        for (Tape tape : tapes) {
            tapeRequestCount.put(tape, (long) tape.getRequesters().size());
        }
        
        long maxRequests = tapeRequestCount.values().stream().max(Long::compare).orElse(0L);
        return tapeRequestCount.entrySet().stream()
                .filter(entry -> entry.getValue() == maxRequests)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:50:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
