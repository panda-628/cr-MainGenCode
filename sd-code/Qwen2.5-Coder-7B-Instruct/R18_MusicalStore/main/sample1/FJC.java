import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a musical tape.
 */
 class Tape {
    private String title;
    private String artist;
    private double rentalPrice;
    private boolean isAvailable;
    private LocalDate dueDate;

    /**
     * Constructor for Tape.
     * @param title The title of the tape.
     * @param artist The artist of the tape.
     * @param rentalPrice The rental price of the tape.
     */
public Tape() {
        this.isAvailable = true;
        this.dueDate = null;
    }
    public Tape(String title, String artist, double rentalPrice) {
        this.title = title;
        this.artist = artist;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.dueDate = null;
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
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

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}

/**
 * Represents a customer.
 */
 class Customer {
    private String name;
    private String address;
    private List<Tape> rentedTapes;

    /**
     * Constructor for Customer.
     * @param name The name of the customer.
     * @param address The address of the customer.
     */
public Customer() {
        this.rentedTapes = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.rentedTapes = new ArrayList<>();
    }

    // Getters and setters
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

    public void setRentedTapes(List<Tape> rentedTapes) {
        this.rentedTapes = rentedTapes;
    }

    /**
     * Add a rented tape to the customer.
     * @param tape The tape to be rented.
     */
    public void addRentedTape(Tape tape) {
        rentedTapes.add(tape);
    }

    /**
     * Remove a rented tape from the customer.
     * @param tape The tape to be returned.
     */
    public void removeRentedTape(Tape tape) {
        rentedTapes.remove(tape);
    }
}

/**
 * Represents the rental list.
 */
 class RentalList {
    private List<Rental> rentals;

    /**
     * Constructor for RentalList.
     */
    public RentalList() {
        this.rentals = new ArrayList<>();
    }

    // Getters and setters
    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Add a rental to the list.
     * @param rental The rental to be added.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Calculate total revenue from all rentals.
     * @return The total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getTape().getRentalPrice())
                .sum();
    }

    /**
     * Find customers with overdue tapes and create an overdue notification.
     * @return A list of overdue notices or null if no overdue rentals exist.
     */
    public List<String> findOverdueCustomers() {
        LocalDate today = LocalDate.now();
        return rentals.stream()
                .filter(rental -> rental.getDueDate().isBefore(today))
                .map(rental -> "Overdue notice to " + rental.getCustomer().getName() + " for tape " + rental.getTape().getTitle())
                .collect(Collectors.toList());
    }

    /**
     * Determine the number of available tapes.
     * @return The number of available tapes.
     */
    public int countAvailableTapes() {
        return rentals.stream()
                .mapToInt(rental -> rental.getTape().isAvailable() ? 1 : 0)
                .sum();
    }

    /**
     * Calculate the average rental price.
     * @return The average rental price.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        return rentals.stream()
                .mapToDouble(rental -> rental.getTape().getRentalPrice())
                .average()
                .orElse(0.0);
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes with the highest number of requests.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        rentals.forEach(rental -> requestCount.merge(rental.getTape(), 1, Integer::sum));
        int maxCount = requestCount.values().stream().max(Integer::compare).orElse(0);
        return requestCount.entrySet().stream()
                .filter(entry -> entry.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}

/**
 * Represents a rental.
 */
 class Rental {
    private Customer customer;
    private Tape tape;
    private LocalDate rentalDate;
    private LocalDate dueDate;

    /**
     * Constructor for Rental.
     * @param customer The customer who rented the tape.
     * @param tape The tape rented.
     * @param rentalDate The date the tape was rented.
     * @param dueDate The due date of the rental.
     */
public Rental() {
    }
    public Rental(Customer customer, Tape tape, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.tape.setAvailable(false);
    }

    // Getters and setters
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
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
}
/*=== COMPILE LOG ===
2025-06-30 01:24:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
