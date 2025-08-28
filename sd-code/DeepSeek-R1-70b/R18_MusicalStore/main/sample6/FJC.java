import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

 class Store {
    private List<Tape> tapes;
    private List<Rental> rentals;
    private List<RentalRequest> requests;
    private String address;

    public Store() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.requests = new ArrayList<>();
    }

    // Getters and Setters
    public List<Tape> getTapes() { return tapes; }
    public void setTapes(List<Tape> tapes) { this.tapes = tapes; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    public List<RentalRequest> getRequests() { return requests; }
    public void setRequests(List<RentalRequest> requests) { this.requests = requests; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    /**
     * Calculate total revenue from all rentals for the store.
     * @return A double value representing total revenue rounded to 2 decimal places.
     *         Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each.
     * @return A list of overdue notifications, or null if there are none.
     */
    public List<String> findOverdueRentals() {
        LocalDate today = LocalDate.now();
        List<String> notifications = new ArrayList<>();
        for (Rental rental : rentals) {
            if (!rental.isReturned() && rental.getDueDate().isBefore(today)) {
                notifications.add(String.format("Customer %s: Tape %s is overdue.", 
                        rental.getCustomer().getName(), rental.getTape().getTitle()));
            }
        }
        return notifications.isEmpty() ? null : notifications;
    }

    /**
     * Determine the number of available tapes in the store.
     * @return The count of available tapes, returns 0 if no tapes are available.
     */
    public int determineAvailableTapesCount() {
        return (int) tapes.stream()
                .filter(Tape::isAvailable)
                .count();
    }

    /**
     * Calculate the average rental price for the store.
     * @return The average rental price, returns 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double sum = rentals.stream().mapToDouble(Rental::getPrice).sum();
        return rentals.size() > 0 ? Math.round(sum / rentals.size() * 100.0) / 100.0 : 0.0;
    }

    /**
     * Find tapes requested by the most customers.
     * @return A list of tapes with the highest request count, empty list if no requests.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) {
            return new ArrayList<>();
        }
        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (RentalRequest request : requests) {
            Tape tape = request.getTape();
            requestCounts.put(tape, requestCounts.getOrDefault(tape, 0) + 1);
        }
        int maxRequests = requestCounts.values().stream().max(Integer::compare).orElse(0);
        return requestCounts.entrySet().stream()
                .filter(entry -> entry.getValue() == maxRequests)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // Helper method to add a rental and update related objects
    public void addRental(Rental rental) {
        this.rentals.add(rental);
        rental.getCustomer().getRentals().add(rental);
        Tape tape = rental.getTape();
        tape.setAvailable(false);
        this.tapes.stream()
                .filter(t -> t.equals(tape))
                .findFirst()
                .ifPresent(t -> t.setAvailable(false));
    }
}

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

class Tape {
    private String title;
    private double dailyPrice;
    private boolean available;
    private int requestCount;

public Tape() {
        this.available = true;
        this.requestCount = 0;
    }
    public Tape(String title, double dailyPrice) {
        this.title = title;
        this.dailyPrice = dailyPrice;
        this.available = true;
        this.requestCount = 0;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public int getRequestCount() { return requestCount; }
    public void setRequestCount(int requestCount) { this.requestCount = requestCount; }
}

class Rental {
    private Customer customer;
    private Tape tape;
    private LocalDate dueDate;
    private boolean returned;
    private double price;

public Rental() {
        this.returned = false;
    }
    public Rental(Customer customer, Tape tape, LocalDate dueDate, double price) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
        this.returned = false;
        this.price = price;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

class RentalRequest {
    private Customer customer;
    private Tape tape;

public RentalRequest() {
    }
    public RentalRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}
/*=== COMPILE LOG ===
2025-06-29 21:46:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
