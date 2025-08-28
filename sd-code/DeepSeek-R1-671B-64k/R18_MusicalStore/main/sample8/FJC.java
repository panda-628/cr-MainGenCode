import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;
    private List<Request> requests;

    public Store() {
        tapes = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
        requests = new ArrayList<>();
    }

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

    public Rental rentTape(Customer customer, Tape tape, LocalDate rentalDate, LocalDate dueDate) {
        if (!tape.isAvailable()) {
            throw new IllegalStateException("Tape is not available for rent.");
        }
        Rental rental = new Rental(customer, tape, rentalDate, dueDate, tape.getRentalPrice());
        rentals.add(rental);
        tape.setCurrentRental(rental);
        return rental;
    }

    public void returnTape(Tape tape, LocalDate returnDate) {
        Rental rental = tape.getCurrentRental();
        if (rental == null) {
            throw new IllegalStateException("Tape is not currently rented.");
        }
        rental.setReturnDate(returnDate);
        tape.setCurrentRental(null);
    }

    /**
     * Calculate total revenue from all rentals for the store.
     * The total revenue is the sum of the rental prices of all rentals.
     * 
     * @return A double value representing the total revenue rounded to 2 decimal places.
     *         Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getRentalPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * An overdue rental is one that has not been returned and whose due date is before the current date.
     * 
     * @return A list of OverdueNotice objects for each overdue rental, or null if no overdue rentals exist.
     */
    public List<OverdueNotice> findOverdueRentalsAndCreateNotices() {
        LocalDate today = LocalDate.now();
        List<OverdueNotice> notices = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null && rental.getDueDate().isBefore(today)) {
                notices.add(new OverdueNotice(rental.getCustomer(), rental.getTape(), rental.getDueDate()));
            }
        }
        return notices.isEmpty() ? null : notices;
    }

    /**
     * Determine the number of available tapes in the store.
     * A tape is available if it is not currently rented.
     * 
     * @return The count of available tapes. Returns 0 when no tapes are available.
     */
    public int getAvailableTapesCount() {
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
     * 
     * @return A double value representing the average rental price.
     *         Returns 0.0 when no rentals exist.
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
     * Find tapes requested by most customers.
     * Identifies the tape(s) with the highest number of customer requests.
     * 
     * @return A list of tapes with the highest number of requests.
     *         Returns an empty list (not null) when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) {
            return new ArrayList<>();
        }
        Map<Tape, Integer> tapeRequestCount = new HashMap<>();
        for (Request request : requests) {
            Tape tape = request.getTape();
            tapeRequestCount.put(tape, tapeRequestCount.getOrDefault(tape, 0) + 1);
        }
        int maxCount = Collections.max(tapeRequestCount.values());
        List<Tape> mostRequested = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : tapeRequestCount.entrySet()) {
            if (entry.getValue() == maxCount) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }
}

class Tape {
    private String id;
    private String title;
    private double rentalPrice;
    private Rental currentRental;

public Tape() {
    }
    public Tape(String id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
    }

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

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public Rental getCurrentRental() {
        return currentRental;
    }

    public void setCurrentRental(Rental currentRental) {
        this.currentRental = currentRental;
    }

    public boolean isAvailable() {
        return currentRental == null;
    }
}

class Customer {
    private String id;
    private String name;
    private String address;

public Customer() {
    }
    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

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
}

class Rental {
    private Customer customer;
    private Tape tape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double rentalPrice;

public Rental() {
    }
    public Rental(Customer customer, Tape tape, LocalDate rentalDate, LocalDate dueDate, double rentalPrice) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.rentalPrice = rentalPrice;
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

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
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

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }
}

class Request {
    private Customer customer;
    private Tape tape;
    private LocalDate requestDate;

public Request() {
    }
    public Request(Customer customer, Tape tape, LocalDate requestDate) {
        this.customer = customer;
        this.tape = tape;
        this.requestDate = requestDate;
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

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }
}

class OverdueNotice {
    private Customer customer;
    private Tape tape;
    private LocalDate dueDate;

public OverdueNotice() {
    }
    public OverdueNotice(Customer customer, Tape tape, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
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

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:15:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
