import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a customer who can rent tapes.
 */
class Customer {
    private String name;
    private String address;
    private List<Rental> rentedTapes;

public Customer() {
        this.rentedTapes = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.rentedTapes = new ArrayList<>();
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

    public List<Rental> getRentedTapes() {
        return rentedTapes;
    }

    public void addRental(Rental rental) {
        this.rentedTapes.add(rental);
    }
}

/**
 * Represents a musical tape that can be rented.
 */
class Tape {
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private int requestCount;
    private List<Rental> rentals;

    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.requestCount = 0;
        this.rentals = new ArrayList<>();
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

    public int getRequestCount() {
        return requestCount;
    }

    public void requestTape() {
        this.requestCount++;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }
}

/**
 * Represents a rental agreement between a customer and a tape.
 */
class Rental {
    private Tape tape;
    private Customer customer;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double rentalPrice;

public Rental() {
        this.returnDate = null;
    }
    public Rental(Tape tape, Customer customer, LocalDate dueDate, double rentalPrice) {
        this.tape = tape;
        this.customer = customer;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.rentalPrice = rentalPrice;
    }

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }
}

/**
 * Manages the musical store's operations and data.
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

    public void addTape(Tape tape) {
        this.tapes.add(tape);
    }

    public void addCustomer(Customer customer) {
        this.customers.add(customer);
    }

    public void processRental(Tape tape, Customer customer, LocalDate dueDate) {
        if (tape.isAvailable()) {
            tape.setAvailable(false);
            Rental rental = new Rental(tape, customer, dueDate, tape.getRentalPrice());
            this.rentals.add(rental);
            customer.addRental(rental);
            tape.addRental(rental);
        }
    }

    /**
     * Calculate total revenue from all rentals for the store.
     * @return Double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        return this.rentals.stream()
                .mapToDouble(Rental::getRentalPrice)
                .sum();
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each.
     * @return List of messages for overdue customers, null if none.
     */
    public List<String> findOverdueCustomers() {
        LocalDate today = LocalDate.now();
        List<String> overdueMessages = new ArrayList<>();

        for (Rental rental : this.rentals) {
            if (rental.getReturnDate() == null && rental.getDueDate().isBefore(today)) {
                String message = String.format("Overdue notice for %s: Tape '%s' due on %s",
                        rental.getCustomer().getName(),
                        rental.getTape().getTitle(),
                        rental.getDueDate());
                overdueMessages.add(message);
            }
        }

        return overdueMessages.isEmpty() ? null : overdueMessages;
    }

    /**
     * Determine the number of available tapes in the store.
     * @return Number of available tapes.
     */
    public int determineAvailableTapes() {
        return (int) this.tapes.stream()
                .filter(Tape::isAvailable)
                .count();
    }

    /**
     * Calculate the average rental price for the store.
     * @return Average rental price.
     */
    public double calculateAverageRentalPrice() {
        if (this.rentals.isEmpty()) {
            return 0.0;
        }
        double total = this.rentals.stream()
                .mapToDouble(Rental::getRentalPrice)
                .sum();
        return total / this.rentals.size();
    }

    /**
     * Find tapes requested by the most customers.
     * @return List of tapes with the highest request counts.
     */
    public List<Tape> findMostRequestedTapes() {
        if (this.tapes.isEmpty()) {
            return new ArrayList<>();
        }

        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (Tape tape : this.tapes) {
            requestCounts.put(tape, tape.getRequestCount());
        }

        int maxRequests = requestCounts.values().stream()
                .max(Integer::compare)
                .orElse(0);

        if (maxRequests == 0) {
            return new ArrayList<>();
        }

        return requestCounts.entrySet().stream()
                .filter(entry -> entry.getValue() == maxRequests)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}

/**
 * Assistant to handle tape requests and manage rentals.
 */
class StoreAssistant {
    private Store store;

public StoreAssistant() {
    }
    public StoreAssistant(Store store) {
        this.store = store;
    }

    public void requestTape(Tape tape) {
        tape.requestTape();
        // Additional logic to handle requests can be added here
    }

    public void checkAvailability(Tape tape) {
        // Logic to check and update tape availability
    }

    public void updateRentalList(Rental rental) {
        // Logic to update the rental list
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:46:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
