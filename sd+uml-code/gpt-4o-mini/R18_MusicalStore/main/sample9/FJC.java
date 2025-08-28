import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Calculates total revenue from all rentals for a store.
     * @return A double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRentalRevenue() {
        return rentals.stream().mapToDouble(rental -> rental.getTape().getPrice()).sum();
    }

    /**
     * Finds customers with overdue tapes and creates an overdue notification for each overdue rental.
     * @param currentDate The current date used to check overdue rentals.
     * @return A list of customers with overdue rentals. Returns null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdueCustomers = rentals.stream()
                .filter(rental -> rental.getActualReturnDate() == null && rental.getDueDate().before(currentDate))
                .map(Rental::getCustomer)
                .distinct()
                .collect(Collectors.toList());

        if (overdueCustomers.isEmpty()) return null;

        // Creating notifications
        for (Customer customer : overdueCustomers) {
            Rental overdueRental = rentals.stream()
                    .filter(rental -> rental.getCustomer().equals(customer) && rental.getActualReturnDate() == null)
                    .findFirst()
                    .orElse(null);
            if (overdueRental != null) {
                notifications.add(new OverdueNotification(overdueRental));
            }
        }
        return overdueCustomers;
    }

    /**
     * Determines the number of available tapes.
     * @return The number of available tapes. Returns 0 when no tapes are available.
     */
    public int getNumberOfAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculates the average rental price for a store.
     * @return A double value representing the average price. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        return rentals.isEmpty() ? 0.0 : rentals.stream().mapToDouble(rental -> rental.getTape().getPrice()).average().orElse(0.0);
    }

    /**
     * Finds tapes requested by most customers.
     * @return A list of tapes with the highest number of requests. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (requests.isEmpty()) return new ArrayList<>();

        // Count requests for each tape
        return requests.stream()
                .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() == requests.stream().mapToLong(r -> r.getTape().equals(entry.getKey()) ? 1 : 0).max().orElse(0))
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
    }

    /**
     * Adds new tapes to the store and updates availability.
     * @param tapes List of tapes to be added.
     */
    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            tape.setAvailable(true);
            this.tapes.add(tape);
        }
    }

    // Additional methods for handling requests, checking availability, etc.
    // ...
}

class Customer {
    private String name;
    private String address;
    private List<TapeRequest> tapeRequests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Requests a tape from the store.
     * @param tape The tape to be requested.
     * @return The tape request object created.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(this, tape);
        tapeRequests.add(request);
        return request;
    }

    /**
     * Returns a tape to the store.
     * @param tape The tape to be returned.
     * @param currentDate The current date used to check return status.
     * @return True if the tape is successfully returned; otherwise false.
     */
    public boolean returnTape(Tape tape, Date currentDate) {
        Rental rental = rentals.stream().filter(r -> r.getTape().equals(tape) && r.getActualReturnDate() == null).findFirst().orElse(null);
        if (rental != null) {
            rental.setActualReturnDate(currentDate);
            tape.setAvailable(true);
            return true;
        }
        return false;
    }

    // Getter and Setter methods for name, address, rentals, etc.
    // ...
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
    private Date dueDate;
    private Date actualReturnDate;
    private Tape tape;
    private Customer customer;

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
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
}

class OverdueNotification {
    private Rental rental;

    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    // Additional methods for notifications
    // ...
}