import java.util.*;

/**
 * Represents a musical tape in the store.
 */
class Tape {
    private String id;
    private String title;
    private boolean isAvailable;
    private double rentalPrice;
    private Date dueDate;

    // Constructor
public Tape() {
    }
    public Tape(String id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true; // Initially available
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
}

/**
 * Represents a customer of the store.
 */
class Customer {
    private String id;
    private String name;
    private String address;
    private List<Tape> rentedTapes;

    // Constructor
public Customer() {
        this.rentedTapes = new ArrayList<>();
    }
    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.rentedTapes = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public List<Tape> getRentedTapes() {
        return rentedTapes;
    }

    public void addRentedTape(Tape tape) {
        rentedTapes.add(tape);
    }

    public void removeRentedTape(Tape tape) {
        rentedTapes.remove(tape);
    }
}

/**
 * Represents a rental transaction in the store.
 */
class Rental {
    private Tape tape;
    private Customer customer;
    private Date rentalDate;
    private Date dueDate;

    // Constructor
public Rental() {
    }
    public Rental(Tape tape, Customer customer, Date rentalDate, Date dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
    }

    // Getters
    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }
}

/**
 * Represents the musical store.
 */
class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    // Constructor
    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Calculate total revenue from all rentals.
     * @return A double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = rentals.stream()
                .mapToDouble(rental -> rental.getTape().getRentalPrice())
                .sum();
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create overdue notifications.
     * @return A list of overdue notifications or null if no overdue rentals exist.
     */
    public List<String> findOverdueNotifications() {
        Date today = new Date();
        List<String> overdueNotifications = new ArrayList<>();

        for (Rental rental : rentals) {
            if (!rental.getTape().isAvailable() && rental.getDueDate().before(today)) {
                Customer customer = rental.getCustomer();
                overdueNotifications.add("Overdue Notice for Customer: " + customer.getName() +
                        ", Tape: " + rental.getTape().getTitle());
            }
        }

        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Determine the number of available tapes.
     * @return An integer representing the count of available tapes.
     */
    public int determineAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculate the average rental price for a store.
     * @return A double value representing the average price or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (tapes.isEmpty()) {
            return 0.0;
        }

        double total = tapes.stream().mapToDouble(Tape::getRentalPrice).sum();
        return Math.round((total / tapes.size()) * 100.0) / 100.0;
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes or an empty list if no requests exist.
     */
    public List<Tape> findTapesRequestedByMostCustomers() {
        Map<Tape, Integer> requestCount = new HashMap<>();

        for (Rental rental : rentals) {
            Tape tape = rental.getTape();
            requestCount.put(tape, requestCount.getOrDefault(tape, 0) + 1);
        }

        if (requestCount.isEmpty()) {
            return Collections.emptyList();
        }

        int maxRequests = Collections.max(requestCount.values());
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
            if (entry.getValue() == maxRequests) {
                mostRequestedTapes.add(entry.getKey());
            }
        }

        return mostRequestedTapes;
    }

    // Helper methods for managing tapes, customers, and rentals
    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:02:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
