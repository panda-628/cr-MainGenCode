import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String id;
    private String name;
    private List<Rental> activeRentals;

public Customer() {
        this.activeRentals = new ArrayList<>();
    }
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.activeRentals = new ArrayList<>();
    }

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

    public List<Rental> getActiveRentals() {
        return activeRentals;
    }

    public void addRental(Rental rental) {
        activeRentals.add(rental);
    }

    public void removeRental(Rental rental) {
        activeRentals.remove(rental);
    }

    /**
     * Calculate the total price for the customer's rental transactions.
     * @return The total price rounded to two decimal places.
     */
    public BigDecimal calculateTotalPrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Rental rental : activeRentals) {
            totalPrice = totalPrice.add(rental.calculatePastDueAmount(LocalDate.now()));
        }
        return totalPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * List all unreturned tapes for the customer.
     * @return A list of unreturned tape IDs.
     */
    public List<String> listUnreturnedTapes() {
        List<String> unreturnedTapes = new ArrayList<>();
        for (Rental rental : activeRentals) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getTape().getId());
            }
        }
        return unreturnedTapes;
    }
}

 class VideoTape {
    private String id;
    private String title;
    private boolean isAvailable;

public VideoTape() {
        this.isAvailable = true;
    }
    public VideoTape(String id, String title) {
        this.id = id;
        this.title = title;
        this.isAvailable = true;
    }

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

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    /**
     * Check if the tape is available for rental on the given date.
     * @param currentDate The current date.
     * @return True if the tape is available, otherwise false.
     */
    public boolean isAvailable(LocalDate currentDate) {
        // Assuming isAvailable is managed by the RentalService
        return isAvailable;
    }
}

 class Rental {
    private Customer customer;
    private VideoTape tape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private BigDecimal overdueFee;

public Rental() {
        this.overdueFee = BigDecimal.ZERO;
    }
    public Rental(Customer customer, VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.overdueFee = BigDecimal.ZERO;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public VideoTape getTape() {
        return tape;
    }

    public void setTape(VideoTape tape) {
        this.tape = tape;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public BigDecimal getOverdueFee() {
        return overdueFee;
    }

    public void setOverdueFee(BigDecimal overdueFee) {
        this.overdueFee = overdueFee;
    }

    /**
     * Calculate the past-due amount for the rental.
     * @param currentDate The current date.
     * @return The past-due amount rounded to two decimal places.
     */
    public BigDecimal calculatePastDueAmount(LocalDate currentDate) {
        if (returnDate == null) {
            returnDate = currentDate;
        }
        if (returnDate.isAfter(dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
            return BigDecimal.valueOf(overdueDays * 0.5).setScale(2, BigDecimal.ROUND_HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    /**
     * Mark the rental as returned with the given return date.
     * @param returnDate The return date.
     */
    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.overdueFee = calculatePastDueAmount(returnDate);
    }
}

 class RentalService {
    private List<Customer> customers;
    private List<VideoTape> tapes;

    public RentalService() {
        this.customers = new ArrayList<>();
        this.tapes = new ArrayList<>();
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<VideoTape> getTapes() {
        return tapes;
    }

    public void setTapes(List<VideoTape> tapes) {
        this.tapes = tapes;
    }

    /**
     * Add a new rental for the customer.
     * @param customer The customer.
     * @param tape The video tape.
     * @param rentalDate The rental date.
     * @param dueDate The due date.
     * @return True if the rental is processed, otherwise false.
     */
    public boolean addRental(Customer customer, VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
        if (customer.getActiveRentals().size() >= 20) {
            return false;
        }
        if (!tape.isAvailable()) {
            return false;
        }
        if (customer.calculateTotalPrice().compareTo(BigDecimal.ZERO) > 0) {
            return false;
        }
        Rental rental = new Rental(customer, tape, rentalDate, dueDate);
        customer.addRental(rental);
        tape.setAvailable(false);
        return true;
    }

    /**
     * Check if the tape is available for rental on the given date.
     * @param tape The video tape.
     * @param currentDate The current date.
     * @return True if the tape is available, otherwise false.
     */
    public boolean checkAvailability(VideoTape tape, LocalDate currentDate) {
        for (Customer customer : customers) {
            for (Rental rental : customer.getActiveRentals()) {
                if (rental.getTape().equals(tape) && rental.getReturnDate() == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Calculate the total price for the customer's rental transactions.
     * @param customer The customer.
     * @return The total price rounded to two decimal places.
     */
    public BigDecimal calculateTotalPrice(Customer customer) {
        return customer.calculateTotalPrice();
    }

    /**
     * List all unreturned tapes for the customer.
     * @param customer The customer.
     * @return A list of unreturned tape IDs.
     */
    public List<String> listUnreturnedTapes(Customer customer) {
        return customer.listUnreturnedTapes();
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample5\src\FJC.java:192: 错误: 程序包ChronoUnit不存在
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                                         ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample5\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
1 个错误
=== END COMPILE LOG ===*/
