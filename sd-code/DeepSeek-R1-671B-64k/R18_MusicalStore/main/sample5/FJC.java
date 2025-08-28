import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<Request> requests = new ArrayList<>();

    // Getters and setters for collections
public Store() {
    }
    public List<Tape> getTapes() { return tapes; }
    public void setTapes(List<Tape> tapes) { this.tapes = tapes; }

    public List<Customer> getCustomers() { return customers; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }

    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    public List<Request> getRequests() { return requests; }
    public void setRequests(List<Request> requests) { this.requests = requests; }

    /**
     * Calculate total revenue from all rentals for the store.
     * Sums rental prices of all completed rentals (both returned and current).
     * 
     * @return Total revenue rounded to 2 decimal places. Returns 0.00 if no rentals exist.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getRentalPriceAtTime();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find overdue rentals and create notifications.
     * Identifies unreturned rentals where due date is strictly before current date.
     * 
     * @return List of OverdueNotification objects for overdue rentals. 
     *         Returns null if no overdue rentals exist.
     */
    public List<OverdueNotification> findOverdueRentalsAndCreateNotifications() {
        List<OverdueNotification> notifications = new ArrayList<>();
        LocalDate today = LocalDate.now();
        
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null && rental.getDueDate().isBefore(today)) {
                notifications.add(new OverdueNotification(rental.getCustomer(), rental));
            }
        }
        
        return notifications.isEmpty() ? null : notifications;
    }

    /**
     * Count the number of available tapes in the store.
     * 
     * @return Count of tapes marked as available. Returns 0 if no tapes available.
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
     * Calculate average rental price across all rentals.
     * 
     * @return Average rental price. Returns 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getRentalPriceAtTime();
        }
        return total / rentals.size();
    }

    /**
     * Find tapes with the highest number of customer requests.
     * 
     * @return List of most-requested tapes. Returns empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCounts = new HashMap<>();
        
        // Count requests per tape
        for (Request request : requests) {
            Tape tape = request.getTape();
            requestCounts.put(tape, requestCounts.getOrDefault(tape, 0) + 1);
        }
        
        // Find max request count
        int maxCount = 0;
        for (int count : requestCounts.values()) {
            if (count > maxCount) {
                maxCount = count;
            }
        }
        
        // Collect tapes with max count
        List<Tape> result = new ArrayList<>();
        if (maxCount > 0) {
            for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
                if (entry.getValue() == maxCount) {
                    result.add(entry.getKey());
                }
            }
        }
        return result;
    }
}

class Tape {
    private String id;
    private String title;
    private double rentalPrice;
    private boolean available;

    // Getters and setters
public Tape() {
    }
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
    private List<Request> requests = new ArrayList<>();

    // Getters and setters
public Customer() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    public List<Request> getRequests() { return requests; }
    public void setRequests(List<Request> requests) { this.requests = requests; }
}

class Rental {
    private String id;
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double rentalPriceAtTime;

    // Getters and setters
public Rental() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public LocalDate getRentalDate() { return rentalDate; }
    public void setRentalDate(LocalDate rentalDate) { this.rentalDate = rentalDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public double getRentalPriceAtTime() { return rentalPriceAtTime; }
    public void setRentalPriceAtTime(double rentalPriceAtTime) { 
        this.rentalPriceAtTime = rentalPriceAtTime; 
    }
}

class Request {
    private String id;
    private Customer customer;
    private Tape tape;
    private LocalDate requestDate;

    // Getters and setters
public Request() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }

    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }
}

class OverdueNotification {
    private Customer customer;
    private Rental rental;

public OverdueNotification() {
    }
    public OverdueNotification(Customer customer, Rental rental) {
        this.customer = customer;
        this.rental = rental;
    }

    // Getters
    public Customer getCustomer() { return customer; }
    public Rental getRental() { return rental; }
}
/*=== COMPILE LOG ===
2025-07-01 19:03:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
