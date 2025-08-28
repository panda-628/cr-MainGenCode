import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Iterator;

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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    /**
     * Adds a video tape rental for the customer.
     * 
     * @param tape The tape to be rented.
     * @param currentDate The current date for rental processing.
     * @return true if the rental is successfully processed; false otherwise.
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
     * Calculates the total past due amount for the customer's rentals.
     * 
     * @param currentDate The current date used to calculate overdue fees.
     * @return The total amount of overdue fees.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return total;
    }

    /**
     * Retrieves a list of unreturned tapes for the customer.
     * 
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

    /**
     * Checks if the tape is available for rental.
     * 
     * @param currentDate The current date to check availability against.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if there are any active rentals for this tape
        return true; // Logic to check against active rentals should be implemented
    }
}

/**
 * Represents a video rental transaction.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private Tape tape;

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        // Assuming rental period is 7 days; adjust as needed
        this.dueDate = addDays(rentalDate, 7);
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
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

    /**
     * Calculates the owned past due amount for this rental.
     * 
     * @param currentDate The current date for calculating overdue fees.
     * @return The overdue amount, rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        long overdueDays = 0;
        if (returnDate == null) {
            overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        } else if (returnDate.after(dueDate)) {
            overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        }

        return Math.max(0, overdueDays) * 0.5;
    }

    private Date addDays(Date date, int days) {
        long milliseconds = date.getTime();
        milliseconds += days * 24 * 60 * 60 * 1000;
        return new Date(milliseconds);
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

    public RentalTransaction(Customer customer) {
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.rentalDate = new Date();
    }

    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDue = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + totalPastDue;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to two decimal places
    }
}