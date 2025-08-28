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

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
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

public Tape() {
        this.isAvailable = true;
    }
    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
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
    private List<Customer> customers;
    private List<Rental> rentals;

public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }
    public Store(String name) {
        this.name = name;
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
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

    public void addTape(Tape tape) {
        this.tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        this.tapes.remove(tape);
    }

    public void addCustomer(Customer customer) {
        this.customers.add(customer);
    }

    public void removeCustomer(Customer customer) {
        this.customers.remove(customer);
    }

    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        this.rentals.remove(rental);
    }

    /**
     * Calculate total revenue from all rentals for the store.
     * @return Double value representing total revenue rounded to 2 decimal places. Return 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (rental.isReturned()) {
                totalRevenue += rental.getTape().getRentalPrice();
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return List of customers with overdue rentals. Return null if no overdue rentals exist.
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
     * Calculate the average rental price for the store.
     * @return Double value representing the average price if there are rentals. Return 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrice = 0.0;
        for (Rental rental : rentals) {
            totalPrice += rental.getTape().getRentalPrice();
        }
        return Math.round((totalPrice / rentals.size()) * 100.0) / 100.0;
    }

    /**
     * Find tapes requested by the most customers.
     * @return List of tapes with the highest number of customer requests. Return an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> tapeRequests = new HashMap<>();
        for (Rental rental : rentals) {
            tapeRequests.put(rental.getTape(), tapeRequests.getOrDefault(rental.getTape(), 0) + 1);
        }

        int maxRequests = tapeRequests.values().stream().max(Integer::compare).orElse(0);
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : tapeRequests.entrySet()) {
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

    public void checkAvailability(Tape tape) {
        System.out.println("Tape " + tape.getTitle() + " is " + (tape.isAvailable() ? "available" : "not available"));
    }

    public void searchForTape(String title) {
        for (Tape tape : store.getTapes()) {
            if (tape.getTitle().equals(title)) {
                System.out.println("Found tape: " + tape.getTitle());
                return;
            }
        }
        System.out.println("Tape not found");
    }

    public void searchForRentalPrice(Tape tape) {
        System.out.println("Rental price for " + tape.getTitle() + " is " + tape.getRentalPrice());
    }

    public void recordRental(Customer customer, Tape tape, Date rentalDate, Date dueDate) {
        Rental rental = new Rental(customer, tape, rentalDate, dueDate);
        store.addRental(rental);
        tape.setAvailable(false);
    }

    public void askForAddress(Customer customer) {
        System.out.println("Please provide your address: " + customer.getAddress());
    }
}

 class MainOffice {
    private List<Store> stores;

    public MainOffice() {
        this.stores = new ArrayList<>();
    }

    public void addStore(Store store) {
        this.stores.add(store);
    }

    public void sendNewTapes(Store store, List<Tape> tapes) {
        for (Tape tape : tapes) {
            store.addTape(tape);
        }
    }

    public void sendOverdueNotices(Store store) {
        List<Customer> overdueCustomers = store.findOverdueCustomers();
        if (overdueCustomers != null) {
            for (Customer customer : overdueCustomers) {
                System.out.println("Overdue notice sent to " + customer.getName());
            }
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:10:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
