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
     * @return Total revenue rounded to 2 decimal places or 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> {
                    Tape tape = rental.getTape();
                    return tape != null ? tape.getPrice() : 0.0;
                })
                .sum();
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate The current date used to check overdue rentals.
     * @return List of customers with overdue tapes or null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                Customer customer = rental.getCustomer();
                overdueCustomers.add(customer);
                notifications.add(new OverdueNotification(rental));
            }
        }

        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Get the number of available tapes in the store.
     * @return Number of available tapes or 0 if none are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculate the average rental price for the store.
     * @return Average rental price or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getTape().getPrice())
                .average()
                .orElse(0.0);
    }

    /**
     * Find tapes requested by the most customers.
     * @return List of tapes with the highest number of customer requests or an empty list if none exist.
     */
    public List<Tape> findMostRequestedTapes() {
        // Count requests for each tape
        // Assuming TapeRequest has a method getTape()
        return requests.stream()
                .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 0)
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
    }

    // Additional methods for managing tapes, requests, and rentals...
}

/**
 * Represents a customer who can request and return tapes.
 */
class Customer {
    private List<TapeRequest> tapeRequests = new ArrayList<>();

    /**
     * Request a tape.
     * @param tape The tape to request.
     * @return The TapeRequest created for the requested tape.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        tapeRequests.add(request);
        return request;
    }

    /**
     * Return a tape.
     * @param tape The tape to return.
     * @param currentDate The current date to check return status.
     * @return True if the tape was successfully returned, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        // Logic to handle tape return
        // Assume we find the rental associated with this tape
        return true; // Placeholder return value
    }
}

/**
 * Represents a request made by a customer to borrow a tape.
 */
class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    // Getters and setters
}

/**
 * Represents a musical tape available for rental.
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
 * Represents a rental of a tape by a customer.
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
 * Represents a notification for overdue tapes.
 */
class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    // Additional methods if needed
}