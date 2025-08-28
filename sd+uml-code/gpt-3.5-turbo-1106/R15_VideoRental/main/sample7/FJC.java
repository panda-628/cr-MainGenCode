import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a customer in the video rental system.
 */
class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a video tape rental for the customer.
     * @param tape The tape to be rented.
     * @param currentDate The current date for the rental.
     * @return true if the rental was successfully added; false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20 || calculateTotalPastDueAmount(currentDate) > 0 || !tape.isAvailable(currentDate)) {
            return false;
        }
        VideoRental rental = new VideoRental(currentDate, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of all tapes rented by the customer that have not been returned.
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
     * Calculates the total past due amount for the customer.
     * @param currentDate The current date for the calculation.
     * @return The total past due amount, rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalDue = 0.0;
        for (VideoRental rental : rentals) {
            totalDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalDue * 100.0) / 100.0;
    }

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }
}

/**
 * Represents a tape in the video rental system.
 */
class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    /**
     * Checks if the tape is available for rental on a given date.
     * @param currentDate The current date for the check.
     * @return true if the tape is available; false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if there are any active rentals with null return date
        for (VideoRental rental : VideoRental.getAllRentals()) {
            if (rental.getTape().equals(this) && rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }
}

/**
 * Represents a video rental transaction.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private Tape tape;

    private static List<VideoRental> allRentals = new ArrayList<>(); // Static to keep track of all rentals

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        this.dueDate = calculateDueDate(rentalDate); // Assuming a fixed rental period of 7 days
        this.returnDate = null; // Initially, the tape has not been returned
        allRentals.add(this);
    }

    /**
     * Calculates the owned past due amount for the rental.
     * @param currentDate The current date for the calculation.
     * @return The past due amount, rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            if (returnDate.before(dueDate)) {
                return 0.0; // No overdue if returned on or before due date
            }
        } else {
            // Tape not returned
            long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            return Math.max(0, overdueDays) * 0.5; // Overdue fee calculation
        }
        return 0.0;
    }

    // Static method to retrieve all rentals
    public static List<VideoRental> getAllRentals() {
        return allRentals;
    }

    // Getter and Setter methods
    public Date getDueDate() {
        return dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public Tape getTape() {
        return tape;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    private Date calculateDueDate(Date rentalDate) {
        // Assuming a rental period of 7 days
        long rentalPeriodDays = 7;
        return new Date(rentalDate.getTime() + (rentalPeriodDays * 24 * 60 * 60 * 1000));
    }
}

/**
 * Represents a rental transaction for a customer.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer, List<VideoRental> rentals) {
        this.customer = customer;
        this.rentals = rentals;
        this.rentalDate = new Date();
        this.totalPrice = calculateTotalPrice(rentals.size(), rentalDate);
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days the tapes are rented for.
     * @param currentDate The current date for the calculation.
     * @return The total price for the rental, rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double totalDue = customer.calculateTotalPastDueAmount(currentDate);
        double totalPrice = baseRentalFee + totalDue;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to 2 decimal places
    }

    // Getter and Setter methods
    public Date getRentalDate() {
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