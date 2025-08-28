import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String idCard;
    private List<RentalTransaction> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String idCard) {
        this.idCard = idCard;
        this.rentals = new ArrayList<>();
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public List<RentalTransaction> getRentals() {
        return rentals;
    }

    public void setRentals(List<RentalTransaction> rentals) {
        this.rentals = rentals;
    }

    /**
     * Adds a rental transaction to the customer's list of rentals.
     * @param rental The rental transaction to add.
     */
    public void addRental(RentalTransaction rental) {
        this.rentals.add(rental);
    }

    /**
     * Removes a rental transaction from the customer's list of rentals.
     * @param rental The rental transaction to remove.
     */
    public void removeRental(RentalTransaction rental) {
        this.rentals.remove(rental);
    }

    /**
     * Calculates the total price for all active rentals.
     * @return The total price rounded to two decimal places.
     */
    public BigDecimal getTotalPrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (RentalTransaction rental : rentals) {
            if (rental.getReturnDate() == null) {
                totalPrice = totalPrice.add(rental.calculateBaseRentalFee());
                totalPrice = totalPrice.add(rental.calculatePastDueAmount(LocalDate.now()));
            }
        }
        return totalPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * Lists all unreturned tapes for the customer.
     * @return A list of unreturned tape IDs.
     */
    public List<String> listUnreturnedTapes() {
        List<String> unreturnedTapes = new ArrayList<>();
        for (RentalTransaction rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getVideoTape().getId());
            }
        }
        return unreturnedTapes;
    }

    /**
     * Checks if the customer has fewer than 20 rentals.
     * @return True if the customer has fewer than 20 rentals, otherwise false.
     */
    public boolean hasLessThanTwentyRentals() {
        return rentals.size() < 20;
    }

    /**
     * Checks if the customer has no past-due amount.
     * @return True if the customer has no past-due amount, otherwise false.
     */
    public boolean hasNoPastDueAmount() {
        for (RentalTransaction rental : rentals) {
            if (rental.getReturnDate() == null && rental.calculatePastDueAmount(LocalDate.now()).compareTo(BigDecimal.ZERO) > 0) {
                return false;
            }
        }
        return true;
    }
}

 class VideoTape {
    private String id;
    private String title;
    private LocalDate releaseDate;

public VideoTape() {
    }
    public VideoTape(String id, String title, LocalDate releaseDate) {
        this.id = id;
        this.title = title;
        this.releaseDate = releaseDate;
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

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    /**
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The current date.
     * @return True if the tape is available, otherwise false.
     */
    public boolean isAvailable(LocalDate currentDate) {
        // Assuming we have a list of active rentals for this tape
        // This is a placeholder for the actual logic
        return true; // Placeholder
    }
}

 class RentalTransaction {
    private VideoTape videoTape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private int rentalDays;

public RentalTransaction() {
    }
    public RentalTransaction(VideoTape videoTape, Customer customer, LocalDate rentalDate, int rentalDays) {
        this.videoTape = videoTape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = rentalDate.plusDays(rentalDays);
        this.rentalDays = rentalDays;
    }

    public VideoTape getVideoTape() {
        return videoTape;
    }

    public void setVideoTape(VideoTape videoTape) {
        this.videoTape = videoTape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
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
     * Calculates the past-due amount for the rental.
     * @param currentDate The current date.
     * @return The past-due amount rounded to two decimal places.
     */
    public BigDecimal calculatePastDueAmount(LocalDate currentDate) {
        if (returnDate != null && !returnDate.isAfter(dueDate)) {
            return BigDecimal.ZERO;
        }
        LocalDate effectiveReturnDate = returnDate != null ? returnDate : currentDate;
        long overdueDays = ChronoUnit.DAYS.between(dueDate, effectiveReturnDate);
        BigDecimal overdueFee = BigDecimal.valueOf(overdueDays * 0.5);
        return overdueFee.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * Marks the rental as returned with the given return date.
     * @param returnDate The return date.
     */
    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Calculates the base rental fee for the rental.
     * @return The base rental fee.
     */
    public BigDecimal calculateBaseRentalFee() {
        return BigDecimal.valueOf(rentalDays * 1.0).setScale(2, BigDecimal.ROUND_HALF_UP);
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample1\src\FJC.java:219: 错误: 程序包ChronoUnit不存在
        long overdueDays = ChronoUnit.DAYS.between(dueDate, effectiveReturnDate);
                                     ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample1\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
1 个错误
=== END COMPILE LOG ===*/
