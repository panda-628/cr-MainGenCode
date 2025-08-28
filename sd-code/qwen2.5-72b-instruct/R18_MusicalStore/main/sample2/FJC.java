import java.util.*;
import java.time.LocalDate;

/**
 * Represents a musical tape in the store.
 */
class Tape {
    private String id;
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private List<Rental> rentals;

public Tape() {
        this.isAvailable = true;
        this.rentals = new ArrayList<>();
    }
    public Tape(String id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.rentals = new ArrayList<>();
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

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Adds a rental to the tape's rental list.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
        this.isAvailable = false;
    }

    /**
     * Removes a rental from the tape's rental list.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        rentals.remove(rental);
        this.isAvailable = true;
    }
}

/**
 * Represents a customer in the store.
 */
class Customer {
    private String id;
    private String name;
    private String address;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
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

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Adds a rental to the customer's rental list.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Removes a rental from the customer's rental list.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }
}

/**
 * Represents a rental transaction.
 */
class Rental {
    private Tape tape;
    private Customer customer;
    private LocalDate dueDate;

public Rental() {
    }
    public Rental(Tape tape, Customer customer, LocalDate dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.dueDate = dueDate;
    }

    // Getters and Setters
    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}

/**
 * Represents the musical store.
 */
class MusicalStore {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    public MusicalStore() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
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

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Calculates the total revenue from all rentals.
     * @return A double value representing total revenue rounded to 2 decimal places. Returns 0.00 if no rentals exist.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = rentals.stream()
                .mapToDouble(rental -> rental.getTape().getRentalPrice())
                .sum();
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue tapes and creates an overdue notification for each overdue rental.
     * @return A list of overdue notifications. Returns null if no overdue rentals exist.
     */
    public List<String> findOverdueRentals() {
        LocalDate today = LocalDate.now();
        List<String> overdueNotifications = new ArrayList<>();

        for (Rental rental : rentals) {
            if (!rental.getTape().isAvailable() && today.isAfter(rental.getDueDate())) {
                overdueNotifications.add("Customer " + rental.getCustomer().getName() +
                        " has not returned tape " + rental.getTape().getTitle() +
                        " by due date " + rental.getDueDate());
            }
        }

        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Counts the number of available tapes.
     * @return An integer representing the number of available tapes. Returns 0 if no tapes are available.
     */
    public int countAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculates the average rental price for the store.
     * @return A double value representing the average rental price. Returns 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (tapes.isEmpty()) {
            return 0.0;
        }
        double totalRentalPrice = tapes.stream()
                .mapToDouble(Tape::getRentalPrice)
                .sum();
        return Math.round((totalRentalPrice / tapes.size()) * 100.0) / 100.0;
    }

    /**
     * Finds tapes requested by the most customers.
     * @return A list of tapes with the highest number of requests. Returns an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (Rental rental : rentals) {
            requestCounts.put(rental.getTape(), requestCounts.getOrDefault(rental.getTape(), 0) + 1);
        }

        if (requestCounts.isEmpty()) {
            return new ArrayList<>();
        }

        int maxRequests = Collections.max(requestCounts.values());
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
            if (entry.getValue() == maxRequests) {
                mostRequestedTapes.add(entry.getKey());
            }
        }

        return mostRequestedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:07:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
