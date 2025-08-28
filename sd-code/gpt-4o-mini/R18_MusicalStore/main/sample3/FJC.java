import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a customer in the musical store.
 */
class Customer {
    private String name;
    private String address;
    private List<Rental> overdueRentals = new ArrayList<>();

public Customer() {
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

    public List<Rental> getOverdueRentals() {
        return overdueRentals;
    }

    public void addRental(Rental rental) {
        overdueRentals.add(rental);
    }
}

/**
 * Represents a musical tape.
 */
class Tape {
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private int rentalCount;

public Tape() {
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

    public int getRentalCount() {
        return rentalCount;
    }

    public void incrementRentalCount() {
        this.rentalCount++;
    }
}

/**
 * Represents a rental transaction.
 */
class Rental {
    private Customer customer;
    private Tape tape;
    private Date rentalDate;
    private Date dueDate;

public Rental() {
    }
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

    public Date getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
}

/**
 * Manages tape requests and rentals.
 */
class StoreAssistant {
    private List<Tape> tapes = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Checks if a requested tape is available.
     * @param title The title of the tape to check.
     * @return true if available, false otherwise.
     */
public StoreAssistant() {
    }
    public boolean checkTapeAvailability(String title) {
        return tapes.stream().anyMatch(tape -> tape.getTitle().equalsIgnoreCase(title) && tape.isAvailable());
    }

    /**
     * Records a rental by updating the rental list.
     * @param rental The rental to record.
     * @return A message indicating the success of the operation.
     */
    public String recordRental(Rental rental) {
        rentals.add(rental);
        rental.getTape().setAvailable(false);
        rental.getTape().incrementRentalCount();
        return "Rental recorded successfully.";
    }

    /**
     * Calculates total revenue from all rentals for a store.
     * @return Double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        return rentals.stream().mapToDouble(rental -> rental.getTape().getRentalPrice()).sum();
    }

    /**
     * Finds customers with overdue tapes and creates notifications.
     * @return List of overdue notification messages or null if no overdue rentals exist.
     */
    public List<String> findOverdueCustomers(Date currentDate) {
        List<String> notifications = rentals.stream()
                .filter(rental -> rental.getDueDate().before(currentDate))
                .map(rental -> "Overdue notice for " + rental.getCustomer().getName() + " for tape " + rental.getTape().getTitle())
                .collect(Collectors.toList());

        return notifications.isEmpty() ? null : notifications;
    }

    /**
     * Determines the number of available tapes.
     * @return Number of available tapes.
     */
    public int numberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculates the average rental price for a store.
     * @return Average rental price or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        return rentals.isEmpty() ? 0.0 : rentals.stream().mapToDouble(rental -> rental.getTape().getRentalPrice()).average().orElse(0.0);
    }

    /**
     * Finds tapes requested by most customers.
     * @return List of tapes with the highest number of requests.
     */
    public List<Tape> findMostRequestedTapes() {
        return tapes.stream()
                .filter(tape -> tape.getRentalCount() == tapes.stream().mapToInt(Tape::getRentalCount).max().orElse(0))
                .collect(Collectors.toList());
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }
}

/**
 * Represents store management handling operations like submitting new tapes.
 */
class StoreManagement {
    private StoreAssistant storeAssistant;

public StoreManagement() {
    }
    public StoreManagement(StoreAssistant storeAssistant) {
        this.storeAssistant = storeAssistant;
    }

    /**
     * Submits a new tape to the store.
     * @param tape The new tape to be added.
     */
    public void submitNewTape(Tape tape) {
        storeAssistant.addTape(tape);
    }

    /**
     * Submits price changes for a tape.
     * @param tape The tape whose price is to be changed.
     * @param newPrice The new rental price.
     */
    public void submitPriceChange(Tape tape, double newPrice) {
        tape.setRentalPrice(newPrice);
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:04:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
