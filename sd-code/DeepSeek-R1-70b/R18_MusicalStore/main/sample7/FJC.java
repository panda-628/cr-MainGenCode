import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a customer in the musical store.
 */
class Customer {
    private String name;
    private String address;
    private List<TapeRequest> requests;
    private List<Rental> rentals;

public Customer() {
        this.requests = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.requests = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<TapeRequest> getRequests() { return requests; }
    public void setRequests(List<TapeRequest> requests) { this.requests = requests; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
}

/**
 * Represents a tape request by a customer.
 */
class TapeRequest {
    private Tape tape;
    private Date requestDate;

public TapeRequest() {
    }
    public TapeRequest(Tape tape, Date requestDate) {
        this.tape = tape;
        this.requestDate = requestDate;
    }

    // Getters and Setters
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public Date getRequestDate() { return requestDate; }
    public void setRequestDate(Date requestDate) { this.requestDate = requestDate; }
}

/**
 * Represents a musical tape in the store.
 */
class Tape {
    private String title;
    private String status;
    private double rentalPrice;
    private int requestCount;

public Tape() {
        this.status = "Available";
        this.rentalPrice = 0.0;
        this.requestCount = 0;
    }
    public Tape(String title) {
        this.title = title;
        this.status = "Available";
        this.rentalPrice = 0.0;
        this.requestCount = 0;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }
    public int getRequestCount() { return requestCount; }
    public void setRequestCount(int requestCount) { this.requestCount = requestCount; }
}

/**
 * Represents a rental agreement between a customer and the store.
 */
class Rental {
    private Customer customer;
    private Tape tape;
    private Date rentalDate;
    private Date dueDate;
    private Date returnDate;
    private double price;

public Rental() {
        this.returnDate = null;
    }
    public Rental(Customer customer, Tape tape, Date rentalDate, Date dueDate, double price) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.price = price;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public Date getRentalDate() { return rentalDate; }
    public void setRentalDate(Date rentalDate) { this.rentalDate = rentalDate; }
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

/**
 * Represents an overdue notification for a customer.
 */
class OverdueNotification {
    private Customer customer;
    private Rental rental;

public OverdueNotification() {
    }
    public OverdueNotification(Customer customer, Rental rental) {
        this.customer = customer;
        this.rental = rental;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Rental getRental() { return rental; }
    public void setRental(Rental rental) { this.rental = rental; }
}

/**
 * Represents the musical store with its operations.
 */
 class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public List<Tape> getTapes() { return tapes; }
    public void setTapes(List<Tape> tapes) { this.tapes = tapes; }
    public List<Customer> getCustomers() { return customers; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    /**
     * Adds a new tape to the store.
     * @param tape The tape to add.
     */
    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Adds a new customer to the store.
     * @param customer The customer to add.
     */
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Adds a new rental agreement to the store.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Calculate total revenue from all rentals for the store.
     * @return A double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each.
     * @return A list of OverdueNotification objects or null if none exist.
     */
    public List<OverdueNotification> findOverdueCustomers() {
        List<OverdueNotification> notifications = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null && new Date().before(rental.getDueDate())) {
                notifications.add(new OverdueNotification(rental.getCustomer(), rental));
            }
        }
        return notifications.isEmpty() ? null : notifications;
    }

    /**
     * Determine the number of available tapes in the store.
     * @return The count of available tapes.
     */
    public int determineAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.getStatus().equals("Available")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average rental price for the store.
     * @return The average rental price or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getPrice();
        }
        return total / rentals.size();
    }

    /**
     * Find the tapes requested by the most customers.
     * @return A list of tapes with the highest request count or an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (Customer customer : customers) {
            for (TapeRequest request : customer.getRequests()) {
                Tape tape = request.getTape();
                requestCounts.put(tape, requestCounts.getOrDefault(tape, 0) + 1);
            }
        }
        if (requestCounts.isEmpty()) {
            return new ArrayList<>();
        }
        int maxRequests = Integer.MIN_VALUE;
        for (int count : requestCounts.values()) {
            if (count > maxRequests) {
                maxRequests = count;
            }
        }
        List<Tape> mostRequested = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
            if (entry.getValue() == maxRequests) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:37:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
