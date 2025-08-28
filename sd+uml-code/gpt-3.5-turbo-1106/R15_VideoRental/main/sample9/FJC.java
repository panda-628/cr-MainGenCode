import java.util.ArrayList;
import java.util.Date;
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

    public String getId() {
        return id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    /**
     * Adds a video tape rental for the customer if conditions are met.
     * @param tape The tape to be rented.
     * @param currentDate The current date of the rental.
     * @return true if the rental is processed, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Maximum rentals exceeded
        }
        
        double totalPastDue = calculateTotalPastDueAmount(currentDate);
        if (totalPastDue > 0) {
            return false; // Past due amount exists
        }
        
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }
        
        VideoRental rental = new VideoRental(currentDate, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of unreturned tapes rented by the customer.
     * @return List of unreturned Tape objects.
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
     * Calculates the total past-due amount for the customer's rentals.
     * @param currentDate The current date for calculation.
     * @return Total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDue = 0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDue * 100.0) / 100.0; // Round to two decimals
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

    public String getId() {
        return id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    /**
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The current date to check availability.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if this tape is associated with any active rentals
        // For simplicity, we assume this method needs information from the context.
        // In a real scenario, this would likely involve checking a rental system or database.
        return true; // Placeholder logic for availability check
    }
}

/**
 * Represents a video rental transaction for a tape.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private Tape tape;

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        // Set due date to 7 days from rental date for example
        this.dueDate = new Date(rentalDate.getTime() + 7 * 24 * 60 * 60 * 1000);
    }

    public Tape getTape() {
        return tape;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Calculates the owned past-due amount based on the return date.
     * @param currentDate The current date for calculation.
     * @return The overdue fee rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            if (returnDate.compareTo(dueDate) <= 0) {
                return 0; // No overdue fee
            }
        } else {
            returnDate = currentDate; // Assume tape is returned now
        }

        long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        double overdueFee = overdueDays * 0.5;
        return Math.round(overdueFee * 100.0) / 100.0; // Round to two decimals
    }
}

/**
 * Represents a rental transaction that contains multiple video rentals.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days rented.
     * @param currentDate The current date for calculating overdue fees.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double totalPastDue = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + totalPastDue;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to two decimals
    }
}