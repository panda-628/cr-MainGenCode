import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
     * Calculate total revenue from all rentals for the store.
     * @return A double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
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
     * Find customers with overdue tapes and create overdue notifications for each overdue rental.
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
     * @return A double value representing the average price of rentals. Returns 0.0 when no rentals exist.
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
     * @return A list of tapes that have the highest number of customer requests. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> tapeRequestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            tapeRequestCount.put(request.getTape(), tapeRequestCount.getOrDefault(request.getTape(), 0) + 1);
        }

        int maxRequests = 0;
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : tapeRequestCount.entrySet()) {
            if (entry.getValue() > maxRequests) {
                mostRequestedTapes.clear();
                mostRequestedTapes.add(entry.getKey());
                maxRequests = entry.getValue();
            } else if (entry.getValue() == maxRequests) {
                mostRequestedTapes.add(entry.getKey());
            }
        }
        return mostRequestedTapes;
    }

    // Additional methods to manage tapes, rentals, and customer requests
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
        for (Tape tape : tapes) {
            tape.setAvailable(true);  // New tapes are available
        }
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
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
        return tape.isAvailable() ? tape.getPrice() : 0.0;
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
    private List<TapeRequest> tapeRequests;
    private List<Rental> rentals;

    public Customer(String address) {
        this.address = address;
        tapeRequests = new ArrayList<>();
        rentals = new ArrayList<>();
    }

    /**
     * Request a tape from the store.
     * @param tape The tape to be requested.
     * @return A TapeRequest object for the requested tape.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        tapeRequests.add(request);
        return request;
    }

    /**
     * Return a tape to the store.
     * @param tape The tape to be returned.
     * @param currentDate The date at which the tape is returned.
     * @return True if the return was successful, false otherwise.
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

    // Getters and Setters
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<TapeRequest> getTapeRequests() {
        return tapeRequests;
    }

    public List<Rental> getRentals() {
        return rentals;
    }
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    // Getters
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

    public Tape(double price) {
        this.price = price;
        this.isAvailable = true; // By default, a new tape is available
    }

    // Getters and Setters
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

    // Getters and Setters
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

    // Getter
    public Rental getRental() {
        return rental;
    }
}