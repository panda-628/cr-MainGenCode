import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a musical tape.
 */
 class Tape {
    private String title;
    private double price;
    private boolean isRented;

    /**
     * Constructor for Tape.
     * @param title The title of the tape.
     * @param price The rental price of the tape.
     */
    public Tape(String title, double price) {
        this.title = title;
        this.price = price;
        this.isRented = false;
    }

    /**
     * Returns the title of the tape.
     * @return The title of the tape.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the rental price of the tape.
     * @return The rental price of the tape.
     */
    public double getRentalPrice() {
        return price;
    }

    /**
     * Checks if the tape is available for rental.
     * @return True if the tape is available, false otherwise.
     */
    public boolean isAvailable() {
        return !isRented;
    }

    /**
     * Marks the tape as rented.
     */
    public void rent() {
        isRented = true;
    }

    /**
     * Marks the tape as available.
     */
    public void returnTape() {
        isRented = false;
    }
}

/**
 * Represents a customer.
 */
 class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

    /**
     * Constructor for Customer.
     * @param name The name of the customer.
     * @param address The address of the customer.
     */
public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
    }

    /**
     * Returns the name of the customer.
     * @return The name of the customer.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the address of the customer.
     * @return The address of the customer.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Adds a rental to the customer.
     * @param rental The rental to be added.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Removes a rental from the customer.
     * @param rental The rental to be removed.
     */
    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    /**
     * Checks if the customer has any overdue rentals.
     * @return The list of overdue rentals.
     */
    public List<Rental> getOverdueRentals() {
        List<Rental> overdueRentals = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.isOverdue()) {
                overdueRentals.add(rental);
            }
        }
        return overdueRentals;
    }
}

/**
 * Represents a rental agreement.
 */
 class Rental {
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;

    /**
     * Constructor for Rental.
     * @param tape The tape being rented.
     * @param customer The customer renting the tape.
     * @param rentalDate The rental date.
     * @param dueDate The due date.
     */
public Rental() {
    }
    public Rental(Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
    }

    /**
     * Checks if the rental is overdue.
     * @return True if the rental is overdue, false otherwise.
     */
    public boolean isOverdue() {
        return LocalDate.now().isAfter(dueDate);
    }

    /**
     * Returns the rental date.
     * @return The rental date.
     */
    public LocalDate getRentalDate() {
        return rentalDate;
    }

    /**
     * Returns the due date.
     * @return The due date.
     */
    public LocalDate getDueDate() {
        return dueDate;
    }
}

/**
 * Represents the musical store.
 */
 class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    /**
     * Constructor for Store.
     */
    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a new tape to the store.
     * @param tape The tape to be added.
     */
    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Removes a tape from the store.
     * @param tape The tape to be removed.
     */
    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    /**
     * Adds a new customer to the store.
     * @param customer The customer to be added.
     */
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Removes a customer from the store.
     * @param customer The customer to be removed.
     */
    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    /**
     * Records a rental in the store.
     * @param rental The rental to be recorded.
     */
    public void recordRental(Rental rental) {
        rentals.add(rental);
        rental.tape.rent();
    }

    /**
     * Calculates the total revenue from all rentals.
     * @return The total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = rentals.stream()
                .mapToDouble(rental -> rental.tape.getRentalPrice())
                .sum();
        return BigDecimal.valueOf(totalRevenue).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * Finds customers with overdue tapes.
     * @return The list of customers with overdue tapes.
     */
    public List<Customer> findOverdueCustomers() {
        Map<Customer, List<Rental>> customerRentals = new HashMap<>();
        for (Rental rental : rentals) {
            if (rental.isOverdue()) {
                customerRentals.computeIfAbsent(rental.customer, k -> new ArrayList<>()).add(rental);
            }
        }
        return new ArrayList<>(customerRentals.keySet());
    }

    /**
     * Determines the number of available tapes.
     * @return The number of available tapes.
     */
    public int getAvailableTapes() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculates the average rental price.
     * @return The average rental price or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalRevenue = rentals.stream()
                .mapToDouble(rental -> rental.tape.getRentalPrice())
                .sum();
        return totalRevenue / rentals.size();
    }

    /**
     * Finds tapes requested by most customers.
     * @return The list of tapes requested by most customers.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> tapeRequests = new HashMap<>();
        for (Rental rental : rentals) {
            tapeRequests.put(rental.tape, tapeRequests.getOrDefault(rental.tape, 0) + 1);
        }
        List<Tape> mostRequestedTapes = new ArrayList<>();
        int maxRequests = tapeRequests.values().stream().max(Integer::compare).orElse(0);
        for (Map.Entry<Tape, Integer> entry : tapeRequests.entrySet()) {
            if (entry.getValue() == maxRequests) {
                mostRequestedTapes.add(entry.getKey());
            }
        }
        return mostRequestedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:02:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample8\src\FJC.java:236: 错误: tape 在 Rental 中是 private 访问控制
        rental.tape.rent();
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample8\src\FJC.java:245: 错误: tape 在 Rental 中是 private 访问控制
                .mapToDouble(rental -> rental.tape.getRentalPrice())
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample8\src\FJC.java:258: 错误: customer 在 Rental 中是 private 访问控制
                customerRentals.computeIfAbsent(rental.customer, k -> new ArrayList<>()).add(rental);
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample8\src\FJC.java:281: 错误: tape 在 Rental 中是 private 访问控制
                .mapToDouble(rental -> rental.tape.getRentalPrice())
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample8\src\FJC.java:293: 错误: tape 在 Rental 中是 private 访问控制
            tapeRequests.put(rental.tape, tapeRequests.getOrDefault(rental.tape, 0) + 1);
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample8\src\FJC.java:293: 错误: tape 在 Rental 中是 private 访问控制
            tapeRequests.put(rental.tape, tapeRequests.getOrDefault(rental.tape, 0) + 1);
                                                                          ^
6 个错误
=== END COMPILE LOG ===*/
