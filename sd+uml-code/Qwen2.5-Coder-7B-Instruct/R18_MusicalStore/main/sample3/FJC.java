import java.util.*;

 class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRentalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getDueDate().getTime() - rental.getActualReturnDate().getTime())
                .sum() / (1000 * 60 * 60 * 24);
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate Current date to check for overdue rentals.
     * @return List of overdue rentals.
     */
    public List<OverdueNotification> findOverdueCustomers(Date currentDate) {
        List<OverdueNotification> overdueRentals = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                notifications.add(new OverdueNotification(rental));
                overdueRentals.add(rental);
            }
        }
        return overdueRentals;
    }

    /**
     * Get the number of available tapes.
     * @return Number of available tapes.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculate the average rental price for a store.
     * @return Average rental price.
     */
    public double calculateAverageRentalPrice() {
        return rentals.isEmpty() ? 0.0 : rentals.stream().mapToDouble(rental -> rental.getDueDate().getTime() - rental.getActualReturnDate().getTime()).average().orElse(0.0);
    }

    /**
     * Find tapes requested by most customers.
     * @return List of tapes requested by most customers.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            requestCount.put(request.getTape(), requestCount.getOrDefault(request.getTape(), 0) + 1);
        }
        return requestCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .map(Collections::singletonList)
                .orElse(Collections.emptyList());
    }

    /**
     * Add new tapes to the store.
     * @param tapes List of tapes to add.
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    /**
     * Check if a tape is available.
     * @param request Tape request.
     * @return True if available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    /**
     * Search for an available tape.
     * @param request Tape request.
     * @return Available tape if found, null otherwise.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        for (Tape tape : tapes) {
            if (tape.isAvailable() && tape.equals(request.getTape())) {
                return tape;
            }
        }
        return null;
    }

    /**
     * Search for the rental price of a tape.
     * @param request Tape request.
     * @return Rental price of the tape.
     */
    public double searchRentalPrice(TapeRequest request) {
        return request.getTape().getPrice();
    }

    /**
     * Check the status of a tape to be returned.
     * @param rental Rental to check.
     * @return True if the tape is overdue, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() == null && rental.getDueDate().before(new Date());
    }

    /**
     * Record a rental.
     * @param rental Rental to record.
     */
    public void recordRental(Rental rental) {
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
    private TapeRequest request;

    /**
     * Request a tape.
     * @param tape Tape to request.
     * @return Tape request.
     */
    public TapeRequest requestTape(Tape tape) {
        request = new TapeRequest(tape);
        return request;
    }

    /**
     * Return a tape.
     * @param tape Tape to return.
     * @param currentDate Current date.
     * @return True if the tape was returned, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        request.getTape().setAvailable(true);
        Rental rental = new Rental();
        rental.setDueDate(request.getTape().getPrice());
        rental.setActualReturnDate(currentDate);
        return true;
    }

    // Getters and Setters
    public TapeRequest getRequest() {
        return request;
    }

    public void setRequest(TapeRequest request) {
        this.request = request;
    }
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Tape tape) {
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

    /**
     * Get the rental price of the tape.
     * @return Rental price of the tape.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Set the rental price of the tape.
     * @param price Rental price of the tape.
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
     * @param available Availability of the tape.
     */
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

class Rental {
    private Date due;
    private Date actualReturnDate;

    /**
     * Get the due date of the rental.
     * @return Due date of the rental.
     */
    public Date getDueDate() {
        return due;
    }

    /**
     * Set the due date of the rental.
     * @param due Due date of the rental.
     */
    public void setDueDate(Date due) {
        this.due = due;
    }

    /**
     * Get the actual return date of the rental.
     * @return Actual return date of the rental.
     */
    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    /**
     * Set the actual return date of the rental.
     * @param actualReturnDate Actual return date of the rental.
     */
    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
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