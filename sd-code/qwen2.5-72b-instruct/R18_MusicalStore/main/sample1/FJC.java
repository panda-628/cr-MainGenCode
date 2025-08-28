import java.util.*;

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
    private double price;
    private boolean available;
    private int requests;

public Tape() {
        this.available = true;
        this.requests = 0;
    }
    public Tape(String title, double price) {
        this.title = title;
        this.price = price;
        this.available = true;
        this.requests = 0;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getRequests() {
        return requests;
    }

    public void addRequest() {
        this.requests++;
    }

    public void removeRequest() {
        this.requests--;
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private Date dueDate;
    private boolean returned;

public Rental() {
        this.returned = false;
    }
    public Rental(Customer customer, Tape tape, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
        this.returned = false;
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

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }
}

 class Store {
    private List<Tape> tapes;
    private List<Rental> rentals;
    private List<Customer> customers;

    public Store() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.customers = new ArrayList<>();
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

    public List<Rental> getRentals() {
        return rentals;
    }

    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        this.rentals.remove(rental);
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

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (!rental.isReturned()) {
                totalRevenue += rental.getTape().getPrice();
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return A list of overdue notifications. Returns null when no overdue rentals exist.
     */
    public List<String> findOverdueRentals() {
        List<String> overdueNotifications = new ArrayList<>();
        for (Rental rental : rentals) {
            if (!rental.isReturned() && rental.getDueDate().before(new Date())) {
                overdueNotifications.add("Overdue notice for " + rental.getCustomer().getName() + " for tape " + rental.getTape().getTitle());
            }
        }
        return overdueNotifications.isEmpty() ? null : overdueNotifications;
    }

    /**
     * Determine the number of available tapes.
     * @return Number of available tapes. Returns 0 when no tapes are available.
     */
    public int determineAvailableTapes() {
        int availableCount = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                availableCount++;
            }
        }
        return availableCount;
    }

    /**
     * Calculate the average rental price for a store.
     * @return Average rental price. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrice = 0.0;
        for (Rental rental : rentals) {
            totalPrice += rental.getTape().getPrice();
        }
        return Math.round((totalPrice / rentals.size()) * 100.0) / 100.0;
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes with the highest number of customer requests. Returns an empty list when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (Tape tape : tapes) {
            requestCounts.put(tape, tape.getRequests());
        }
        int maxRequests = Collections.max(requestCounts.values(), Integer::compare);
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
            if (entry.getValue() == maxRequests) {
                mostRequestedTapes.add(entry.getKey());
            }
        }
        return mostRequestedTapes;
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
    public boolean checkAvailability(Tape tape) {
        return tape.isAvailable();
    }

    /**
     * Search for a tape by title.
     * @param title The title of the tape to search for.
     * @return The tape if found, null otherwise.
     */
    public Tape searchForTape(String title) {
        for (Tape tape : store.getTapes()) {
            if (tape.getTitle().equals(title)) {
                return tape;
            }
        }
        return null;
    }

    /**
     * Search for the rental price of a tape.
     * @param tape The tape to search for.
     * @return The rental price of the tape.
     */
    public double searchForRentalPrice(Tape tape) {
        return tape.getPrice();
    }

    /**
     * Check the return status of a tape.
     * @param tape The tape to check.
     * @return True if the tape has been returned, false otherwise.
     */
    public boolean checkReturnStatus(Tape tape) {
        for (Rental rental : store.getRentals()) {
            if (rental.getTape().equals(tape)) {
                return rental.isReturned();
            }
        }
        return false;
    }

    /**
     * Record a rental by updating the rental list.
     * @param rental The rental to record.
     */
    public void recordRental(Rental rental) {
        store.addRental(rental);
        rental.getTape().setAvailable(false);
    }

    /**
     * Ask the customer for their address.
     * @param customer The customer to ask.
     */
    public void askForAddress(Customer customer) {
        // This method can be extended to interact with the user or database to get the address.
        // For now, it's a placeholder.
    }
}

 class MainOffice {
    /**
     * Send overdue notices for the given rentals.
     * @param overdueRentals The list of overdue rentals.
     */
public MainOffice() {
    }
    public void sendOverdueNotices(List<String> overdueRentals) {
        if (overdueRentals != null) {
            for (String notification : overdueRentals) {
                // Send the notification (e.g., via email or SMS)
                System.out.println(notification); // Placeholder for sending
            }
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:55:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
