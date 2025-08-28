import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can rent video tapes.
 */
class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a video tape rental for this customer if all conditions are met.
     * @param tape The tape to rent.
     * @param currentDate The current date.
     * @return True if the rental is successful, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, String currentDate) {
        // Check if customer has less than 20 rentals
        if (rentals.size() >= 20) {
            return false;
        }

        // Check if customer has any past-due amount
        double pastDue = calculateTotalPastDueAmount(currentDate);
        if (pastDue > 0) {
            return false;
        }

        // Check if tape is available
        if (!tape.isAvailable(currentDate)) {
            return false;
        }

        // Create a new VideoRental and add it
        VideoRental rental = new VideoRental();
        // Assuming due date calculation is handled elsewhere
        // For simplicity, due date is set to current date + 1 day
        String dueDate = LocalDate.parse(currentDate).plusDays(1).toString();
        rental.setDueDate(dueDate);
        rental.setTape(tape);
        rentals.add(rental);

        return true;
    }

    /**
     * Retrieves a list of tapes that have not been returned by this customer.
     * @return List of Tape objects.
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
     * Calculates the total past-due amount for all of this customer's rentals.
     * @param currentDate The current date.
     * @return Total past-due amount.
     */
    public double calculateTotalPastDueAmount(String currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }
}

/**
 * Represents a video tape that can be rented.
 */
class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    /**
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The current date.
     * @return True if available, false otherwise.
     */
    public boolean isAvailable(String currentDate) {
        // For simplicity, assume we have access to all rentals
        // In a real system, this would involve checking a repository
        // This implementation assumes a static list of rentals
        for (VideoRental rental : VideoRental.getActiveRentals()) {
            if (rental.getTape().getId().equals(this.id) && rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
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
}

/**
 * Represents a video rental with associated due and return dates.
 */
class VideoRental {
    private String dueDate;
    private String returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental() {
        this.ownedPastDueAmount = 0.0;
    }

    /**
     * Calculates the past-due amount for this rental.
     * @param currentDate The current date.
     * @return The past-due amount.
     */
    public double calculateOwnedPastDueAmount(String currentDate) {
        LocalDate current = LocalDate.parse(currentDate);
        LocalDate due = LocalDate.parse(dueDate);

        if (returnDate == null) {
            // Tape has not been returned
            ownedPastDueAmount = 0;
            long daysOverdue = ChronoUnit.DAYS.between(due, current);
            if (daysOverdue > 0) {
                ownedPastDueAmount = daysOverdue * 0.5;
            }
        } else {
            LocalDate returned = LocalDate.parse(returnDate);
            if (returned.isAfter(due)) {
                long daysOverdue = ChronoUnit.DAYS.between(due, returned);
                ownedPastDueAmount = daysOverdue * 0.5;
            } else {
                ownedPastDueAmount = 0;
            }
        }

        return Math.round(ownedPastDueAmount * 100.0) / 100.0;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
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

    // For demonstration, assume a static list of active rentals
    private static List<VideoRental> activeRentals = new ArrayList<>();

    public static List<VideoRental> getActiveRentals() {
        return activeRentals;
    }
}

/**
 * Represents a rental transaction with associated rentals and pricing.
 */
class RentalTransaction {
    private String rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer, String rentalDate) {
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.rentals = new ArrayList<>();
    }

    /**
     * Calculates the total price for this transaction.
     * @param rentalDays The number of rental days.
     * @param currentDate The current date.
     * @return The total price.
     */
    public double calculateTotalPrice(int rentalDays, String currentDate) {
        double baseFee = rentalDays * 1.0;
        double pastDue = 0.0;

        for (VideoRental rental : rentals) {
            pastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }

        totalPrice = baseFee + pastDue;
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(String rentalDate) {
        this.rentalDate = rentalDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}