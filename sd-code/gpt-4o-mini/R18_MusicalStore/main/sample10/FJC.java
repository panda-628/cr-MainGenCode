import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a musical store that manages tape rentals.
 */
 class MusicalStore {
    private List<Tape> tapes;
    private List<Rental> rentals;

    public MusicalStore() {
        tapes = new ArrayList<>();
        rentals = new ArrayList<>();
    }

    /**
     * Adds a new tape to the store.
     * @param tape The tape to be added.
     */
    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Calculates total revenue from all rentals.
     * @return Total revenue rounded to 2 decimal places, or 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            totalRevenue += rental.getTape().getRentalPrice();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue tapes.
     * @return A list of overdue notifications for each overdue rental or null if no overdue rentals exist.
     */
    public List<String> findOverdueCustomers() {
        List<String> overdueNotifications = new ArrayList<>();
        Date today = new Date();

        for (Rental rental : rentals) {
            if (!rental.isReturned() && rental.getDueDate().before(today)) {
                overdueNotifications.add("Overdue notice for customer: " + rental.getCustomer().getName() +
                        " for tape: " + rental.getTape().getTitle());
            }
        }

        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Determines the number of available tapes.
     * @return The number of available tapes, or 0 if none are available.
     */
    public int numberOfAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average rental price.
     * @return Average rental price, or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getRentalPrice();
        }
        return total / rentals.size();
    }

    /**
     * Finds tapes requested by most customers.
     * @return A list of tapes with the highest number of requests, or an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (Rental rental : rentals) {
            Tape tape = rental.getTape();
            requestCount.put(tape, requestCount.getOrDefault(tape, 0) + 1);
        }

        List<Tape> mostRequested = new ArrayList<>();
        int maxRequests = 0;
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
            if (entry.getValue() > maxRequests) {
                maxRequests = entry.getValue();
                mostRequested.clear();
                mostRequested.add(entry.getKey());
            } else if (entry.getValue() == maxRequests) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }

    // Getters and Setters for tapes and rentals
    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}

/**
 * Represents a tape in the musical store.
 */
class Tape {
    private String title;
    private double rentalPrice;
    private boolean available;

public Tape() {
        this.available = true;
    }
    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.available = true;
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
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

/**
 * Represents a customer in the musical store.
 */
class Customer {
    private String name;
    private String address;

public Customer() {
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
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
}

/**
 * Represents a rental transaction in the musical store.
 */
class Rental {
    private Tape tape;
    private Customer customer;
    private Date rentalDate;
    private Date dueDate;
    private boolean returned;

public Rental() {
        this.returned = false;
    }
    public Rental(Tape tape, Customer customer, Date rentalDate, Date dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returned = false;
    }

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

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }
}

/**
 * Represents the store assistant who manages tape requests and rentals.
 */
class StoreAssistant {
    private MusicalStore store;

public StoreAssistant() {
    }
    public StoreAssistant(MusicalStore store) {
        this.store = store;
    }

    /**
     * Checks if a requested tape is available.
     * @param tapeTitle The title of the tape to check.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(String tapeTitle) {
        for (Tape tape : store.getTapes()) {
            if (tape.getTitle().equalsIgnoreCase(tapeTitle) && tape.isAvailable()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Records a rental transaction.
     * @param customer The customer who is renting the tape.
     * @param tape The tape being rented.
     * @param rentalDate The date of rental.
     * @param dueDate The due date for returning the tape.
     * @return A message indicating the success of the rental transaction.
     */
    public String recordRental(Customer customer, Tape tape, Date rentalDate, Date dueDate) {
        if (!checkTapeAvailability(tape.getTitle())) {
            return "Tape is not available for rental.";
        }

        tape.setAvailable(false);
        Rental rental = new Rental(tape, customer, rentalDate, dueDate);
        store.getRentals().add(rental);
        return "Rental recorded successfully.";
    }

    /**
     * Checks the status of a tape rental for a customer.
     * @param customer The customer whose rental status is to be checked.
     * @param tapeTitle The title of the tape.
     * @return A message indicating the status of the tape for the customer.
     */
    public String checkRentalStatus(Customer customer, String tapeTitle) {
        for (Rental rental : store.getRentals()) {
            if (rental.getCustomer().equals(customer) && rental.getTape().getTitle().equalsIgnoreCase(tapeTitle)) {
                return rental.isReturned() ? "Tape has been returned." : "Tape is still rented.";
            }
        }
        return "No rental found for the specified tape.";
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:04:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
