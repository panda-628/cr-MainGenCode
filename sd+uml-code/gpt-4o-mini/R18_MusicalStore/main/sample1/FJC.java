import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Calculate total revenue from all rentals for the store.
     * @return A double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRentalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            Tape tape = rental.getTape();
            totalRevenue += tape.getPrice();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate The current date to check against due dates.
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
     * Get the number of available tapes.
     * @return The number of available tapes. Returns 0 when no tapes are available.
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
     * Calculate the average rental price for the store.
     * @return A double value representing the average price or 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) return 0.0;
        double totalPrice = 0.0;
        for (Rental rental : rentals) {
            totalPrice += rental.getTape().getPrice();
        }
        return totalPrice / rentals.size();
    }

    /**
     * Find tapes requested by the most customers.
     * @return A list of tapes requested by the most customers or an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        // To be implemented: Logic to determine the most requested tapes.
        return new ArrayList<>(); // Placeholder for actual implementation.
    }

    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable();
    }

    public Tape searchForAvailableTape(TapeRequest request) {
        for (Tape tape : tapes) {
            if (tape.equals(request.getTape()) && tape.isAvailable()) {
                return tape;
            }
        }
        return null;
    }

    public double searchRentalPrice(TapeRequest request) {
        Tape tape = searchForAvailableTape(request);
        return (tape != null) ? tape.getPrice() : 0.0;
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    public void recordRental(Rental rental) {
        rentals.add(rental);
    }
}

class Customer {
    private List<TapeRequest> tapeRequests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Request a tape from the store.
     * @param tape The tape to be requested.
     * @return The TapeRequest object created for this request.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        tapeRequests.add(request);
        return request;
    }

    /**
     * Return a tape to the store.
     * @param tape The tape being returned.
     * @param currentDate The current date when the tape is returned.
     * @return true if the return is successful, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        for (Rental rental : rentals) {
            if (rental.getTape().equals(tape) && rental.getActualReturnDate() == null) {
                rental.setActualReturnDate(currentDate);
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

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }
}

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

class Rental {
    private Date due;
    private Date actualReturnDate;
    private Tape tape;
    private Customer customer;

    public Rental(Date due, Tape tape, Customer customer) {
        this.due = due;
        this.tape = tape;
        this.customer = customer;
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

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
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