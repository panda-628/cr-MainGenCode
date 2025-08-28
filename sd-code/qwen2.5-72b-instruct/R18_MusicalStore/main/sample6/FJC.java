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
    private boolean isAvailable;
    private double rentalPrice;
    private int requestCount;

public Tape() {
        this.isAvailable = true;
        this.requestCount = 0;
    }
    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.isAvailable = true;
        this.rentalPrice = rentalPrice;
        this.requestCount = 0;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public int getRequestCount() {
        return requestCount;
    }

    public void incrementRequestCount() {
        this.requestCount++;
    }

    public void decrementRequestCount() {
        this.requestCount--;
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
    }
}

 class Store {
    private String name;
    private List<Tape> tapes;
    private List<Rental> rentals;
    private List<Customer> customers;

public Store() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.customers = new ArrayList<>();
    }
    public Store(String name) {
        this.name = name;
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
     * @return double value representing total revenue rounded to 2 decimal places. Return 0.00 if there are no rentals.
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
     * @return List<Customer> of customers with overdue rentals. Return null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers() {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (!rental.isReturned() && rental.getDueDate().before(new Date())) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Determine the number of available tapes.
     * @return int representing the number of available tapes. Return 0 if no tapes are available.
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
     * @return double value representing the average price if there are rentals. Return 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        double totalPrice = 0.0;
        int rentalCount = 0;
        for (Rental rental : rentals) {
            if (!rental.isReturned()) {
                totalPrice += rental.getTape().getRentalPrice();
                rentalCount++;
            }
        }
        return rentalCount == 0 ? 0.0 : Math.round((totalPrice / rentalCount) * 100.0) / 100.0;
    }

    /**
     * Find tapes requested by the most customers.
     * @return List<Tape> of tapes with the highest number of customer requests. Return an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestMap = new HashMap<>();
        for (Tape tape : tapes) {
            requestMap.put(tape, tape.getRequestCount());
        }
        int maxRequests = Collections.max(requestMap.values(), Integer::compare);
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestMap.entrySet()) {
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

    public void handleTapeRequest(Customer customer, Tape tape) {
        if (tape.isAvailable()) {
            tape.setAvailable(false);
            Date rentalDate = new Date();
            Date dueDate = new Date(rentalDate.getTime() + (10 * 24 * 60 * 60 * 1000)); // 10 days from now
            Rental rental = new Rental(customer, tape, rentalDate, dueDate);
            store.addRental(rental);
            customer.addRental(rental);
            tape.incrementRequestCount();
        }
    }

    public void recordReturn(Customer customer, Tape tape) {
        for (Rental rental : customer.getRentals()) {
            if (rental.getTape().equals(tape)) {
                rental.setReturned(true);
                tape.setAvailable(true);
                tape.decrementRequestCount();
                break;
            }
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:17:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
