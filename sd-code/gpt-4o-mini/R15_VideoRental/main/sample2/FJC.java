import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the video rental system.
 */
class Customer {
    private String id;
    private String name;
    private List<RentalTransaction> activeRentals;
    private double pastDueAmount;

public Customer() {
        this.activeRentals = new ArrayList<>();
        this.pastDueAmount = 0;
    }
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.activeRentals = new ArrayList<>();
        this.pastDueAmount = 0;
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

    public List<RentalTransaction> getActiveRentals() {
        return activeRentals;
    }

    public double getPastDueAmount() {
        return pastDueAmount;
    }

    public void setPastDueAmount(double pastDueAmount) {
        this.pastDueAmount = pastDueAmount;
    }

    /**
     * Calculate the past-due amount for all active rentals.
     * @return The total overdue fee rounded to two decimal places.
     */
    public double calculatePastDueAmount() {
        double totalOverdueFee = 0;
        for (RentalTransaction rental : activeRentals) {
            totalOverdueFee += rental.calculateOverdueFee();
        }
        this.pastDueAmount = totalOverdueFee;
        return Math.round(totalOverdueFee * 100.0) / 100.0;
    }

    /**
     * Add a video tape rental if conditions are met.
     * @param rental The rental transaction to add.
     * @return true if rental was added, otherwise false.
     */
    public boolean addRental(RentalTransaction rental) {
        if (activeRentals.size() < 20 && pastDueAmount == 0 && rental.getVideoTape().isAvailableOnDate(LocalDate.now().toString())) {
            activeRentals.add(rental);
            return true;
        }
        return false;
    }

    /**
     * List all unreturned tapes for this customer.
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

/**
 * Represents a video tape in the video rental system.
 */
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

    /**
     * Check if the tape is available on a given date.
     * @param currentDate The current date in "yyyy-MM-dd" format.
     * @return true if the tape is available, otherwise false.
     */
    public boolean isAvailableOnDate(String currentDate) {
        for (RentalTransaction rental : rentalTransactions) {
            if (rental.getReturnDate() == null) {
                return false; // Unreturned tape
            }
        }
        return true;
    }

    public List<RentalTransaction> getRentalTransactions() {
        return rentalTransactions;
    }

    public void addRentalTransaction(RentalTransaction rental) {
        rentalTransactions.add(rental);
    }
}

/**
 * Represents a rental transaction in the video rental system.
 */
class RentalTransaction {
    private Customer customer;
    private VideoTape videoTape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

public RentalTransaction() {
    }
    public RentalTransaction(Customer customer, VideoTape videoTape, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.videoTape = videoTape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null; // Initially null until the tape is returned
        videoTape.addRentalTransaction(this); // Maintain back-reference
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

    /**
     * Calculate the overdue fee for this rental.
     * @return The overdue fee rounded to two decimal places.
     */
    public double calculateOverdueFee() {
        if (returnDate != null) {
            if (returnDate.isBefore(dueDate) || returnDate.isEqual(dueDate)) {
                return 0.0;
            } else {
                long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
            }
        } else {
            LocalDate currentDate = LocalDate.now();
            long overdueDays = ChronoUnit.DAYS.between(dueDate, currentDate);
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:48:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
