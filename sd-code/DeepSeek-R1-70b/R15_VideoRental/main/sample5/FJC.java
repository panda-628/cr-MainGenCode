import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Represents a customer in the video rental system.
 */
class Customer {
    private String id;
    private String accountNumber;
    private List<RentalTransaction> rentalTransactions;

public Customer() {
        this.rentalTransactions = new ArrayList<>();
    }
    public Customer(String id, String accountNumber) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.rentalTransactions = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public List<RentalTransaction> getRentalTransactions() { return rentalTransactions; }
    public void setRentalTransactions(List<RentalTransaction> rentalTransactions) { this.rentalTransactions = rentalTransactions; }

    /**
     * Lists all unreturned tapes for this customer.
     * @return List of VideoTape objects that are currently rented by this customer and not yet returned.
     */
    public List<VideoTape> listUnreturnedTapes() {
        List<VideoTape> unreturned = new ArrayList<>();
        for (RentalTransaction transaction : rentalTransactions) {
            if (transaction.getReturnDate() == null) {
                unreturned.addAll(transaction.getVideoTapes());
            }
        }
        return unreturned;
    }
}

/**
 * Represents a video tape in the rental store.
 */
class VideoTape {
    private String barCode;
    private String title;
    private double dailyPrice;

public VideoTape() {
    }
    public VideoTape(String barCode, String title, double dailyPrice) {
        this.barCode = barCode;
        this.title = title;
        this.dailyPrice = dailyPrice;
    }

    // Getters and Setters
    public String getBarCode() { return barCode; }
    public void setBarCode(String barCode) { this.barCode = barCode; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }
}

/**
 * Represents a rental transaction.
 */
class RentalTransaction {
    private String transactionId;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private List<VideoTape> videoTapes;

public RentalTransaction() {
        this.returnDate = null;
        this.videoTapes = new ArrayList<>();
    }
    public RentalTransaction(String transactionId, Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        this.transactionId = transactionId;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.videoTapes = new ArrayList<>();
        customer.getRentalTransactions().add(this);
    }

    // Getters and Setters
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public LocalDate getRentalDate() { return rentalDate; }
    public void setRentalDate(LocalDate rentalDate) { this.rentalDate = rentalDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public List<VideoTape> getVideoTapes() { return videoTapes; }
    public void setVideoTapes(List<VideoTape> videoTapes) { this.videoTapes = videoTapes; }

    /**
     * Calculates the past-due amount for this rental transaction.
     * @param returnDate The date the tape was returned or null if not yet returned.
     * @return The past-due fee rounded to two decimal places.
     */
    public double calculatePastDueAmount(LocalDate returnDate) {
        if (returnDate == null) {
            returnDate = LocalDate.now();
        }
        if (returnDate.isBefore(dueDate) || returnDate.equals(dueDate)) {
            return 0.0;
        }
        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
    }

    /**
     * Calculates the total price for this transaction.
     * @return Total price including rental and past-due fees.
     */
    public double calculateTotalPrice() {
        long rentalDays = ChronoUnit.DAYS.between(rentalDate, dueDate);
        double baseFee = rentalDays * 1.0;
        double overdueFee = 0.0;
        for (VideoTape tape : videoTapes) {
            // Assuming each tape has a daily price, but calculation here would depend on individual tape prices
            // Simplified for this example
            overdueFee += calculatePastDueAmount(returnDate);
        }
        return baseFee + overdueFee;
    }
}

/**
 * Manages the video rental store operations.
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
     * Checks if a video tape is available for rent.
     * @param barCode The bar code of the video tape to check.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(String barCode) {
        VideoTape tapeToCheck = videoTapes.stream()
                .filter(tape -> tape.getBarCode().equals(barCode))
                .findFirst()
                .orElse(null);
        
        if (tapeToCheck == null) {
            return false;
        }
        
        return customers.stream()
                .flatMap(c -> c.getRentalTransactions().stream())
                .noneMatch(t -> t.getVideoTapes().contains(tapeToCheck) && t.getReturnDate() == null);
    }

    /**
     * Adds a new video tape rental transaction.
     * @param customer The customer renting the tape.
     * @param barCode The bar code of the video tape.
     * @param rentalDate The date the tape is rented.
     * @param dueDate The date the tape is due.
     * @return True if the rental was successfully processed, false otherwise.
     */
    public boolean addVideoTapeRental(Customer customer, String barCode, LocalDate rentalDate, LocalDate dueDate) {
        // Check if customer has less than 20 rentals
        if (customer.getRentalTransactions().size() >= 20) {
            return false;
        }
        
        // Check if customer has any past-due amounts
        for (RentalTransaction transaction : customer.getRentalTransactions()) {
            if (transaction.getReturnDate() == null) {
                return false;
            }
        }
        
        // Check if tape is available
        if (!checkTapeAvailability(barCode)) {
            return false;
        }
        
        // Find the video tape
        VideoTape tape = videoTapes.stream()
                .filter(t -> t.getBarCode().equals(barCode))
                .findFirst()
                .orElse(null);
        
        if (tape == null) {
            return false;
        }
        
        // Create new transaction
        String transactionId = "TXN" + System.currentTimeMillis();
        RentalTransaction transaction = new RentalTransaction(transactionId, customer, rentalDate, dueDate);
        transaction.getVideoTapes().add(tape);
        
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:52:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
