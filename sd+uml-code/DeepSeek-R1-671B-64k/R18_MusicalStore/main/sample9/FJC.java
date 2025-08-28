import java.util.*;
import java.util.stream.Collectors;

 class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    public void addCustomer(Customer customer) {
        if (!customers.contains(customer)) {
            customers.add(customer);
            customer.setStore(this);
        }
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void addRequest(TapeRequest request) {
        requests.add(request);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    public Tape searchForAvailableTape(TapeRequest request) {
        return tapes.stream()
                .filter(tape -> tape.equals(request.getTape()) && tape.isAvailable())
                .findFirst()
                .orElse(null);
    }

    public double searchRentalPrice(TapeRequest request) {
        return request.getTape().getPrice();
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    public void recordRental(Rental rental) {
        rentals.add(rental);
        rental.getTape().setAvailable(false);
    }

    /**
     * Calculate total revenue from all rentals in the store.
     * Sums the rental price of every rental record.
     * 
     * @return Total revenue rounded to 2 decimal places. Returns 0.00 if no rentals exist.
     */
    public double calculateTotalRentalRevenue() {
        return rentals.stream()
                .mapToDouble(Rental::getRentalPrice)
                .reduce(0.0, (a, b) -> Math.round((a + b) * 100.0) / 100.0);
    }

    /**
     * Find customers with overdue tapes and create overdue notifications.
     * Identifies unreturned rentals where the due date is strictly before the current date.
     * Creates an OverdueNotification for each qualifying rental.
     * 
     * @param currentDate The date to compare against rental due dates (format: yyyy-MM-dd)
     * @return Distinct list of customers with overdue rentals. Returns null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        Set<Customer> overdueCustomers = new HashSet<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && 
                rental.getDueDate().before(currentDate)) {
                notifications.add(new OverdueNotification(rental));
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers.isEmpty() ? null : new ArrayList<>(overdueCustomers);
    }

    /**
     * Count the number of available tapes in the store.
     * 
     * @return Number of available tapes. Returns 0 if no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream()
                .filter(Tape::isAvailable)
                .count();
    }

    /**
     * Calculate the average rental price for all rentals in the store.
     * 
     * @return Average rental price. Returns 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) return 0.0;
        double sum = rentals.stream().mapToDouble(Rental::getRentalPrice).sum();
        return sum / rentals.size();
    }

    /**
     * Find tapes with the highest number of customer requests.
     * 
     * @return List of most-requested tapes. Returns empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Long> tapeCounts = requests.stream()
                .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()));
        
        if (tapeCounts.isEmpty()) return new ArrayList<>();

        long maxCount = Collections.max(tapeCounts.values());
        return tapeCounts.entrySet().stream()
                .filter(e -> e.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // Getters and setters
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
}

 class Customer {
    private String address;
    private Store store;
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        if (store != null) store.addRequest(request);
        return request;
    }

    public boolean returnTape(Tape tape, Date currentDate) {
        for (Rental rental : rentals) {
            if (rental.getTape().equals(tape) && rental.getActualReturnDate() == null) {
                rental.setActualReturnDate(currentDate);
                tape.setAvailable(true);
                return true;
            }
        }
        return false;
    }

    // Helper methods for bidirectional relationships
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    public void addRequest(TapeRequest request) {
        requests.add(request);
    }

    // Getters and setters
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
    public List<TapeRequest> getRequests() { return requests; }
    public void setRequests(List<TapeRequest> requests) { this.requests = requests; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
}

 class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
        customer.addRequest(this);
    }

    // Getters and setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { 
        this.customer = customer;
        customer.addRequest(this);
    }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}

 class Tape {
    private double price;
    private boolean isAvailable;

    // Getters and setters
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}

 class Rental {
    private Date dueDate;
    private Date actualReturnDate;
    private double rentalPrice;
    private Customer customer;
    private Tape tape;

    public Rental(Customer customer, Tape tape, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
        this.rentalPrice = tape.getPrice();
        customer.addRental(this);
    }

    // Getters and setters
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(Date actualReturnDate) { this.actualReturnDate = actualReturnDate; }
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { 
        this.customer = customer;
        customer.addRental(this);
    }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}

 class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    // Getters and setters
    public Rental getRental() { return rental; }
    public void setRental(Rental rental) { this.rental = rental; }
}