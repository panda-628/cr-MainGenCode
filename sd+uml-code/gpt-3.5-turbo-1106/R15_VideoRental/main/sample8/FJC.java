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
     * @param tape The tape to rent.
     * @param currentDate The current date for the rental.
     * @return True if the rental is added successfully, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Maximum rentals exceeded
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
     * Lists all unreturned tapes for the customer.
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
     * Calculates the total past due amount for the customer.
     * @param currentDate The current date to check for overdue rentals.
     * @return The total past due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDue = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDue * 100.0) / 100.0; // Round to 2 decimal places
    }

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }
}

/**
 * Represents a tape available for rental.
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
     * @param currentDate The current date.
     * @return True if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Implement the logic to check if the tape is part of any active rentals
        return true; // Placeholder for actual logic
    }

    // Getter and Setter methods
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
        // Assume rental for 7 days
        this.dueDate = new Date(rentalDate.getTime() + (7 * 24 * 60 * 60 * 1000)); // 7 days from rental
    }

    /**
     * Calculates the amount owed for past due rentals.
     * @param currentDate The current date to check for overdue.
     * @return The overdue amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        long overdueDays = 0;
        if (returnDate == null) {
            overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        } else if (returnDate.after(dueDate)) {
            overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        }
        return Math.max(overdueDays * 0.5, 0); // Calculate fee, ensure it is not negative
    }

    // Getter and Setter methods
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
 * Represents a rental transaction that includes multiple video rentals.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer) {
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.rentalDate = new Date(); // Default to current date
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days the tapes were rented.
     * @param currentDate The current date to calculate overdue fees.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to 2 decimal places
    }

    // Getter and Setter methods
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