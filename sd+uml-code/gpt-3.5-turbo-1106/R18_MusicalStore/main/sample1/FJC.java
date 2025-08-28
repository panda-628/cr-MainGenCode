import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a musical store that manages tapes and rentals.
 */
 class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Calculate total revenue from all rentals for the store.
     * @return Total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRentalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            totalRevenue += rental.getTape().getPrice();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @param currentDate The current date to check for overdue tapes.
     * @return List of customers with overdue tapes.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getDueDate().before(currentDate) && rental.getActualReturnDate() == null) {
                Customer customer = rental.getCustomer();
                if (!overdueCustomers.contains(customer)) {
                    overdueCustomers.add(customer);
                    notifications.add(new OverdueNotification(rental));
                }
            }
        }
        return overdueCustomers;
    }

    /**
     * Get the number of available tapes in the store.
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
     * Calculate the average rental price for the store.
     * @return Average rental price in the store.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrices = 0.0;
        for (Rental rental : rentals) {
            totalPrices += rental.getTape().getPrice();
        }
        return totalPrices / rentals.size();
    }

    /**
     * Find tapes requested by most customers.
     * @return List of tapes with highest number of customer requests.
     */
    public List<Tape> findMostRequestedTapes() {
        List<Tape> mostRequestedTapes = new ArrayList<>();
        int maxRequests = 0;
        for (Tape tape : tapes) {
            int requests = 0;
            for (TapeRequest request : requests) {
                if (request.getTape() == tape) {
                    requests++;
                }
            }
            if (requests > maxRequests) {
                mostRequestedTapes.clear();
                mostRequestedTapes.add(tape);
                maxRequests = requests;
            } else if (requests == maxRequests) {
                mostRequestedTapes.add(tape);
            }
        }
        return mostRequestedTapes;
    }

    /**
     * Add new tapes to the store.
     * @param tapes List of new tapes to be added.
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    /**
     * Check the availability of a requested tape.
     * @param request The tape request to check.
     * @return true if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    /**
     * Search for an available tape based on a request.
     * @param request The tape request to search for.
     * @return The available tape matching the request, or null if not found.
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
     * Search for the rental price of an available tape.
     * @param request The tape request to search for.
     * @return The rental price of the available tape, or 0.0 if not found.
     */
    public double searchRentalPrice(TapeRequest request) {
        for (Tape tape : tapes) {
            if (tape.isAvailable() && tape.equals(request.getTape())) {
                return tape.getPrice();
            }
        }
        return 0.0;
    }

    /**
     * Check the status of a tape to be returned by a customer.
     * @param rental The rental to check.
     * @return true if the tape is returned, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    /**
     * Record a rental by updating the rental list.
     * @param rental The rental to record.
     */
    public void recordRental(Rental rental) {
        rentals.add(rental);
    }
}