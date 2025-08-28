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
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }
}

 class Tape {
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private int requestCount;

public Tape() {
        this.isAvailable = true;
        this.requestCount = 0;
    }
    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.requestCount = 0;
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

    public int getRequestCount() {
        return requestCount;
    }

    public void incrementRequestCount() {
        requestCount++;
    }

    public void decrementRequestCount() {
        requestCount--;
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private Date rentalDate;
    private Date dueDate;
    private boolean isReturned;

public Rental() {
        this.isReturned = false;
    }
    public Rental(Customer customer, Tape tape, Date rentalDate, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.isReturned = false;
        tape.setAvailable(false);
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

    public Date getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isReturned() {
        return isReturned;
    }

    public void setReturned(boolean returned) {
        isReturned = returned;
        if (isReturned) {
            tape.setAvailable(true);
        }
    }
}

 class StoreAssistant {
    private Store store;

public StoreAssistant() {
    }
    public StoreAssistant(Store store) {
        this.store = store;
    }

    public void recordRental(Customer customer, Tape tape, Date rentalDate, Date dueDate) {
        Rental rental = new Rental(customer, tape, rentalDate, dueDate);
        customer.addRental(rental);
        store.addRental(rental);
    }

    public void checkAvailability(Tape tape) {
        System.out.println("Tape '" + tape.getTitle() + "' is " + (tape.isAvailable() ? "available" : "not available"));
    }

    public void searchForTape(String title) {
        Tape tape = store.findTapeByTitle(title);
        if (tape != null) {
            System.out.println("Found tape: " + tape.getTitle());
        } else {
            System.out.println("Tape not found");
        }
    }

    public void searchForRentalPrice(Tape tape) {
        System.out.println("Rental price for tape '" + tape.getTitle() + "' is $" + tape.getRentalPrice());
    }

    public void checkReturnStatus(Tape tape) {
        System.out.println("Tape '" + tape.getTitle() + "' is " + (tape.isAvailable() ? "available" : "not available"));
    }
}

 class StoreManagement {
    private Store store;

public StoreManagement() {
    }
    public StoreManagement(Store store) {
        this.store = store;
    }

    public void submitPriceChange(Tape tape, double newPrice) {
        tape.setRentalPrice(newPrice);
    }

    public void submitNewTape(Tape tape) {
        store.addTape(tape);
    }
}

 class MainOffice {
    private Store store;

public MainOffice() {
    }
    public MainOffice(Store store) {
        this.store = store;
    }

    public void sendOverdueNotices() {
        List<Rental> overdueRentals = store.findOverdueRentals();
        if (overdueRentals != null) {
            for (Rental rental : overdueRentals) {
                System.out.println("Overdue notice sent to " + rental.getCustomer().getName() + " for tape " + rental.getTape().getTitle());
            }
        }
    }
}

 class Store {
    private List<Customer> customers;
    private List<Tape> tapes;
    private List<Rental> rentals;

    public Store() {
        this.customers = new ArrayList<>();
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    public List<Tape> getTapes() {
        return tapes;
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    public Tape findTapeByTitle(String title) {
        for (Tape tape : tapes) {
            if (tape.getTitle().equals(title)) {
                return tape;
            }
        }
        return null;
    }

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Double value representing total revenue rounded to 2 decimal places. Return 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (!rental.isReturned()) {
                totalRevenue += rental.getTape().getRentalPrice();
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return List of overdue rentals. Return null if no overdue rentals exist.
     */
    public List<Rental> findOverdueRentals() {
        List<Rental> overdueRentals = new ArrayList<>();
        for (Rental rental : rentals) {
            if (!rental.isReturned() && rental.getDueDate().before(new Date())) {
                overdueRentals.add(rental);
            }
        }
        return overdueRentals.isEmpty() ? null : overdueRentals;
    }

    /**
     * Determine the number of available tapes.
     * @return Integer representing the number of available tapes. Return 0 if no tapes are available.
     */
    public int countAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average rental price for a store.
     * @return Double value representing the average price if there are rentals. Return 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        double totalPrice = 0.0;
        int rentalCount = 0;
        for (Rental rental : rentals) {
            totalPrice += rental.getTape().getRentalPrice();
            rentalCount++;
        }
        return rentalCount == 0 ? 0.0 : Math.round((totalPrice / rentalCount) * 100.0) / 100.0;
    }

    /**
     * Find tapes requested by most customers.
     * @return List of tapes with the highest number of customer requests. Return an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (Tape tape : tapes) {
            requestCounts.put(tape, tape.getRequestCount());
        }

        int maxRequests = requestCounts.values().stream().max(Integer::compare).orElse(0);
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
            if (entry.getValue() == maxRequests) {
                mostRequestedTapes.add(entry.getKey());
            }
        }

        return mostRequestedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:13:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
