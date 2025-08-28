import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a musical store with various functionalities.
 */
class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<TapeRequest> requests;
    private List<Rental> rentals;
    private List<OverdueNotification> notifications;

    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.requests = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.notifications = new ArrayList<>();
    }

    /**
     * Adds new tapes to the store's inventory.
     * @param tapes List of tapes to add
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    /**
     * Checks if a tape is available for rental.
     * @param request The tape request to check
     * @return True if the tape is available, false otherwise
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        return this.tapes.stream()
                .anyMatch(tape -> tape.equals(request.getTape()) && tape.isAvailable());
    }

    /**
     * Searches for an available tape matching the request.
     * @param request The tape request to search for
     * @return The available tape if found, null otherwise
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        for (Tape tape : this.tapes) {
            if (tape.equals(request.getTape()) && tape.isAvailable()) {
                return tape;
            }
        }
        return null;
    }

    /**
     * Retrieves the rental price of a tape.
     * @param request The tape request
     * @return The rental price of the tape
     */
    public double searchRentalPrice(TapeRequest request) {
        for (Tape tape : this.tapes) {
            if (tape.equals(request.getTape())) {
                return tape.getPrice();
            }
        }
        return 0.0;
    }

    /**
     * Checks if a tape has been returned by the customer.
     * @param rental The rental to check
     * @return True if the tape has been returned, false otherwise
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    /**
     * Records a new rental in the store's records.
     * @param rental The rental to record
     */
    public void recordRental(Rental rental) {
        this.rentals.add(rental);
    }

    /**
     * Calculates the total revenue from all rentals.
     * @return Total revenue rounded to two decimal places
     */
    public double calculateTotalRentalRevenue() {
        return this.rentals.stream()
                .mapToDouble(rental -> {
                    Tape tape = rental.getTape();
                    return tape != null ? tape.getPrice() : 0.0;
                })
                .sum();
    }

    /**
     * Finds customers with overdue tapes based on the current date.
     * @param currentDate The current date to check against
     * @return List of customers with overdue tapes, null if none
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : this.rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Gets the number of available tapes in the store.
     * @return Number of available tapes
     */
    public int getNumberOfAvailableTapes() {
        return (int) this.tapes.stream()
                .filter(Tape::isAvailable)
                .count();
    }

    /**
     * Calculates the average rental price of tapes in the store.
     * @return Average rental price, 0.0 if no rentals
     */
    public double calculateAverageRentalPrice() {
        if (this.rentals.isEmpty()) {
            return 0.0;
        }
        double total = this.rentals.stream()
                .mapToDouble(rental -> rental.getTape().getPrice())
                .sum();
        return total / this.rentals.size();
    }

    /**
     * Finds the tapes most frequently requested by customers.
     * @return List of most requested tapes
     */
    public List<Tape> findMostRequestedTapes() {
        List<Tape> mostRequested = new ArrayList<>();
        if (this.requests.isEmpty()) {
            return mostRequested;
        }

        // Count requests for each tape
        java.util.Map<Tape, Integer> requestCounts = new java.util.HashMap<>();
        for (TapeRequest request : this.requests) {
            Tape tape = request.getTape();
            requestCounts.put(tape, requestCounts.getOrDefault(tape, 0) + 1);
        }

        // Find maximum request count
        int maxCount = java.util.Collections.max(requestCounts.values());

        // Collect all tapes with max count
        for (java.util.Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
            if (entry.getValue() == maxCount) {
                mostRequested.add(entry.getKey());
            }
        }

        return mostRequested;
    }
}

class Customer {
    private String name;
    private List<TapeRequest> requests;

    public Customer(String name) {
        this.name = name;
        this.requests = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<TapeRequest> getRequests() {
        return requests;
    }

    public void setRequests(List<TapeRequest> requests) {
        this.requests = requests;
    }

    /**
     * Submits a request for a specific tape.
     * @param tape The tape being requested
     * @return The created TapeRequest
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        this.requests.add(request);
        return request;
    }

    /**
     * Returns a tape after rental period.
     * @param tape The tape being returned
     * @param currentDate The date of return
     * @return True if return was successful, false otherwise
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        // Implementation would involve updating the rental records
        return true;
    }
}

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

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }
}

class Rental {
    private Customer customer;
    private Tape tape;
    private Date due;
    private Date actualReturnDate;

    public Rental(Customer customer, Tape tape, Date due) {
        this.customer = customer;
        this.tape = tape;
        this.due = due;
        this.actualReturnDate = null;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public Date getDueDate() {
        return due;
    }

    public void setDueDate(Date due) {
        this.due = due;
    }

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }
}

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() {
        return rental;
    }
}