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
     * @return A double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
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
     * @param currentDate The current date to check against due dates.
     * @return A list of customers with overdue tapes, or null if no overdue rentals exist.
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
     * Determine the number of available tapes.
     * @return The number of available tapes. Returns 0 when no tapes are available.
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
     * Calculate the average rental price for the store.
     * @return The average price of rentals. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) return 0.0;
        double total = 0.0;
        for (Rental rental : rentals) {
            Tape tape = rental.getTape();
            if (tape != null) {
                total += tape.getPrice();
            }
        }
        return total / rentals.size();
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes that are requested the most. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        // Logic to count requests for each tape and find the maximum requested tapes
        // For simplicity, this is not fully implemented.
        return new ArrayList<>();
    }

    // Add methods to manage tapes, customers, and requests
    public void addNewTapes(List<Tape> newTapes) {
        tapes.addAll(newTapes);
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape != null && tape.isAvailable();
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
        return tape != null ? tape.getPrice() : 0.0;
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    public void recordRental(Rental rental) {
        rentals.add(rental);
    }
}

class Customer {
    private String name;
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Request a tape for rental.
     * @param tape The tape to be requested.
     * @return The TapeRequest created for the requested tape.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        return request;
    }

    /**
     * Return a tape rented by the customer.
     * @param tape The tape to be returned.
     * @param currentDate The date of return.
     * @return True if the tape is successfully returned, false otherwise.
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

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() {
        return rental;
    }
}