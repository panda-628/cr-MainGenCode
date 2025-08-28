import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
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

    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        this.rentals.remove(rental);
    }
}

class Tape {
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private List<Customer> requestedBy;

public Tape() {
        this.isAvailable = true;
        this.requestedBy = new ArrayList<>();
    }
    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.requestedBy = new ArrayList<>();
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

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public List<Customer> getRequestedBy() {
        return requestedBy;
    }

    public void addRequest(Customer customer) {
        this.requestedBy.add(customer);
    }

    public void removeRequest(Customer customer) {
        this.requestedBy.remove(customer);
    }
}

class Rental {
    private Customer customer;
    private Tape tape;
    private LocalDate dueDate;
    private boolean isReturned;

public Rental() {
        this.isReturned = false;
    }
    public Rental(Customer customer, Tape tape, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
        this.isReturned = false;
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

    public boolean isReturned() {
        return isReturned;
    }

    public void setReturned(boolean returned) {
        isReturned = returned;
    }
}

class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public List<Tape> getTapes() {
        return tapes;
    }

    public void addTape(Tape tape) {
        this.tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        this.tapes.remove(tape);
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void addCustomer(Customer customer) {
        this.customers.add(customer);
    }

    public void removeCustomer(Customer customer) {
        this.customers.remove(customer);
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        this.rentals.remove(rental);
    }

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        if (rentals.isEmpty()) {
            return 0.00;
        }
        double totalRevenue = rentals.stream()
                .filter(Rental::isReturned)
                .mapToDouble(rental -> rental.getTape().getRentalPrice())
                .sum();
        return BigDecimal.valueOf(totalRevenue).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return A list of overdue notifications. Returns null when no overdue rentals exist.
     */
    public List<String> findOverdueRentals() {
        List<String> overdueNotifications = rentals.stream()
                .filter(rental -> !rental.isReturned() && rental.getDueDate().isBefore(LocalDate.now()))
                .map(rental -> "Overdue notice for " + rental.getCustomer().getName() + " for tape " + rental.getTape().getTitle() + " due on " + rental.getDueDate())
                .collect(Collectors.toList());
        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Determine the number of available tapes.
     * @return The number of available tapes. Returns 0 when no tapes are available.
     */
    public int countAvailableTapes() {
        return (int) tapes.stream()
                .filter(Tape::isAvailable)
                .count();
    }

    /**
     * Calculate the average rental price for a store.
     * @return The average rental price. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalRevenue = rentals.stream()
                .mapToDouble(rental -> rental.getTape().getRentalPrice())
                .sum();
        return totalRevenue / rentals.size();
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes with the highest number of customer requests. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCounts = tapes.stream()
                .collect(Collectors.toMap(tape -> tape, tape -> tape.getRequestedBy().size()));
        int maxRequests = requestCounts.values().stream().max(Integer::compare).orElse(0);
        return requestCounts.entrySet().stream()
                .filter(entry -> entry.getValue() == maxRequests)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}

class StoreAssistant {
    private Store store;

public StoreAssistant() {
    }
    public StoreAssistant(Store store) {
        this.store = store;
    }

    /**
     * Check if a tape is available.
     * @param tape The tape to check.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(Tape tape) {
        return tape.isAvailable();
    }

    /**
     * Search for an available tape by title.
     * @param title The title of the tape to search for.
     * @return The available tape if found, null otherwise.
     */
    public Tape searchForAvailableTape(String title) {
        return store.getTapes().stream()
                .filter(tape -> tape.getTitle().equals(title) && tape.isAvailable())
                .findFirst()
                .orElse(null);
    }

    /**
     * Search for the rental price of a tape.
     * @param tape The tape to search for.
     * @return The rental price of the tape.
     */
    public double searchForRentalPrice(Tape tape) {
        return tape.getRentalPrice();
    }

    /**
     * Check the status of a tape to be returned.
     * @param rental The rental to check.
     * @return A message indicating the status of the tape.
     */
    public String checkTapeReturnStatus(Rental rental) {
        if (rental.isReturned()) {
            return "Tape " + rental.getTape().getTitle() + " has been returned.";
        } else {
            return "Tape " + rental.getTape().getTitle() + " is still out.";
        }
    }

    /**
     * Record a rental by updating the rental list.
     * @param customer The customer renting the tape.
     * @param tape The tape being rented.
     * @param dueDate The due date for the rental.
     */
    public void recordRental(Customer customer, Tape tape, LocalDate dueDate) {
        Rental rental = new Rental(customer, tape, dueDate);
        customer.addRental(rental);
        tape.setAvailable(false);
        store.addRental(rental);
    }

    /**
     * Ask the customer for their address.
     * @param customer The customer to ask.
     * @return The customer's address.
     */
    public String askForCustomerAddress(Customer customer) {
        return customer.getAddress();
    }
}

class MainOffice {
    private Store store;

public MainOffice() {
    }
    public MainOffice(Store store) {
        this.store = store;
    }

    /**
     * Send new tapes to the store.
     * @param tapes The list of new tapes to send.
     */
    public void sendNewTapes(List<Tape> tapes) {
        store.getTapes().addAll(tapes);
    }

    /**
     * Send overdue notices for tapes.
     * @return A list of overdue notices.
     */
    public List<String> sendOverdueNotices() {
        return store.findOverdueRentals();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:08:00
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R18_MusicalStore_sample7\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
=== END COMPILE LOG ===*/
