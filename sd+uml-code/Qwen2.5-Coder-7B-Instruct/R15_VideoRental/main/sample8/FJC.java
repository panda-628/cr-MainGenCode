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
     * Adds a video tape rental to the customer's list of rentals.
     * @param tape The tape being rented.
     * @param currentDate The current date.
     * @return true if the rental is processed, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Customer has reached the maximum number of rentals.
        }
        
        for (VideoRental rental : rentals) {
            if (rental.isPastDue(currentDate)) {
                return false; // Customer has past-due amount.
            }
        }
        
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available.
        }
        
        VideoRental newRental = new VideoRental(tape, currentDate);
        rentals.add(newRental);
        return true;
    }

    /**
     * Retrieves a list of all tapes rented by the customer that have not been returned.
     * @return A list of tapes.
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
     * Calculates the total past-due amount for the customer's active rentals.
     * @param currentDate The current date.
     * @return The total past-due amount.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDue = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return totalPastDue;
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

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }
}