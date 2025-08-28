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
     * @return Total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        if (rentals.isEmpty()) {
            return 0.00;
        }
        double totalRevenue = rentals.stream()
                .filter(rental -> rental.getActualReturnDate() != null)
                .mapToDouble(rental -> rental.getTape().getPrice())
                .sum();
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate The current date to compare against due dates.
     * @return A list of customers with overdue rentals. Returns null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = rentals.stream()
                .filter(rental -> rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate))
                .map(Rental::getCustomer)
                .distinct()
                .collect(Collectors.toList());
        if (overdueCustomers.isEmpty()) {
            return null;
        }
        for (Customer customer : overdueCustomers) {
            List<Rental> overdueRentals = rentals.stream()
                    .filter(rental -> rental.getCustomer().equals(customer) && rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate))
                    .collect(Collectors.toList());
            for (Rental rental : overdueRentals) {
                OverdueNotification notification = new OverdueNotification(this, rental);
                notifications.add(notification);
            }
        }
        return overdueCustomers;
    }

    /**
     * Get the number of available tapes.
     * @return The number of available tapes. Returns 0 if no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream()
                .filter(Tape::isAvailable)
                .count();
    }

    /**
     * Calculate the average rental price for a store.
     * @return The average rental price. Returns 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrice = rentals.stream()
                .mapToDouble(rental -> rental.getTape().getPrice())
                .sum();
        return Math.round(totalPrice / rentals.size() * 100.0) / 100.0;
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes with the highest number of customer requests. Returns an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) {
            return Collections.emptyList();
        }
        Map<Tape, Long> requestCounts = requests.stream()
                .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()));
        long maxRequests = requestCounts.values().stream().max(Long::compare).orElse(0L);
        return requestCounts.entrySet().stream()
                .filter(entry -> entry.getValue() == maxRequests)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    /**
     * Add new tapes to the store.
     * @param tapes The list of new tapes to add.
     */
    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            tape.setStore(this);
            this.tapes.add(tape);
        }
    }

    /**
     * Check if a requested tape is available.
     * @param request The tape request to check.
     * @return true if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable();
    }

    /**
     * Search for an available tape.
     * @param request The tape request to search for.
     * @return The available tape if found, null otherwise.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        Tape tape = request.getTape();
        return tapes.stream()
                .filter(t -> t.equals(tape) && t.isAvailable())
                .findFirst()
                .orElse(null);
    }

    /**
     * Search for the rental price of an available tape.
     * @param request The tape request to search for.
     * @return The rental price of the available tape. Returns 0.0 if the tape is not available.
     */
    public double searchRentalPrice(TapeRequest request) {
        Tape tape = searchForAvailableTape(request);
        return tape != null ? tape.getPrice() : 0.0;
    }

    /**
     * Check the status of a tape to be returned.
     * @param rental The rental to check.
     * @return true if the tape is overdue, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        Date currentDate = new Date();
        return rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate);
    }

    /**
     * Record a rental by updating the rental list.
     * @param rental The rental to record.
     */
    public void recordRental(Rental rental) {
        rental.setStore(this);
        rental.getTape().setAvailable(false);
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
    private String name;
    private String address;
    private Store store;

    public Customer(String name, String address, Store store) {
        this.name = name;
        this.address = address;
        this.store = store;
    }

    /**
     * Create a tape request for a customer.
     * @param tape The tape to request.
     * @return The created tape request.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        store.getRequests().add(request);
        return request;
    }

    /**
     * Return a tape and update the rental status.
     * @param tape The tape to return.
     * @param currentDate The current date.
     * @return true if the tape was successfully returned, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        Rental rental = store.getRentals().stream()
                .filter(r -> r.getCustomer().equals(this) && r.getTape().equals(tape) && r.getActualReturnDate() == null)
                .findFirst()
                .orElse(null);
        if (rental == null) {
            return false;
        }
        rental.setActualReturnDate(currentDate);
        tape.setAvailable(true);
        return true;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }
}

class TapeRequest {
    private Customer customer;
    private Tape tape;
    private Store store;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
        this.store = customer.getStore();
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

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }
}

class Tape {
    private double price;
    private boolean isAvailable;
    private Store store;

    public Tape(double price, boolean isAvailable, Store store) {
        this.price = price;
        this.isAvailable = isAvailable;
        this.store = store;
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
     * Check if the tape is available.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable() {
        return isAvailable;
    }

    /**
     * Set the availability of the tape.
     * @param available The new availability status.
     */
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    // Getters and Setters
    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }
}

class Rental {
    private Date dueDate;
    private Date actualReturnDate;
    private Customer customer;
    private Tape tape;
    private Store store;

    public Rental(Date dueDate, Customer customer, Tape tape) {
        this.dueDate = dueDate;
        this.customer = customer;
        this.tape = tape;
        this.store = customer.getStore();
    }

    /**
     * Get the due date of the rental.
     * @return The due date.
     */
    public Date getDueDate() {
        return dueDate;
    }

    /**
     * Set the due date of the rental.
     * @param due The new due date.
     */
    public void setDueDate(Date due) {
        this.dueDate = due;
    }

    /**
     * Get the actual return date of the rental.
     * @return The actual return date.
     */
    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    /**
     * Set the actual return date of the rental.
     * @param actualReturnDate The new actual return date.
     */
    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    /**
     * Get the customer associated with the rental.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Set the customer associated with the rental.
     * @param customer The new customer.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Get the tape associated with the rental.
     * @return The tape.
     */
    public Tape getTape() {
        return tape;
    }

    /**
     * Set the tape associated with the rental.
     * @param tape The new tape.
     */
    public void setTape(Tape tape) {
        this.tape = tape;
    }

    // Getters and Setters
    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }
}

class OverdueNotification {
    private Rental rental;
    private Store store;

    public OverdueNotification(Store store, Rental rental) {
        this.store = store;
        this.rental = rental;
        store.getNotifications().add(this);
    }

    /**
     * Get the rental associated with the notification.
     * @return The rental.
     */
    public Rental getRental() {
        return rental;
    }

    /**
     * Set the rental associated with the notification.
     * @param rental The new rental.
     */
    public void setRental(Rental rental) {
        this.rental = rental;
    }

    // Getters and Setters
    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }
}