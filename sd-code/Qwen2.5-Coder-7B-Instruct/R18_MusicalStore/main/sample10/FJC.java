import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;

/**
 * Represents a Tape in the store.
 */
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

/**
 * Represents a Customer in the store.
 */
class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name) {
        this.name = name;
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

/**
 * Represents a Rental in the store.
 */
class Rental {
    private Customer customer;
    private Tape tape;
    private LocalDate dueDate;

public Rental() {
    }
    public Rental(Customer customer, Tape tape, LocalDate dueDate) {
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
}

/**
 * Represents the Musical Store.
 */
class MusicalStore {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    public MusicalStore() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Calculate total revenue from all rentals for a store.
     * 
     * @return A double value representing total revenue rounded to 2 decimal
     *         places. Returns 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getTape().getRentalPrice())
                .sum();
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each
     * overdue rental.
     * Identifies customers who have unreturned tapes past their due date (format:
     * yyyy-MM-dd).
     * Considers only unreturned rentals. Uses strict before (not equals) comparison
     * for due dates.
     * Returns null (not an empty list) when no overdue rentals exist.
     * 
     * @return A list of overdue customers or null if no overdue rentals exist.
     */
    public List<Customer> findOverdueCustomers() {
        LocalDate today = LocalDate.now();
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (!rental.getCustomer().getRentals().contains(rental) || rental.getDueDate().isBefore(today)) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers.isEmpty() ? null : overdueCustomers;
    }

    /**
     * Determine the number of available tapes.
     * 
     * @return 0 when no tapes are available.
     */
    public int getAvailableTapeCount() {
        return (int) tapes.stream().filter(Tape::isAvailable).count();
    }

    /**
     * Calculate the average rental price for a store.
     * 
     * @return A double value representing the average price if there are rentals.
     *         Returns 0.0 when no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        BigDecimal sum = rentals.stream()
                .mapToBigDecimal(rental -> BigDecimal.valueOf(rental.getTape().getRentalPrice()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal average = sum.divide(BigDecimal.valueOf(rentals.size()), 2, RoundingMode.HALF_UP);
        return average.doubleValue();
    }

    /**
     * Find tapes requested by most customers.
     * Identifies tape(s) with the highest number of customer requests.
     * Return a list of tapes if there are requests. Return an empty list (not null)
     * when no requests exist.
     * 
     * @return A list of popular tapes or an empty list if no requests exist.
     */
    public List<Tape> findPopularTapes() {
        Map<Tape, Integer> tapeRequests = new HashMap<>();
        for (Customer customer : customers) {
            for (Rental rental : customer.getRentals()) {
                tapeRequests.put(rental.getTape(), tapeRequests.getOrDefault(rental.getTape(), 0) + 1);
            }
        }
        return tapeRequests.entrySet().stream()
                .sorted((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()))
                .map(Map.Entry::getKey)
                .toList();
    }

    // Getters and setters for store properties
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
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 01:02:41
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R18_MusicalStore_sample10\src\FJC.java:185: 错误: 找不到符号
 * .mapToBigDecimal(rental ->
 * BigDecimal.valueOf(rental.getTape().getRentalPrice()))
 * ^
 * 符号: 方法 mapToBigDecimal((rental)->[...]ce()))
 * 位置: 接口 Stream<Rental>
 * 1 个错误
 * === END COMPILE LOG ===
 */
