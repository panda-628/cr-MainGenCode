import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Class representing a customer in the video rental system.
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
     * Adds a video tape rental for this customer.
     * @param tape The tape to rent.
     * @param currentDate The current date of the rental.
     * @return true if the rental was successful, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Customer can't have more than 20 rentals
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false; // Customer has past due amounts
        }
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }

        VideoRental rental = new VideoRental(currentDate, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Lists all unreturned tapes for this customer.
     * @return A list of all tapes rented by this customer that have not been returned.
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
     * Calculates the total past due amount for this customer's rentals.
     * @param currentDate The current date for the calculation.
     * @return The total past due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDue = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDue * 100.0) / 100.0; // Round to 2 decimal places
    }
}

/**
 * Class representing a video tape.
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
     * Checks if the tape is available for rental.
     * @param currentDate The current date to check availability.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // A tape is unavailable if there is an active rental with no return date.
        for (VideoRental rental : VideoRental.getRentalsForTape(this)) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Class representing a video rental transaction.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private Tape tape;

    private static List<VideoRental> allRentals = new ArrayList<>();

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        allRentals.add(this);
        this.dueDate = calculateDueDate(rentalDate);
        this.returnDate = null;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public Tape getTape() {
        return tape;
    }

    /**
     * Calculates the owned past due amount for this rental.
     * @param currentDate The current date for the calculation.
     * @return The past due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null && !returnDate.after(dueDate)) {
            return 0.0; // Not overdue
        }
        long overdueDays = (returnDate == null)
                ? (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24)
                : (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);

        return Math.max(overdueDays * 0.5, 0); // Calculate overdue fee, ensure non-negative
    }

    public static List<VideoRental> getRentalsForTape(Tape tape) {
        List<VideoRental> tapeRentals = new ArrayList<>();
        for (VideoRental rental : allRentals) {
            if (rental.getTape().equals(tape)) {
                tapeRentals.add(rental);
            }
        }
        return tapeRentals;
    }

    private Date calculateDueDate(Date rentalDate) {
        // Assuming a rental period of 7 days for simplicity.
        long dueTime = rentalDate.getTime() + (7 * 24 * 60 * 60 * 1000);
        return new Date(dueTime);
    }
}

/**
 * Class representing a rental transaction for a customer.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer) {
        this.customer = customer;
        this.rentalDate = new Date();
        this.rentals = new ArrayList<>();
    }

    /**
     * Calculates the total price for the current rental transaction.
     * @param rentalDays The number of rental days.
     * @param currentDate The current date for price calculation.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // Base fee is $1 per day
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        this.totalPrice = baseRentalFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to 2 decimal places
    }
}