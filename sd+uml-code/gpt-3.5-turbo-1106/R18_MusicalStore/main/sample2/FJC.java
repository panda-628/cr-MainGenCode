import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a musical store that manages tapes, customers, and rentals.
 */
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
        double totalRevenue = rentals.stream()
                .mapToDouble(rental -> rental.getTape().getPrice())
                .sum();
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate The current date to check for overdue rentals.
     * @return A list of customers who have overdue tapes. Returns null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = rentals.stream()
                .filter(rental -> rental.getDueDate().before(currentDate) && rental.getActualReturnDate() == null)
                .map(rental -> {
                    OverdueNotification notification = new OverdueNotification(rental);
                    notifications.add(notification);
                    return rental.getCustomer();
                })
                .distinct()
                .collect(Collectors.toList());

        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Get the number of available tapes in the store.
     * @return An integer representing the number of available tapes. Returns 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculate the average rental price for the store.
     * @return A double value representing the average price of rentals. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double averagePrice = rentals.stream()
                .mapToDouble(rental -> rental.getTape().getPrice())
                .average().orElse(0.0);
        return averagePrice;
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes that have the highest number of customer requests. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) return new ArrayList<>();
        
        return requests.stream()
                .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() == requests.stream().map(TapeRequest::getTape).count())
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
    }

    // Additional methods to manage tapes, requests, and rentals

    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    public Tape searchForAvailableTape(TapeRequest request) {
        return tapes.stream()
                .filter(tape -> tape.equals(request.getTape()) && tape.isAvailable())
                .findFirst().orElse(null);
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
        rental.getTape().setAvailable(false);
    }

    // Getters and setters for private fields
    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<TapeRequest> getRequests() {
        return requests;
    }

    public void setRequests(List<TapeRequest> requests) {
        this.requests = requests;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<OverdueNotification> getNotifications() {
        return notifications;
    }

    public void setNotifications(List<OverdueNotification> notifications) {
        this.notifications = notifications;
    }
}

/**
 * Represents a customer that can request and return tapes.
 */
class Customer {
    private List<TapeRequest> tapeRequests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Request a tape from the store.
     * @param tape The tape to request.
     * @return A TapeRequest object representing the request.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        tapeRequests.add(request);
        return request;
    }

    /**
     * Return a tape to the store.
     * @param tape The tape to return.
     * @param currentDate The current date for the return.
     * @return True if the return is successful, false otherwise.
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

    // Getters and setters for private fields
    public List<TapeRequest> getTapeRequests() {
        return tapeRequests;
    }

    public void setTapeRequests(List<TapeRequest> tapeRequests) {
        this.tapeRequests = tapeRequests;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}

/**
 * Represents a request for a tape by a customer.
 */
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

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }
}

/**
 * Represents a tape available in the store.
 */
class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price) {
        this.price = price;
        this.isAvailable = true; // New tapes are available by default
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
 * Represents a rental of a tape by a customer.
 */
class Rental {
    private Date dueDate;
    private Date actualReturnDate;
    private Tape tape;
    private Customer customer;

    public Rental(Tape tape, Customer customer, Date dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.dueDate = dueDate;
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

/**
 * Represents a notification for overdue rentals.
 */
class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() {
        return rental;
    }

    public void setRental(Rental rental) {
        this.rental = rental;
    }
}