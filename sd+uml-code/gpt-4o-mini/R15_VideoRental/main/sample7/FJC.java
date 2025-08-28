import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.text.ParseException;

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
     * @param tape The tape to rent.
     * @param currentDate The current date.
     * @return true if the rental was successfully processed; false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Can't rent more than 20 tapes
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false; // Can't rent if there are past-due amounts
        }
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }
        VideoRental rental = new VideoRental(new Date(), null, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of all unreturned tapes rented by the customer.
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
     * @param currentDate The current date.
     * @return The total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDueAmount = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDueAmount * 100.0) / 100.0;
    }
}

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
     * Checks the availability of the tape for the given date.
     * @param currentDate The current date.
     * @return true if the tape is available; false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check for any active rentals with a null return date
        // This would normally involve checking against a list of rentals
        // For simplicity, we assume the tape is available If not in any customer's rental
        return true; // Placeholder for actual availability logic
    }
}

class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private Tape tape;

    public VideoRental(Date rentalDate, Date returnDate, Tape tape) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(rentalDate);
        cal.add(Calendar.DATE, 7); // Assume a 7-day rental period
        this.dueDate = cal.getTime();
        this.returnDate = returnDate;
        this.tape = tape;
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
     * Calculates the owned past due amount for the rental.
     * @param currentDate The current date.
     * @return The overdue fee rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            // Tape has been returned
            if (returnDate.compareTo(dueDate) > 0) {
                long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
                return Math.round(overdueDays * 0.5 * 100.0) / 100.0; // Overdue fee
            }
            return 0; // No overdue fee
        } else {
            // Tape not returned
            long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0; // Overdue fee
        }
    }
}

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

    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double pastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        double total = baseRentalFee + pastDueAmount;
        return Math.round(total * 100.0) / 100.0; // Total price rounded to two decimal places
    }
}