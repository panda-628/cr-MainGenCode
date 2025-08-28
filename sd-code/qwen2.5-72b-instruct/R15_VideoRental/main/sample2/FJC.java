import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String id;
    private List<RentalTransaction> activeRentals;

public Customer() {
        this.activeRentals = new ArrayList<>();
    }
    public Customer(String id) {
        this.id = id;
        this.activeRentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<RentalTransaction> getActiveRentals() {
        return activeRentals;
    }

    public void addRental(RentalTransaction rental) {
        activeRentals.add(rental);
    }

    public void removeRental(RentalTransaction rental) {
        activeRentals.remove(rental);
    }

    /**
     * Calculate the total price for all active rentals.
     * @return The total price rounded to two decimal places.
     */
    public BigDecimal calculateTotalPrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (RentalTransaction rental : activeRentals) {
            totalPrice = totalPrice.add(rental.getTotalPrice());
        }
        return totalPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * List all unreturned tapes for the customer.
     * @return A list of unreturned tape IDs.
     */
    public List<String> listUnreturnedTapes() {
        List<String> unreturnedTapes = new ArrayList<>();
        for (RentalTransaction rental : activeRentals) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getVideoTape().getId());
            }
        }
        return unreturnedTapes;
    }
}

 class VideoTape {
    private String id;
    private String title;
    private List<RentalTransaction> rentalTransactions;

public VideoTape() {
        this.rentalTransactions = new ArrayList<>();
    }
    public VideoTape(String id, String title) {
        this.id = id;
        this.title = title;
        this.rentalTransactions = new ArrayList<>();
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

    public List<RentalTransaction> getRentalTransactions() {
        return rentalTransactions;
    }

    public void addRentalTransaction(RentalTransaction rental) {
        rentalTransactions.add(rental);
    }

    public void removeRentalTransaction(RentalTransaction rental) {
        rentalTransactions.remove(rental);
    }

    /**
     * Check if the tape is available for rental on the given date.
     * @param currentDate The current date.
     * @return True if the tape is available, otherwise false.
     */
    public boolean isAvailable(LocalDate currentDate) {
        for (RentalTransaction rental : rentalTransactions) {
            if (rental.getReturnDate() == null && rental.getDueDate().isAfter(currentDate)) {
                return false;
            }
        }
        return true;
    }
}

 class RentalTransaction {
    private Customer customer;
    private VideoTape videoTape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private int rentalDays;

public RentalTransaction() {
    }
    public RentalTransaction(Customer customer, VideoTape videoTape, LocalDate rentalDate, int rentalDays) {
        this.customer = customer;
        this.videoTape = videoTape;
        this.rentalDate = rentalDate;
        this.rentalDays = rentalDays;
        this.dueDate = rentalDate.plusDays(rentalDays);
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public VideoTape getVideoTape() {
        return videoTape;
    }

    public void setVideoTape(VideoTape videoTape) {
        this.videoTape = videoTape;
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

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    /**
     * Calculate the past-due amount for the rental.
     * @return The past-due amount rounded to two decimal places.
     */
    public BigDecimal calculatePastDueAmount() {
        if (returnDate == null) {
            returnDate = LocalDate.now();
        }
        if (returnDate.isBefore(dueDate) || returnDate.equals(dueDate)) {
            return BigDecimal.ZERO;
        }
        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        BigDecimal overdueFee = BigDecimal.valueOf(overdueDays * 0.5);
        return overdueFee.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * Mark the rental as returned with the given return date.
     * @param returnDate The return date.
     */
    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Get the base rental fee for the rental.
     * @return The base rental fee.
     */
    public BigDecimal getBaseRentalFee() {
        return BigDecimal.valueOf(rentalDays * 1.0);
    }

    /**
     * Get the total price for the rental.
     * @return The total price rounded to two decimal places.
     */
    public BigDecimal getTotalPrice() {
        BigDecimal baseRentalFee = getBaseRentalFee();
        BigDecimal pastDueAmount = calculatePastDueAmount();
        return baseRentalFee.add(pastDueAmount).setScale(2, BigDecimal.ROUND_HALF_UP);
    }
}

 class RentalStore {
    private List<VideoTape> inventory;

    public RentalStore() {
        this.inventory = new ArrayList<>();
    }

    public List<VideoTape> getInventory() {
        return inventory;
    }

    public void setInventory(List<VideoTape> inventory) {
        this.inventory = inventory;
    }

    /**
     * Add a video tape to the inventory.
     * @param tape The video tape to add.
     */
    public void addVideoTape(VideoTape tape) {
        inventory.add(tape);
    }

    /**
     * Remove a video tape from the inventory.
     * @param tape The video tape to remove.
     */
    public void removeVideoTape(VideoTape tape) {
        inventory.remove(tape);
    }

    /**
     * Add a rental transaction for the customer and video tape.
     * @param customer The customer.
     * @param tape The video tape.
     * @param rentalDate The rental date.
     * @param rentalDays The rental days.
     * @return True if the rental is processed, otherwise false.
     */
    public boolean addRental(Customer customer, VideoTape tape, LocalDate rentalDate, int rentalDays) {
        if (customer.getActiveRentals().size() >= 20) {
            return false;
        }
        if (!tape.isAvailable(rentalDate)) {
            return false;
        }
        RentalTransaction rental = new RentalTransaction(customer, tape, rentalDate, rentalDays);
        customer.addRental(rental);
        tape.addRentalTransaction(rental);
        return true;
    }

    /**
     * Mark the tape as returned and update the rental transaction.
     * @param customer The customer.
     * @param tape The video tape.
     * @param returnDate The return date.
     */
    public void returnTape(Customer customer, VideoTape tape, LocalDate returnDate) {
        for (RentalTransaction rental : customer.getActiveRentals()) {
            if (rental.getVideoTape().equals(tape)) {
                rental.markReturned(returnDate);
                customer.removeRental(rental);
                tape.removeRentalTransaction(rental);
                break;
            }
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample2\src\FJC.java:191: 错误: 程序包ChronoUnit不存在
        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                                     ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample2\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
1 个错误
=== END COMPILE LOG ===*/
