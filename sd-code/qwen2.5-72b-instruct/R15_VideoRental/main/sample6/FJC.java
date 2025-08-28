import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String id;
    private String accountNumber;
    private List<Rental> activeRentals;

public Customer() {
        this.activeRentals = new ArrayList<>();
    }
    public Customer(String id, String accountNumber) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.activeRentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public List<Rental> getActiveRentals() {
        return activeRentals;
    }

    public void addRental(Rental rental) {
        this.activeRentals.add(rental);
    }

    public void removeRental(Rental rental) {
        this.activeRentals.remove(rental);
    }

    /**
     * Calculate the total price for the customer's rental transaction.
     * @param currentDate The current date.
     * @return The total price rounded to two decimal places.
     */
    public BigDecimal calculateTotalPrice(LocalDate currentDate) {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Rental rental : activeRentals) {
            totalPrice = totalPrice.add(rental.getTotalPrice(currentDate));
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
        this.isAvailable = available;
    }

    /**
     * Check if the tape is available for rental.
     * @param currentDate The current date.
     * @return True if the tape is available, otherwise false.
     */
    public boolean isAvailable(LocalDate currentDate) {
        // This method should be implemented in the RentalService to check active rentals
        return isAvailable;
    }

    /**
     * Mark the tape as returned with the given return date.
     * @param returnDate The return date.
     */
    public void markAsReturned(LocalDate returnDate) {
        // This method should be implemented in the RentalService to update the rental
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
        this.returnDate = null;
        this.overdueFee = BigDecimal.ZERO;
    }
    public Rental(Customer customer, VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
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
            return new BigDecimal(overdueDays * 0.5).setScale(2, BigDecimal.ROUND_HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    /**
     * Calculate the total price for the rental.
     * @param currentDate The current date.
     * @return The total price rounded to two decimal places.
     */
    public BigDecimal getTotalPrice(LocalDate currentDate) {
        long rentalDays = ChronoUnit.DAYS.between(rentalDate, dueDate);
        BigDecimal baseRentalFee = new BigDecimal(rentalDays * 1.0);
        BigDecimal overdueFee = calculatePastDueAmount(currentDate);
        return baseRentalFee.add(overdueFee).setScale(2, BigDecimal.ROUND_HALF_UP);
    }
}

 class RentalService {
    private List<Customer> customers;
    private List<VideoTape> videoTapes;

    public RentalService() {
        this.customers = new ArrayList<>();
        this.videoTapes = new ArrayList<>();
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<VideoTape> getVideoTapes() {
        return videoTapes;
    }

    public void setVideoTapes(List<VideoTape> videoTapes) {
        this.videoTapes = videoTapes;
    }

    /**
     * Add a new rental transaction.
     * @param customer The customer.
     * @param tape The video tape.
     * @param rentalDate The rental date.
     * @param dueDate The due date.
     * @return True if the rental is added successfully, otherwise false.
     */
    public boolean addRental(Customer customer, VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
        if (customer.getActiveRentals().size() >= 20 || !checkTapeAvailability(tape, rentalDate)) {
            return false;
        }
        Rental rental = new Rental(customer, tape, rentalDate, dueDate);
        customer.addRental(rental);
        tape.setAvailable(false);
        return true;
    }

    /**
     * Check if the tape is available for rental.
     * @param tape The video tape.
     * @param currentDate The current date.
     * @return True if the tape is available, otherwise false.
     */
    public boolean checkTapeAvailability(VideoTape tape, LocalDate currentDate) {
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
     * Calculate the past-due amount for a rental.
     * @param rental The rental.
     * @param currentDate The current date.
     * @return The past-due amount rounded to two decimal places.
     */
    public BigDecimal calculatePastDueAmount(Rental rental, LocalDate currentDate) {
        return rental.calculatePastDueAmount(currentDate);
    }

    /**
     * Calculate the total price for a customer's rental transaction.
     * @param customer The customer.
     * @param currentDate The current date.
     * @return The total price rounded to two decimal places.
     */
    public BigDecimal calculateTotalPrice(Customer customer, LocalDate currentDate) {
        return customer.calculateTotalPrice(currentDate);
    }

    /**
     * List all unreturned tapes for a customer.
     * @param customer The customer.
     * @return A list of unreturned tape IDs.
     */
    public List<String> listUnreturnedTapes(Customer customer) {
        return customer.listUnreturnedTapes();
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:45:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample6\src\FJC.java:202: 错误: 程序包ChronoUnit不存在
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample6\src\FJC.java:214: 错误: 程序包ChronoUnit不存在
        long rentalDays = ChronoUnit.DAYS.between(rentalDate, dueDate);
                                    ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample6\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
2 个错误
=== END COMPILE LOG ===*/
