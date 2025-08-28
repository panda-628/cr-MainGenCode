import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

 class Tape {
    private String id;
    private String title;
    private double dailyRentalPrice;

public Tape() {
    }
    public Tape(String id, String title, double dailyRentalPrice) {
        this.id = id;
        this.title = title;
        this.dailyRentalPrice = dailyRentalPrice;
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

    public double getDailyRentalPrice() {
        return dailyRentalPrice;
    }

    public void setDailyRentalPrice(double dailyRentalPrice) {
        this.dailyRentalPrice = dailyRentalPrice;
    }

    @Override
    public String toString() {
        return "Tape{id='" + id + "', title='" + title + "'}";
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

    @Override
    public String toString() {
        return "Customer{id='" + id + "', name='" + name + "'}";
    }
}

 class Rental {
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double totalRentalPrice;

public Rental() {
    }
    public Rental(Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate, double totalRentalPrice) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.totalRentalPrice = totalRentalPrice;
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

    public double getTotalRentalPrice() {
        return totalRentalPrice;
    }

    public void setTotalRentalPrice(double totalRentalPrice) {
        this.totalRentalPrice = totalRentalPrice;
    }

    @Override
    public String toString() {
        return "Rental{" +
                "tape=" + tape +
                ", customer=" + customer +
                ", dueDate=" + dueDate +
                '}';
    }
}

 class TapeRequest {
    private Tape tape;
    private Customer customer;
    private LocalDate requestDate;

public TapeRequest() {
    }
    public TapeRequest(Tape tape, Customer customer, LocalDate requestDate) {
        this.tape = tape;
        this.customer = customer;
        this.requestDate = requestDate;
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

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    @Override
    public String toString() {
        return "TapeRequest{" +
                "tape=" + tape +
                ", customer=" + customer +
                '}';
    }
}

 class OverdueNotification {
    private Customer customer;
    private Tape tape;
    private LocalDate dueDate;

public OverdueNotification() {
    }
    public OverdueNotification(Customer customer, Tape tape, LocalDate dueDate) {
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

    @Override
    public String toString() {
        return "OverdueNotification{" +
                "customer=" + customer +
                ", tape=" + tape +
                ", dueDate=" + dueDate +
                '}';
    }
}

 class MusicalStore {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<TapeRequest> tapeRequests = new ArrayList<>();

public MusicalStore() {
    }
    public void addTape(Tape tape) {
        this.tapes.add(tape);
    }

    public boolean removeTape(Tape tape) {
        return this.tapes.remove(tape);
    }

    public void addCustomer(Customer customer) {
        this.customers.add(customer);
    }

    public boolean removeCustomer(Customer customer) {
        return this.customers.remove(customer);
    }

    public void addTapeRequest(TapeRequest request) {
        this.tapeRequests.add(request);
    }

    public boolean removeTapeRequest(TapeRequest request) {
        return this.tapeRequests.remove(request);
    }

    public Rental createRental(Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        long days = ChronoUnit.DAYS.between(rentalDate, dueDate);
        double totalRentalPrice = tape.getDailyRentalPrice() * days;
        Rental rental = new Rental(tape, customer, rentalDate, dueDate, totalRentalPrice);
        this.rentals.add(rental);
        return rental;
    }

    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }

    public boolean removeRental(Rental rental) {
        return this.rentals.remove(rental);
    }

    public boolean isTapeAvailable(Tape tape) {
        return this.rentals.stream()
                .noneMatch(rental -> rental.getTape().equals(tape) && rental.getReturnDate() == null);
    }

    /**
     * Calculates the total revenue from all rentals in the store.
     * The total revenue is the sum of the total rental price for every rental transaction.
     * @return The total revenue rounded to two decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double total = this.rentals.stream()
                .mapToDouble(Rental::getTotalRentalPrice)
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds overdue rentals and creates an overdue notification for each.
     * An overdue rental is defined as an unreturned rental (returnDate is null) with a due date strictly before the current date.
     * @return A list of OverdueNotification objects for each overdue rental, or null if there are no overdue rentals.
     */
    public List<OverdueNotification> findOverdueRentals() {
        List<OverdueNotification> notifications = new ArrayList<>();
        LocalDate today = LocalDate.now();

        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null && rental.getDueDate().isBefore(today)) {
                notifications.add(new OverdueNotification(rental.getCustomer(), rental.getTape(), rental.getDueDate()));
            }
        }

        return notifications.isEmpty() ? null : notifications;
    }

    /**
     * Determines the number of available tapes in the store.
     * A tape is available if it is not currently rented (i.e., there is no rental record for the tape that is unreturned).
     * @return The number of available tapes. Returns 0 if no tapes are available.
     */
    public int getAvailableTapesCount() {
        int count = 0;
        for (Tape tape : tapes) {
            if (isTapeAvailable(tape)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average rental price of all rentals in the store.
     * @return The average rental price as a double. Returns 0.0 if there are no rentals.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = rentals.stream()
                .mapToDouble(Rental::getTotalRentalPrice)
                .sum();
        return total / rentals.size();
    }

    /**
     * Identifies the tape(s) with the highest number of customer requests.
     * @return A list of tapes with the highest request count. Returns an empty list if there are no tape requests.
     */
    public List<Tape> findMostRequestedTapes() {
        if (tapeRequests.isEmpty()) {
            return Collections.emptyList();
        }

        Map<Tape, Long> requestCounts = tapeRequests.stream()
                .collect(Collectors.groupingBy(TapeRequest::getTape, Collectors.counting()));

        long maxCount = Collections.max(requestCounts.values());

        return requestCounts.entrySet().stream()
                .filter(entry -> entry.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:23:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
