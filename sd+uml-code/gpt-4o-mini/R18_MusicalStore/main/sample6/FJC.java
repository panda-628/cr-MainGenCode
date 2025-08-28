import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a musical store that manages tape rentals and customer interactions.
 */
class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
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
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate The current date used to check overdue status.
     * @return A list of customers with overdue rentals or null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                overdueCustomers.add(rental.getCustomer());
                notifications.add(new OverdueNotification(rental));
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Determine the number of available tapes.
     * @return Count of available tapes, returns 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average rental price for a store.
     * @return Double value representing the average price, returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getPrice();
        }
        return total / rentals.size();
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes that have the highest number of requests, returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        // Count requests for each tape
        int[] requestCount = new int[tapes.size()];
        for (TapeRequest request : requests) {
            int index = tapes.indexOf(request.getTape());
            if (index != -1) {
                requestCount[index]++;
            }
        }

        // Find the maximum request count
        int maxCount = 0;
        for (int count : requestCount) {
            if (count > maxCount) {
                maxCount = count;
            }
        }

        // Collect tapes with the maximum request count
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (int i = 0; i < requestCount.length; i++) {
            if (requestCount[i] == maxCount && maxCount > 0) {
                mostRequestedTapes.add(tapes.get(i));
            }
        }
        return mostRequestedTapes;
    }

    // Additional methods for managing tapes, requests, and rentals
    public void addNewTapes(List<Tape> newTapes) {
        tapes.addAll(newTapes);
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    public Tape searchForAvailableTape(TapeRequest request) {
        for (Tape tape : tapes) {
            if (tape.isAvailable() && tape.equals(request.getTape())) {
                return tape;
            }
        }
        return null;
    }

    public double searchRentalPrice(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable() ? tape.getPrice() : 0.0;
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    public void recordRental(Rental rental) {
        rentals.add(rental);
    }
}

/**
 * Represents a customer who can request and return tapes.
 */
class Customer {
    private String name; // Assuming a name property

    /**
     * Request a tape from the store.
     * @param tape The tape to be requested.
     * @return The tape request created.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        return request;
    }

    /**
     * Return a tape to the store.
     * @param tape The tape to be returned.
     * @param currentDate The current date when the tape is returned.
     * @return True if the return was successful, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        // Logic to return a tape (updating rentals, etc.)
        return true; // Placeholder for actual return logic
    }
}

/**
 * Represents a request made by a customer for a tape.
 */
class TapeRequest {
    private Tape tape;
    private Customer customer;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }
}

/**
 * Represents a tape available in the store.
 */
class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price, boolean isAvailable) {
        this.price = price;
        this.isAvailable = isAvailable;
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
    private Date dueDate;
    private Date actualReturnDate;
    private Tape tape;
    private Customer customer;

    public Rental(Date dueDate, Tape tape, Customer customer) {
        this.dueDate = dueDate;
        this.tape = tape;
        this.customer = customer;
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

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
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

    // Further methods can be added for notification details
}