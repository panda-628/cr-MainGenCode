import java.util.*;
import java.util.stream.Collectors;

 class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    // Add new tapes to the store
    public void addNewTapes(List<Tape> tapes) {
        tapes.forEach(tape -> tape.setAvailable(true));
        this.tapes.addAll(tapes);
    }

    // Check if requested tape is available
    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    // Search for available tape matching request
    public Tape searchForAvailableTape(TapeRequest request) {
        return tapes.stream()
            .filter(t -> t.getTitle().equals(request.getTape().getTitle()) && t.isAvailable())
            .findFirst()
            .orElse(null);
    }

    // Get rental price for requested tape
    public double searchRentalPrice(TapeRequest request) {
        return request.getTape().getPrice();
    }

    // Check if rental has been returned
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    // Record a new rental
    public void recordRental(Rental rental) {
        Tape tape = rental.getTape();
        tape.setAvailable(false);
        rental.setRentalPrice(tape.getPrice());
        rentals.add(rental);
        rental.getCustomer().getRentals().add(rental);
    }

    /**
     * Calculate total revenue from all rentals in the store.
     * Sums the rental price of all rentals. Rounds to 2 decimal places.
     *
     * @return Total revenue as double rounded to 2 decimal places. Returns 0.00 if no rentals exist.
     */
    public double calculateTotalRentalRevenue() {
        return Math.round(rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .sum() * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue rentals and create notifications.
     * Uses strict date comparison (before but not equals). Only considers unreturned rentals.
     *
     * @param currentDate The current date for comparison (yyyy-MM-dd format)
     * @return List of distinct customers with overdue rentals, or null if none exist
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        Set<Customer> overdueCustomers = new HashSet<>();
        List<OverdueNotification> newNotifications = new ArrayList<>();

        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && 
                rental.getDueDate().before(currentDate)) {
                overdueCustomers.add(rental.getCustomer());
                newNotifications.add(new OverdueNotification(rental));
            }
        }

        notifications.addAll(newNotifications);
        return overdueCustomers.isEmpty() ? null : new ArrayList<>(overdueCustomers);
    }

    /**
     * Count the number of available tapes in the store.
     *
     * @return Number of available tapes. Returns 0 if none are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream()
            .filter(Tape::isAvailable)
            .count();
    }

    /**
     * Calculate average rental price across all rentals.
     *
     * @return Average rental price as double. Returns 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        return rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .average()
            .orElse(0.0);
    }

    /**
     * Find tapes with the highest number of requests.
     *
     * @return List of most requested tapes. Returns empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) return new ArrayList<>();
        
        Map<Tape, Long> requestCounts = requests.stream()
            .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()));
        
        long maxRequests = Collections.max(requestCounts.values());
        
        return requestCounts.entrySet().stream()
            .filter(entry -> entry.getValue() == maxRequests)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }
}

 class Customer {
    private Store store;
    private String address;
    private List<Rental> rentals = new ArrayList<>();

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    // Create tape request
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        store.requests.add(request);
        return request;
    }

    // Return tape and update status
    public boolean returnTape(Tape tape, Date currentDate) {
        for (Rental rental : rentals) {
            if (rental.getTape().equals(tape) && rental.getActualReturnDate() == null) {
                rental.setActualReturnDate(currentDate);
                rental.getTape().setAvailable(true);
                return true;
            }
        }
        return false;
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
    private String title;
    private double price;
    private boolean isAvailable;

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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

 class Rental {
    private Date due;
    private Date actualReturnDate;
    private double rentalPrice;
    private Customer customer;
    private Tape tape;

    public Rental(Customer customer, Tape tape, Date due) {
        this.customer = customer;
        this.tape = tape;
        this.due = due;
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

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }
}

 class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() {
        return rental;
    }
}