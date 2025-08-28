import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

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
     * Calculate total revenue from all rentals for a store.
     * @return A double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getDueDate().getTime() - rental.getActualReturnDate().getTime())
                .map(days -> days * rentals.stream().mapToDouble(Rental::getPrice).average().orElse(0.0))
                .sum();
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate The current date to check for overdue rentals.
     * @return A list of overdue notifications. Returns null when no overdue rentals exist.
     */
    public List<OverdueNotification> findOverdueCustomers(Date currentDate) {
        List<OverdueNotification> overdueNotifications = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                overdueNotifications.add(new OverdueNotification(rental));
            }
        }
        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Determine the number of available tapes.
     * @return The number of available tapes. Returns 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculate the average rental price for a store.
     * @return A double value representing the average price. Returns 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        return rentals.isEmpty() ? 0.0 : rentals.stream().mapToDouble(Rental::getPrice).average().orElse(0.0);
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes with the highest number of customer requests. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            requestCount.put(request.getTape(), requestCount.getOrDefault(request.getTape(), 0) + 1);
        }
        return requestCount.entrySet().stream()
                .sorted(Map.Entry.<Tape, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    /**
     * Add new tapes to the store.
     * @param tapes A list of new tapes to add.
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    /**
     * Check the availability of the requested tape.
     * @param request The tape request to check.
     * @return true if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    /**
     * Search for the available tape.
     * @param request The tape request to search.
     * @return The available tape if found, null otherwise.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        if (request.getTape().isAvailable()) {
            return request.getTape();
        }
        return null;
    }

    /**
     * Search for the rental price of the available tape.
     * @param request The tape request to search.
     * @return The rental price of the available tape.
     */
    public double searchRentalPrice(TapeRequest request) {
        return request.getTape().getPrice();
    }

    /**
     * Check the status of the tape to be returned by the customer.
     * @param rental The rental to check.
     * @return true if the tape is overdue, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() == null && rental.getDueDate().before(new Date());
    }

    /**
     * Record rentals by updating the rental list.
     * @param rental The rental to record.
     */
    public void recordRental(Rental rental) {
        this.rentals.add(rental);
    }

    // Getters and Setters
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

class Customer {
    private String address;
    private List<TapeRequest> requests;

    public Customer() {
        this.requests = new ArrayList<>();
    }

    /**
     * Request a musical tape.
     * @param tape The tape to request.
     * @return The created tape request.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        this.requests.add(request);
        return request;
    }

    /**
     * Return a musical tape.
     * @param tape The tape to return.
     * @param currentDate The current date of return.
     * @return true if the tape is returned successfully, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        for (Rental rental : Store.this.getRentals()) {
            if (rental.getCustomer() == this && rental.getTape() == tape) {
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

    public List<TapeRequest> getRequests() {
        return requests;
    }

    public void setRequests(List<TapeRequest> requests) {
        this.requests = requests;
    }
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    // Getters and Setters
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

class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price) {
        this.price = price;
        this.isAvailable = true;
    }

    /**
     * Get the rental price of the available tape.
     * @return The rental price of the available tape.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Set the rental price of the available tape.
     * @param price The new price of the tape.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Check if the tape is available.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable() {
        return isAvailable;
    }

    /**
     * Set the availability status of the tape.
     * @param available The new availability status of the tape.
     */
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
}

class Rental {
    private Date due;
    private Date actualReturnDate;
    private Customer customer;
    private Tape tape;

    public Rental(Customer customer, Tape tape, Date due) {
        this.customer = customer;
        this.tape = tape;
        this.due = due;
        this.actualReturnDate = null;
    }

    /**
     * Get the due date of the rental.
     * @return The due date of the rental.
     */
    public Date getDueDate() {
        return due;
    }

    /**
     * Set the due date of the rental.
     * @param due The new due date of the rental.
     */
    public void setDueDate(Date due) {
        this.due = due;
    }

    /**
     * Get the actual return date of the rental.
     * @return The actual return date of the rental.
     */
    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    /**
     * Set the actual return date of the rental.
     * @param actualReturnDate The new actual return date of the rental.
     */
    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    // Getters and Setters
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

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    // Getters and Setters
    public Rental getRental() {
        return rental;
    }

    public void setRental(Rental rental) {
        this.rental = rental;
    }
}