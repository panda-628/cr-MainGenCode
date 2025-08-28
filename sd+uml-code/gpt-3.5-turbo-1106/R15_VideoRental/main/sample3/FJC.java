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

    /**
     * Adds a video tape rental for the customer if conditions are met.
     * @param tape The tape to be rented.
     * @param currentDate The current date for rental processing.
     * @return true if the rental was added successfully, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Customer cannot have more than 20 rentals
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false; // Customer has past due amounts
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
     * Calculates the total past-due amount for the customer's rentals.
     * @param currentDate The current date for calculations.
     * @return The total past-due amount, rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0; // Round to two decimal places
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
     * Checks if the tape is available for rental.
     * @param currentDate The current date for checking availability.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check if tape is part of any active rental without a return date
        // Assume we have access to a list of rentals (this could be passed or checked via a manager class)
        // For simplicity, we'll return true as a stub here
        return true; // This would involve checking against active rentals
    }

    // Getters and Setters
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

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        // Set due date for 7 days from rentalDate (for example)
        this.dueDate = addDays(rentalDate, 7);
    }

    /**
     * Calculates the past-due amount for the rental.
     * @param currentDate The current date for calculations.
     * @return The amount owed, rounded to two decimal places.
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
        return Math.max(0, overdueDays * 0.5); // No negative amounts
    }

    // Helper to add days to a date
    private Date addDays(Date date, int days) {
        long milliseconds = date.getTime() + (days * 24 * 60 * 60 * 1000);
        return new Date(milliseconds);
    }

    // Getters and Setters
    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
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
}

/**
 * Represents a rental transaction record.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer, List<VideoRental> rentals, Date rentalDate) {
        this.customer = customer;
        this.rentals = rentals;
        this.rentalDate = rentalDate;
        this.totalPrice = calculateTotalPrice(rentals.size(), rentalDate);
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days the tapes are rented for.
     * @param currentDate The current date for calculations.
     * @return The total price, rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        return Math.round((baseRentalFee + overdueFees) * 100.0) / 100.0; // Round to two decimal places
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