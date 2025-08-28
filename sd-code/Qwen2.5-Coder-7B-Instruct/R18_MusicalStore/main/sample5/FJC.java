import java.text.DecimalFormat;
import java.util.*;
import java.time.LocalDate;

/**
 * Represents a musical tape.
 */
 class Tape {
    private String title;
    private String artist;
    private double rentalPrice;
    private LocalDate dueDate;
    private boolean isRented;
    private Customer rentedBy;

    /**
     * Constructor to initialize a Tape object.
     * @param title The title of the tape.
     * @param artist The artist of the tape.
     * @param rentalPrice The rental price of the tape.
     */
public Tape() {
        this.isRented = false;
        this.dueDate = null;
        this.rentedBy = null;
    }
    public Tape(String title, String artist, double rentalPrice) {
        this.title = title;
        this.artist = artist;
        this.rentalPrice = rentalPrice;
        this.isRented = false;
        this.dueDate = null;
        this.rentedBy = null;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean rented) {
        isRented = rented;
    }

    public Customer getRentedBy() {
        return rentedBy;
    }

    public void setRentedBy(Customer rentedBy) {
        this.rentedBy = rentedBy;
    }

    @Override
    public String toString() {
        return title + " by " + artist;
    }
}

/**
 * Represents a customer.
 */
 class Customer {
    private String name;
    private String address;
    private List<Tape> rentedTapes;

    /**
     * Constructor to initialize a Customer object.
     * @param name The name of the customer.
     */
public Customer() {
        this.address = null;
        this.rentedTapes = new ArrayList<>();
    }
    public Customer(String name) {
        this.name = name;
        this.address = null;
        this.rentedTapes = new ArrayList<>();
    }

    // Getters and Setters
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

    public List<Tape> getRentedTapes() {
        return rentedTapes;
    }

    public void setRentedTapes(List<Tape> rentedTapes) {
        this.rentedTapes = rentedTapes;
    }

    @Override
    public String toString() {
        return name;
    }
}

/**
 * Represents the main class of the musical store.
 */
 class MusicStore {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Tape> rentedTapes;

    /**
     * Constructor to initialize a MusicStore object.
     */
    public MusicStore() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentedTapes = new ArrayList<>();
    }

    // Getters and Setters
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

    public List<Tape> getRentedTapes() {
        return rentedTapes;
    }

    public void setRentedTapes(List<Tape> rentedTapes) {
        this.rentedTapes = rentedTapes;
    }

    /**
     * Calculate total revenue from all rentals for a store.
     * @return A double value representing total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Tape tape : rentedTapes) {
            totalRevenue += tape.getRentalPrice();
        }
        DecimalFormat df = new DecimalFormat("0.00");
        return Double.parseDouble(df.format(totalRevenue));
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each overdue rental.
     * @return A list of overdue rentals. Returns null (not an empty list) when no overdue rentals exist.
     */
    public List<Tape> findOverdueRentals() {
        List<Tape> overdueTapes = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Tape tape : rentedTapes) {
            if (tape.getDueDate().isBefore(today)) {
                overdueTapes.add(tape);
            }
        }
        return overdueTapes;
    }

    /**
     * Determine the number of available tapes.
     * @return An integer representing the number of available tapes. Returns 0 when no tapes are available.
     */
    public int getAvailableTapeCount() {
        int availableCount = 0;
        for (Tape tape : tapes) {
            if (!tape.isRented()) {
                availableCount++;
            }
        }
        return availableCount;
    }

    /**
     * Calculate the average rental price for a store.
     * @return A double value representing the average price if there are rentals. Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        double totalRevenue = calculateTotalRevenue();
        int rentalCount = rentedTapes.size();
        return rentalCount > 0 ? totalRevenue / rentalCount : 0.0;
    }

    /**
     * Find tapes requested by most customers.
     * @return A list of tapes if there are requests. Returns an empty list (not null) when no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (Tape tape : rentedTapes) {
            requestCount.put(tape, requestCount.getOrDefault(tape, 0) + 1);
        }
        List<Map.Entry<Tape, Integer>> sortedEntries = new ArrayList<>(requestCount.entrySet());
        sortedEntries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        if (sortedEntries.isEmpty()) {
            return Collections.emptyList();
        }
        int maxRequests = sortedEntries.get(0).getValue();
        return sortedEntries.stream()
                .filter(entry -> entry.getValue() == maxRequests)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:02:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample5\src\FJC.java:247: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 MusicStore
1 个错误
=== END COMPILE LOG ===*/
