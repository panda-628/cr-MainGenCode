import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Double value representing total revenue rounded to 2 decimal places.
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
     * @param currentDate The current date to check for overdue tapes.
     * @return List of overdue notifications or null if no overdue rentals exist.
     */
    public List<OverdueNotification> findOverdueCustomers(Date currentDate) {
        List<OverdueNotification> overdueNotifications = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                OverdueNotification notification = new OverdueNotification(rental);
                overdueNotifications.add(notification);
                notifications.add(notification);
            }
        }
        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Determine the number of available tapes.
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
     * Calculate the average rental price for a store.
     * @return The average price if there are rentals, or 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrice = 0.0;
        for (Rental rental : rentals) {
            Tape tape = rental.getTape();
            if (tape != null) {
                totalPrice += tape.getPrice();
            }
        }
        return totalPrice / rentals.size();
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes if there are requests, or an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            Tape tape = request.getTape();
            requestCount.put(tape, requestCount.getOrDefault(tape, 0) + 1);
        }

        int maxRequests = 0;
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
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

    // Getter and setter methods for Store fields
    public void addNewTapes(List<Tape> newTapes) {
        tapes.addAll(newTapes);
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
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Request a tape.
     * @param tape The tape being requested.
     * @return The created TapeRequest.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        return request;
    }

    /**
     * Return a tape.
     * @param tape The tape being returned.
     * @param currentDate The current date to check if overdue.
     * @return true if the tape is returned successfully, false otherwise.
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

    // Getter and setter methods for Customer fields
    public List<TapeRequest> getRequests() {
        return requests;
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

    // Getter and setter methods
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
        this.isAvailable = true;
    }

    // Getter and setter methods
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

    public Rental(Date dueDate, Tape tape, Customer customer) {
        this.dueDate = dueDate;
        this.tape = tape;
        this.customer = customer;
    }

    // Getter and setter methods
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

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    // Getter method
    public Rental getRental() {
        return rental;
    }
}