import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a customer in the musical store.
 */
 class Customer {
    private String id;
    private String name;
    private String address;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
    }

    // Getter and Setter methods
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

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Adds a rental to the customer's list of rentals.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Removes a rental from the customer's list of rentals.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    /**
     * Checks if a rental is overdue.
     * @param rental The rental to check.
     * @return true if the rental is overdue, false otherwise.
     */
    public boolean isOverdue(Rental rental) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date dueDate = rental.getRentalDate();
        return dateFormat.format(new Date()).compareTo(dateFormat.format(dueDate)) > 0;
    }

    /**
     * Retrieves a rental by its date.
     * @param date The date of the rental.
     * @return The rental if found, null otherwise.
     */
    public Rental getRentalByDate(String date) {
        return rentals.stream()
                .filter(rental -> rental.getRentalDate().equals(date))
                .findFirst()
                .orElse(null);
    }
}

/**
 * Represents a rental of a tape by a customer.
 */
 class Rental {
    private String id;
    private Customer customer;
    private Tape tape;
    private Date rentalDate;
    private Date returnDate;
    private double price;

public Rental() {
    }
    public Rental(String id, Customer customer, Tape tape, Date rentalDate, Date returnDate, double price) {
        this.id = id;
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.price = price;
    }

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Calculates the total price of the rental.
     * @return The total price of the rental.
     */
    public double getTotalPrice() {
        return price;
    }

    /**
     * Checks if the rental is overdue.
     * @return true if the rental is overdue, false otherwise.
     */
    public boolean isOverdue() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date dueDate = rentalDate;
        return dateFormat.format(new Date()).compareTo(dateFormat.format(dueDate)) > 0;
    }
}

/**
 * Represents a tape in the musical store.
 */
 class Tape {
    private String id;
    private String title;
    private String genre;
    private double rentalPrice;
    private int stock;

    public Tape(String id, String title, String genre, double rentalPrice, int stock) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.rentalPrice = rentalPrice;
        this.stock = stock;
    }

    // Getter and Setter methods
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

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    /**
     * Rents a tape, reducing its stock.
     */
    public void rent() {
        if (stock > 0) {
            stock--;
        }
    }

    /**
     * Returns a tape, increasing its stock.
     */
    public void returnTape() {
        stock++;
    }

    /**
     * Checks if the tape is available to rent.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable() {
        return stock > 0;
    }

    /**
     * Retrieves the rental price of the tape.
     * @return The rental price of the tape.
     */
    public double getRentalPrice() {
        return rentalPrice;
    }
}

/**
 * Represents the musical store.
 */
 class Store {
    private List<Customer> customers;
    private List<Tape> tapes;
    private List<Rental> rentals;

    public Store() {
        this.customers = new ArrayList<>();
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    // Getter and Setter methods
    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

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

    /**
     * Adds a customer to the store.
     * @param customer The customer to add.
     */
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Removes a customer from the store.
     * @param customer The customer to remove.
     */
    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    /**
     * Adds a tape to the store.
     * @param tape The tape to add.
     */
    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Removes a tape from the store.
     * @param tape The tape to remove.
     */
    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    /**
     * Calculates the total revenue from all rentals.
     * @return The total revenue from all rentals.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(Rental::getTotalPrice)
                .sum();
    }

    /**
     * Finds customers with overdue tapes and creates an overdue notification for each overdue rental.
     * @return A list of overdue rentals.
     */
    public List<Rental> findOverdueCustomers() {
        return rentals.stream()
                .filter(Rental::isOverdue)
                .collect(Collectors.toList());
    }

    /**
     * Determines the number of available tapes.
     * @return The number of available tapes.
     */
    public int getAvailableTapesCount() {
        return tapes.stream()
                .filter(Tape::isAvailable)
                .collect(Collectors.toList()).size();
    }

    /**
     * Calculates the average rental price for the store.
     * @return The average rental price.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = rentals.stream()
                .mapToDouble(Rental::getTotalPrice)
                .sum();
        return total / rentals.size();
    }

    /**
     * Finds tapes requested by most customers.
     * @return A list of tapes with the highest number of requests.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requests = new HashMap<>();
        for (Customer customer : customers) {
            for (Rental rental : customer.getRentals()) {
                requests.put(rental.getTape(), requests.getOrDefault(rental.getTape(), 0) + 1);
            }
        }
        return requests.entrySet().stream()
                .sorted(Map.Entry.<Tape, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:02:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample4\src\FJC.java:270: 错误: 已在类 Tape中定义了方法 getRentalPrice()
    public double getRentalPrice() {
                  ^
1 个错误
=== END COMPILE LOG ===*/
