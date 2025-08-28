import java.util.*;
import java.util.stream.Collectors;

// Helper class for OverdueNotification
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
    private Customer customer;
    private Tape tape;
    private Date due;
    private Date actualReturnDate;
    private double rentalPrice;  // Stores price at time of rental
    
    public Rental(Customer customer, Tape tape, Date due, double rentalPrice) {
        this.customer = customer;
        this.tape = tape;
        this.due = due;
        this.rentalPrice = rentalPrice;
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
    
    public Customer getCustomer() {
        return customer;
    }
    
    public Tape getTape() {
        return tape;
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

class Customer {
    private Store store;
    private String address;
    
    public Customer(Store store, String address) {
        this.store = store;
        this.address = address;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        store.addTapeRequest(request);
        return request;
    }
    
    public boolean returnTape(Tape tape, Date currentDate) {
        Rental rental = store.findActiveRental(this, tape);
        if (rental != null) {
            rental.setActualReturnDate(currentDate);
            tape.setAvailable(true);
            return true;
        }
        return false;
    }
}

class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();
    
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }
    
    public void addTapeRequest(TapeRequest request) {
        requests.add(request);
    }
    
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }
    
    public void recordRental(Rental rental) {
        rentals.add(rental);
        rental.getTape().setAvailable(false);
    }
    
    public Rental findActiveRental(Customer customer, Tape tape) {
        return rentals.stream()
            .filter(r -> r.getCustomer().equals(customer))
            .filter(r -> r.getTape().equals(tape))
            .filter(r -> r.getActualReturnDate() == null)
            .findFirst()
            .orElse(null);
    }
    
    /**
     * Calculate total revenue from all rentals.
     * Sums rental prices of all rentals in the store.
     * 
     * @return Total revenue rounded to 2 decimal places. Returns 0.00 if no rentals exist.
     */
    public double calculateTotalRentalRevenue() {
        double total = rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .sum();
        return Math.round(total * 100.0) / 100.0;
    }
    
    /**
     * Find customers with overdue tapes and create notifications.
     * Identifies rentals that are unreturned and past their due date.
     * Creates OverdueNotification for each qualifying rental.
     * 
     * @param currentDate The current date to compare against due dates.
     * @return Distinct list of customers with overdue rentals, or null if none exist.
     * @throws NullPointerException if currentDate is null.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        if (currentDate == null) {
            throw new NullPointerException("currentDate cannot be null");
        }
        
        List<Rental> overdueRentals = rentals.stream()
            .filter(r -> r.getActualReturnDate() == null)
            .filter(r -> r.getDueDate().before(currentDate))
            .collect(Collectors.toList());
            
        if (overdueRentals.isEmpty()) {
            return null;
        }
        
        // Create notifications and get distinct customers
        overdueRentals.forEach(r -> notifications.add(new OverdueNotification(r)));
        return overdueRentals.stream()
            .map(Rental::getCustomer)
            .distinct()
            .collect(Collectors.toList());
    }
    
    /**
     * Count the number of available tapes in the store.
     * 
     * @return Number of tapes marked as available. Returns 0 if none available.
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
        if (rentals.isEmpty()) {
            return 0.0;
        }
        return rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .average()
            .getAsDouble();
    }
    
    /**
     * Find tapes with the highest number of requests.
     * 
     * @return List of most requested tapes. Returns empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) {
            return new ArrayList<>();
        }
        
        Map<Tape, Long> tapeCounts = requests.stream()
            .collect(Collectors.groupingBy(
                TapeRequest::getTape, 
                Collectors.counting()
            ));
            
        long maxCount = Collections.max(tapeCounts.values());
        
        return tapeCounts.entrySet().stream()
            .filter(e -> e.getValue() == maxCount)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }
    
    // Helper methods for domain operations
    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }
    
    public Tape searchForAvailableTape(TapeRequest request) {
        return request.getTape().isAvailable() ? request.getTape() : null;
    }
    
    public double searchRentalPrice(TapeRequest request) {
        return request.getTape().getPrice();
    }
    
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() == null;
    }
    
    // Getters for collections
    public List<Tape> getTapes() { return tapes; }
    public List<Customer> getCustomers() { return customers; }
    public List<TapeRequest> getRequests() { return requests; }
    public List<Rental> getRentals() { return rentals; }
    public List<OverdueNotification> getNotifications() { return notifications; }
}