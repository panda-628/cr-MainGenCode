import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a musical tape in the store.
 */
 class Tape {
    private String id;
    private String title;
    private double rentalPrice;
    private boolean available;
    private List<Request> requests = new ArrayList<>();

public Tape() {
        this.available = true;
    }
    public Tape(String id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.available = true;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public List<Request> getRequests() { return requests; }
    public void setRequests(List<Request> requests) { this.requests = requests; }

    /**
     * Adds a request for this tape and maintains bidirectional relationship.
     * @param request The request to add
     */
    public void addRequest(Request request) {
        if (!requests.contains(request)) {
            requests.add(request);
            request.setTape(this);
        }
    }

    /**
     * Removes a request from this tape and maintains bidirectional relationship.
     * @param request The request to remove
     */
    public void removeRequest(Request request) {
        if (requests.contains(request)) {
            requests.remove(request);
            request.setTape(null);
        }
    }
}

/**
 * Represents a customer of the musical store.
 */
 class Customer {
    private String id;
    private String name;
    private String address;
    private List<Rental> rentals = new ArrayList<>();
    private List<Request> requests = new ArrayList<>();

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
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    public List<Request> getRequests() { return requests; }
    public void setRequests(List<Request> requests) { this.requests = requests; }

    /**
     * Adds a rental for this customer and maintains bidirectional relationship.
     * @param rental The rental to add
     */
    public void addRental(Rental rental) {
        if (!rentals.contains(rental)) {
            rentals.add(rental);
            rental.setCustomer(this);
        }
    }

    /**
     * Removes a rental from this customer and maintains bidirectional relationship.
     * @param rental The rental to remove
     */
    public void removeRental(Rental rental) {
        if (rentals.contains(rental)) {
            rentals.remove(rental);
            rental.setCustomer(null);
        }
    }

    /**
     * Adds a request for this customer and maintains bidirectional relationship.
     * @param request The request to add
     */
    public void addRequest(Request request) {
        if (!requests.contains(request)) {
            requests.add(request);
            request.setCustomer(this);
        }
    }

    /**
     * Removes a request from this customer and maintains bidirectional relationship.
     * @param request The request to remove
     */
    public void removeRequest(Request request) {
        if (requests.contains(request)) {
            requests.remove(request);
            request.setCustomer(null);
        }
    }
}

/**
 * Represents a rental transaction for a tape.
 */
 class Rental {
    private String id;
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double rentalPrice;

public Rental() {
    }
    public Rental(String id, Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate, double rentalPrice) {
        this.id = id;
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.rentalPrice = rentalPrice;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public LocalDate getRentalDate() { return rentalDate; }
    public void setRentalDate(LocalDate rentalDate) { this.rentalDate = rentalDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }
}

/**
 * Represents a customer request for a tape.
 */
 class Request {
    private String id;
    private Customer customer;
    private Tape tape;
    private LocalDate requestDate;

public Request() {
    }
    public Request(String id, Customer customer, Tape tape, LocalDate requestDate) {
        this.id = id;
        this.customer = customer;
        this.tape = tape;
        this.requestDate = requestDate;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }
}

/**
 * Represents an overdue notification for a rental.
 */
 class OverdueNotification {
    private Customer customer;
    private Tape tape;
    private LocalDate dueDate;

public OverdueNotification() {
    }
    public OverdueNotification(Customer customer, Tape tape, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
    }

    // Getters and setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}

/**
 * Represents a musical store with tapes, customers, rentals, and requests.
 */
 class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<Request> requests = new ArrayList<>();

    // Getters and setters
public Store() {
    }
    public List<Tape> getTapes() { return tapes; }
    public void setTapes(List<Tape> tapes) { this.tapes = tapes; }
    public List<Customer> getCustomers() { return customers; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    public List<Request> getRequests() { return requests; }
    public void setRequests(List<Request> requests) { this.requests = requests; }

    /**
     * Adds a tape to the store and maintains bidirectional relationships.
     * @param tape The tape to add
     */
    public void addTape(Tape tape) {
        if (!tapes.contains(tape)) {
            tapes.add(tape);
        }
    }

    /**
     * Adds a customer to the store and maintains bidirectional relationships.
     * @param customer The customer to add
     */
    public void addCustomer(Customer customer) {
        if (!customers.contains(customer)) {
            customers.add(customer);
        }
    }

    /**
     * Adds a rental to the store and updates tape availability.
     * @param rental The rental to add
     */
    public void addRental(Rental rental) {
        if (!rentals.contains(rental)) {
            rentals.add(rental);
            // Maintain bidirectional relationship
            rental.getCustomer().addRental(rental);
            // Update tape availability
            rental.getTape().setAvailable(false);
        }
    }

    /**
     * Adds a request to the store and maintains bidirectional relationships.
     * @param request The request to add
     */
    public void addRequest(Request request) {
        if (!requests.contains(request)) {
            requests.add(request);
            // Maintain bidirectional relationships
            request.getCustomer().addRequest(request);
            request.getTape().addRequest(request);
        }
    }

    /**
     * Calculates total revenue from all rentals in the store.
     * 
     * @return Double value representing total revenue rounded to 2 decimal places.
     *         Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .reduce(0.0, (a, b) -> Math.round((a + b) * 100.0) / 100.0);
    }

    /**
     * Finds customers with overdue tapes and creates overdue notifications.
     * 
     * @return List of OverdueNotification objects for each overdue rental,
     *         or null if no overdue rentals exist.
     */
    public List<OverdueNotification> findOverdueRentals() {
        List<OverdueNotification> overdueNotifications = rentals.stream()
            .filter(rental -> rental.getReturnDate() == null)
            .filter(rental -> rental.getDueDate().isBefore(LocalDate.now()))
            .map(rental -> new OverdueNotification(
                rental.getCustomer(), 
                rental.getTape(), 
                rental.getDueDate()
            ))
            .collect(Collectors.toList());
        
        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Determines the number of available tapes in the store.
     * 
     * @return Number of available tapes. Returns 0 when no tapes are available.
     */
    public long countAvailableTapes() {
        return tapes.stream()
            .filter(Tape::isAvailable)
            .count();
    }

    /**
     * Calculates the average rental price for the store.
     * 
     * @return Double value representing average rental price.
     *         Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        return rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .average()
            .orElse(0.0);
    }

    /**
     * Finds tapes with the highest number of customer requests.
     * 
     * @return List of tapes with maximum requests.
     *         Returns an empty list (not null) when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) {
            return Collections.emptyList();
        }

        // Count requests per tape
        Map<Tape, Long> requestCounts = requests.stream()
            .collect(Collectors.groupingBy(
                Request::getTape, 
                Collectors.counting()
            ));

        // Find maximum request count
        long maxCount = Collections.max(requestCounts.values());

        // Return tapes with max request count
        return requestCounts.entrySet().stream()
            .filter(entry -> entry.getValue() == maxCount)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:11:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
