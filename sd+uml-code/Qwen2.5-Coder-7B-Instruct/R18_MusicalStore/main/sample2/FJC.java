import java.util.*;

class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Calculate total revenue from all rentals.
     * @return Total rental revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() != null) {
                totalRevenue += rental.getTape().getPrice() * (rental.getActualReturnDate().getTime() - rental.getDueDate().getTime()) / (1000 * 60 * 60 * 24);
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes.
     * @param currentDate The current date to compare with due dates.
     * @return List of customers with overdue rentals. Returns null when no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                Customer customer = rental.getCustomer();
                if (!overdueCustomers.contains(customer)) {
                    overdueCustomers.add(customer);
                }
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Determine the number of available tapes.
     * @return Number of available tapes. Returns 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        int availableTapes = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                availableTapes++;
            }
        }
        return availableTapes;
    }

    /**
     * Calculate the average rental price.
     * @return Average rental price. Returns 0.0 when no rentals exist.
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
     * Find tapes requested by most customers.
     * @return List of tapes requested by most customers. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            requestCount.put(request.getTape(), requestCount.getOrDefault(request.getTape(), 0) + 1);
        }
        List<Map.Entry<Tape, Integer>> sortedEntries = new ArrayList<>(requestCount.entrySet());
        sortedEntries.sort(Map.Entry.<Tape, Integer>comparingByValue().reversed());
        if (sortedEntries.isEmpty()) {
            return new ArrayList<>();
        }
        int maxCount = sortedEntries.get(0).getValue();
        return sortedEntries.stream()
                .filter(entry -> entry.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    /**
     * Add new tapes to the store.
     * @param tapes List of new tapes to add.
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    /**
     * Check if a tape is available.
     * @param request Tape request.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        for (Tape t : tapes) {
            if (t == tape && t.isAvailable()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Search for an available tape.
     * @param request Tape request.
     * @return Available tape if found, null otherwise.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        Tape tape = request.getTape();
        for (Tape t : tapes) {
            if (t == tape && t.isAvailable()) {
                return t;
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
        Tape tape = request.getTape();
        return tape.getPrice();
    }

    /**
     * Check the status of a tape to be returned.
     * @param rental Rental.
     * @return True if the tape is returned on time, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    /**
     * Record a rental.
     * @param rental Rental to record.
     */
    public void recordRental(Rental rental) {
        rental.setActualReturnDate(new Date());
        rentals.add(rental);
    }
}

class Customer {
    private List<TapeRequest> requests = new ArrayList<>();

    /**
     * Request a tape.
     * @param tape Tape to request.
     * @return Tape request.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        return request;
    }

    /**
     * Return a tape.
     * @param tape Tape to return.
     * @param currentDate Current date.
     * @return True if the tape is returned successfully, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        for (TapeRequest request : requests) {
            if (request.getTape() == tape) {
                Rental rental = new Rental(this, tape);
                rental.setDueDate(new Date(currentDate.getTime() + 7 * 24 * 60 * 60 * 1000)); // Assuming 7 days rental period
                rental.setActualReturnDate(currentDate);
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

    public Tape(double price, boolean isAvailable) {
        this.price = price;
        this.isAvailable = isAvailable;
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
    private Date due;
    private Date actualReturnDate;
    private Customer customer;
    private Tape tape;

    public Rental(Customer customer, Tape tape) {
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