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
        if (rentals.isEmpty()) {
            return 0.00;
        }
        double totalRevenue = rentals.stream()
                .filter(rental -> rental.getActualReturnDate() == null)
                .mapToDouble(rental -> rental.getTape().getPrice())
                .sum();
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate The current date to compare against due dates.
     * @return A list of customers with overdue rentals. Returns null when no overdue rentals exist.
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
            for (Rental rental : customer.getRentals()) {
                if (rental.getDueDate().before(currentDate) && rental.getActualReturnDate() == null) {
                    notifications.add(new OverdueNotification(rental));
                }
            }
        }
        return overdueCustomers;
    }

    /**
     * Determine the number of available tapes.
     * @return The number of available tapes. Returns 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream()
                .filter(Tape::isAvailable)
                .count();
    }

    /**
     * Calculate the average rental price for a store.
     * @return The average rental price. Returns 0.0 when no rentals exist.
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
     * @return A list of tapes with the highest number of customer requests. Returns an empty list when no requests exist.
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
        this.tapes.addAll(tapes);
    }

    /**
     * Check the availability of the requested tape.
     * @param request The tape request to check.
     * @return true if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable();
    }

    /**
     * Search for the available tape based on the request.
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
     * @return true if the tape is overdue, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        Date currentDate = new Date();
        return rental.getDueDate().before(currentDate) && rental.getActualReturnDate() == null;
    }

    /**
     * Record a rental by updating the rental list and marking the tape as unavailable.
     * @param rental The rental to record.
     */
    public void recordRental(Rental rental) {
        tapes.stream()
                .filter(t -> t.equals(rental.getTape()))
                .findFirst()
                .ifPresent(t -> t.setAvailable(false));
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
    private String name;
    private String address;
    private List<TapeRequest> requests;
    private List<Rental> rentals;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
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
     * @return true if the tape is returned successfully, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        Optional<Rental> rental = rentals.stream()
                .filter(r -> r.getTape().equals(tape) && r.getActualReturnDate() == null)
                .findFirst();
        if (rental.isPresent()) {
            Rental r = rental.get();
            r.setActualReturnDate(currentDate);
            r.getTape().setAvailable(true);
            return true;
        }
        return false;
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

    public Tape(double price, boolean isAvailable) {
        this.price = price;
        this.isAvailable = isAvailable;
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
    private Customer customer;
    private Tape tape;
    private Date dueDate;
    private Date actualReturnDate;

    public Rental(Customer customer, Tape tape, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
        this.actualReturnDate = null;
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