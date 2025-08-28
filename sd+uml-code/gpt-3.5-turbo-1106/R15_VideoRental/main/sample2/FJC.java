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

    public void setId(String id) {
        this.id = id;
    }

    /**
     * Adds a video tape rental for the customer.
     * @param tape The tape to be rented.
     * @param currentDate The current date to check availability.
     * @return true if the rental is successfully added, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Maximum rentals reached
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false; // Customer has past-due amount
        }
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }
        
        VideoRental rental = new VideoRental(currentDate, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of unreturned tapes for the customer.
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
     * @param currentDate The current date to check overdue amounts.
     * @return The total past due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
    }

    // Getter and Setter for rentals
    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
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
     * Checks if the tape is available for renting.
     * @param currentDate The current date to check availability.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check for active rentals without a return date
        for (VideoRental rental : VideoRental.getActiveRentals(this)) {
            if (rental.getReturnDate() == null) {
                return false; // Tape is currently rented out
            }
        }
        return true; // Tape is available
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
        // Set due date to 7 days after rental date for example
        this.dueDate = new Date(rentalDate.getTime() + (7 * 24 * 60 * 60 * 1000)); // 7 days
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
     * Calculates the overdue amount for the rental.
     * @param currentDate The date to check against the due date.
     * @return The overdue fee, rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        long overdueDays = 0;
        if (returnDate == null) {
            overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        } else if (returnDate.after(dueDate)) {
            overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        }
        return Math.max(0, overdueDays * 0.5);
    }

    // Static method to return active rentals for a tape
    public static List<VideoRental> getActiveRentals(Tape tape) {
        // This method should access a global service or repository to get active rentals
        // This is a stub implementation. In practice, it would retrieve from a database or similar.
        return new ArrayList<>();
    }
}

/**
 * Represents a rental transaction consisting of multiple video rentals.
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
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    // Getters and Setters
    public Date getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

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