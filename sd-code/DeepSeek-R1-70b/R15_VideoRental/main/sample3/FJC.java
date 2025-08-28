import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with their rental information.
 */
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

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public List<Rental> getActiveRentals() { return activeRentals; }
    public void setActiveRentals(List<Rental> activeRentals) { this.activeRentals = activeRentals; }
}

/**
 * Represents a video tape with its barcode ID.
 */
class VideoTape {
    private String barcodeId;
    private String title;

public VideoTape() {
    }
    public VideoTape(String barcodeId, String title) {
        this.barcodeId = barcodeId;
        this.title = title;
    }

    // Getters and Setters
    public String getBarcodeId() { return barcodeId; }
    public void setBarcodeId(String barcodeId) { this.barcodeId = barcodeId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}

/**
 * Represents a rental transaction.
 */
class Rental {
    private Customer customer;
    private VideoTape videoTape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

public Rental() {
        this.returnDate = null;
    }
    public Rental(Customer customer, VideoTape videoTape, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.videoTape = videoTape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public VideoTape getVideoTape() { return videoTape; }
    public void setVideoTape(VideoTape videoTape) { this.videoTape = videoTape; }
    public LocalDate getRentalDate() { return rentalDate; }
    public void setRentalDate(LocalDate rentalDate) { this.rentalDate = rentalDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
}

/**
 * Manages the video rental system's operations and computations.
 */
 class RentalSystem {
    private List<Rental> allRentals;

    public RentalSystem() {
        this.allRentals = new ArrayList<>();
    }

    /**
     * Calculate the past-due amount for a rental.
     * @param rental The rental to check.
     * @return The past-due fee, rounded to two decimal places.
     */
    public double calculatePastDue(Rental rental) {
        LocalDate returnDate = rental.getReturnDate();
        LocalDate dueDate = rental.getDueDate();

        if (returnDate != null) {
            if (!returnDate.isAfter(dueDate)) {
                return 0.0;
            } else {
                long days = ChronoUnit.DAYS.between(dueDate, returnDate);
                return BigDecimal.valueOf(days * 0.5).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
            }
        } else {
            LocalDate currentDate = LocalDate.now();
            long days = ChronoUnit.DAYS.between(dueDate, currentDate);
            if (days < 0) {
                days = 0;
            }
            return BigDecimal.valueOf(days * 0.5).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
        }
    }

    /**
     * Check if a video tape is available for rent on the given date.
     * @param tape The video tape to check.
     * @param currentDate The date to check availability.
     * @return True if available, false otherwise.
     */
    public boolean checkTapeAvailability(VideoTape tape, LocalDate currentDate) {
        for (Rental rental : allRentals) {
            if (rental.getVideoTape().getBarcodeId().equals(tape.getBarcodeId()) && rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    /**
     * Add a new video tape rental for a customer if all conditions are met.
     * @param customer The customer renting the tape.
     * @param tape The video tape to rent.
     * @param rentalDate The start date of the rental.
     * @param dueDate The expected return date.
     * @return True if the rental is successfully added, false otherwise.
     */
    public boolean addVideoTapeRental(Customer customer, VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
        if (customer.getActiveRentals().size() >= 20) {
            return false;
        }

        double pastDueAmount = calculateCustomerPastDue(customer);
        if (pastDueAmount > 0) {
            return false;
        }

        if (!checkTapeAvailability(tape, LocalDate.now())) {
            return false;
        }

        Rental rental = new Rental(customer, tape, rentalDate, dueDate);
        customer.getActiveRentals().add(rental);
        allRentals.add(rental);
        return true;
    }

    /**
     * Calculate the total rental price for a customer, including base fees and overdue charges.
     * @param customer The customer whose rentals are to be calculated.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(Customer customer) {
        double totalPrice = 0.0;
        for (Rental rental : customer.getActiveRentals()) {
            LocalDate rentalDate = rental.getRentalDate();
            LocalDate returnDate = rental.getReturnDate();
            LocalDate effectiveReturn = returnDate != null ? returnDate : LocalDate.now();

            long rentalDays = ChronoUnit.DAYS.between(rentalDate, effectiveReturn);
            double baseFee = rentalDays * 1.0;

            double overdueFee = calculatePastDue(rental);
            totalPrice += baseFee + overdueFee;
        }
        return BigDecimal.valueOf(totalPrice).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

    /**
     * List the barcode IDs of all unreturned tapes for a customer.
     * @param customer The customer whose unreturned tapes are to be listed.
     * @return A list of barcode IDs; empty if no unreturned tapes.
     */
    public List<String> listUnreturnedTapes(Customer customer) {
        List<String> unreturned = new ArrayList<>();
        for (Rental rental : customer.getActiveRentals()) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getVideoTape().getBarcodeId());
            }
        }
        return unreturned;
    }

    private double calculateCustomerPastDue(Customer customer) {
        double total = 0.0;
        for (Rental rental : customer.getActiveRentals()) {
            total += calculatePastDue(rental);
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:13:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample3\src\FJC.java:102: 错误: 程序包ChronoUnit不存在
                long days = ChronoUnit.DAYS.between(dueDate, returnDate);
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample3\src\FJC.java:107: 错误: 程序包ChronoUnit不存在
            long days = ChronoUnit.DAYS.between(dueDate, currentDate);
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample3\src\FJC.java:170: 错误: 程序包ChronoUnit不存在
            long rentalDays = ChronoUnit.DAYS.between(rentalDate, effectiveReturn);
                                        ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample3\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
3 个错误
=== END COMPILE LOG ===*/
