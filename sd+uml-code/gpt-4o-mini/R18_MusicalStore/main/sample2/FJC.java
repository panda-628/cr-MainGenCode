import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<TapeRequest> requests;
    private List<Rental> rentals;
    private List<OverdueNotification> notifications;

    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.requests = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.notifications = new ArrayList<>();
    }

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            Tape tape = rental.getTape();
            if (tape != null) {
                totalRevenue += tape.getPrice();
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate The current date to check against rental due dates.
     * @return List of customers who have unreturned tapes past their due date. Returns null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                Customer customer = rental.getCustomer();
                overdueCustomers.add(customer);
                notifications.add(new OverdueNotification(rental));
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Determine the number of available tapes.
     * @return Returns the count of available tapes. Returns 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        int availableCount = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                availableCount++;
            }
        }
        return availableCount;
    }

    /**
     * Calculate the average rental price for a store.
     * @return Returns the average price if there are rentals. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getPrice();
        }
        return total / rentals.size();
    }

    /**
     * Find tapes requested by most customers.
     * @return Returns a list of tapes with the highest number of customer requests. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        // Count requests for each tape
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            requestCount.put(request.getTape(), requestCount.getOrDefault(request.getTape(), 0) + 1);
        }

        // Find the maximum request count
        int maxCount = 0;
        for (int count : requestCount.values()) {
            if (count > maxCount) {
                maxCount = count;
            }
        }

        // Gather tapes with the maximum request count
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
            if (entry.getValue() == maxCount) {
                mostRequestedTapes.add(entry.getKey());
            }
        }
        return mostRequestedTapes;
    }

    // Additional methods for adding new tapes, checking availability, etc.
    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            this.tapes.add(tape);
            tape.setAvailable(true); // Newly added tapes are available
        }
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable();
    }

    // More methods as needed...
}

class Customer {
    private String name;
    private List<TapeRequest> tapeRequests;
    private List<Rental> rentals;

    public Customer(String name) {
        this.name = name;
        this.tapeRequests = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Request a tape.
     * @param tape The tape to be requested.
     * @return The created TapeRequest.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        tapeRequests.add(request);
        return request;
    }

    /**
     * Return a tape.
     * @param tape The tape to be returned.
     * @param currentDate The date of return.
     * @return True if the tape is successfully returned, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        for (Rental rental : rentals) {
            if (rental.getTape().equals(tape) && rental.getActualReturnDate() == null) {
                rental.setActualReturnDate(currentDate);
                tape.setAvailable(true); // Mark tape as available
                return true;
            }
        }
        return false;
    }

    // Getters and Setters...
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }

    // Additional methods as needed...
}

class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price) {
        this.price = price;
        this.isAvailable = true; // Tapes are available by default when created
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

class Rental {
    private Date dueDate;
    private Date actualReturnDate;
    private Tape tape;
    private Customer customer;

    public Rental(Date dueDate, Tape tape, Customer customer) {
        this.dueDate = dueDate;
        this.tape = tape;
        this.customer = customer;
        this.actualReturnDate = null; // Not returned yet
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }
}

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    // Additional methods as needed...
}