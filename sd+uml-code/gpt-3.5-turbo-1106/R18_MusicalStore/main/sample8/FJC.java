import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a musical store where tapes can be rented and managed.
 */
class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<TapeRequest> requests;
    private List<Rental> rentals;
    private List<OverdueNotification> notifications;

    public Store() {
        tapes = new ArrayList<>();
        customers = new ArrayList<>();
        requests = new ArrayList<>();
        rentals = new ArrayList<>();
        notifications = new ArrayList<>();
    }

    /**
     * Calculates total revenue from all rentals for the store.
     * @return A double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRentalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            Tape tape = rental.getTape();
            if (tape != null) {
                totalRevenue += tape.getPrice();
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue tapes and creates an overdue notification for each overdue rental.
     * @param currentDate The current date to check against the due dates.
     * @return A list of customers with overdue rentals or null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                Customer customer = rental.getCustomer();
                if (!overdueCustomers.contains(customer)) {
                    overdueCustomers.add(customer);
                    notifications.add(new OverdueNotification(rental));
                }
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Determines the number of available tapes.
     * @return The number of available tapes.
     */
    public int getNumberOfAvailableTapes() {
        int availableCount = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                availableCount++;
            }
        }
        return availableCount;
    }

    /**
     * Calculates the average rental price for the store.
     * @return A double value representing the average price, or 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrice = calculateTotalRentalRevenue();
        return totalPrice / rentals.size();
    }

    /**
     * Finds tapes requested by most customers.
     * @return A list of tapes if there are requests, or an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        // This is a placeholder for actual request counting logic
        // Assuming we have a way to track requests per tape
        return new ArrayList<>();
    }

    // Add new tapes to the store
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    // Check tape availability based on a tape request
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable();
    }

    // Search for available tape based on a request
    public Tape searchForAvailableTape(TapeRequest request) {
        for (Tape tape : tapes) {
            if (tape.equals(request.getTape()) && tape.isAvailable()) {
                return tape;
            }
        }
        return null;
    }

    // Search rental price based on a request
    public double searchRentalPrice(TapeRequest request) {
        Tape tape = searchForAvailableTape(request);
        return (tape != null) ? tape.getPrice() : 0.0;
    }

    // Check return status of a rental
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    // Record a rental
    public void recordRental(Rental rental) {
        rentals.add(rental);
    }
}

/**
 * Represents a customer who can request and return tapes.
 */
class Customer {
    private String name;
    private List<TapeRequest> tapeRequests;
    private List<Rental> rentals;

    public Customer(String name) {
        this.name = name;
        tapeRequests = new ArrayList<>();
        rentals = new ArrayList<>();
    }

    /**
     * Request a tape.
     * @param tape The tape to be requested.
     * @return The created tape request.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(tape, this);
        tapeRequests.add(request);
        return request;
    }

    /**
     * Return a tape.
     * @param tape The tape to be returned.
     * @param currentDate The current date for return processing.
     * @return True if the return was successful, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        for (Rental rental : rentals) {
            if (rental.getTape().equals(tape) && rental.getActualReturnDate() == null) {
                rental.setActualReturnDate(currentDate);
                tape.setAvailable(true);
                return true;
            }
        }
        return false;
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<TapeRequest> getTapeRequests() {
        return tapeRequests;
    }

    public List<Rental> getRentals() {
        return rentals;
    }
}

/**
 * Represents a tape request made by a customer.
 */
class TapeRequest {
    private Tape tape;
    private Customer customer;

    public TapeRequest(Tape tape, Customer customer) {
        this.tape = tape;
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }
}

/**
 * Represents a tape available for rental.
 */
class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price) {
        this.price = price;
        this.isAvailable = true;
    }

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
 * Represents a rental transaction for a tape.
 */
class Rental {
    private Tape tape;
    private Customer customer;
    private Date dueDate;
    private Date actualReturnDate;

    public Rental(Tape tape, Customer customer, Date dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.dueDate = dueDate;
        this.actualReturnDate = null;
    }

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }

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
}

/**
 * Represents an overdue notification for a customer.
 */
class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() {
        return rental;
    }
}