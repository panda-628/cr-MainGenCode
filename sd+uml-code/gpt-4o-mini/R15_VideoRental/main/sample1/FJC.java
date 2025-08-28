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

    public List<VideoRental> getRentals() {
        return rentals;
    }

    /**
     * Adds a video tape rental if the customer has less than 20 rentals
     * and the tape is available.
     * @param tape The tape to rent.
     * @param currentDate The current date for rental.
     * @return True if rental is processed, otherwise false.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() < 20 && calculateTotalPastDueAmount(currentDate) == 0 && tape.isAvailable(currentDate)) {
            VideoRental rental = new VideoRental(currentDate, tape);
            rentals.add(rental);
            return true;
        }
        return false;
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
     * Calculates the total past due amount for all active rentals of the customer.
     * @param currentDate The current date to calculate overdue amounts.
     * @return Total past due amount rounded to two decimal places.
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

    public String getVideoInformation() {
        return videoInformation;
    }

    /**
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The date to check availability.
     * @return True if the tape is available, otherwise false.
     */
    public boolean isAvailable(Date currentDate) {
        // Assuming we have access to rental records, this should check against them.
        for (VideoRental rental : RentalSystem.getActiveRentals()) {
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

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        // Assuming rental period of 7 days
        this.dueDate = new Date(rentalDate.getTime() + (7 * 24 * 60 * 60 * 1000));
        this.returnDate = null;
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
     * @param currentDate The current date to calculate overdue amount.
     * @return Overdue amount rounded to two decimal places.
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
        
        double overdueFee = overdueDays * 0.50;
        return Math.max(overdueFee, 0);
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
        this.customer = customer;
        this.rentals = rentals;
        this.rentalDate = new Date();
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days for rental.
     * @param currentDate The current date to calculate overdue amounts.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }
}

/**
 * A placeholder for RentalSystem to manage active rentals.
 */
class RentalSystem {
    public static List<VideoRental> getActiveRentals() {
        // This would connect to the database or system managing rentals.
        return new ArrayList<>();
    }
}