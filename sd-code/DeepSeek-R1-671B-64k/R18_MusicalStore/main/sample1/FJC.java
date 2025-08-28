import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<Request> requests = new ArrayList<>();

public Store() {
    }
    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<Request> getRequests() {
        return requests;
    }

    public void setRequests(List<Request> requests) {
        this.requests = requests;
    }

    /**
     * Adds a tape to the store.
     * 
     * @param tape Tape to add.
     */
    public void addTape(Tape tape) {
        if (tape != null && !tapes.contains(tape)) {
            tapes.add(tape);
        }
    }

    /**
     * Adds a rental and updates bidirectional relationships.
     * 
     * @param rental Rental to add.
     */
    public void addRental(Rental rental) {
        if (rental != null && !rentals.contains(rental)) {
            rentals.add(rental);
            rental.getCustomer().addRental(rental);
            rental.getTape().setAvailable(false);
        }
    }

    /**
     * Adds a request and updates bidirectional relationships.
     * 
     * @param request Request to add.
     */
    public void addRequest(Request request) {
        if (request != null && !requests.contains(request)) {
            requests.add(request);
            request.getCustomer().addRequest(request);
            request.getTape().addRequest(request);
        }
    }

    /**
     * Calculates total revenue from all rentals.
     * 
     * @return Total revenue rounded to 2 decimal places. Returns 0.00 if no rentals
     *         exist.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(Rental::getTotalAmount)
                .reduce(0.0, (a, b) -> Math.round((a + b) * 100.0) / 100.0);
    }

    /**
     * Finds overdue rentals and generates notices.
     * 
     * @param currentDate Date to check for overdue rentals (yyyy-MM-dd).
     * @return List of OverdueNotice objects. Returns null if no overdue rentals
     *         exist.
     */
    public List<OverdueNotice> findOverdueRentals(LocalDate currentDate) {
        List<Rental> overdueRentals = rentals.stream()
                .filter(r -> r.getReturnDate() == null && r.getDueDate().isBefore(currentDate))
                .collect(Collectors.toList());

        if (overdueRentals.isEmpty()) {
            return null;
        }

        return overdueRentals.stream()
                .map(OverdueNotice::new)
                .collect(Collectors.toList());
    }

    /**
     * Counts available tapes in the store.
     * 
     * @return Number of available tapes. Returns 0 if none are available.
     */
    public int countAvailableTapes() {
        return (int) tapes.stream()
                .filter(Tape::isAvailable)
                .count();
    }

    /**
     * Calculates average rental price.
     * 
     * @return Average rental price rounded to 2 decimal places. Returns 0.0 if no
     *         rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = calculateTotalRevenue();
        return Math.round((total / rentals.size()) * 100.0) / 100.0;
    }

    /**
     * Finds tapes with the highest number of requests.
     * 
     * @return List of most-requested tapes. Returns empty list if no requests
     *         exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) {
            return new ArrayList<>();
        }

        Map<Tape, Long> requestCounts = requests.stream()
                .collect(Collectors.groupingBy(Request::getTape, Collectors.counting()));

        long maxRequests = requestCounts.values().stream()
                .max(Comparator.naturalOrder())
                .orElse(0L);

        return requestCounts.entrySet().stream()
                .filter(entry -> entry.getValue() == maxRequests)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}

class Tape {
    private String id;
    private String title;
    private double dailyPrice;
    private boolean available = true;
    private List<Request> requests = new ArrayList<>();

public Tape() {
    }
    public Tape(String id, String title, double dailyPrice) {
        this.id = id;
        this.title = title;
        this.dailyPrice = dailyPrice;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public List<Request> getRequests() {
        return requests;
    }

    public void setRequests(List<Request> requests) {
        this.requests = requests;
    }

    /**
     * Adds a request and updates bidirectional relationship.
     * 
     * @param request Request to add.
     */
    public void addRequest(Request request) {
        if (request != null && !requests.contains(request)) {
            requests.add(request);
            if (request.getTape() != this) {
                request.setTape(this);
            }
        }
    }

    /**
     * Removes a request and updates bidirectional relationship.
     * 
     * @param request Request to remove.
     */
    public void removeRequest(Request request) {
        requests.remove(request);
        if (request.getTape() == this) {
            request.setTape(null);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Tape tape = (Tape) o;
        return Objects.equals(id, tape.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Customer {
    private String id;
    private String name;
    private String address;
    private List<Rental> rentals = new ArrayList<>();
    private List<Request> requests = new ArrayList<>();

public Customer() {
    }
    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<Request> getRequests() {
        return requests;
    }

    public void setRequests(List<Request> requests) {
        this.requests = requests;
    }

    /**
     * Adds a rental and updates bidirectional relationship.
     * 
     * @param rental Rental to add.
     */
    public void addRental(Rental rental) {
        if (rental != null && !rentals.contains(rental)) {
            rentals.add(rental);
            if (rental.getCustomer() != this) {
                rental.setCustomer(this);
            }
        }
    }

    /**
     * Removes a rental and updates bidirectional relationship.
     * 
     * @param rental Rental to remove.
     */
    public void removeRental(Rental rental) {
        rentals.remove(rental);
        if (rental.getCustomer() == this) {
            rental.setCustomer(null);
        }
    }

    /**
     * Adds a request and updates bidirectional relationship.
     * 
     * @param request Request to add.
     */
    public void addRequest(Request request) {
        if (request != null && !requests.contains(request)) {
            requests.add(request);
            if (request.getCustomer() != this) {
                request.setCustomer(this);
            }
        }
    }

    /**
     * Removes a request and updates bidirectional relationship.
     * 
     * @param request Request to remove.
     */
    public void removeRequest(Request request) {
        requests.remove(request);
        if (request.getCustomer() == this) {
            request.setCustomer(null);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Customer customer = (Customer) o;
        return Objects.equals(id, customer.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Rental {
    private String id;
    private Tape tape;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double totalAmount;

public Rental() {
    }
    public Rental(String id, Tape tape, Customer customer, LocalDate startDate, LocalDate dueDate, double totalAmount) {
        this.id = id;
        this.tape = tape;
        this.customer = customer;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.totalAmount = totalAmount;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Rental rental = (Rental) o;
        return Objects.equals(id, rental.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Request {
    private String id;
    private Customer customer;
    private Tape tape;

public Request() {
    }
    public Request(String id, Customer customer, Tape tape) {
        this.id = id;
        this.customer = customer;
        this.tape = tape;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Request request = (Request) o;
        return Objects.equals(id, request.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class OverdueNotice {
    private Customer customer;
    private Rental rental;

public OverdueNotice() {
    }
    public OverdueNotice(Rental rental) {
        this.rental = rental;
        this.customer = rental.getCustomer();
    }

    // Getters
    public Customer getCustomer() {
        return customer;
    }

    public Rental getRental() {
        return rental;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 19:15:21
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
