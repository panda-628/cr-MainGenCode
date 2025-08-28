import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String id;
    private List<VideoRental> rentals = new ArrayList<>();
    private VideoRental lastAddedRental; // Helper for transaction creation

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }

    public VideoRental getLastAddedRental() {
        return lastAddedRental;
    }

    /**
     * Retrieves all unreturned tapes rented by this customer.
     * 
     * @return List of unreturned tapes (empty if none).
     */
    public List<Tape> getUnreturnedTapes() {
        List<Tape> unreturned = new ArrayList<>();
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getTape());
            }
        }
        return unreturned;
    }

    /**
     * Calculates the total past-due amount for all active rentals.
     * 
     * @param currentDate The date to check against due dates (yyyy-MM-dd).
     * @return Total overdue fees rounded to 2 decimals.
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Attempts to rent a tape to the customer after verifying constraints.
     * 
     * @param tape         The tape to rent.
     * @param currentDate  Start date of rental (yyyy-MM-dd).
     * @return true if rental succeeds; false if constraints fail.
     */
    public boolean addVideoTapeRental(Tape tape, LocalDate currentDate) {
        if (getUnreturnedTapes().size() >= 20) return false;
        if (calculateTotalPastDueAmount(currentDate) > 0) return false;
        if (!tape.isAvailable(currentDate)) return false;

        VideoRental rental = new VideoRental();
        rental.setTape(tape);
        rental.setDueDate(currentDate.plusDays(7)); // Fixed 7-day rental
        rental.setCustomer(this);
        rentals.add(rental);
        tape.setActiveRental(rental);
        lastAddedRental = rental; // Track for transaction linking
        return true;
    }
}

 class Tape {
    private String id;
    private String videoInformation;
    private VideoRental activeRental; // Tracks current rental

    public VideoRental getActiveRental() {
        return activeRental;
    }

    public void setActiveRental(VideoRental activeRental) {
        this.activeRental = activeRental;
    }

    /**
     * Checks if the tape is available for rent on a given date.
     * 
     * @param currentDate Date to check availability (yyyy-MM-dd).
     * @return true if available (no active rental), false otherwise.
     */
    public boolean isAvailable(LocalDate currentDate) {
        return activeRental == null;
    }
}

 class VideoRental {
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double ownedPastDueAmount;
    private Tape tape;
    private Customer customer;
    private RentalTransaction rentalTransaction;

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    public void setOwnedPastDueAmount(double ownedPastDueAmount) {
        this.ownedPastDueAmount = ownedPastDueAmount;
    }

    public RentalTransaction getRentalTransaction() {
        return rentalTransaction;
    }

    public void setRentalTransaction(RentalTransaction rentalTransaction) {
        this.rentalTransaction = rentalTransaction;
    }

    /**
     * Calculates the overdue fee for this rental.
     * 
     * @param currentDate Reference date (yyyy-MM-dd).
     * @return Overdue fee rounded to 2 decimals.
     */
    public double calculateOwnedPastDueAmount(LocalDate currentDate) {
        if (returnDate != null) {
            return ownedPastDueAmount; // Fixed at return time
        } else {
            return calculateOverdue(currentDate);
        }
    }

    private double calculateOverdue(LocalDate referenceDate) {
        if (referenceDate.isBefore(dueDate) || referenceDate.isEqual(dueDate)) {
            return 0.0;
        }
        long daysOverdue = ChronoUnit.DAYS.between(dueDate, referenceDate);
        return daysOverdue * 0.5;
    }

    /**
     * Marks the tape as returned and calculates final overdue fee.
     * 
     * @param returnDate Date of return (yyyy-MM-dd).
     */
    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.ownedPastDueAmount = calculateOverdue(returnDate);
        if (tape != null) {
            tape.setActiveRental(null); // Clear tape's active rental
        }
    }
}

 class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals = new ArrayList<>();
    private Customer customer;

    /**
     * Calculates the total price for this transaction.
     * 
     * @param rentalDays  Duration of rental in days.
     * @param currentDate Date of transaction (yyyy-MM-dd).
     * @return Total price (base fees + customer's overdue) rounded to 2 decimals.
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        double baseFee = rentalDays * 1.0 * rentals.size(); // $1/day per tape
        double pastDue = customer.calculateTotalPastDueAmount(currentDate);
        double total = baseFee + pastDue;
        return Math.round(total * 100.0) / 100.0;
    }
}