import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a video tape available for rental.
 */
 class Tape {
    private String id; // Barcode ID
    private Rental currentRental; // Active rental (if any)

    /**
     * Checks if the tape is available for rental.
     * @return true if available, false otherwise
     */
public Tape() {
    }
    public boolean isAvailable() {
        return currentRental == null;
    }

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Rental getCurrentRental() {
        return currentRental;
    }

    public void setCurrentRental(Rental currentRental) {
        this.currentRental = currentRental;
    }
}

/**
 * Represents a customer of the video rental store.
 */
 class Customer {
    private String accountNumber;
    private String idCard;
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Retrieves all active rentals (unreturned tapes).
     * @return List of active rentals
     */
public Customer() {
    }
    public List<Rental> getActiveRentals() {
        List<Rental> activeRentals = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                activeRentals.add(rental);
            }
        }
        return activeRentals;
    }

    /**
     * Calculates total unpaid overdue fees for all rentals.
     * @param currentDate Date to use for unreturned tape calculations
     * @return Total unpaid overdue fees (rounded to 2 decimal places)
     */
    public double getUnpaidOverdueFee(LocalDate currentDate) {
        double totalFee = 0.0;
        for (Rental rental : rentals) {
            if (!rental.isOverdueFeePaid()) {
                totalFee += rental.calculateOverdueFee(currentDate);
            }
        }
        return Math.round(totalFee * 100.0) / 100.0;
    }

    /**
     * Adds a new rental for the customer after verifying constraints.
     * @param tape Tape to rent
     * @param rentalDays Number of days to rent the tape
     * @param currentDate Current rental date
     * @return true if rental succeeds, false otherwise
     */
    public boolean addRental(Tape tape, int rentalDays, LocalDate currentDate) {
        // Check max active rentals
        if (getActiveRentals().size() >= 20) {
            return false;
        }
        
        // Check overdue fees
        if (getUnpaidOverdueFee(currentDate) > 0) {
            return false;
        }
        
        // Check tape availability
        if (!tape.isAvailable()) {
            return false;
        }

        // Create and add rental
        Rental rental = new Rental(this, tape, currentDate, rentalDays);
        rentals.add(rental);
        tape.setCurrentRental(rental);
        return true;
    }

    /**
     * Calculates total price for new rentals plus existing overdue fees.
     * @param rentalDaysList Rental durations for new tapes
     * @param currentDate Date for fee calculations
     * @return Total price (rounded to 2 decimal places)
     */
    public double calculateTotalPriceForNewRentals(List<Integer> rentalDaysList, LocalDate currentDate) {
        double baseFee = 0.0;
        for (int days : rentalDaysList) {
            baseFee += days * 1.0; // $1 per day
        }
        double total = baseFee + getUnpaidOverdueFee(currentDate);
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Lists unreturned tapes for the customer.
     * @return List of tape IDs for unreturned tapes
     */
    public List<String> listUnreturnedTapes() {
        List<String> unreturnedTapes = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getTape().getId());
            }
        }
        return unreturnedTapes;
    }

    // Getter and Setter methods
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}

/**
 * Represents a rental transaction for a single tape.
 */
 class Rental {
    private Customer customer;
    private Tape tape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean overdueFeePaid;

public Rental() {
        this.returnDate = null;
        this.overdueFeePaid = false;
    }
    public Rental(Customer customer, Tape tape, LocalDate rentalDate, int rentalDays) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = rentalDate.plusDays(rentalDays);
        this.returnDate = null;
        this.overdueFeePaid = false;
    }

    /**
     * Calculates overdue fee based on return status.
     * @param currentDate Date to use for unreturned tapes
     * @return Overdue fee (rounded to 2 decimal places)
     */
    public double calculateOverdueFee(LocalDate currentDate) {
        LocalDate endDate = (returnDate != null) ? returnDate : currentDate;
        if (endDate.isAfter(dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, endDate);
            double fee = overdueDays * 0.5;
            return Math.round(fee * 100.0) / 100.0;
        }
        return 0.0;
    }

    /**
     * Marks overdue fee as paid.
     */
    public void markOverdueFeePaid() {
        this.overdueFeePaid = true;
    }

    // Getter and Setter methods
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        if (this.tape != null) {
            this.tape.setCurrentRental(null);
        }
        this.tape = tape;
        if (tape != null) {
            tape.setCurrentRental(this);
        }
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

    /**
     * Sets return date and clears tape rental reference.
     * @param returnDate Date when tape was returned
     */
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
        if (returnDate != null && tape != null) {
            tape.setCurrentRental(null);
        }
    }

    public boolean isOverdueFeePaid() {
        return overdueFeePaid;
    }

    public void setOverdueFeePaid(boolean overdueFeePaid) {
        this.overdueFeePaid = overdueFeePaid;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:28:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
