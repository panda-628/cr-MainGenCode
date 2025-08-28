import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can rent videos.
 */
class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<VideoRental> getRentals() {
        return new ArrayList<>(rentals); // Return a copy to prevent external modification
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = new ArrayList<>(rentals);
    }

    /**
     * Adds a video tape rental for this customer if all conditions are met.
     * @param tape The tape to rent
     * @param currentDate The current date
     * @return True if rental was successful, false otherwise
     */
    public boolean addVedioTapeRental(Tape tape, LocalDate currentDate) {
        if (rentals.size() >= 20) {
            return false;
        }
        
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        
        VideoRental rental = new VideoRental(currentDate.plusDays(1), null, 0.0, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of tapes that have not been returned by this customer.
     * @return List of unreturned tapes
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
     * Calculates the total past-due amount for all this customer's rentals.
     * @param currentDate The current date
     * @return Total past-due amount
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return total;
    }
}

/**
 * Represents a video tape available for rental.
 */
class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    public void setVideoInformation(String videoInformation) {
        this.videoInformation = videoInformation;
    }

    /**
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The date to check
     * @return True if available, false otherwise
     */
    public boolean isAvailable(LocalDate currentDate) {
        // Assuming there's a way to access all VideoRental instances associated with this tape
        // For simplicity, in this example, we'll assume a static list is maintained
        // In a real system, this would be managed through the application logic
        for (VideoRental rental : VideoRental.getActiveRentalsForTape(this)) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a video rental transaction.
 */
class VideoRental {
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(LocalDate dueDate, LocalDate returnDate, double ownedPastDueAmount, Tape tape) {
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.ownedPastDueAmount = ownedPastDueAmount;
        this.tape = tape;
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

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    public void setOwnedPastDueAmount(double ownedPastDueAmount) {
        this.ownedPastDueAmount = ownedPastDueAmount;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    /**
     * Calculates the past-due amount for this rental.
     * @param currentDate The current date
     * @return The past-due amount
     */
    public double calculateOwnedPastDueAmount(LocalDate currentDate) {
        if (returnDate != null && returnDate.isAfter(dueDate)) {
            long overdueDays = java.time.Duration.between(dueDate.atStartOfDay(), returnDate.atStartOfDay()).toDays();
            ownedPastDueAmount = overdueDays * 0.5;
        } else if (returnDate == null) {
            long overdueDays = java.time.Duration.between(dueDate.atStartOfDay(), currentDate.atStartOfDay()).toDays();
            if (overdueDays > 0) {
                ownedPastDueAmount = overdueDays * 0.5;
            } else {
                ownedPastDueAmount = 0;
            }
        } else {
            ownedPastDueAmount = 0;
        }
        return ownedPastDueAmount;
    }

    // Assuming this method exists to get active rentals for a tape
    private static List<VideoRental> getActiveRentalsForTape(Tape tape) {
        List<VideoRental> activeRentals = new ArrayList<>();
        // In a real system, this would query all rentals for the tape with returnDate null
        // For this example, we'll return an empty list
        return activeRentals;
    }
}

/**
 * Represents a rental transaction containing multiple video rentals.
 */
class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(LocalDate rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.totalPrice = 0.0;
        this.rentals = new ArrayList<>();
        this.customer = customer;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public List<VideoRental> getRentals() {
        return new ArrayList<>(rentals);
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = new ArrayList<>(rentals);
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Calculates the total price for this rental transaction.
     * @param rentalDays The number of days rented
     * @param currentDate The current date
     * @return The total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        double baseFee = rentalDays * 1.0;
        double pastDueFees = 0.0;
        
        for (VideoRental rental : rentals) {
            pastDueFees += rental.calculateOwnedPastDueAmount(currentDate);
        }
        
        totalPrice = baseFee + pastDueFees;
        return new BigDecimal(totalPrice).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
    }
}