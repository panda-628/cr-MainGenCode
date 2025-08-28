import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Represents a musical tape available for rental.
 */
 class Tape {
    private String id;
    private String title;
    private double rentalPrice;

public Tape() {
    }
    public Tape(String id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }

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

/**
 * Represents a customer of the musical store.
 */
 class Customer {
    private String id;
    private String name;
    private String address;

public Customer() {
    }
    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}

/**
 * Represents a rental transaction of a tape to a customer.
 */
 class Rental {
    private Tape tape;
    private Customer customer;
    private Date rentalDate;
    private Date dueDate;
    private Date returnDate;
    private double rentalPrice; // Price at time of rental

public Rental() {
    }
    public Rental(Tape tape, Customer customer, Date rentalDate, Date dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.rentalPrice = tape.getRentalPrice();
    }

    // Getters and setters
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Date getRentalDate() { return rentalDate; }
    public void setRentalDate(Date rentalDate) { this.rentalDate = rentalDate; }
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }
}

/**
 * Represents a customer's request for a specific tape.
 */
 class Request {
    private Customer customer;
    private Tape tape;
    private Date requestDate;

public Request() {
    }
    public Request(Customer customer, Tape tape, Date requestDate) {
        this.customer = customer;
        this.tape = tape;
        this.requestDate = requestDate;
    }

    // Getters and setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public Date getRequestDate() { return requestDate; }
    public void setRequestDate(Date requestDate) { this.requestDate = requestDate; }
}

/**
 * Represents an overdue notice for a rental.
 */
 class OverdueNotice {
    private Customer customer;
    private Tape tape;
    private Date dueDate;

public OverdueNotice() {
    }
    public OverdueNotice(Customer customer, Tape tape, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
    }

    // Getters and setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
}

/**
 * Manages all store operations, rentals, requests, and tapes.
 */
 class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<Request> requests = new ArrayList<>();

    // Methods to maintain bidirectional relationships
    
public Store() {
    }
    public void addTape(Tape tape) {
        if (tape != null && !tapes.contains(tape)) {
            tapes.add(tape);
        }
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
        // Remove associated rentals and requests
        rentals.removeIf(r -> r.getTape().equals(tape));
        requests.removeIf(req -> req.getTape().equals(tape));
    }

    public void addCustomer(Customer customer) {
        if (customer != null && !customers.contains(customer)) {
            customers.add(customer);
        }
    }

    public void removeCustomer(Customer customer) {
        customers.remove(customer);
        // Remove associated rentals and requests
        rentals.removeIf(r -> r.getCustomer().equals(customer));
        requests.removeIf(req -> req.getCustomer().equals(customer));
    }

    public void addRental(Rental rental) {
        if (rental != null && 
            tapes.contains(rental.getTape()) && 
            customers.contains(rental.getCustomer()) &&
            !rentals.contains(rental)) {
            rentals.add(rental);
        }
    }

    public void returnRental(Rental rental, Date returnDate) {
        if (rentals.contains(rental)) {
            rental.setReturnDate(returnDate);
        }
    }

    public void addRequest(Request request) {
        if (request != null && 
            tapes.contains(request.getTape()) && 
            customers.contains(request.getCustomer()) &&
            !requests.contains(request)) {
            requests.add(request);
        }
    }

    // Computational requirement methods

    /**
     * Calculates total revenue from all completed rentals in the store.
     * @return Total revenue rounded to two decimal places. Returns 0.00 if no rentals exist.
     */
    public double calculateTotalRevenue() {
        double total = rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .sum();
        
        return BigDecimal.valueOf(total)
            .setScale(2, RoundingMode.HALF_UP)
            .doubleValue();
    }

    /**
     * Finds overdue rentals and creates notices for each.
     * @param currentDate Date to compare against for overdue status
     * @return List of overdue notices, or null if no overdue rentals exist
     */
    public List<OverdueNotice> findOverdueRentals(Date currentDate) {
        List<Rental> overdueRentals = rentals.stream()
            .filter(r -> r.getReturnDate() == null)
            .filter(r -> r.getDueDate().before(currentDate))
            .collect(Collectors.toList());
        
        if (overdueRentals.isEmpty()) {
            return null;
        }
        
        return overdueRentals.stream()
            .map(r -> new OverdueNotice(r.getCustomer(), r.getTape(), r.getDueDate()))
            .collect(Collectors.toList());
    }

    /**
     * Counts currently available tapes (not rented out).
     * @return Number of available tapes, 0 if none available
     */
    public int countAvailableTapes() {
        long rentedCount = rentals.stream()
            .filter(r -> r.getReturnDate() == null)
            .map(Rental::getTape)
            .distinct()
            .count();
            
        return (int) (tapes.size() - rentedCount);
    }

    /**
     * Calculates average rental price across all rentals.
     * @return Average rental price as double, 0.0 if no rentals exist
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        
        double total = calculateTotalRevenue();
        return total / rentals.size();
    }

    /**
     * Finds tapes with the highest number of customer requests.
     * @return List of most-requested tapes, empty list if no requests exist
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) {
            return new ArrayList<>();
        }
        
        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (Request req : requests) {
            requestCounts.put(req.getTape(), 
                requestCounts.getOrDefault(req.getTape(), 0) + 1);
        }
        
        int maxCount = Collections.max(requestCounts.values());
        return requestCounts.entrySet().stream()
            .filter(e -> e.getValue() == maxCount)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }

    // Standard getters for collections
    public List<Tape> getTapes() { return tapes; }
    public List<Customer> getCustomers() { return customers; }
    public List<Rental> getRentals() { return rentals; }
    public List<Request> getRequests() { return requests; }
}
/*=== COMPILE LOG ===
2025-07-01 19:27:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
