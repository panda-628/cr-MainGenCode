import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Represents a musical tape.
 */
 class Tape {
    private int id;
    private String title;
    private double price;
    private boolean available;
    private List<Rental> rentals;

    public Tape(int id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.available = true;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    // Methods
    public void borrowTape() {
        if (isAvailable()) {
            available = false;
        }
    }

    public void returnTape() {
        available = true;
    }
}

/**
 * Represents a customer.
 */
 class Customer {
    private int id;
    private String name;
    private String address;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    // Methods
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }
}

/**
 * Represents a rental transaction.
 */
 class Rental {
    private int id;
    private Customer customer;
    private Tape tape;
    private Date rentalDate;
    private Date dueDate;

public Rental() {
    }
    public Rental(int id, Customer customer, Tape tape, Date rentalDate, Date dueDate) {
        this.id = id;
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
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
}

/**
 * Represents the musical store.
 */
 class Store {
    private List<Tape> tapes;
    private List<Rental> rentals;
    private List<Customer> customers;

    public Store() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    // Getters and Setters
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

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    // Methods
    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    /**
     * Calculate total revenue from all rentals for a store.
     * @return A double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            Date currentDate = new Date();
            if (currentDate.after(rental.getDueDate())) {
                totalRevenue += rental.getTape().getPrice();
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return A list of overdue rentals.
     */
    public List<Rental> findOverdueRentals() {
        List<Rental> overdueRentals = new ArrayList<>();
        for (Rental rental : rentals) {
            Date currentDate = new Date();
            if (currentDate.after(rental.getDueDate())) {
                overdueRentals.add(rental);
            }
        }
        return overdueRentals;
    }

    /**
     * Determine the number of available tapes.
     * @return The number of available tapes.
     */
    public int getNumberOfAvailableTapes() {
        int availableTapes = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                availableTapes++;
            }
        }
        return availableTapes;
    }

    /**
     * Calculate the average rental price for a store.
     * @return A double value representing the average price if there are rentals.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalRevenue = calculateTotalRevenue();
        return totalRevenue / rentals.size();
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes if there are requests.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> tapeRequestCount = new HashMap<>();
        for (Rental rental : rentals) {
            tapeRequestCount.put(rental.getTape(), tapeRequestCount.getOrDefault(rental.getTape(), 0) + 1);
        }
        return tapeRequestCount.entrySet().stream()
                .sorted(Map.Entry.<Tape, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:02:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample3\src\FJC.java:326: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Store
1 个错误
=== END COMPILE LOG ===*/
