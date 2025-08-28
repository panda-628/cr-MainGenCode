import java.text.ParseException;
import java.text.SimpleDateFormat;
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
     * @return True if the rental was successfully added, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20 || calculateTotalPastDueAmount(currentDate) > 0 || !tape.isAvailable(currentDate)) {
            return false; // Checks if rental can be added
        }
        VideoRental rental = new VideoRental(currentDate, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of unreturned tapes rented by the customer.
     * @return A list of tapes that have not been returned.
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
     * Calculates the total past due amount for the customer's rentals.
     * @param currentDate The current date for calculating overdue fees.
     * @return The total past due amount.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDue = 0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return totalPastDue;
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

    public String getVideoInformation() {
        return videoInformation;
    }

    /**
     * Checks if the tape is available for rental.
     * @param currentDate The current date used to check availability.
     * @return True if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if this tape belongs to any active rental
        // (Assuming we have access to rental management here)
        // For simplicity, we assume it's always available in this stub.
        return true; // Placeholder for actual availability check logic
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
        // Assuming rental lasts for 7 days for this example
        this.dueDate = addDays(rentalDate, 7);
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
     * Calculates the owned past due amount for this rental.
     * @param currentDate The current date for calculating overdue fees.
     * @return The overdue fee calculated based on the return date.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            return calculateOverdueFee(currentDate, dueDate);
        }
        return returnDate.after(dueDate) ? calculateOverdueFee(returnDate, dueDate) : 0.0;
    }

    private double calculateOverdueFee(Date returnDate, Date dueDate) {
        long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        return overdueDays > 0 ? Math.round(overdueDays * 0.5 * 100.0) / 100.0 : 0.0;
    }

    private Date addDays(Date date, int days) {
        long milliseconds = date.getTime() + (days * 24 * 60 * 60 * 1000);
        return new Date(milliseconds);
    }
}

/**
 * Represents a rental transaction containing details of the rental.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer) {
        this.rentalDate = new Date();
        this.rentals = new ArrayList<>();
        this.customer = customer;
    }

    public void addRental(VideoRental rental) {
        rentals.add(rental);
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days the rentals are charged for.
     * @param currentDate The current date to consider overdue fees.
     * @return The total rental price including overdue fees.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double totalOverdueFees = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + totalOverdueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }
}