import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a customer who can rent videos.
 */
class Customer {
    private String id;
    private List<VideoRental> rentals;

    /**
     * Constructs a new Customer with the given ID.
     * @param id The customer's unique identifier.
     */
    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a video tape rental to this customer's account if all conditions are met.
     * @param tape The tape to rent.
     * @param currentDate The current date for checking availability and due dates.
     * @return True if the rental was successfully added, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        // Check if customer has less than 20 rentals
        if (rentals.size() >= 20) {
            return false;
        }
        
        // Check if customer has any outstanding past-due amounts
        double totalPastDue = calculateTotalPastDueAmount(currentDate);
        if (totalPastDue > 0) {
            return false;
        }
        
        // Check if the tape is available
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        
        // Create a new VideoRental
        VideoRental rental = new VideoRental(new Date(), new Date(), 0.0, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of tapes that this customer has not yet returned.
     * @return A list of Tape objects that are currently rented by this customer.
     */
    public List<Tape> getUnreturnedTapes() {
        List<Tape> unreturned = new ArrayList<>();
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getTape());
            }
        }
        return unreturned;
    }

    /**
     * Calculates the total past-due amount for all of this customer's rentals.
     * @param currentDate The current date to calculate overdue fees against.
     * @return The total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<VideoRental> getRentals() { return rentals; }
    public void setRentals(List<VideoRental> rentals) { this.rentals = rentals; }
}

/**
 * Represents a video tape that can be rented.
 */
class Tape {
    private String id;
    private String videoInformation;

    /**
     * Constructs a new Tape with the given ID and video information.
     * @param id The tape's unique identifier.
     * @param videoInformation Description or title of the video.
     */
    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    /**
     * Checks if this tape is available for rental on the given date.
     * @param currentDate The date to check availability for.
     * @return True if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Assuming there's a way to access all VideoRental instances
        // For demonstration, we'll check through a list of rentals
        for (VideoRental rental : VideoRental.getActiveRentals()) {
            if (rental.getTape().getId().equals(this.id) && rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getVideoInformation() { return videoInformation; }
    public void setVideoInformation(String videoInformation) { this.videoInformation = videoInformation; }
}

/**
 * Represents a rental of a video tape.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    /**
     * Constructs a new VideoRental with the given parameters.
     * @param dueDate The date by which the tape should be returned.
     * @param tape The tape being rented.
     */
    public VideoRental(Date dueDate, Date returnDate, double ownedPastDueAmount, Tape tape) {
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.ownedPastDueAmount = ownedPastDueAmount;
        this.tape = tape;
    }

    /**
     * Calculates the past-due amount for this rental based on the current date.
     * @param currentDate The date to calculate against.
     * @return The past-due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            // Already returned, no past-due
            return 0.0;
        }
        
        long overdueDays = calculateOverdueDays(dueDate, currentDate);
        double fee = overdueDays * 0.5;
        return Math.round(fee * 100.0) / 100.0;
    }

    private long calculateOverdueDays(Date dueDate, Date currentDate) {
        // Implement date difference calculation
        // This is a simplified example
        return (currentDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
    }

    // Getters and Setters
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public double getOwnedPastDueAmount() { return ownedPastDueAmount; }
    public void setOwnedPastDueAmount(double ownedPastDueAmount) { this.ownedPastDueAmount = ownedPastDueAmount; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }

    // For demonstration purposes, a static list of active rentals
    private static List<VideoRental> activeRentals = new ArrayList<>();
    public static List<VideoRental> getActiveRentals() { return activeRentals; }
}

/**
 * Represents a rental transaction.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    /**
     * Constructs a new RentalTransaction with the given parameters.
     * @param rentalDate The date the transaction was made.
     * @param customer The customer involved in the transaction.
     */
    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
    }

    /**
     * Calculates the total price for this transaction.
     * @param rentalDays The number of days the videos were rented.
     * @param currentDate The current date to calculate past-due fees.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseFee = rentalDays * 1.0;
        double pastDueFees = 0.0;
        
        for (VideoRental rental : rentals) {
            pastDueFees += rental.calculateOwnedPastDueAmount(currentDate);
        }
        
        totalPrice = baseFee + pastDueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    // Getters and Setters
    public Date getRentalDate() { return rentalDate; }
    public void setRentalDate(Date rentalDate) { this.rentalDate = rentalDate; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public List<VideoRental> getRentals() { return rentals; }
    public void setRentals(List<VideoRental> rentals) { this.rentals = rentals; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}