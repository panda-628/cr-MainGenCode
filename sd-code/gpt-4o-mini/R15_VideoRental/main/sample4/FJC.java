import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the video rental system.
 */
class Customer {
    private String id;
    private List<RentalTransaction> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<RentalTransaction> getRentals() {
        return rentals;
    }

    /**
     * Adds a rental transaction for the customer.
     * @param tape The video tape to be rented.
     * @return True if rental is added successfully, otherwise false.
     */
    public boolean addRental(VideoTape tape) {
        if (rentals.size() >= 20 || calculateTotalOverdueAmount() > 0 || !tape.isAvailable(LocalDate.now())) {
            return false;
        }
        RentalTransaction rental = new RentalTransaction(tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Calculates the total overdue amount for the customer's rentals.
     * @return Total overdue amount.
     */
    public double calculateTotalOverdueAmount() {
        double total = 0;
        for (RentalTransaction rental : rentals) {
            total += rental.calculateOverdueFee(LocalDate.now());
        }
        return total;
    }

    /**
     * Lists all unreturned tapes rented by the customer.
     * @return A list of unreturned video tapes.
     */
    public List<VideoTape> listUnreturnedTapes() {
        List<VideoTape> unreturned = new ArrayList<>();
        for (RentalTransaction rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getTape());
            }
        }
        return unreturned;
    }
}

/**
 * Represents a video tape in the inventory.
 */
class VideoTape {
    private String title;
    private String barcodeId;

public VideoTape() {
    }
    public VideoTape(String title, String barcodeId) {
        this.title = title;
        this.barcodeId = barcodeId;
    }

    public String getTitle() {
        return title;
    }

    public String getBarcodeId() {
        return barcodeId;
    }

    /**
     * Checks if the tape is available based on active rentals.
     * @param currentDate The current date.
     * @return True if the tape is available, otherwise false.
     */
    public boolean isAvailable(LocalDate currentDate) {
        // Assuming we have a way to check active rentals (not shown in this code).
        // For this example, we will always return true.
        return true; // Placeholder for actual availability check.
    }
}

/**
 * Represents a rental transaction for a video tape.
 */
class RentalTransaction {
    private VideoTape tape;
    private LocalDate rentalDate;
    private LocalDate returnDate;

public RentalTransaction() {
        this.rentalDate = LocalDate.now();
    }
    public RentalTransaction(VideoTape tape) {
        this.tape = tape;
        this.rentalDate = LocalDate.now();
        this.returnDate = null; // Not returned yet
    }

    public VideoTape getTape() {
        return tape;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    /**
     * Marks the tape as returned on a given date.
     * @param returnDate The date the tape was returned.
     */
    public void returnTape(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Calculates overdue fee based on the return date.
     * @param currentDate The current date used for calculation.
     * @return Overdue fee rounded to two decimal places.
     */
    public double calculateOverdueFee(LocalDate currentDate) {
        if (returnDate == null) {
            // Tape not returned
            return calculateOverdueFee(currentDate, rentalDate);
        } else if (returnDate.isAfter(rentalDate.plusDays(7))) { // Assuming 7 days rental
            return calculateOverdueFee(returnDate, rentalDate);
        }
        return 0;
    }

    private double calculateOverdueFee(LocalDate checkDate, LocalDate dueDate) {
        long overdueDays = checkDate.toEpochDay() - dueDate.toEpochDay();
        return Math.max(overdueDays * 0.5, 0);
    }
}

/**
 * Represents the video rental system that manages rentals and customers.
 */
class VideoRentalSystem {
    private List<VideoTape> inventory;

    public VideoRentalSystem() {
        this.inventory = new ArrayList<>();
    }

    public void addTape(VideoTape tape) {
        inventory.add(tape);
    }

    /**
     * Processes a rental request for a customer.
     * @param customer The customer making the rental.
     * @param tape The video tape to be rented.
     * @return True if the rental is successfully processed, otherwise false.
     */
    public boolean processRental(Customer customer, VideoTape tape) {
        return customer.addRental(tape);
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:11:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
