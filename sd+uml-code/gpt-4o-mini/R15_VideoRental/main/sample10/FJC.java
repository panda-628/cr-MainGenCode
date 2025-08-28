import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Calendar;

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
     * Adds a video tape rental for the customer if all conditions are met.
     * 
     * @param tape The tape to be rented.
     * @param currentDate The current date for rental processing.
     * @return true if rental is successfully added, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Max rentals reached
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false; // Customer has past-due amounts
        }
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }
        
        VideoRental rental = new VideoRental(currentDate, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of all tapes that have not been returned.
     * 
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
     * Calculates the total past due amount for the customer's active rentals.
     * 
     * @param currentDate The current date for overdue calculation.
     * @return Total past due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDue = 0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDue * 100.0) / 100.0; // Round to two decimal places
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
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
     * Checks if the tape is available for rental based on current rentals.
     * 
     * @param currentDate The current date for availability checking.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if this tape is part of any active rentals
        // Implement logic to check against rentals
        // For simplicity, this method assumes no rentals are present for this implementation.
        return true;
    }

    // Getters and Setters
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
    private Date rentalDate;
    private Date returnDate;
    private Tape tape;

    public VideoRental(Date rentalDate, Tape tape) {
        this.rentalDate = rentalDate;
        this.tape = tape;
        this.returnDate = null; // Initially, the tape is not returned
    }

    /**
     * Calculates the past due amount for this rental.
     * 
     * @param currentDate The current date for overdue calculation.
     * @return The past due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        Calendar dueCalendar = Calendar.getInstance();
        dueCalendar.setTime(rentalDate);
        dueCalendar.add(Calendar.DAY_OF_MONTH, 7); // For example, due in 7 days
        Date dueDate = dueCalendar.getTime();

        if (returnDate != null) {
            if (returnDate.compareTo(dueDate) <= 0) {
                return 0; // No overdue
            } else {
                long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
                return Math.round(overdueDays * 0.5 * 100.0) / 100.0; // Overdue fee
            }
        } else {
            long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0; // Overdue fee
        }
    }

    // Getters and Setters
    public Date getRentalDate() {
        return rentalDate;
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
}

/**
 * Represents a rental transaction which includes multiple video rentals.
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
        this.totalPrice = 0.0;
    }

    /**
     * Calculates the total price for the rental transaction.
     * 
     * @param rentalDays The number of days the tapes are rented for.
     * @param currentDate The current date for price calculation.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double pastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + pastDueAmount;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to two decimal places
    }

    // Getters and Setters
    public Date getRentalDate() {
        return rentalDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }
}