import java.util.*;
import java.util.stream.Collectors;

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
     * @return The total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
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
     * @param currentDate The current date to compare against due dates.
     * @return A list of customers with overdue rentals. Returns null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                Customer customer = rental.getCustomer();
                if (!overdueCustomers.contains(customer)) {
                    overdueCustomers.add(customer);
                    notifications.add(new OverdueNotification(rental));
                }
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Get the number of available tapes.
     * @return The number of available tapes. Returns 0 if no tapes are available.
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
     * Calculate the average rental price for a store.
     * @return The average rental price. Returns 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrice = 0.0;
        for (Rental rental : rentals) {
            Tape tape = rental.getTape();
            totalPrice += tape.getPrice();
        }
        return Math.round(totalPrice / rentals.size() * 100.0) / 100.0;
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes with the highest number of customer requests. Returns an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCountMap = new HashMap<>();
        for (TapeRequest request : requests) {
            Tape tape = request.getTape();
            requestCountMap.put(tape, requestCountMap.getOrDefault(tape, 0) + 1);
        }

        int maxRequests = requestCountMap.values().stream().max(Integer::compare).orElse(0);
        List<Tape> mostRequestedTapes = requestCountMap.entrySet().stream()
                .filter(entry -> entry.getValue() == maxRequests)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        return mostRequestedTapes;
    }

    /**
     * Add new tapes to the store's inventory.
     * @param tapes The list of new tapes to add.
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    /**
     * Check if the requested tape is available.
     * @param request The tape request to check.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable();
    }

    /**
     * Search for an available tape that matches the request.
     * @param request The tape request to search for.
     * @return The available tape if found, null otherwise.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        Tape requestedTape = request.getTape();
        for (Tape tape : tapes) {
            if (tape.equals(requestedTape) && tape.isAvailable()) {
                return tape;
            }
        }
        return null;
    }

    /**
     * Search for the rental price of the available tape.
     * @param request The tape request to search for.
     * @return The rental price of the available tape. Returns 0.0 if the tape is not available.
     */
    public double searchRentalPrice(TapeRequest request) {
        Tape tape = searchForAvailableTape(request);
        return tape != null ? tape.getPrice() : 0.0;
    }

    /**
     * Check the status of the tape to be returned by the customer.
     * @param rental The rental to check.
     * @return True if the tape is returned, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        Tape tape = rental.getTape();
        if (rental.getActualReturnDate() != null) {
            tape.setAvailable(true);
            return true;
        }
        return false;
    }

    /**
     * Record a new rental by adding it to the store's rental list and marking the tape as unavailable.
     * @param rental The rental to record.
     */
    public void recordRental(Rental rental) {
        Tape tape = rental.getTape();
        tape.setAvailable(false);
        rentals.add(rental);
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
    private List<TapeRequest> requests;
    private List<Rental> rentals;

    public Customer() {
        this.requests = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Request a tape from the store.
     * @param tape The tape to request.
     * @return The tape request.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        return request;
    }

    /**
     * Return a tape to the store.
     * @param tape The tape to return.
     * @param currentDate The current date.
     * @return True if the tape is returned, false if it is overdue.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        for (Rental rental : rentals) {
            if (rental.getTape().equals(tape)) {
                rental.setActualReturnDate(currentDate);
                if (rental.getDueDate().before(currentDate)) {
                    return false; // Tape is overdue
                }
                return true; // Tape is returned on time
            }
        }
        return false; // Tape not found in rentals
    }

    // Getters and Setters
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
}

 class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price, boolean isAvailable) {
        this.price = price;
        this.isAvailable = isAvailable;
    }

    /**
     * Get the rental price of the tape.
     * @return The rental price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Set the rental price of the tape.
     * @param price The new rental price.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Check if the tape is available for rental.
     * @return True if the tape is available, false otherwise.
     */
    public boolean isAvailable() {
        return isAvailable;
    }

    /**
     * Set the availability status of the tape.
     * @param available The new availability status.
     */
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
}

 class Rental {
    private Date dueDate;
    private Date actualReturnDate;
    private Customer customer;
    private Tape tape;

    public Rental(Date dueDate, Customer customer, Tape tape) {
        this.dueDate = dueDate;
        this.customer = customer;
        this.tape = tape;
    }

    /**
     * Get the due date for the tape to be returned.
     * @return The due date.
     */
    public Date getDueDate() {
        return dueDate;
    }

    /**
     * Set the due date for the tape to be returned.
     * @param due The new due date.
     */
    public void setDueDate(Date due) {
        this.dueDate = due;
    }

    /**
     * Get the actual return date of the tape.
     * @return The actual return date.
     */
    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    /**
     * Set the actual return date of the tape.
     * @param actualReturnDate The new actual return date.
     */
    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    /**
     * Get the customer associated with this rental.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Set the customer associated with this rental.
     * @param customer The new customer.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Get the tape associated with this rental.
     * @return The tape.
     */
    public Tape getTape() {
        return tape;
    }

    /**
     * Set the tape associated with this rental.
     * @param tape The new tape.
     */
    public void setTape(Tape tape) {
        this.tape = tape;
    }
}

 class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    /**
     * Get the customer who made the request.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Set the customer who made the request.
     * @param customer The new customer.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Get the tape that was requested.
     * @return The tape.
     */
    public Tape getTape() {
        return tape;
    }

    /**
     * Set the tape that was requested.
     * @param tape The new tape.
     */
    public void setTape(Tape tape) {
        this.tape = tape;
    }
}

 class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    /**
     * Get the rental for which the notification is created.
     * @return The rental.
     */
    public Rental getRental() {
        return rental;
    }

    /**
     * Set the rental for which the notification is created.
     * @param rental The new rental.
     */
    public void setRental(Rental rental) {
        this.rental = rental;
    }
}