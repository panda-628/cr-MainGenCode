import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a musical store with methods to manage tapes, customers, and rentals.
 */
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
     * @return Total revenue rounded to two decimal places
     */
    public double calculateTotalRentalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getRentalPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes.
     * @param currentDate Current date to check against due dates
     * @return List of OverdueNotifications or null if none
     */
    public List<OverdueNotification> findOverdueCustomers(Date currentDate) {
        List<OverdueNotification> overdueNotifications = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate)) {
                OverdueNotification notification = new OverdueNotification(rental);
                overdueNotifications.add(notification);
            }
        }
        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Get the number of available tapes.
     * @return Number of available tapes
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
     * @return Average price or 0.0 if no rentals
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getRentalPrice();
        }
        return total / rentals.size();
    }

    /**
     * Find tapes most requested by customers.
     * @return List of most requested tapes
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            Tape tape = request.getTape();
            requestCount.put(tape, requestCount.getOrDefault(tape, 0) + 1);
        }
        if (requestCount.isEmpty()) {
            return new ArrayList<>();
        }
        int maxRequests = Integer.MIN_VALUE;
        for (int count : requestCount.values()) {
            if (count > maxRequests) {
                maxRequests = count;
            }
        }
        List<Tape> mostRequested = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
            if (entry.getValue() == maxRequests) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }

    // Additional Store methods
    public void addNewTapes(List<Tape> newTapes) {
        this.tapes.addAll(newTapes);
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        return tapes.contains(request.getTape()) && request.getTape().isAvailable();
    }

    public Tape searchForAvailableTape(TapeRequest request) {
        if (checkTapeAvailability(request)) {
            return request.getTape();
        }
        return null;
    }

    public double searchRentalPrice(TapeRequest request) {
        if (request.getTape() != null) {
            return request.getTape().getPrice();
        }
        return 0.0;
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    public void recordRental(Rental rental) {
        this.rentals.add(rental);
        Tape tape = rental.getTape();
        tape.setAvailable(false);
        rental.getCustomer().addRental(rental);
    }

    // Getters and Setters
    public List<Tape> getTapes() { return tapes; }
    public List<Customer> getCustomers() { return customers; }
    public List<TapeRequest> getRequests() { return requests; }
    public List<Rental> getRentals() { return rentals; }
    public List<OverdueNotification> getNotifications() { return notifications; }
}

class Customer {
    private List<Rental> rentals;
    private String address;

    public Customer(String address) {
        this.rentals = new ArrayList<>();
        this.address = address;
    }

    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        return request;
    }

    public boolean returnTape(Tape tape, Date currentDate) {
        for (Rental rental : rentals) {
            if (rental.getTape() == tape && rental.getActualReturnDate() == null) {
                rental.setActualReturnDate(currentDate);
                tape.setAvailable(true);
                return true;
            }
        }
        return false;
    }

    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }

    // Getters and Setters
    public String getAddress() { return address; }
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public Tape getTape() { return tape; }
}

class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price, boolean isAvailable) {
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return "Tape{" +
                "price=" + price +
                ", isAvailable=" + isAvailable +
                '}';
    }
}

class Rental {
    private Date dueDate;
    private Date actualReturnDate;
    private double rentalPrice;
    private Customer customer;
    private Tape tape;

    public Rental(Date dueDate, double rentalPrice, Customer customer, Tape tape) {
        this.dueDate = dueDate;
        this.rentalPrice = rentalPrice;
        this.customer = customer;
        this.tape = tape;
        this.actualReturnDate = null;
    }

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(Date actualReturnDate) { this.actualReturnDate = actualReturnDate; }
    public double getRentalPrice() { return rentalPrice; }
    public Customer getCustomer() { return customer; }
    public Tape getTape() { return tape; }

    @Override
    public String toString() {
        return "Rental{" +
                "dueDate=" + dueDate +
                ", actualReturnDate=" + actualReturnDate +
                ", rentalPrice=" + rentalPrice +
                ", customer=" + customer +
                ", tape=" + tape +
                '}';
    }
}

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() { return rental; }
}