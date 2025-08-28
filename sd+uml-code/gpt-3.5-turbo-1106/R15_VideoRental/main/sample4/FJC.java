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
     * Adds a video tape rental for the customer.
     * @param tape The tape to be rented.
     * @param currentDate The current date for the rental.
     * @return true if the rental was successfully added, otherwise false.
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
     * Lists all unreturned tapes rented by the customer.
     * @return A list of all unreturned tapes.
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
        double totalPastDue = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDue * 100.0) / 100.0;
    }
}

/**
 * Represents a video tape with its information.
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
     * @param currentDate The date to check availability.
     * @return true if the tape is available, otherwise false.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if the tape is currently rented and not returned
        for (VideoRental rental : VideoRental.getRentalsByTapeId(id)) {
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
    private Date dueDate;
    private Date returnDate;
    private Tape tape;

    private static List<VideoRental> rentals = new ArrayList<>();

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        // Set due date to 7 days later for example
        this.dueDate = addDays(rentalDate, 7);
        this.returnDate = null;
        rentals.add(this);
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public Tape getTape() {
        return tape;
    }

    public static List<VideoRental> getRentalsByTapeId(String tapeId) {
        List<VideoRental> rentalsForTape = new ArrayList<>();
        for (VideoRental rental : rentals) {
            if (rental.tape.getId().equals(tapeId)) {
                rentalsForTape.add(rental);
            }
        }
        return rentalsForTape;
    }

    /**
     * Calculates the owned past due amount for this rental.
     * @param currentDate The current date for calculating overdue fees.
     * @return The past due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            if (returnDate.compareTo(dueDate) <= 0) {
                return 0.0;
            }
        }

        long overdueDays = (returnDate == null ? (currentDate.getTime() - dueDate.getTime()) : (returnDate.getTime() - dueDate.getTime())) / (1000 * 60 * 60 * 24);
        double overdueFee = overdueDays * 0.5;
        return Math.max(overdueFee, 0);
    }

    private Date addDays(Date date, int days) {
        return new Date(date.getTime() + (days * 24 * 60 * 60 * 1000));
    }
}

/**
 * Represents a rental transaction that includes multiple video rentals.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer) {
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.rentalDate = new Date();
    }

    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        this.totalPrice = baseRentalFee + totalPastDueAmount;
        return Math.round(this.totalPrice * 100.0) / 100.0;
    }
}