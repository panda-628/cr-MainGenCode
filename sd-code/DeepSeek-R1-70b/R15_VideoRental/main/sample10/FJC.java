import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Customer {
    private String accountId;
    private String idCard;
    private List<RentalTransaction> activeRentals;

public Customer() {
        this.activeRentals = new ArrayList<>();
    }
    public Customer(String accountId, String idCard) {
        this.accountId = accountId;
        this.idCard = idCard;
        this.activeRentals = new ArrayList<>();
    }

    // Getters and setters
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }
    public List<RentalTransaction> getActiveRentals() { return activeRentals; }
    public void setActiveRentals(List<RentalTransaction> activeRentals) { this.activeRentals = activeRentals; }

    public void addRental(RentalTransaction rental) {
        this.activeRentals.add(rental);
        rental.setCustomer(this);
    }
}

class VideoTape {
    private String barcodeId;
    private String title;

public VideoTape() {
    }
    public VideoTape(String barcodeId, String title) {
        this.barcodeId = barcodeId;
        this.title = title;
    }

    public String getBarcodeId() { return barcodeId; }
    public String getTitle() { return title; }
}

class RentalTransaction {
    private String rentalDate;
    private String dueDate;
    private String returnDate;
    private VideoTape videoTape;
    private Customer customer;

    // Getters and setters
public RentalTransaction() {
    }
    public String getRentalDate() { return rentalDate; }
    public void setRentalDate(String rentalDate) { this.rentalDate = rentalDate; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }
    public VideoTape getVideoTape() { return videoTape; }
    public void setVideoTape(VideoTape videoTape) { this.videoTape = videoTape; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    /**
     * Calculates the past-due amount for this rental.
     * @return the past-due fee rounded to two decimal places
     */
    public double calculatePastDueAmount() {
        LocalDate dueDate = LocalDate.parse(this.dueDate);
        LocalDate returnDate = this.returnDate == null ? LocalDate.now() : LocalDate.parse(this.returnDate);

        if (returnDate.isBefore(dueDate) || returnDate.equals(dueDate)) {
            return 0.0;
        } else {
            long overdueDays = java.time.temporal.ChronoUnit.DAYS.between(dueDate, returnDate);
            double fee = overdueDays * 0.5;
            return Math.round(fee * 100.0) / 100.0;
        }
    }
}

 class RentalStore {
    private Map<String, Customer> customers;
    private Map<String, VideoTape> videoTapes;

    public RentalStore() {
        customers = new HashMap<>();
        videoTapes = new HashMap<>();
    }

    public void addCustomer(Customer customer) {
        customers.put(customer.getAccountId(), customer);
    }

    public void addVideoTape(VideoTape tape) {
        videoTapes.put(tape.getBarcodeId(), tape);
    }

    /**
     * Checks if a video tape is available for rental.
     * @param barcodeId The barcode ID of the video tape.
     * @param currentDate The current date in "yyyy-MM-dd" format.
     * @return True if the tape is available; false otherwise.
     */
    public boolean isTapeAvailable(String barcodeId, String currentDate) {
        for (Customer customer : customers.values()) {
            for (RentalTransaction rental : customer.getActiveRentals()) {
                if (rental.getVideoTape().getBarcodeId().equals(barcodeId) && rental.getReturnDate() == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Adds a video tape rental if all conditions are met.
     * @param accountId The customer's account ID.
     * @param barcodeId The video tape's barcode ID.
     * @param rentalDate The start date of the rental in "yyyy-MM-dd" format.
     * @param dueDate The due date of the rental in "yyyy-MM-dd" format.
     * @return True if the rental was successfully processed; false otherwise.
     */
    public boolean addVideoTapeRental(String accountId, String barcodeId, String rentalDate, String dueDate) {
        Customer customer = customers.get(accountId);
        if (customer == null) return false;

        if (customer.getActiveRentals().size() >= 20) return false;

        for (RentalTransaction rental : customer.getActiveRentals()) {
            if (rental.calculatePastDueAmount() > 0) return false;
        }

        if (!isTapeAvailable(barcodeId, LocalDate.now().toString())) return false;

        VideoTape tape = videoTapes.get(barcodeId);
        if (tape == null) return false;

        RentalTransaction rental = new RentalTransaction();
        rental.setRentalDate(rentalDate);
        rental.setDueDate(dueDate);
        rental.setVideoTape(tape);
        customer.addRental(rental);

        return true;
    }

    /**
     * Calculates the total price for a customer's rental transaction.
     * @param accountId The customer's account ID.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(String accountId) {
        Customer customer = customers.get(accountId);
        if (customer == null) return 0.0;

        double totalPrice = 0.0;
        for (RentalTransaction rental : customer.getActiveRentals()) {
            LocalDate rentalDate = LocalDate.parse(rental.getRentalDate());
            LocalDate dueDate = LocalDate.parse(rental.getDueDate());
            long days = java.time.temporal.ChronoUnit.DAYS.between(rentalDate, dueDate);
            double baseFee = days * 1.0;

            double pastDue = rental.calculatePastDueAmount();
            totalPrice += baseFee + pastDue;
        }
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    /**
     * Lists the unreturned tapes for a customer.
     * @param accountId The customer's account ID.
     * @return A list of barcode IDs of unreturned tapes.
     */
    public List<String> listUnreturnedTapes(String accountId) {
        Customer customer = customers.get(accountId);
        if (customer == null) return new ArrayList<>();

        List<String> unreturned = new ArrayList<>();
        for (RentalTransaction rental : customer.getActiveRentals()) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getVideoTape().getBarcodeId());
            }
        }
        return unreturned;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:41:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
