import java.util.*;
import java.util.stream.Collectors;
import java.math.BigDecimal;
import java.math.RoundingMode;

class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Calculate total revenue from all rentals in the store.
     * @return Total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        return rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .reduce(0.0, Double::sum);
    }

    /**
     * Find customers with overdue rentals and create notifications.
     * @param currentDate The current date to compare against due dates
     * @return List of customers with overdue rentals or null if none exist
     * @throws NullPointerException if currentDate is null
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        if (currentDate == null) {
            throw new NullPointerException("currentDate cannot be null");
        }
        Set<Customer> overdueCustomers = new HashSet<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && 
                rental.getDueDate().before(currentDate)) {
                overdueCustomers.add(rental.getCustomer());
                notifications.add(new OverdueNotification(rental));
            }
        }
        return overdueCustomers.isEmpty() ? null : new ArrayList<>(overdueCustomers);
    }

    /**
     * Count the number of available tapes.
     * @return Number of available tapes or 0 if none
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream()
            .filter(Tape::isAvailable)
            .count();
    }

    /**
     * Calculate average rental price.
     * @return Average price rounded to 2 decimals or 0.0 if no rentals exist
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) return 0.0;
        double avg = rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .average()
            .orElse(0.0);
        return BigDecimal.valueOf(avg).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * Find most requested tapes based on request history.
     * @return List of tapes with highest request count or empty list if no requests
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) return new ArrayList<>();
        
        Map<Tape, Long> tapeCounts = requests.stream()
            .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()));
        
        long maxCount = tapeCounts.values().stream()
            .max(Long::compare)
            .orElse(0L);
            
        return tapeCounts.entrySet().stream()
            .filter(e -> e.getValue() == maxCount)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }

    /**
     * Add new tapes to the store inventory.
     * @param tapes List of tapes to add
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    /**
     * Check availability of a requested tape.
     * @param request Tape request to check
     * @return True if tape is available, False otherwise
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    /**
     * Search for an available tape matching the request.
     * @param request Tape request to match
     * @return Available tape matching request or null if not found
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        return tapes.stream()
            .filter(t -> t.getTitle().equals(request.getTape().getTitle()) && t.isAvailable())
            .findFirst()
            .orElse(null);
    }

    /**
     * Get rental price for a tape request.
     * @param request Tape request to price
     * @return Current rental price of the tape
     */
    public double searchRentalPrice(TapeRequest request) {
        return request.getTape().getPrice();
    }

    /**
     * Check if a rental has been returned.
     * @param rental Rental to check
     * @return True if tape was returned, False otherwise
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    /**
     * Record a new rental transaction.
     * @param rental Rental to record
     */
    public void recordRental(Rental rental) {
        rental.getTape().setAvailable(false);
        rentals.add(rental);
        rental.getCustomer().getRentals().add(rental);
    }

    // Getters and setters
    public List<Tape> getTapes() { return tapes; }
    public void setTapes(List<Tape> tapes) { this.tapes = tapes; }
    public List<Customer> getCustomers() { return customers; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }
    public List<TapeRequest> getRequests() { return requests; }
    public void setRequests(List<TapeRequest> requests) { this.requests = requests; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    public List<OverdueNotification> getNotifications() { return notifications; }
    public void setNotifications(List<OverdueNotification> notifications) { 
        this.notifications = notifications; 
    }
}

class Customer {
    private Store store;
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Request a tape rental.
     * @param tape Tape to request
     * @return New tape request
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        store.getRequests().add(request);
        return request;
    }

    /**
     * Return a rented tape.
     * @param tape Tape to return
     * @param currentDate Date of return
     * @return True if return was processed, False otherwise
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        Optional<Rental> rentalOpt = rentals.stream()
            .filter(r -> r.getTape().equals(tape) && r.getActualReturnDate() == null)
            .findFirst();
        
        if (rentalOpt.isPresent()) {
            Rental rental = rentalOpt.get();
            rental.setActualReturnDate(currentDate);
            tape.setAvailable(true);
            return true;
        }
        return false;
    }

    // Getters and setters
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
    public List<TapeRequest> getRequests() { return requests; }
    public void setRequests(List<TapeRequest> requests) { this.requests = requests; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    // Getters and setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}

class Tape {
    private Store store;
    private String title;
    private double price;
    private boolean isAvailable = true;

    // Getters and setters
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}

class Rental {
    private Customer customer;
    private Tape tape;
    private Date dueDate;
    private Date actualReturnDate;
    private double rentalPrice;

    public Rental(Customer customer, Tape tape, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
        this.rentalPrice = tape.getPrice();
    }

    // Getters and setters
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

    // Getters and setters
    public Rental getRental() { return rental; }
    public void setRental(Rental rental) { this.rental = rental; }
}