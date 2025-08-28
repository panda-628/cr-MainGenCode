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

    /**
     * Adds a video tape rental if the customer meets the conditions.
     * @param tape The tape to be rented.
     * @param currentDate The current date for rental processing.
     * @return true if the rental is added; false otherwise.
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
     * Retrieves a list of unreturned tapes rented by this customer.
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
     * @param currentDate The current date for calculation.
     * @return The total past due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDue = 0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDue * 100.0) / 100.0;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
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

    /**
     * Checks if the tape is available for rental on a given date.
     * @param currentDate The current date to check availability.
     * @return true if the tape is available; false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if this tape belongs to any active rental
        // (For simplicity, we assume that we have access to the list of rentals)
        // This method should interact with a rental system to check active rentals
        return true; // Placeholder for actual availability check
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }
}

/**
 * Represents a video rental transaction for a tape.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        this.dueDate = calculateDueDate(rentalDate);
        this.returnDate = null; // Not returned initially
        this.ownedPastDueAmount = 0;
    }

    private Date calculateDueDate(Date rentalDate) {
        // Assuming a rental period of 7 days
        long sevenDaysInMillis = 7 * 24 * 60 * 60 * 1000;
        return new Date(rentalDate.getTime() + sevenDaysInMillis);
    }

    /**
     * Calculates the owned past due amount for this rental.
     * @param currentDate The current date for calculation.
     * @return The past due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            // If returned, calculate overdue based on return date
            if (returnDate.compareTo(dueDate) > 0) {
                long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
                return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
            }
            return 0; // No overdue if returned on time
        } else {
            // If not returned, calculate overdue based on current date
            long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
        }
    }

    // Getters and setters
    public Date getReturnDate() {
        return returnDate;
    }

    public Tape getTape() {
        return tape;
    }
}

/**
 * Represents a rental transaction that encompasses one or more rentals.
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
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days for the rental.
     * @param currentDate The current date used for calculating overdue fees.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double totalOverdueFees = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + totalOverdueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    // Getters and setters
    public Customer getCustomer() {
        return customer;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }
}