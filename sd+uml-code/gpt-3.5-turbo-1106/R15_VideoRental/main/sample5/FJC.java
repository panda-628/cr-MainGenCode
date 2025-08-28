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

    /**
     * Adds a video tape rental for the customer.
     * @param tape The tape to be rented.
     * @param currentDate The current date of the rental.
     * @return true if the rental is successfully added, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Maximum rentals reached
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false; // Past-due amount exists
        }
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }
        VideoRental rental = new VideoRental(new Date(), tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of unreturned tapes by this customer.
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
     * Calculates the total past-due amount for all rentals of this customer.
     * @param currentDate The current date for calculating overdue fees.
     * @return The total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0;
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
 * Represents a video tape that can be rented.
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
     * @param currentDate The current date to check availability.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Check for any rentals that have not been returned
        return true; // Placeholder for actual availability logic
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
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Date rentalDate, Tape tape) {
        this.dueDate = new Date(rentalDate.getTime() + (7L * 24 * 60 * 60 * 1000)); // 7 days rental period
        this.tape = tape;
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
    }

    /**
     * Calculates the owned past-due amount based on the return date and due date.
     * @param currentDate The current date to calculate overdue fees.
     * @return The total past-due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null && !returnDate.after(dueDate)) {
            return 0.0; // No overdue fee if returned on or before due date
        }
        long overdueDays = (returnDate == null) ? (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24) 
                                                  : (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        return Math.max(0, overdueDays) * 0.5; // Overdue fee calculation
    }

    // Getters and Setters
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
}

/**
 * Represents a rental transaction that includes multiple rentals.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer) {
        this.rentalDate = new Date();
        this.totalPrice = 0.0;
        this.rentals = new ArrayList<>();
        this.customer = customer;
    }

    /**
     * Calculates the total price for the rental transaction including overdue fees.
     * @param rentalDays The number of days the tapes are rented.
     * @param currentDate The current date for calculating overdue fees.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double totalOverdueFee = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + totalOverdueFee;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to two decimal places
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