import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<TapeRequest> tapeRequests = new ArrayList<>();

    // Add a rental and update bidirectional relationships
public Store() {
    }
    public void addRental(Rental rental) {
        rentals.add(rental);
        rental.getTape().setAvailable(false);
        rental.getCustomer().addRental(rental);
    }

    // Mark a rental as returned and update tape availability
    public void returnRental(Rental rental) {
        rental.setReturned(true);
        rental.getTape().setAvailable(true);
    }

    /**
     * Calculate total revenue from all rentals.
     * @return Total revenue rounded to 2 decimal places. Returns 0.00 if no rentals exist.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getRentalPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find overdue rentals and create notifications.
     * @return List of OverdueNotice objects for unreturned rentals past their due date. 
     *         Returns null if no overdue rentals exist.
     */
    public List<OverdueNotice> findOverdueRentals() {
        LocalDate today = LocalDate.now();
        List<OverdueNotice> notices = new ArrayList<>();
        for (Rental rental : rentals) {
            if (!rental.isReturned() && rental.getDueDate().isBefore(today)) {
                notices.add(new OverdueNotice(rental.getCustomer(), rental.getTape(), rental.getDueDate()));
            }
        }
        return notices.isEmpty() ? null : notices;
    }

    /**
     * Count available tapes.
     * @return Number of tapes marked as available. Returns 0 if none are available.
     */
    public int countAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate average rental price.
     * @return Average rental price. Returns 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = calculateTotalRevenue();
        return total / rentals.size();
    }

    /**
     * Find tapes with the highest number of requests.
     * @return List of most-requested tapes. Returns an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (TapeRequest request : tapeRequests) {
            Tape tape = request.getTape();
            requestCounts.put(tape, requestCounts.getOrDefault(tape, 0) + 1);
        }

        int maxCount = 0;
        for (int count : requestCounts.values()) {
            if (count > maxCount) {
                maxCount = count;
            }
        }

        List<Tape> mostRequested = new ArrayList<>();
        if (maxCount > 0) {
            for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
                if (entry.getValue() == maxCount) {
                    mostRequested.add(entry.getKey());
                }
            }
        }
        return mostRequested;
    }

    // Getters and Setters
    public List<Tape> getTapes() { return tapes; }
    public void setTapes(List<Tape> tapes) { this.tapes = tapes; }
    public List<Customer> getCustomers() { return customers; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    public List<TapeRequest> getTapeRequests() { return tapeRequests; }
    public void setTapeRequests(List<TapeRequest> tapeRequests) { this.tapeRequests = tapeRequests; }
}

class Tape {
    private String id;
    private String title;
    private double rentalPrice;
    private boolean available;

public Tape() {
    }
    public Tape(String id, String title, double rentalPrice, boolean available) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.available = available;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}

class Customer {
    private String id;
    private String name;
    private String address;
    private List<Rental> rentals = new ArrayList<>();

public Customer() {
    }
    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
}

class Rental {
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private boolean returned;
    private double rentalPrice;

public Rental() {
        this.returned = false;
    }
    public Rental(Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate, double rentalPrice) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.rentalPrice = rentalPrice;
        this.returned = false;
    }

    // Getters and Setters
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public LocalDate getRentalDate() { return rentalDate; }
    public void setRentalDate(LocalDate rentalDate) { this.rentalDate = rentalDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }
}

class TapeRequest {
    private Tape tape;
    private Customer customer;
    private LocalDate requestDate;

public TapeRequest() {
    }
    public TapeRequest(Tape tape, Customer customer, LocalDate requestDate) {
        this.tape = tape;
        this.customer = customer;
        this.requestDate = requestDate;
    }

    // Getters and Setters
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }
}

class OverdueNotice {
    private Customer customer;
    private Tape tape;
    private LocalDate dueDate;

public OverdueNotice() {
    }
    public OverdueNotice(Customer customer, Tape tape, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}
/*=== COMPILE LOG ===
2025-07-01 19:10:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
