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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20 || calculateTotalPastDueAmount(currentDate) > 0) {
            return false; // Customer cannot rent more tapes
        }
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }
        VideoRental rental = new VideoRental(currentDate, tape);
        rentals.add(rental);
        return true; // Tape rental added successfully
    }

    public List<Tape> getUnreturnedTapes() {
        List<Tape> unreturnedTapes = new ArrayList<>();
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getTape());
            }
        }
        return unreturnedTapes;
    }

    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return total;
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
     * @param currentDate The current date to check availability against.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if the tape is involved in any active rental
        for (VideoRental rental : VideoRental.getActiveRentals()) {
            if (rental.getTape() == this && rental.getReturnDate() == null) {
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
    private static List<VideoRental> activeRentals = new ArrayList<>();

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        this.dueDate = calculateDueDate(rentalDate);
        this.returnDate = null;
        activeRentals.add(this);
    }

    private Date calculateDueDate(Date rentalDate) {
        // Assuming rentals are due in 7 days
        long dueMillis = rentalDate.getTime() + (7L * 24 * 60 * 60 * 1000);
        return new Date(dueMillis);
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
     * Calculates the past due amount for this video rental.
     * @param currentDate The current date to calculate the overdue amount.
     * @return The total past due amount, rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        double overdueAmount = 0.0;
        if (returnDate != null) {
            if (returnDate.after(dueDate)) {
                long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
                overdueAmount = overdueDays * 0.5;
            }
        } else {
            long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
            if (overdueDays > 0) {
                overdueAmount = overdueDays * 0.5;
            }
        }
        return Math.round(overdueAmount * 100.0) / 100.0; // Round to two decimal places
    }

    public static List<VideoRental> getActiveRentals() {
        return activeRentals;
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
        this.rentalDate = new Date();
        this.rentals = rentals;
        this.customer = customer;
        this.totalPrice = calculateTotalPrice();
    }

    /**
     * Calculates the total price for the rental transaction.
     * @return The total price, rounded to two decimal places.
     */
    public double calculateTotalPrice() {
        int rentalDays = 7; // Assuming a standard rental period
        double baseRentalFee = rentalDays * 1.0;
        double overdueFees = customer.calculateTotalPastDueAmount(new Date());
        totalPrice = baseRentalFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to two decimal places
    }
}