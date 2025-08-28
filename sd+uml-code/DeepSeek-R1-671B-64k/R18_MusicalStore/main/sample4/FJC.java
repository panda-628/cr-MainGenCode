import java.util.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Calculate total revenue from all rentals.
     * Sums the rental price of every rental record.
     * Rounds result to 2 decimal places using HALF_UP rounding.
     * @return Total revenue (0.00 if no rentals exist)
     */
    public double calculateTotalRentalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getRentalPrice();
        }
        return BigDecimal.valueOf(total)
                         .setScale(2, RoundingMode.HALF_UP)
                         .doubleValue();
    }

    /**
     * Find customers with overdue tapes and create notifications.
     * Checks unreturned rentals where due date is strictly before current date.
     * Creates OverdueNotification for each qualifying rental.
     * @param currentDate Date to compare due dates against
     * @return List of unique customers with overdue tapes (null if none)
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        Set<Customer> uniqueCustomers = new HashSet<>();
        List<Customer> result = new ArrayList<>();

        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() != null) continue;
            Date dueDate = rental.getDueDate();
            if (dueDate != null && dueDate.before(currentDate)) {
                OverdueNotification notification = new OverdueNotification(rental);
                notifications.add(notification);
                Customer customer = rental.getCustomer();
                if (uniqueCustomers.add(customer)) {
                    result.add(customer);
                }
            }
        }

        return result.isEmpty() ? null : result;
    }

    /**
     * Count tapes currently marked as available.
     * @return Number of available tapes (0 if none)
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
     * Calculate average price across all rentals.
     * @return Average rental price (0.0 if no rentals exist)
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) return 0.0;
        double total = calculateTotalRentalRevenue();
        return total / rentals.size();
    }

    /**
     * Find tapes with the highest request count.
     * Groups requests by tape and finds maximum request count.
     * @return List of most-requested tapes (empty if no requests)
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> tapeCounts = new HashMap<>();
        int maxCount = 0;

        for (TapeRequest request : requests) {
            Tape tape = request.getTape();
            int count = tapeCounts.getOrDefault(tape, 0) + 1;
            tapeCounts.put(tape, count);
            if (count > maxCount) maxCount = count;
        }

        if (maxCount == 0) return new ArrayList<>();

        List<Tape> result = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : tapeCounts.entrySet()) {
            if (entry.getValue() == maxCount) {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    // Helper methods
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tapes.contains(tape) && tape.isAvailable();
    }

    public Tape searchForAvailableTape(TapeRequest request) {
        Tape target = request.getTape();
        for (Tape tape : tapes) {
            if (tape.equals(target) && tape.isAvailable()) {
                return tape;
            }
        }
        return null;
    }

    public double searchRentalPrice(TapeRequest request) {
        return request.getTape().getPrice();
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    public void recordRental(Rental rental) {
        rentals.add(rental);
        rental.getCustomer().addRental(rental);
        rental.getTape().setAvailable(false);
    }

    public void addRequest(TapeRequest request) {
        requests.add(request);
        request.getCustomer().addRequest(request);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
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
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private String address;

    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest();
        request.setCustomer(this);
        request.setTape(tape);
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

    // Helper methods
    public void addRequest(TapeRequest request) {
        requests.add(request);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    // Getters and setters
    public List<TapeRequest> getRequests() { return requests; }
    public void setRequests(List<TapeRequest> requests) { this.requests = requests; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}

class TapeRequest {
    private Customer customer;
    private Tape tape;

    // Getters and setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
}

class Tape {
    private String title;
    private double price;
    private boolean available;

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}

class Rental {
    private Date due;
    private Date actualReturnDate;
    private Customer customer;
    private Tape tape;
    private double rentalPrice;

    // Getters and setters
    public Date getDueDate() { return due; }
    public void setDueDate(Date due) { this.due = due; }
    public Date getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(Date actualReturnDate) { this.actualReturnDate = actualReturnDate; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public double getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }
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