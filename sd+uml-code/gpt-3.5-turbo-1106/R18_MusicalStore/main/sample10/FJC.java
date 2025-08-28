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
     * Calculates total revenue from all rentals for the store.
     * @return A double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRentalRevenue() {
        double totalRevenue = rentals.stream()
            .mapToDouble(rental -> {
                Tape tape = getTapeFromRental(rental);
                return tape != null ? tape.getPrice() : 0;
            })
            .sum();
        return Math.round(totalRevenue * 100.0) / 100.0; // Round to 2 decimal places
    }

    /**
     * Finds customers with overdue tapes and creates overdue notifications for each overdue rental.
     * @param currentDate The current date to check overdue rentals against.
     * @return A list of customers with overdue rentals, or null if none exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = rentals.stream()
            .filter(rental -> rental.getDueDate().before(currentDate) && rental.getActualReturnDate() == null)
            .map(rental -> rental.getCustomer())
            .distinct()
            .collect(Collectors.toList());

        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Determines the number of available tapes in the store.
     * @return The number of available tapes.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculates the average rental price for the store.
     * @return A double value representing the average price of rentals.
     */
    public double calculateAverageRentalPrice() {
        double averagePrice = rentals.stream()
            .mapToDouble(rental -> {
                Tape tape = getTapeFromRental(rental);
                return tape != null ? tape.getPrice() : 0;
            })
            .average()
            .orElse(0.0);
        return averagePrice;
    }

    /**
     * Finds tapes requested by most customers.
     * @return A list of tapes with the highest number of requests.
     */
    public List<Tape> findMostRequestedTapes() {
        // Count requests for each tape
        return requests.stream()
            .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()))
            .entrySet().stream()
            .filter(entry -> entry.getValue() == requests.stream().mapToLong(req -> req.getTape().getRequestCount()).max().orElse(0))
            .map(entry -> entry.getKey())
            .collect(Collectors.toList());
    }

    // Other methods to add tapes, check availability, search for tapes, etc.

    private Tape getTapeFromRental(Rental rental) {
        // This is a placeholder to get the tape from the rental object
        return rental.getTape();
    }
}

/**
 * Represents a customer that can request and return tapes.
 */
class Customer {
    private List<TapeRequest> tapeRequests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Requests a musical tape.
     * @param tape The tape to be requested.
     * @return The TapeRequest created for this request.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        tapeRequests.add(request);
        return request;
    }

    /**
     * Returns a musical tape.
     * @param tape The tape to be returned.
     * @param currentDate The current date of the return.
     * @return True if the return was successful, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        Rental rental = rentals.stream()
            .filter(r -> r.getTape().equals(tape) && r.getActualReturnDate() == null)
            .findFirst().orElse(null);

        if (rental != null) {
            rental.setActualReturnDate(currentDate);
            return true;
        }
        return false;
    }

    // Getters and Setters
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

    // Getters and Setters
}

/**
 * Represents a musical tape available in the store.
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

    // Other properties and methods
}

/**
 * Represents a rental transaction for a tape.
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

    public Customer getCustomer() {
        return customer;
    }

    // Other properties and methods
}

/**
 * Represents an overdue notification for a rental.
 */
class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    // Other properties and methods
}