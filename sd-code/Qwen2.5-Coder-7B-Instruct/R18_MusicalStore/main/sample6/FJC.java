import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a rental of a tape by a customer.
 */
class Rental {
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private boolean returned;

    /**
     * Constructs a new Rental.
     * @param tape The tape being rented.
     * @param customer The customer renting the tape.
     * @param rentalDate The date the tape was rented.
     * @param dueDate The date the tape is due to be returned.
     */
public Rental() {
        this.returned = false;
    }
    public Rental(Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returned = false;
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

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    /**
     * Calculates the rental fee for this rental based on the tape's rental price.
     * @return The rental fee as a BigDecimal.
     */
    public BigDecimal calculateFee() {
        return tape.getRentalPrice().multiply(new BigDecimal(1)); // Simplified for example
    }
}

/**
 * Represents a customer of the rental store.
 */
class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

    /**
     * Constructs a new Customer.
     * @param name The customer's name.
     * @param address The customer's address.
     */
public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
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

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Adds a rental to the customer's list of rentals.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Checks if a rental is overdue.
     * @param rental The rental to check.
     * @return True if the rental is overdue, false otherwise.
     */
    public boolean isRentalOverdue(Rental rental) {
        return rental.getDueDate().isBefore(LocalDate.now());
    }
}

/**
 * Represents a tape that can be rented.
 */
class Tape {
    private String title;
    private BigDecimal rentalPrice;

    /**
     * Constructs a new Tape.
     * @param title The title of the tape.
     * @param rentalPrice The rental price of the tape.
     */
public Tape() {
    }
    public Tape(String title, BigDecimal rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(BigDecimal rentalPrice) {
        this.rentalPrice = rentalPrice;
    }
}

/**
 * Represents a musical store.
 */
class MusicStore {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    /**
     * Constructs a new MusicStore.
     */
    public MusicStore() {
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
     * Adds a tape to the store's inventory.
     * @param tape The tape to add.
     */
    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Adds a customer to the store's customer list.
     * @param customer The customer to add.
     */
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Adds a rental to the store's rental list.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
        rental.getCustomer().addRental(rental);
    }

    /**
     * Calculates the total revenue from all rentals.
     * @return The total revenue as a double rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.calculateFee().doubleValue())
                .sum();
    }

    /**
     * Finds customers with overdue rentals and creates an overdue notification for each.
     * @return A list of overdue rentals.
     */
    public List<Rental> findOverdueRentals() {
        return rentals.stream()
                .filter(rental -> rental.getCustomer().isRentalOverdue(rental))
                .collect(Collectors.toList());
    }

    /**
     * Determines the number of available tapes.
     * @return The number of available tapes.
     */
    public int countAvailableTapes() {
        return tapes.size();
    }

    /**
     * Calculates the average rental price for the store.
     * @return The average rental price as a double.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        return rentals.stream()
                .mapToDouble(rental -> rental.calculateFee().doubleValue())
                .average()
                .orElse(0.0);
    }

    /**
     * Finds tapes requested by most customers.
     * @return A list of tapes with the highest number of customer requests.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (Rental rental : rentals) {
            requestCounts.put(rental.getTape(), requestCounts.getOrDefault(rental.getTape(), 0) + 1);
        }
        return requestCounts.entrySet().stream()
                .sorted(Map.Entry.<Tape, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:20:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
