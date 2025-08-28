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
     * Calculate total revenue from all rentals for a store.
     * @return A double value representing total revenue rounded to 2 decimal places. 
     * Returns 0.00 if there are no rentals.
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
     * @param currentDate Current date to check against due dates.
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
     * Calculate the average rental price for a store.
     * @return A double value representing the average price. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrice = 0.0;
        for (Rental rental : rentals) {
            totalPrice += rental.getTape().getPrice();
        }
        return totalPrice / rentals.size();
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tape(s) with the highest number of customer requests. 
     * Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        // Count requests for each tape
        int maxRequests = 0;
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (TapeRequest request : requests) {
            int requestCount = 0;
            for (TapeRequest r : requests) {
                if (r.getTape().equals(request.getTape())) {
                    requestCount++;
                }
            }
            if (requestCount > maxRequests) {
                maxRequests = requestCount;
                mostRequestedTapes.clear();
                mostRequestedTapes.add(request.getTape());
            } else if (requestCount == maxRequests) {
                if (!mostRequestedTapes.contains(request.getTape())) {
                    mostRequestedTapes.add(request.getTape());
                }
            }
        }
        return mostRequestedTapes;
    }

    // Additional methods to manage tapes, customers, and rentals will be added here...

    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            this.tapes.add(tape);
        }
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
        Tape tape = request.getTape();
        return tape.getPrice();
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    public void recordRental(Rental rental) {
        rentals.add(rental);
    }
}

class Customer {
    private String address;
    private List<TapeRequest> tapeRequests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Request a tape for rental.
     * @param tape The tape to request.
     * @return The created TapeRequest.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        tapeRequests.add(request);
        return request;
    }

    /**
     * Return a tape and update its status.
     * @param tape The tape to return.
     * @param currentDate Current date for the return.
     * @return True if the return is successful, false otherwise.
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

    // Getters and Setters for address and other properties
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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

    // Additional methods for notifications can be added here...
}