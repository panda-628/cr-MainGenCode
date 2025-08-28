import java.util.*;
import java.util.stream.Collectors;

 class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Adds new tapes to the store inventory.
     * @param tapes List of Tape objects to add
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    /**
     * Checks availability of requested tape.
     * @param request TapeRequest containing tape to check
     * @return true if tape is available, false otherwise
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tapes.contains(tape) && tape.isAvailable();
    }

    /**
     * Searches for requested tape if available.
     * @param request TapeRequest containing tape to find
     * @return Available Tape object, or null if not found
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
     * Gets rental price of requested tape.
     * @param request TapeRequest containing tape to price
     * @return Rental price of tape, or 0.0 if tape not found
     */
    public double searchRentalPrice(TapeRequest request) {
        Tape tape = request.getTape();
        return tapes.contains(tape) ? tape.getPrice() : 0.0;
    }

    /**
     * Checks if tape in rental has been returned.
     * @param rental Rental to check
     * @return true if tape has been returned, false otherwise
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    /**
     * Records a new rental transaction.
     * @param rental Rental to record
     */
    public void recordRental(Rental rental) {
        rental.getTape().setAvailable(false);
        rentals.add(rental);
    }

    // Computational Requirement Methods

    /**
     * Calculates total revenue from all rentals.
     * Sums rental prices of all returned rentals. Unreturned rentals are excluded.
     * @return Total revenue rounded to 2 decimal places, or 0.00 if no rentals
     */
    public double calculateTotalRentalRevenue() {
        return rentals.stream()
            .filter(rental -> rental.getActualReturnDate() != null)
            .mapToDouble(Rental::getRentalPrice)
            .reduce(0.0, (a, b) -> Math.round((a + b) * 100.0) / 100.0);
    }

    /**
     * Finds customers with overdue rentals and creates notifications.
     * Identifies unreturned rentals where due date is strictly before current date.
     * @param currentDate Date to compare due dates against (time portion ignored)
     * @return Distinct list of customers with overdue rentals, or null if none found
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        Set<Customer> overdueCustomers = new HashSet<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && 
                rental.getDueDate().before(currentDate)) {
                notifications.add(new OverdueNotification(rental));
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers.isEmpty() ? null : new ArrayList<>(overdueCustomers);
    }

    /**
     * Counts available tapes in inventory.
     * @return Number of available tapes, 0 if none
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculates average price of all rentals.
     * Includes only returned rentals in calculation.
     * @return Average rental price, or 0.0 if no returned rentals
     */
    public double calculateAverageRentalPrice() {
        DoubleSummaryStatistics stats = rentals.stream()
            .filter(rental -> rental.getActualReturnDate() != null)
            .mapToDouble(Rental::getRentalPrice)
            .summaryStatistics();
        return stats.getCount() > 0 ? stats.getAverage() : 0.0;
    }

    /**
     * Finds most requested tapes based on request frequency.
     * @return List of tapes with highest request count, empty list if no requests
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) return new ArrayList<>();

        Map<Tape, Long> tapeCounts = requests.stream()
            .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()));
        
        long maxCount = Collections.max(tapeCounts.values());
        
        return tapeCounts.entrySet().stream()
            .filter(entry -> entry.getValue() == maxCount)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }

    // Getters and Setters
    public List<Tape> getTapes() { return tapes; }
    public void setTapes(List<Tape> tapes) { this.tapes = tapes; }
    public List<Customer> getCustomers() { return customers; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }
    public List<TapeRequest> getRequests() { return requests; }
    public void setRequests(List<TapeRequest> requests) { this.requests = requests; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    public List<OverdueNotification> getNotifications() { return notifications; }
    public void setNotifications(List<OverdueNotification> notifications) { this.notifications = notifications; }
}

 class Customer {
    private String name;
    private String address; // Added for domain requirement
    private Store store; // Added to support return operations

    /**
     * Requests a tape by creating a request record.
     * @param tape Tape to request
     * @return New TapeRequest object
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        store.getRequests().add(request);
        return request;
    }

    /**
     * Returns a rented tape and updates rental status.
     * @param tape Tape being returned
     * @param currentDate Date of return
     * @return true if return processed successfully, false otherwise
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        for (Rental rental : store.getRentals()) {
            if (rental.getCustomer().equals(this) && 
                rental.getTape().equals(tape) && 
                rental.getActualReturnDate() == null) {
                rental.setActualReturnDate(currentDate);
                tape.setAvailable(true);
                return true;
            }
        }
        return false;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
}

 class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}

 class Tape {
    private String id;
    private double price;
    private boolean available;

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tape tape = (Tape) o;
        return Objects.equals(id, tape.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private Date dueDate;
    private Date actualReturnDate;
    private double rentalPrice; // Added for revenue tracking

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(Date actualReturnDate) { this.actualReturnDate = actualReturnDate; }
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }
}

 class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    // Getters and Setters
    public Rental getRental() { return rental; }
    public void setRental(Rental rental) { this.rental = rental; }
}