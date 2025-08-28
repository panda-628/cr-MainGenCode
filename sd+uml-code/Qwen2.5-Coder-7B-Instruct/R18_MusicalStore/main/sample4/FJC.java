import java.util.*;
import java.text.SimpleDateFormat;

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
     * Calculate total revenue from all rentals.
     * @return Total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRentalRevenue() {
        double revenue = 0.0;
        for (Rental rental : rentals) {
            revenue += rental.getTape().getPrice();
        }
        return Math.round(revenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue rentals.
     * @param currentDate The current date.
     * @return List of overdue customers.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && dateFormat.format(rental.getDueDate()).compareTo(dateFormat.format(currentDate)) < 0) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers;
    }

    /**
     * Get the number of available tapes.
     * @return Number of available tapes.
     */
    public int getNumberOfAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average rental price.
     * @return Average rental price or 0.0 if no rentals exist.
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
     * @return List of most requested tapes.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            requestCount.put(request.getTape(), requestCount.getOrDefault(request.getTape(), 0) + 1);
        }
        List<Map.Entry<Tape, Integer>> sortedEntries = new ArrayList<>(requestCount.entrySet());
        sortedEntries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        List<Tape> mostRequestedTapes = new ArrayList<>();
        if (!sortedEntries.isEmpty()) {
            mostRequestedTapes.add(sortedEntries.get(0).getKey());
        }
        return mostRequestedTapes;
    }

    /**
     * Add new tapes to the store.
     * @param tapes List of tapes to add.
     */
    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            tape.setAvailable(true);
            this.tapes.add(tape);
        }
    }

    /**
     * Check if a tape is available.
     * @param request Tape request.
     * @return True if available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable();
    }

    /**
     * Search for an available tape.
     * @param request Tape request.
     * @return Available tape or null.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        Tape tape = request.getTape();
        for (Tape t : tapes) {
            if (t.equals(tape) && t.isAvailable()) {
                return t;
            }
        }
        return null;
    }

    /**
     * Search for the rental price of a tape.
     * @param request Tape request.
     * @return Rental price or 0.0 if not found.
     */
    public double searchRentalPrice(TapeRequest request) {
        Tape tape = request.getTape();
        for (Tape t : tapes) {
            if (t.equals(tape)) {
                return t.getPrice();
            }
        }
        return 0.0;
    }

    /**
     * Check if a tape has been returned on time.
     * @param rental Rental to check.
     * @return True if on time, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        if (rental.getActualReturnDate() == null) {
            return false;
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return dateFormat.format(rental.getActualReturnDate()).compareTo(dateFormat.format(rental.getDueDate())) <= 0;
    }

    /**
     * Record a rental.
     * @param rental Rental to record.
     */
    public void recordRental(Rental rental) {
        rental.getCustomer().returnTape(rental.getTape(), new Date());
        rental.getTape().setAvailable(false);
        rentals.add(rental);
    }

    // Getters and Setters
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

    public List<TapeRequest> getRequests() {
        return requests;
    }

    public void setRequests(List<TapeRequest> requests) {
        this.requests = requests;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<OverdueNotification> getNotifications() {
        return notifications;
    }

    public void setNotifications(List<OverdueNotification> notifications) {
        this.notifications = notifications;
    }
}

class Customer {
    private List<TapeRequest> requests;
    private List<Rental> rentals;

    public Customer() {
        this.requests = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Request a tape from the store.
     * @param tape Tape to request.
     * @return Tape request.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        return request;
    }

    /**
     * Return a tape to the store.
     * @param tape Tape to return.
     * @param currentDate Current date.
     * @return True if returned successfully, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        for (Rental rental : rentals) {
            if (rental.getTape().equals(tape)) {
                rental.setActualReturnDate(currentDate);
                rental.getTape().setAvailable(true);
                rentals.remove(rental);
                return true;
            }
        }
        return false;
    }

    // Getters and Setters
    public List<TapeRequest> getRequests() {
        return requests;
    }

    public void setRequests(List<TapeRequest> requests) {
        this.requests = requests;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    // Getters and Setters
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
}

class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price) {
        this.price = price;
        this.isAvailable = true;
    }

    /**
     * Get the price of the tape.
     * @return Price of the tape.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Set the price of the tape.
     * @param price New price of the tape.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Check if the tape is available.
     * @return True if available, false otherwise.
     */
    public boolean isAvailable() {
        return isAvailable;
    }

    /**
     * Set the availability of the tape.
     * @param available New availability status.
     */
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Getters and Setters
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
    private Date due;
    private Date actualReturnDate;
    private Customer customer;
    private Tape tape;

    public Rental(Date due, Customer customer, Tape tape) {
        this.due = due;
        this.customer = customer;
        this.tape = tape;
    }

    /**
     * Get the due date for the rental.
     * @return Due date.
     */
    public Date getDueDate() {
        return due;
    }

    /**
     * Set the due date for the rental.
     * @param due New due date.
     */
    public void setDueDate(Date due) {
        this.due = due;
    }

    /**
     * Get the actual return date of the rental.
     * @return Actual return date.
     */
    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    /**
     * Set the actual return date of the rental.
     * @param actualReturnDate New actual return date.
     */
    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    /**
     * Get the customer associated with the rental.
     * @return Customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Set the customer associated with the rental.
     * @param customer New customer.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Get the tape associated with the rental.
     * @return Tape.
     */
    public Tape getTape() {
        return tape;
    }

    /**
     * Set the tape associated with the rental.
     * @param tape New tape.
     */
    public void setTape(Tape tape) {
        this.tape = tape;
    }
}

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    // Getters and Setters
    public Rental getRental() {
        return rental;
    }

    public void setRental(Rental rental) {
        this.rental = rental;
    }
}