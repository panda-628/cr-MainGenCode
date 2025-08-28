import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;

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
     * Adds a video tape rental if the customer meets the rental conditions.
     * @param tape The tape to rent.
     * @param currentDate The current date for rental processing.
     * @return true if the rental is processed, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Max rentals exceeded
        }
        double pastDueAmount = calculateTotalPastDueAmount(currentDate);
        if (pastDueAmount > 0) {
            return false; // Customer has past due amounts
        }
        
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }

        VideoRental rental = new VideoRental(tape, currentDate);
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
     * Calculates the total past-due amount for the customer.
     * @param currentDate The current date for calculation.
     * @return The total past-due amount.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDue = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return totalPastDue;
    }

    // Getter and Setter for 'id' and 'rentals'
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
 * Represents a video tape in the rental system.
 */
class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    /**
     * Checks if the tape is available for rental.
     * @param currentDate The current date for availability check.
     * @return true if available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if there are any active rentals with a null return date
        for (VideoRental rental : RentalSystem.getActiveRentals(this)) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    // Getter and Setter for 'id' and 'videoInformation'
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
 * Represents a video rental transaction.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private Tape tape;

    public VideoRental(Tape tape, Date rentalDate) {
        this.tape = tape;
        this.dueDate = new Date(rentalDate.getTime() + 7 * 24 * 60 * 60 * 1000); // 7 days rental
        this.returnDate = null;
    }

    /**
     * Calculates the owned past-due amount for the rental.
     * @param currentDate The current date for calculating past-due fees.
     * @return The past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            return 0.0; // Tape has been returned
        }

        long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        if (overdueDays <= 0) {
            return 0.0; // Not overdue
        }
        return Math.round(overdueDays * 0.5 * 100.0) / 100.0; // $0.50 per day
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }
}

/**
 * Represents a rental transaction containing rentals and customer information.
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

    /**
     * Calculates the total price for a rental transaction.
     * @param rentalDays The number of rental days.
     * @param currentDate The current date for calculating overdue fees.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to two decimal places
    }

    // Getter and Setter for rentals and customer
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

/**
 * Dummy class to simulate global rental system operations for demonstration purposes.
 */
class RentalSystem {
    private static List<VideoRental> activeRentals = new ArrayList<>();

    public static void addActiveRental(VideoRental rental) {
        activeRentals.add(rental);
    }

    public static List<VideoRental> getActiveRentals(Tape tape) {
        List<VideoRental> rentalsForTape = new ArrayList<>();
        for (VideoRental rental : activeRentals) {
            if (rental.getTape().equals(tape)) {
                rentalsForTape.add(rental);
            }
        }
        return rentalsForTape;
    }
}