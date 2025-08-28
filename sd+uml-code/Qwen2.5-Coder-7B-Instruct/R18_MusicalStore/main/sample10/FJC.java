import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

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
     * Calculates total revenue from all rentals.
     * @return A double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getDueDate().getTime() < new Date().getTime() ? rental.getRentalPrice() : 0.0)
                .sum();
    }

    /**
     * Finds customers with overdue tapes.
     * @param currentDate The current date.
     * @return A list of customers with overdue rentals. Returns null when no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getDueDate().before(currentDate)) {
                Customer customer = rental.getCustomer();
                if (!overdueCustomers.contains(customer)) {
                    overdueCustomers.add(customer);
                }
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Returns the number of available tapes.
     * @return The number of available tapes. Returns 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculates the average rental price.
     * @return A double value representing the average price. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        return rentals.stream()
                .mapToDouble(this::getRentalPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Finds tapes requested by most customers.
     * @return A list of tapes requested by most customers. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            requestCount.put(request.getTape(), requestCount.getOrDefault(request.getTape(), 0) + 1);
        }
        return new ArrayList<>(requestCount.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList()));
    }

    /**
     * Adds new tapes to the store.
     * @param tapes The list of tapes to be added.
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    /**
     * Checks if a tape is available for rental.
     * @param request The tape request.
     * @return true if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    /**
     * Searches for an available tape.
     * @param request The tape request.
     * @return The available tape if found, null otherwise.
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
     * Searches for the rental price of a tape.
     * @param request The tape request.
     * @return The rental price of the tape.
     */
    public double searchRentalPrice(TapeRequest request) {
        return request.getTape().getPrice();
    }

    /**
     * Checks if a tape has been returned on time.
     * @param rental The rental.
     * @return true if the tape was returned on time, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null && rental.getActualReturnDate().after(rental.getDueDate());
    }

    /**
     * Records a rental.
     * @param rental The rental to be recorded.
     */
    public void recordRental(Rental rental) {
        rentals.add(rental);
        rental.getCustomer().returnTape(rental.getTape(), new Date());
        rental.getTape().setAvailable(false);
    }

    // Getters and Setters for private properties
    // ...
}

class Customer {
    private List<TapeRequest> requests;
    private List<Tape> borrowedTapes;

    public Customer() {
        this.requests = new ArrayList<>();
        this.borrowedTapes = new ArrayList<>();
    }

    /**
     * Requests a tape from the store.
     * @param tape The tape to be requested.
     * @return The tape request.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        return request;
    }

    /**
     * Returns a tape to the store.
     * @param tape The tape to be returned.
     * @param currentDate The current date.
     * @return true if the tape was returned successfully, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        if (borrowedTapes.remove(tape)) {
            tape.setAvailable(true);
            return true;
        }
        return false;
    }

    // Getters and Setters for private properties
    // ...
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
}

class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price) {
        this.price = price;
        this.isAvailable = true;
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
        this.isAvailable = available;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tape tape = (Tape) o;
        return Double.compare(tape.price, price) == 0 && isAvailable == tape.isAvailable;
    }

    @Override
    public int hashCode() {
        return Objects.hash(price, isAvailable);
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

    public Date getDueDate() {
        return due;
    }

    public void setDueDate(Date due) {
        this.due = due;
    }

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }
}

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() {
        return rental;
    }
}