import java.util.*;
import java.text.SimpleDateFormat;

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
     * Calculate total revenue from all rentals for a store.
     * @return Double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() != null) {
                totalRevenue += (rental.getActualReturnDate().getTime() - rental.getDueDate().getTime()) / (1000 * 60 * 60 * 24) * rental.getTape().getPrice();
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate Current date to check overdue rentals.
     * @return List of overdue notifications. Returns null when no overdue rentals exist.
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
     * @return Number of available tapes. Returns 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        int availableTapes = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                availableTapes++;
            }
        }
        return availableTapes;
    }

    /**
     * Calculate the average rental price for a store.
     * @return Double value representing the average price if there are rentals. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        double totalRevenue = calculateTotalRentalRevenue();
        return rentals.isEmpty() ? 0.0 : totalRevenue / rentals.size();
    }

    /**
     * Find tapes requested by most customers.
     * @return List of tapes if there are requests. Returns an empty list (not null) when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            requestCount.put(request.getTape(), requestCount.getOrDefault(request.getTape(), 0) + 1);
        }
        List<Tape> mostRequestedTapes = new ArrayList<>();
        int maxCount = 0;
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostRequestedTapes.clear();
                mostRequestedTapes.add(entry.getKey());
            } else if (entry.getValue() == maxCount) {
                mostRequestedTapes.add(entry.getKey());
            }
        }
        return mostRequestedTapes;
    }

    /**
     * Add new tapes to the store.
     * @param tapes List of new tapes to be added.
     */
    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            tape.setAvailable(true);
            this.tapes.add(tape);
        }
    }

    /**
     * Check if the requested tape is available.
     * @param request Tape request object.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable();
    }

    /**
     * Search for the available tape.
     * @param request Tape request object.
     * @return The available tape if found, null otherwise.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        Tape tape = request.getTape();
        for (Tape t : tapes) {
            if (t.equals(tape) && t.isAvailable()) {
                return t;
            }
        }
        return null;
    }

    /**
     * Search for the rental price of available tape.
     * @param request Tape request object.
     * @return The rental price of the available tape if found, 0.0 otherwise.
     */
    public double searchRentalPrice(TapeRequest request) {
        Tape tape = searchForAvailableTape(request);
        return tape != null ? tape.getPrice() : 0.0;
    }

    /**
     * Check the status of the tape to be returned by the customer.
     * @param rental Rental object.
     * @return True if the tape can be returned, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() == null;
    }

    /**
     * Record rentals by updating the rental list.
     * @param rental Rental object to be recorded.
     */
    public void recordRental(Rental rental) {
        rental.setActualReturnDate(new Date());
        rentals.add(rental);
        Tape tape = rental.getTape();
        tape.setAvailable(true);
    }
}

class Customer {
    private List<TapeRequest> requests;

    public Customer() {
        requests = new ArrayList<>();
    }

    /**
     * Request a tape.
     * @param tape Tape to be requested.
     * @return Tape request object.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        return request;
    }

    /**
     * Return a tape.
     * @param tape Tape to be returned.
     * @param currentDate Current date.
     * @return True if the tape is returned successfully, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        TapeRequest request = getRequestForTape(tape);
        if (request != null) {
            Rental rental = new Rental(request);
            rental.setActualReturnDate(currentDate);
            Store store = getStoreFromTape(tape);
            if (store != null) {
                store.recordRental(rental);
                request.getCustomer().requests.remove(request);
                tape.setAvailable(true);
                return true;
            }
        }
        return false;
    }

    private TapeRequest getRequestForTape(Tape tape) {
        for (TapeRequest request : requests) {
            if (request.getTape().equals(tape)) {
                return request;
            }
        }
        return null;
    }

    private Store getStoreFromTape(Tape tape) {
        // Assuming a method to get the store from the tape
        return new Store();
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

class Rental {
    private Date due;
    private Date actualReturnDate;
    private Tape tape;
    private Customer customer;

    public Rental(TapeRequest request) {
        this.due = new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000); // Due in 7 days
        this.tape = request.getTape();
        this.customer = request.getCustomer();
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
    private static int count = 1;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() {
        return rental;
    }

    @Override
    public String toString() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return "OverdueNotification{" +
                "rental=" + rental +
                ", notificationNumber=" + count++ +
                '}';
    }
}