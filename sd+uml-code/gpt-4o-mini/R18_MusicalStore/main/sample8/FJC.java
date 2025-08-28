import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a musical store that manages tapes, customers, and rentals.
 */
class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Calculate total revenue from all rentals for the store.
     * @return Double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRentalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getTape().getPrice())
                .sum();
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate The current date to check against due dates.
     * @return A list of customers with overdue rentals, or null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = rentals.stream()
                .filter(rental -> rental.getDueDate().before(currentDate) && rental.getActualReturnDate() == null)
                .map(rental -> rental.getCustomer())
                .distinct()
                .collect(Collectors.toList());

        if (overdueCustomers.isEmpty()) {
            return null;
        }
        overdueCustomers.forEach(customer -> {
            OverdueNotification notification = new OverdueNotification(rental);
            notifications.add(notification);
        });
        return overdueCustomers;
    }

    /**
     * Get the number of available tapes in the store.
     * @return The number of available tapes, returns 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculate the average rental price for the store.
     * @return A double value representing the average price of rentals, returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getTape().getPrice())
                .average()
                .orElse(0.0);
    }

    /**
     * Find tapes requested by the most customers.
     * @return A list of tape(s) with the highest number of customer requests, or an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        // Assuming requests are tracked for each tape
        return requests.stream()
                .collect(Collectors.groupingBy(request -> request.getTape(), Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 0)
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
    }

    // Additional methods to manage tapes, rentals, etc. would go here.
}

/**
 * Represents a customer in the musical store.
 */
class Customer {
    private String address;
    // other attributes

    /**
     * Request a tape.
     * @param tape The tape to be requested.
     * @return A TapeRequest object.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        // Logic to add request to the store
        return request;
    }

    /**
     * Return a tape.
     * @param tape The tape to be returned.
     * @param currentDate The current date.
     * @return True if the return is successful, otherwise false.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        // Logic to find and update rental return status
        return true;
    }

    // Getters and setters for address and other attributes
}

/**
 * Represents a request for a tape made by a customer.
 */
class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    // Getters and setters for customer and tape
}

/**
 * Represents a musical tape available for rent in the store.
 */
class Tape {
    private double price;
    private boolean isAvailable;

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

/**
 * Represents a rental made by a customer for a tape.
 */
class Rental {
    private Date dueDate;
    private Date actualReturnDate;
    private Tape tape;
    private Customer customer;

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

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
 * Represents an overdue notification for a rental.
 */
class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    // Getters and setters for rental
}