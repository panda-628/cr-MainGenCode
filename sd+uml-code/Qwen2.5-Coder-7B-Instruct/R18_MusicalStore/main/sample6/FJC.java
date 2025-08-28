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
     * Calculates total revenue from all rentals.
     * @return The total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRentalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            totalRevenue += rental.getDue().getTime() - rental.getActualReturnDate().getTime();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue tapes.
     * @param currentDate The current date.
     * @return A list of overdue customers.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getDue().before(currentDate) && rental.getActualReturnDate() == null) {
                if (!overdueCustomers.contains(rental.getCustomer())) {
                    overdueCustomers.add(rental.getCustomer());
                }
            }
        }
        return overdueCustomers;
    }

    /**
     * Calculates the number of available tapes.
     * @return The number of available tapes.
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
     * Calculates the average rental price.
     * @return The average rental price.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrice = 0.0;
        for (Rental rental : rentals) {
            totalPrice += rental.getTape().getPrice();
        }
        return totalPrice / rentals.size();
    }

    /**
     * Finds tapes requested by most customers.
     * @return A list of the most requested tapes.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            requestCount.put(request.getTape(), requestCount.getOrDefault(request.getTape(), 0) + 1);
        }
        List<Map.Entry<Tape, Integer>> sortedEntries = new ArrayList<>(requestCount.entrySet());
        sortedEntries.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
        List<Tape> mostRequestedTapes = new ArrayList<>();
        if (!sortedEntries.isEmpty()) {
            int maxRequests = sortedEntries.get(0).getValue();
            for (Map.Entry<Tape, Integer> entry : sortedEntries) {
                if (entry.getValue() == maxRequests) {
                    mostRequestedTapes.add(entry.getKey());
                }
            }
        }
        return mostRequestedTapes;
    }

    /**
     * Adds new tapes to the store.
     * @param tapes The list of new tapes to add.
     */
    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            tape.setAvailable(true);
            this.tapes.add(tape);
        }
    }

    /**
     * Checks if a tape is available for a request.
     * @param request The tape request.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    /**
     * Searches for available tapes based on a request.
     * @param request The tape request.
     * @return The available tape, if any.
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
     * Checks the status of a tape to be returned.
     * @param rental The rental.
     * @return True if the tape is overdue and not returned, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getDue().before(new Date()) && rental.getActualReturnDate() == null;
    }

    /**
     * Records a rental by updating the rental list.
     * @param rental The rental to record.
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

    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        return request;
    }

    public boolean returnTape(Tape tape, Date currentDate) {
        for (TapeRequest request : requests) {
            if (request.getTape().equals(tape)) {
                Rental rental = new Rental(request.getCustomer(), request.getTape(), currentDate);
                request.getCustomer().recordRental(rental);
                return true;
            }
        }
        return false;
    }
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
        isAvailable = available;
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
    private Customer customer;
    private Tape tape;
    private Date due;
    private Date actualReturnDate;

    public Rental(Customer customer, Tape tape, Date currentDate) {
        this.customer = customer;
        this.tape = tape;
        this.due = new Date(currentDate.getTime() + 7 * 24 * 60 * 60 * 1000); // 7 days due
        this.actualReturnDate = null;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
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