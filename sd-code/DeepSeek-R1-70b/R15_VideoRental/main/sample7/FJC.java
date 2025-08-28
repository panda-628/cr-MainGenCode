import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Represents a customer who can rent video tapes.
 */
class Customer {
    private String id;
    private String accountNumber;
    private String idCardBarcode;
    private List<RentalTransaction> activeRentals;
    private BigDecimal pastDueAmount;

public Customer() {
        this.activeRentals = new ArrayList<>();
        this.pastDueAmount = BigDecimal.ZERO;
    }
    public Customer(String id, String accountNumber, String idCardBarcode) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.idCardBarcode = idCardBarcode;
        this.activeRentals = new ArrayList<>();
        this.pastDueAmount = BigDecimal.ZERO;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getIdCardBarcode() { return idCardBarcode; }
    public void setIdCardBarcode(String idCardBarcode) { this.idCardBarcode = idCardBarcode; }

    public List<RentalTransaction> getActiveRentals() { return activeRentals; }
    public void setActiveRentals(List<RentalTransaction> activeRentals) { this.activeRentals = activeRentals; }

    public BigDecimal getPastDueAmount() { return pastDueAmount; }
    public void setPastDueAmount(BigDecimal pastDueAmount) { this.pastDueAmount = pastDueAmount; }
}

/**
 * Represents a video tape available for rental.
 */
class VideoTape {
    private String id;
    private String barcode;
    private String title;
    private BigDecimal dailyPrice;
    private boolean isAvailable;

public VideoTape() {
        this.isAvailable = true;
    }
    public VideoTape(String id, String barcode, String title, BigDecimal dailyPrice) {
        this.id = id;
        this.barcode = barcode;
        this.title = title;
        this.dailyPrice = dailyPrice;
        this.isAvailable = true;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public BigDecimal getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(BigDecimal dailyPrice) { this.dailyPrice = dailyPrice; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }
}

/**
 * Represents a rental transaction for a video tape.
 */
class RentalTransaction {
    private String id;
    private Customer customer;
    private VideoTape videoTape;
    private LocalDate rentDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private BigDecimal overdueFee;

    public RentalTransaction() {
        this.id = UUID.randomUUID().toString();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public VideoTape getVideoTape() { return videoTape; }
    public void setVideoTape(VideoTape videoTape) { this.videoTape = videoTape; }

    public LocalDate getRentDate() { return rentDate; }
    public void setRentDate(LocalDate rentDate) { this.rentDate = rentDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public BigDecimal getOverdueFee() { return overdueFee; }
    public void setOverdueFee(BigDecimal overdueFee) { this.overdueFee = overdueFee; }

    /**
     * Calculates the past-due amount for this rental transaction.
     * @return The past-due fee, rounded to two decimal places.
     */
    public BigDecimal calculatePastDueAmount() {
        if (this.returnDate == null) {
            LocalDate current = LocalDate.now();
            if (current.isBefore(this.dueDate) || current.equals(this.dueDate)) {
                return BigDecimal.ZERO;
            } else {
                long days = java.time.temporal.ChronoUnit.DAYS.between(this.dueDate, current);
                return BigDecimal.valueOf(days * 0.5).setScale(2, java.math.RoundingMode.HALF_UP);
            }
        } else {
            if (this.returnDate.isBefore(this.dueDate) || this.returnDate.equals(this.dueDate)) {
                return BigDecimal.ZERO;
            } else {
                long days = java.time.temporal.ChronoUnit.DAYS.between(this.dueDate, this.returnDate);
                return BigDecimal.valueOf(days * 0.5).setScale(2, java.math.RoundingMode.HALF_UP);
            }
        }
    }
}

/**
 * Manages the rental store's operations, including customer and video tape management.
 */
class RentalStore {
    private List<Customer> customers;
    private List<VideoTape> videoTapes;

    public RentalStore() {
        this.customers = new ArrayList<>();
        this.videoTapes = new ArrayList<>();
    }

    // Getters and Setters
    public List<Customer> getCustomers() { return customers; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }

    public List<VideoTape> getVideoTapes() { return videoTapes; }
    public void setVideoTapes(List<VideoTape> videoTapes) { this.videoTapes = videoTapes; }

    /**
     * Checks if a video tape is available for rental.
     * @param tape The video tape to check.
     * @return true if the tape is available; false otherwise.
     */
    public boolean isTapeAvailable(VideoTape tape) {
        for (Customer customer : this.customers) {
            for (RentalTransaction rental : customer.getActiveRentals()) {
                if (rental.getVideoTape().equals(tape) && rental.getReturnDate() == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Adds a video tape rental for a customer if all conditions are met.
     * @param customer The customer renting the tape.
     * @param tape The video tape to rent.
     * @param dueDate The due date for the rental.
     * @return true if the rental was successfully processed; false otherwise.
     */
    public boolean addVideoTapeRental(Customer customer, VideoTape tape, LocalDate dueDate) {
        if (customer.getActiveRentals().size() >= 20) {
            return false;
        }

        if (customer.getPastDueAmount().compareTo(BigDecimal.ZERO) > 0) {
            return false;
        }

        if (!isTapeAvailable(tape)) {
            return false;
        }

        RentalTransaction rental = new RentalTransaction();
        rental.setCustomer(customer);
        rental.setVideoTape(tape);
        rental.setRentDate(LocalDate.now());
        rental.setDueDate(dueDate);
        rental.setReturnDate(null);

        customer.getActiveRentals().add(rental);
        tape.setAvailable(false);

        return true;
    }

    /**
     * Calculates the total price for a customer's rental transaction.
     * @param customer The customer whose rentals are to be calculated.
     * @return The total price, rounded to two decimal places.
     */
    public BigDecimal calculateTotalPrice(Customer customer) {
        BigDecimal total = BigDecimal.ZERO;

        for (RentalTransaction rental : customer.getActiveRentals()) {
            LocalDate rentDate = rental.getRentDate();
            LocalDate effectiveReturn = rental.getReturnDate() != null ? rental.getReturnDate() : LocalDate.now();

            long rentalDays = java.time.temporal.ChronoUnit.DAYS.between(rentDate, effectiveReturn);
            BigDecimal baseFee = BigDecimal.valueOf(rentalDays).multiply(BigDecimal.valueOf(1));

            total = total.add(baseFee);

            BigDecimal overdueFee = rental.calculatePastDueAmount();
            total = total.add(overdueFee);
        }

        return total.setScale(2, java.math.RoundingMode.HALF_UP);
    }

    /**
     * Lists the barcodes of unreturned tapes for a customer.
     * @param customer The customer to check.
     * @return A list of barcodes for unreturned tapes; empty if none.
     */
    public List<String> listUnreturnedTapes(Customer customer) {
        List<String> unreturned = new ArrayList<>();

        for (RentalTransaction rental : customer.getActiveRentals()) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getVideoTape().getBarcode());
            }
        }

        return unreturned;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:42:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
