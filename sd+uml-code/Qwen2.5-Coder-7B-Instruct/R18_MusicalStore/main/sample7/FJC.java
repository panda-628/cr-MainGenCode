import java.text.DecimalFormat;
import java.util.*;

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
     * @return Double value representing total revenue rounded to 2 decimal places. Return 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getDueDate().compareTo(rental.getActualReturnDate()) == 0 ? rental.getTape().getPrice() : 0.0)
                .sum();
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * Identifies customers who have unreturned tapes past their due date (format: yyyy-MM-dd).
     * Considers only unreturned rentals. Uses strict before (not equals) comparison for due dates.
     * Returns null (not an empty list) when no overdue rentals exist.
     * @param currentDate Current date to check against due dates.
     * @return List of overdue rentals.
     */
    public List<OverdueNotification> findOverdueCustomers(Date currentDate) {
        List<OverdueNotification> overdueRentals = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                overdueRentals.add(new OverdueNotification(rental));
            }
        }
        return overdueRentals;
    }

    /**
     * Determine the number of available tapes.
     * @return 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculate the average rental price for a store.
     * @return 0.0 when no rentals exist. Return a double value representing the average price if there are rentals.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalRevenue = calculateTotalRentalRevenue();
        int numberOfRentals = rentals.size();
        return new DecimalFormat("#.00").parse(String.format("%.2f", totalRevenue / numberOfRentals)).doubleValue();
    }

    /**
     * Find tapes requested by most customers.
     * Identifies tape(s) with the highest number of customer requests.
     * Return a list of tapes if there are requests. Return an empty list (not null) when no requests exist.
     * @return List of tapes with the highest number of requests.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            requestCount.put(request.getTape(), requestCount.getOrDefault(request.getTape(), 0) + 1);
        }
        if (requestCount.isEmpty()) {
            return Collections.emptyList();
        }
        return requestCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .map(Collections::singletonList)
                .orElse(Collections.emptyList());
    }

    /**
     * Add new tapes to the store.
     * @param tapes List of tapes to be added.
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
        for (Tape tape : tapes) {
            tape.setAvailable(true);
        }
    }

    /**
     * Check the availability of the requested tape.
     * @param request Tape request to check availability for.
     * @return true if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    /**
     * Search for available tapes based on the request.
     * @param request Tape request to search for.
     * @return Available tape or null if none available.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        return tapes.stream()
                .filter(Tape::isAvailable)
                .filter(tape -> tape.equals(request.getTape()))
                .findFirst()
                .orElse(null);
    }

    /**
     * Search for the rental price of the available tape.
     * @param request Tape request to search for the price.
     * @return Rental price of the tape.
     */
    public double searchRentalPrice(TapeRequest request) {
        return request.getTape().getPrice();
    }

    /**
     * Check the status of the tape to be returned by the customer.
     * @param rental Rental to check the status for.
     * @return true if the tape is overdue and needs to be returned, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getDueDate().before(new Date()) && rental.getActualReturnDate() == null;
    }

    /**
     * Record rentals by updating the rental list.
     * @param rental Rental to be recorded.
     */
    public void recordRental(Rental rental) {
        rental.setActualReturnDate(new Date());
        rentals.add(rental);
    }
}

class Customer {
    private List<TapeRequest> requests;

    public Customer() {
        this.requests = new ArrayList<>();
    }

    /**
     * Request a musical tape.
     * @param tape Tape to be requested.
     * @return Tape request object.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(tape, this);
        requests.add(request);
        return request;
    }

    /**
     * Return a tape and update the rental status.
     * @param tape Tape to be returned.
     * @param currentDate Current date when the tape is returned.
     * @return true if the tape is returned successfully, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        Rental rental = rentals.stream()
                .filter(r -> r.getTape().equals(tape))
                .findFirst()
                .orElse(null);
        if (rental != null) {
            rental.setActualReturnDate(currentDate);
            return true;
        }
        return false;
    }
}

class TapeRequest {
    private Tape tape;
    private Customer customer;

    public TapeRequest(Tape tape, Customer customer) {
        this.tape = tape;
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }
}

class Tape {
    private double price;
    private boolean isAvailable;

    /**
     * Get the price of the tape.
     * @return Price of the tape.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Set the price of the tape.
     * @param price Price of the tape to be set.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Get the availability status of the tape.
     * @return Availability status of the tape.
     */
    public boolean isAvailable() {
        return isAvailable;
    }

    /**
     * Set the availability status of the tape.
     * @param available Availability status of the tape to be set.
     */
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

class Rental {
    private Tape tape;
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
     * @param due Due date of the rental to be set.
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
     * @param actualReturnDate Actual return date of the rental to be set.
     */
    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    /**
     * Get the tape associated with the rental.
     * @return Tape associated with the rental.
     */
    public Tape getTape() {
        return tape;
    }

    /**
     * Set the tape associated with the rental.
     * @param tape Tape associated with the rental to be set.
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

    /**
     * Get the rental associated with the notification.
     * @return Rental associated with the notification.
     */
    public Rental getRental() {
        return rental;
    }
}