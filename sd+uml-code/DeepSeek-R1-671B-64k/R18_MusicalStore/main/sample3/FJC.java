import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    // Getter and setter methods
    public List<Tape> getTapes() { return tapes; }
    public void setTapes(List<Tape> tapes) { this.tapes = tapes; }
    
    public List<Customer> getCustomers() { return customers; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }
    
    public List<TapeRequest> getRequests() { return requests; }
    public void setRequests(List<TapeRequest> requests) { this.requests = requests; }
    
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    
    public List<OverdueNotification> getNotifications() { return notifications; }
    public void setNotifications(List<OverdueNotification> notifications) { this.notifications = notifications; }

    /**
     * Add new tapes to the store's inventory.
     * @param tapes A list of new tapes to be added.
     */
    public void addNewTapes(List<Tape> tapes) {
        if (tapes != null) {
            this.tapes.addAll(tapes);
        }
    }

    /**
     * Check if the tape associated with a request is available.
     * @param request The tape request to check availability for.
     * @return true if the requested tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        if (request == null || request.getTape() == null) return false;
        return request.getTape().isAvailable();
    }

    /**
     * Search for an available tape associated with a request.
     * @param request The tape request to search for.
     * @return The requested tape if available, null otherwise.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        if (request == null || request.getTape() == null) return null;
        return checkTapeAvailability(request) ? request.getTape() : null;
    }

    /**
     * Search for the rental price of the tape associated with a request.
     * @param request The tape request to get the price for.
     * @return The rental price of the requested tape.
     */
    public double searchRentalPrice(TapeRequest request) {
        if (request == null || request.getTape() == null) return 0.0;
        return request.getTape().getPrice();
    }

    /**
     * Check the return status of a rental's tape.
     * @param rental The rental to check the return status for.
     * @return true if the tape has been returned (actual return date set), false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        if (rental == null) return false;
        return rental.getActualReturnDate() != null;
    }

    /**
     * Record a new rental and update tape availability.
     * @param rental The rental to be recorded.
     */
    public void recordRental(Rental rental) {
        if (rental == null || rental.getTape() == null) return;
        rental.setRentalPrice(rental.getTape().getPrice());
        rentals.add(rental);
        rental.getTape().setAvailable(false);
        rental.getCustomer().addRental(rental);
    }

    /**
     * Calculate the total revenue from all rentals in the store.
     * @return Total revenue rounded to 2 decimal places. Returns 0.00 if no rentals exist.
     */
    public double calculateTotalRentalRevenue() {
        double total = rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create overdue notifications.
     * @param currentDate The current date to compare against due dates.
     * @return List of distinct customers with overdue rentals. Returns null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(LocalDate currentDate) {
        Set<Customer> overdueCustomers = new HashSet<>();
        boolean foundOverdue = false;

        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && 
                rental.getDueDate().isBefore(currentDate)) {
                notifications.add(new OverdueNotification(rental));
                overdueCustomers.add(rental.getCustomer());
                foundOverdue = true;
            }
        }

        if (!foundOverdue) {
            return null;
        }
        return new ArrayList<>(overdueCustomers);
    }

    /**
     * Determine the number of available tapes in the store.
     * @return Count of available tapes. Returns 0 if none are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream()
            .filter(Tape::isAvailable)
            .count();
    }

    /**
     * Calculate the average rental price for all rentals in the store.
     * @return Average rental price. Returns 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) return 0.0;
        double total = rentals.stream()
            .mapToDouble(Rental::getRentalPrice)
            .sum();
        return total / rentals.size();
    }

    /**
     * Find the most requested tapes in the store.
     * @return List of tapes with the highest request count. Returns empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) return Collections.emptyList();

        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (TapeRequest req : requests) {
            Tape tape = req.getTape();
            requestCounts.put(tape, requestCounts.getOrDefault(tape, 0) + 1);
        }

        int maxCount = Collections.max(requestCounts.values());
        return requestCounts.entrySet().stream()
            .filter(entry -> entry.getValue() == maxCount)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }
}

class Customer {
    private List<Rental> currentRentals = new ArrayList<>();

    public List<Rental> getCurrentRentals() { return currentRentals; }
    public void setCurrentRentals(List<Rental> currentRentals) { 
        this.currentRentals = currentRentals; 
    }

    /**
     * Create a tape request for this customer.
     * @param tape The tape being requested.
     * @return The created TapeRequest object.
     */
    public TapeRequest requestTape(Tape tape) {
        return new TapeRequest(this, tape);
    }

    /**
     * Add a rental to the customer's current rentals.
     * @param rental The rental to be added.
     */
    public void addRental(Rental rental) {
        if (rental != null) {
            currentRentals.add(rental);
        }
    }

    /**
     * Remove a rental from the customer's current rentals.
     * @param rental The rental to be removed.
     */
    public void removeRental(Rental rental) {
        currentRentals.remove(rental);
    }

    /**
     * Return a rented tape and update its status.
     * @param tape The tape being returned.
     * @param currentDate The date of return.
     * @return true if return was successful, false otherwise.
     */
    public boolean returnTape(Tape tape, LocalDate currentDate) {
        Rental rentalToReturn = currentRentals.stream()
            .filter(r -> r.getTape().equals(tape) && r.getActualReturnDate() == null)
            .findFirst()
            .orElse(null);
            
        if (rentalToReturn != null) {
            rentalToReturn.setActualReturnDate(currentDate);
            tape.setAvailable(true);
            removeRental(rentalToReturn);
            return true;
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

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}

class Tape {
    private double price;
    private boolean isAvailable = true;

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}

class Rental {
    private LocalDate dueDate;
    private LocalDate actualReturnDate;
    private double rentalPrice;
    private Customer customer;
    private Tape tape;

    public Rental(Customer customer, Tape tape, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
    }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    
    public LocalDate getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(LocalDate actualReturnDate) { 
        this.actualReturnDate = actualReturnDate; 
    }
    
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { 
        this.rentalPrice = rentalPrice; 
    }
    
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() { return rental; }
    public void setRental(Rental rental) { this.rental = rental; }
}