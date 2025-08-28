import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a musical store with methods to manage tapes, customers, and rentals.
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

    // Getters for collections
    public List<Tape> getTapes() { return tapes; }
    public List<Customer> getCustomers() { return customers; }
    public List<TapeRequest> getRequests() { return requests; }
    public List<Rental> getRentals() { return rentals; }
    public List<OverdueNotification> getNotifications() { return notifications; }

    /**
     * Adds new tapes to the store's inventory.
     * @param tapes List of Tape objects to add.
     */
    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            this.tapes.add(tape);
            tape.setStore(this);
        }
    }

    /**
     * Checks if a tape is available for rental.
     * @param request The TapeRequest to check.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable();
    }

    /**
     * Searches for an available tape matching the request.
     * @param request The TapeRequest to search for.
     * @return The available Tape if found, null otherwise.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        for (Tape tape : tapes) {
            if (tape.equals(request.getTape()) && tape.isAvailable()) {
                return tape;
            }
        }
        return null;
    }

    /**
     * Retrieves the rental price of a tape.
     * @param request The TapeRequest to get the price for.
     * @return The rental price of the tape.
     */
    public double searchRentalPrice(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.getPrice();
    }

    /**
     * Records a new rental in the store.
     * @param rental The Rental to record.
     */
    public void recordRental(Rental rental) {
        this.rentals.add(rental);
        Tape tape = rental.getTape();
        tape.setAvailable(false);
    }

    // Computational Methods Implementation

    /**
     * Calculates the total revenue from all rentals.
     * @return Total revenue rounded to two decimal places.
     */
    public double calculateTotalRentalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue rentals.
     * @param currentDate The current date to check against due dates.
     * @return List of customers with overdue rentals, null if none.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getDueDate().before(currentDate) && rental.getActualReturnDate() == null) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Gets the number of available tapes in the store.
     * @return The count of available tapes.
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
     * Calculates the average rental price of tapes.
     * @return The average price, or 0.0 if no rentals.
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
     * Finds the tapes most frequently requested by customers.
     * @return List of tapes with the highest request count.
     */
    public List<Tape> findMostRequestedTapes() {
        List<Tape> mostRequested = new ArrayList<>();
        int maxRequests = 0;

        // Count requests for each tape
        for (Tape tape : tapes) {
            int count = 0;
            for (TapeRequest request : requests) {
                if (request.getTape().equals(tape)) {
                    count++;
                }
            }
            if (count > maxRequests) {
                maxRequests = count;
                mostRequested.clear();
                mostRequested.add(tape);
            } else if (count == maxRequests && count > 0) {
                mostRequested.add(tape);
            }
        }

        return mostRequested;
    }

    // Adding Customer and Tape to Store
    public void addCustomer(Customer customer) {
        this.customers.add(customer);
        customer.setStore(this);
    }

    public void addTape(Tape tape) {
        this.tapes.add(tape);
        tape.setStore(this);
    }
}

class Customer {
    private Store store;
    private List<TapeRequest> requests;
    private List<Rental> rentals;

    public Customer() {
        this.requests = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
    public List<TapeRequest> getRequests() { return requests; }
    public List<Rental> getRentals() { return rentals; }

    /**
     * Submits a request for a tape.
     * @param tape The Tape being requested.
     * @return The created TapeRequest.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        this.requests.add(request);
        this.store.getRequests().add(request);
        return request;
    }

    /**
     * Returns a tape after rental.
     * @param tape The Tape being returned.
     * @param currentDate The date of return.
     * @return True if successfully returned, false otherwise.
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
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    public Customer getCustomer() { return customer; }
    public Tape getTape() { return tape; }
}

class Tape {
    private double price;
    private boolean isAvailable;
    private Store store;

    public Tape(double price) {
        this.price = price;
        this.isAvailable = true;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
}

class Rental {
    private Date due;
    private Date actualReturnDate;
    private Customer customer;
    private Tape tape;

    public Rental(Customer customer, Tape tape, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.due = dueDate;
        this.actualReturnDate = null;
    }

    public Date getDueDate() { return due; }
    public void setDueDate(Date due) { this.due = due; }
    public Date getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(Date actualReturnDate) { this.actualReturnDate = actualReturnDate; }
    public Customer getCustomer() { return customer; }
    public Tape getTape() { return tape; }
}

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() { return rental; }

    /**
     * Generates a notification message for overdue rental.
     * @return Formatted message string.
     */
    public String getNotificationMessage() {
        return String.format("Overdue Notice: Tape '%s' rented by %s is overdue. Due date: %s",
                rental.getTape().toString(), rental.getCustomer().toString(),
                rental.getDueDate().toString());
    }
}