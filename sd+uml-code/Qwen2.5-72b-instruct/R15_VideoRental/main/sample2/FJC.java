import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a video tape rental to the customer's account.
     * @param tape The tape to be rented.
     * @param currentDate The current date when the rental is being processed.
     * @return true if the rental is processed successfully, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, LocalDate currentDate) {
        if (rentals.size() >= 20) {
            return false; // Customer has reached the maximum number of rentals
        }
        double pastDueAmount = calculateTotalPastDueAmount(currentDate);
        if (pastDueAmount > 0) {
            return false; // Customer has past-due amount
        }
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }
        VideoRental rental = new VideoRental(tape, currentDate);
        rentals.add(rental);
        tape.addRental(rental);
        return true;
    }

    /**
     * Retrieves a list of all unreturned tapes for the customer.
     * @return A list of unreturned tapes.
     */
    public List<Tape> getUnreturnedTapes() {
        List<Tape> unreturnedTapes = new ArrayList<>();
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getTape());
            }
        }
        return unreturnedTapes;
    }

    /**
     * Calculates the total past-due amount for all active rentals of the customer.
     * @param currentDate The current date to calculate past-due amounts.
     * @return The total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        double totalPastDueAmount = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDueAmount * 100.0) / 100.0;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }
}

class Tape {
    private String id;
    private String videoInformation;
    private List<VideoRental> rentals;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
        this.rentals = new ArrayList<>();
    }

    /**
     * Checks if the tape is available for rental based on the current date.
     * @param currentDate The current date to check availability.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(LocalDate currentDate) {
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                return false; // Tape is part of an active rental
            }
        }
        return true;
    }

    /**
     * Adds a rental to the tape's list of rentals.
     * @param rental The rental to be added.
     */
    public void addRental(VideoRental rental) {
        rentals.add(rental);
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }
}

class VideoRental {
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Tape tape, LocalDate rentalDate) {
        this.tape = tape;
        this.dueDate = rentalDate.plusDays(7); // Assuming a 7-day rental period
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
    }

    /**
     * Calculates the past-due amount for the rental.
     * @param currentDate The current date to calculate the past-due amount.
     * @return The past-due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(LocalDate currentDate) {
        if (returnDate != null && returnDate.isBefore(dueDate)) {
            return 0.0; // No past-due amount
        }
        long overdueDays = (returnDate == null) ? ChronoUnit.DAYS.between(dueDate, currentDate) : ChronoUnit.DAYS.between(dueDate, returnDate);
        if (overdueDays <= 0) {
            return 0.0; // No past-due amount
        }
        return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
    }

    /**
     * Marks the tape as returned and updates the return date.
     * @param returnDate The date when the tape is returned.
     */
    public void markAsReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    // Getters and Setters
    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public Tape getTape() {
        return tape;
    }

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    public void setOwnedPastDueAmount(double ownedPastDueAmount) {
        this.ownedPastDueAmount = ownedPastDueAmount;
    }
}

class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(LocalDate rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days the tapes are rented.
     * @param currentDate The current date to calculate past-due amounts.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDueAmount = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        totalPrice = baseRentalFee + totalPastDueAmount;
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    /**
     * Adds a video rental to the transaction.
     * @param rental The rental to be added.
     */
    public void addRental(VideoRental rental) {
        rentals.add(rental);
    }

    // Getters and Setters
    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public Customer getCustomer() {
        return customer;
    }
}