import java.time.LocalDate;
import java.util.*;

/**
 * Represents a musical tape in the store.
 */
 class Tape {
    private int id;
    private String title;
    private double rentalPrice;
    private boolean available;

public Tape() {
        this.available = true;
    }
    public Tape(int id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.available = true;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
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
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

/**
 * Represents a customer of the musical store.
 */
 class Customer {
    private int id;
    private String name;
    private String address;

public Customer() {
    }
    public Customer(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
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
}

/**
 * Represents a rental transaction between a customer and a tape.
 */
 class Rental {
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

public Rental() {
        this.returnDate = null;
    }
    public Rental(Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        tape.setAvailable(false);
    }

    // Getters and Setters
    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        if (this.tape != null) {
            this.tape.setAvailable(true);
        }
        this.tape = tape;
        tape.setAvailable(false);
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

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
        tape.setAvailable(true);
    }
}

/**
 * Represents a customer request for a specific tape.
 */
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

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }
}

/**
 * Represents a musical store managing tapes, customers, rentals, and requests.
 */
 class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<TapeRequest> tapeRequests = new ArrayList<>();

    // Getters and Setters for collections
public Store() {
    }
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

    public List<TapeRequest> getTapeRequests() {
        return tapeRequests;
    }

    public void setTapeRequests(List<TapeRequest> tapeRequests) {
        this.tapeRequests = tapeRequests;
    }

    /**
     * Calculates the total revenue from all rentals in the store.
     * Sums the rental price of all tapes rented, including both ongoing and completed rentals.
     * 
     * @return Total revenue rounded to two decimal places. Returns 0.00 if there are no rentals.
     */
    public double totalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getRentalPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Generates overdue notices for unreturned tapes past their due date.
     * Only considers rentals that have not been returned and where the due date is strictly before the current date.
     * 
     * @return List of overdue notice strings for each overdue rental, or null if no overdue rentals exist.
     */
    public List<String> generateOverdueNotices() {
        LocalDate today = LocalDate.now();
        List<String> notices = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null && rental.getDueDate().isBefore(today)) {
                String notice = "Overdue notice for: " + rental.getCustomer().getName() +
                        ". Tape '" + rental.getTape().getTitle() + 
                        "' was due on " + rental.getDueDate() + ".";
                notices.add(notice);
            }
        }
        return notices.isEmpty() ? null : notices;
    }

    /**
     * Counts the number of tapes currently available for rental.
     * 
     * @return Number of available tapes. Returns 0 if no tapes are available.
     */
    public int availableTapesCount() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average rental price across all rentals.
     * 
     * @return Average rental price as double. Returns 0.0 if no rentals exist.
     */
    public double averageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = totalRevenue();
        return total / rentals.size();
    }

    /**
     * Identifies tape(s) with the highest number of distinct customer requests.
     * 
     * @return List of most-requested tapes. Returns an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (tapeRequests.isEmpty()) {
            return new ArrayList<>();
        }
        
        // Map to count distinct customers per tape
        Map<Tape, Set<Customer>> tapeCustomers = new HashMap<>();
        for (TapeRequest request : tapeRequests) {
            tapeCustomers.computeIfAbsent(request.getTape(), k -> new HashSet<>())
                         .add(request.getCustomer());
        }
        
        // Find maximum distinct customer count
        int maxCount = 0;
        for (Set<Customer> customers : tapeCustomers.values()) {
            if (customers.size() > maxCount) {
                maxCount = customers.size();
            }
        }
        
        // Collect tapes with maxCount distinct customers
        List<Tape> result = new ArrayList<>();
        for (Map.Entry<Tape, Set<Customer>> entry : tapeCustomers.entrySet()) {
            if (entry.getValue().size() == maxCount) {
                result.add(entry.getKey());
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:16:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
