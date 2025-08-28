import java.util.*;
import java.util.stream.Collectors;

class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    // Getters and Setters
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
     * Calculates the total revenue from all rentals.
     * @return The total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        double total = rentals.stream()
                .mapToDouble(Rental::getRentalPrice)
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue tapes and creates an overdue notification for each overdue rental.
     * Identifies customers who have unreturned tapes past their due date. Considers only unreturned rentals.
     * @param currentDate The current date to compare against rental due dates.
     * @return A list of distinct customers with overdue rentals. Returns null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Rental> overdueRentals = rentals.stream()
                .filter(rental -> rental.getActualReturnDate() == null)
                .filter(rental -> rental.getDueDate().before(currentDate))
                .collect(Collectors.toList());
        
        if (overdueRentals.isEmpty()) {
            notifications = new ArrayList<>();
            return null;
        }
        
        Set<Customer> distinctCustomers = new HashSet<>();
        List<OverdueNotification> newNotifications = new ArrayList<>();
        
        for (Rental rental : overdueRentals) {
            distinctCustomers.add(rental.getCustomer());
            newNotifications.add(new OverdueNotification(rental));
        }
        
        notifications = newNotifications;
        return new ArrayList<>(distinctCustomers);
    }

    /**
     * Determines the number of available tapes in the store.
     * @return The number of available tapes. Returns 0 if no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream()
                .filter(Tape::isAvailable)
                .count();
    }

    /**
     * Calculates the average rental price for the store.
     * @return The average rental price. Returns 0.0 if there are no rentals.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) return 0.0;
        return rentals.stream()
                .mapToDouble(Rental::getRentalPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Finds the tape(s) with the highest number of customer requests.
     * @return A list of tapes with the highest request count. Returns an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) return new ArrayList<>();
        
        Map<Tape, Long> tapeCount = requests.stream()
                .map(TapeRequest::getTape)
                .collect(Collectors.groupingBy(tape -> tape, Collectors.counting()));
        
        long maxCount = Collections.max(tapeCount.values());
        
        return tapeCount.entrySet().stream()
                .filter(entry -> entry.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    public Tape searchForAvailableTape(TapeRequest request) {
        return request.getTape().isAvailable() ? request.getTape() : null;
    }

    public double searchRentalPrice(TapeRequest request) {
        return request.getTape().getPrice();
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    public void recordRental(Rental rental) {
        rental.setRentalPrice(rental.getTape().getPrice());
        rental.getTape().setAvailable(false);
        rentals.add(rental);
    }
}

class Customer {
    private List<Rental> rentals = new ArrayList<>();
    private String address;

    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest();
        request.setCustomer(this);
        request.setTape(tape);
        return request;
    }

    public boolean returnTape(Tape tape, Date currentDate) {
        return rentals.stream()
                .filter(rental -> rental.getTape().equals(tape))
                .filter(rental -> rental.getActualReturnDate() == null)
                .findFirst()
                .map(rental -> {
                    rental.setActualReturnDate(currentDate);
                    tape.setAvailable(true);
                    return true;
                })
                .orElse(false);
    }
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}

class Tape {
    private double price;
    private boolean isAvailable;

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

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }

    public Date getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(Date actualReturnDate) { this.actualReturnDate = actualReturnDate; }

    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.getRentals().remove(this);
        }
        this.customer = customer;
        if (customer != null) {
            customer.getRentals().add(this);
        }
    }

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