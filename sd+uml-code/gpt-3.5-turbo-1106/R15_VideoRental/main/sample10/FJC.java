import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Calendar;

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
     * Adds a video tape rental if conditions are met.
     * @param tape The tape to be rented.
     * @param currentDate The current date for rental.
     * @return true if rental is successful, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Maximum rentals reached
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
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
     * Calculates the total past-due amount for all rentals.
     * @param currentDate The current date used for calculation.
     * @return Total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0; // Round to two decimal places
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
     * Checks if the tape is available for rental based on current rentals.
     * @param currentDate The current date to check availability.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if there are any active rentals with this tape that have not been returned
        for (VideoRental rental : VideoRental.getAllRentals()) {
            if (rental.getTape().equals(this) && rental.getReturnDate() == null) {
                return false; // Tape is currently rented
            }
        }
        return true;
    }
}

class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private Tape tape;

    private static List<VideoRental> allRentals = new ArrayList<>();

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        this.dueDate = calculateDueDate(rentalDate);
        allRentals.add(this);
    }

    private Date calculateDueDate(Date rentalDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(rentalDate);
        cal.add(Calendar.DAY_OF_MONTH, 7); // Assume rental period is 7 days
        return cal.getTime();
    }

    public Date getDueDate() {
        return dueDate;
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

    /**
     * Calculates the overdue amount for the rental.
     * @param currentDate The current date used for calculation.
     * @return The overdue fee rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        long overdueDays = 0;

        if (returnDate != null) {
            if (returnDate.after(dueDate)) {
                overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            }
        } else {
            overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        }

        double overdueFee = Math.max(overdueDays * 0.5, 0);
        return Math.round(overdueFee * 100.0) / 100.0; // Round to two decimal places
    }

    public static List<VideoRental> getAllRentals() {
        return allRentals;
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
        this.rentalDate = new Date(); // Current date
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays Number of days the tapes are rented for.
     * @param currentDate The current date used for price calculation.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to two decimal places
    }
}