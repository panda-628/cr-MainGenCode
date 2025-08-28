import java.time.Date;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a musical store.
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
     * Calculates the total rental revenue from all rentals for a store.
     * @return Double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        if (rentals.isEmpty()) {
            return 0.00;
        }
        return rentals.stream()
                .mapToDouble(rental -> rental.getTape().getPrice() * (rental.getActualReturnDate().getTime() - rental.getDueDate().getTime()) / (1000 * 60 * 60 * 24))
                .sum();
    }

    /**
     * Finds customers with overdue tapes and creates an overdue notification for each overdue rental.
     * @param currentDate Current date to check for overdue rentals.
     * @return List of overdue customers. Returns null when no overdue rentals exist.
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
        return overdueCustomers;
    }

    /**
     * Determines the number of available tapes.
     * @return 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculates the average rental price for a store.
     * @return Double value representing the average price if there are rentals. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        return rentals.stream()
                .mapToDouble(rental -> rental.getTape().getPrice())
                .average()
                .orElse(0.0);
    }

    /**
     * Finds tapes requested by most customers.
     * @return List of tapes if there are requests. Returns an empty list (not null) when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) {
            return new ArrayList<>();
        }
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (TapeRequest request : requests) {
            requestCount.put(request.getTape(), requestCount.getOrDefault(request.getTape(), 0) + 1);
        }
        return requestCount.entrySet().stream()
                .sorted(Map.Entry.<Tape, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    /**
     * Adds new tapes to the store.
     * @param tapes List of tapes to be added.
     */
    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            tape.setAvailable(true);
            this.tapes.add(tape);
        }
    }

    /**
     * Checks the availability of the requested tape.
     * @param request Tape request object.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = searchForAvailableTape(request);
        return tape != null;
    }

    /**
     * Searches for the available tape based on the request.
     * @param request Tape request object.
     * @return Available tape if found, null otherwise.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        return tapes.stream()
                .filter(tape -> tape.getRequest() == null && tape.isAvailable() && tape.equals(request.getTape()))
                .findFirst()
                .orElse(null);
    }

    /**
     * Searches for the rental price of the available tape.
     * @param request Tape request object.
     * @return Rental price if found, 0.0 otherwise.
     */
    public double searchRentalPrice(TapeRequest request) {
        Tape tape = searchForAvailableTape(request);
        return tape != null ? tape.getPrice() : 0.0;
    }

    /**
     * Checks the status of the tape to be returned by the customer.
     * @param rental Rental object to check.
     * @return True if the tape is overdue, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() == null && rental.getDueDate().before(new Date());
    }

    /**
     * Records rentals by updating the rental list.
     * @param rental Rental object to record.
     */
    public void recordRental(Rental rental) {
        if (checkTapeAvailability(rental.getTape().getRequest())) {
            Tape tape = searchForAvailableTape(rental.getTape().getRequest());
            tape.setAvailable(false);
            rental.setDueDate(new Date());
            rentals.add(rental);
        }
    }

    // Getters and Setters
    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<TapeRequest> getRequests() {
        return requests;
    }

    public void setRequests(List<TapeRequest> requests) {
        this.requests = requests;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<OverdueNotification> getNotifications() {
        return notifications;
    }

    public void setNotifications(List<OverdueNotification> notifications) {
        this.notifications = notifications;
    }
}

/**
 * Represents a customer.
 */
class Customer {
    private String address;
    private List<TapeRequest> requests;
    private List<Rental> rentals;

    public Customer(String address) {
        this.address = address;
        this.requests = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Requests a musical tape.
     * @param tape Tape object to request.
     * @return Tape request object.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        requests.add(request);
        return request;
    }

    /**
     * Returns a musical tape.
     * @param tape Tape object to return.
     * @param currentDate Current date when the tape is returned.
     * @return True if the tape is returned successfully, false otherwise.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        Rental rental = rentals.stream()
                .filter(r -> r.getTape().equals(tape))
                .findFirst()
                .orElse(null);
        if (rental != null) {
            rental.setActualReturnDate(currentDate);
            Tape t = rental.getTape();
            t.setAvailable(true);
            return true;
        }
        return false;
    }

    // Getters and Setters
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<TapeRequest> getRequests() {
        return requests;
    }

    public void setRequests(List<TapeRequest> requests) {
        this.requests = requests;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}

/**
 * Represents a tape request.
 */
class TapeRequest {
    private Customer customer;
    private Tape tape;

    public TapeRequest(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
        tape.setRequest(this);
    }

    // Getters and Setters
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }
}

/**
 * Represents a musical tape.
 */
class Tape {
    private double price;
    private boolean isAvailable;
    private TapeRequest request;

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

    public TapeRequest getRequest() {
        return request;
    }

    public void setRequest(TapeRequest request) {
        this.request = request;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tape tape = (Tape) o;
        return Double.compare(tape.price, price) == 0 && isAvailable == tape.isAvailable && Objects.equals(request, tape.request);
    }

    @Override
    public int hashCode() {
        return Objects.hash(price, isAvailable, request);
    }
}

/**
 * Represents a rental.
 */
class Rental {
    private Date due;
    private Date actualReturnDate;
    private Customer customer;
    private Tape tape;

    public Rental(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
        customer.getRentals().add(this);
        tape.setAvailable(false);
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

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }
}

/**
 * Represents an overdue notification.
 */
class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    public Rental getRental() {
        return rental;
    }

    public void setRental(Rental rental) {
        this.rental = rental;
    }
}