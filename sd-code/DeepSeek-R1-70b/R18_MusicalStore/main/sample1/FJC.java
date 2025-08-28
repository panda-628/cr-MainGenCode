import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Enum for Tape status
enum TapeStatus {
    AVAILABLE,
    RENTED
}

// Overdue notification class
class OverdueNotification {
    private Customer customer;
    private Tape tape;
    private Date dueDate;

public OverdueNotification() {
    }
    public OverdueNotification(Customer customer, Tape tape, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
    }

    // Getters
    public Customer getCustomer() { return customer; }
    public Tape getTape() { return tape; }
    public Date getDueDate() { return dueDate; }
}

// Customer class
class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
}

// Tape class
class Tape {
    private String id;
    private String title;
    private double rentalPrice;
    private TapeStatus status;
    private int requestCount;

public Tape() {
        this.status = TapeStatus.AVAILABLE;
        this.requestCount = 0;
    }
    public Tape(String id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.status = TapeStatus.AVAILABLE;
        this.requestCount = 0;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public double getRentalPrice() { return rentalPrice; }
    public TapeStatus getStatus() { return status; }
    public void setStatus(TapeStatus status) { this.status = status; }
    public int getRequestCount() { return requestCount; }
    public void setRequestCount(int requestCount) { this.requestCount = requestCount; }
}

// Rental class
class Rental {
    private Date rentalDate;
    private Date dueDate;
    private Date returnDate;
    private Customer customer;
    private Tape tape;

public Rental() {
        this.returnDate = null;
    }
    public Rental(Date rentalDate, Date dueDate, Customer customer, Tape tape) {
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.customer = customer;
        this.tape = tape;
    }

    // Getters and Setters
    public Date getRentalDate() { return rentalDate; }
    public Date getDueDate() { return dueDate; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public Customer getCustomer() { return customer; }
    public Tape getTape() { return tape; }
}

// Store class with computational methods
 class Store {
    private List<Tape> tapes;
    private List<Rental> rentals;

    public Store() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public List<Tape> getTapes() { return tapes; }
    public void setTapes(List<Tape> tapes) { this.tapes = tapes; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    /**
     * Calculate total revenue from all rentals for the store.
     * @return A double value representing total revenue rounded to 2 decimal places. Returns 0.00 if no rentals.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getRentalPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each.
     * @return A list of OverdueNotification objects. Returns null if no overdue rentals.
     */
    public List<OverdueNotification> findOverdueCustomers() {
        List<OverdueNotification> notifications = new ArrayList<>();
        Date today = new Date();
        for (Rental rental : rentals) {
            if (rental.getDueDate().before(today) && rental.getReturnDate() == null) {
                notifications.add(new OverdueNotification(rental.getCustomer(), rental.getTape(), rental.getDueDate()));
            }
        }
        return notifications.isEmpty() ? null : notifications;
    }

    /**
     * Determine the number of available tapes in the store.
     * @return The count of available tapes. Returns 0 if no tapes are available.
     */
    public int determineAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.getStatus() == TapeStatus.AVAILABLE) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average rental price for the store.
     * @return The average rental price. Returns 0.0 if no rentals exist.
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
     * Find the tapes requested by the most customers.
     * @return A list of tapes with the highest request count. Returns empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (tapes.isEmpty()) {
            return new ArrayList<>();
        }
        int maxRequests = 0;
        for (Tape tape : tapes) {
            if (tape.getRequestCount() > maxRequests) {
                maxRequests = tape.getRequestCount();
            }
        }
        if (maxRequests == 0) {
            return new ArrayList<>();
        }
        List<Tape> mostRequested = new ArrayList<>();
        for (Tape tape : tapes) {
            if (tape.getRequestCount() == maxRequests) {
                mostRequested.add(tape);
            }
        }
        return mostRequested;
    }

    // Helper method to add a tape
    public void addTape(Tape tape) {
        this.tapes.add(tape);
    }

    // Helper method to add a rental
    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:41:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
