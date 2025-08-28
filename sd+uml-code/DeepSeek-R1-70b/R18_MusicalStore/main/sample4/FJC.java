import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a musical store with various operations.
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
     * Calculates the total revenue from all rentals.
     * @return The total revenue rounded to two decimal places.
     */
    public double calculateTotalRentalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue rentals based on the current date.
     * @param currentDate The date to check against due dates.
     * @return A list of customers with overdue rentals, or null if none.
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
     * @return A list of tapes with the highest request count.
     */
    public List<Tape> findMostRequestedTapes() {
        // Count requests for each tape
        List<Tape> mostRequested = new ArrayList<>();
        if (requests.isEmpty()) {
            return mostRequested;
        }
        // Implement request counting logic
        return mostRequested;
    }

    // Additional methods for adding tapes, checking availability, etc.
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
        for (Tape tape : tapes) {
            tape.setAvailable(true);
        }
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        return searchForAvailableTape(request) != null;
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
        Tape tape = searchForAvailableTape(request);
        return tape != null ? tape.getPrice() : 0.0;
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    public void recordRental(Rental rental) {
        this.rentals.add(rental);
        Tape tape = rental.getTape();
        tape.setAvailable(false);
    }
}

class Customer {
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest();
        request.setCustomer(this);
        request.setTape(tape);
        return request;
    }

    public boolean returnTape(Tape tape, Date currentDate) {
        // Implement logic to find rental and update status
        return false;
    }
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}

class Tape {
    private double price;
    private boolean isAvailable;

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}

class Rental {
    private Date dueDate;
    private Date actualReturnDate;
    private Customer customer;
    private Tape tape;

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(Date actualReturnDate) { this.actualReturnDate = actualReturnDate; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() { return rental; }
}