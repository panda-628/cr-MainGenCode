import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can rent videos.
 */
class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a video tape rental for this customer if all conditions are met.
     * 
     * @param tape      The tape to rent
     * @param currentDate The current date
     * @return True if rental is successful, false otherwise
     */
    public boolean addVideoTapeRental(Tape tape, LocalDate currentDate) {
        if (rentals.size() >= 20) {
            return false;
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }

        VideoRental rental = new VideoRental(tape, currentDate.plusDays(1)); // Due date is next day
        this.rentals.add(rental);
        tape.getVideoRental().add(rental); // Bidirectional relationship
        return true;
    }

    /**
     * Retrieves a list of tapes that have not been returned by this customer.
     * 
     * @return List of unreturned tapes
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
     * 
     * @param currentDate The current date to check against due dates
     * @return Total past-due amount
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        double total = 0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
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

/**
 * Represents a video tape that can be rented.
 */
class Tape {
    private String id;
    private String videoInformation;
    private List<VideoRental> videoRentals;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
        this.videoRentals = new ArrayList<>();
    }

    /**
     * Checks if the tape is available for rental on the given date.
     * 
     * @param currentDate The date to check availability
     * @return True if available, false otherwise
     */
    public boolean isAvailable(LocalDate currentDate) {
        for (VideoRental rental : videoRentals) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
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

    public List<VideoRental> getVideoRentals() {
        return videoRentals;
    }

    public void setVideoRentals(List<VideoRental> videoRentals) {
        this.videoRentals = videoRentals;
    }
}

/**
 * Represents a single video rental transaction.
 */
class VideoRental {
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Tape tape, LocalDate dueDate) {
        this.tape = tape;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
        tape.getVideoRentals().add(this); // Bidirectional relationship
    }

    /**
     * Calculates the past-due amount for this rental.
     * 
     * @param currentDate The current date to check against due date
     * @return The past-due amount
     */
    public double calculateOwnedPastDueAmount(LocalDate currentDate) {
        if (returnDate != null) {
            if (returnDate.isBefore(dueDate) || returnDate.equals(dueDate)) {
                return 0.0;
            } else {
                long overdueDays = java.time.temporal.ChronoUnit.DAYS.between(dueDate, returnDate);
                return overdueDays * 0.5;
            }
        } else {
            long overdueDays = java.time.temporal.ChronoUnit.DAYS.between(dueDate, currentDate);
            return overdueDays * 0.5;
        }
    }

    // Getters and Setters
    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    public void setOwnedPastDueAmount(double ownedPastDueAmount) {
        this.ownedPastDueAmount = ownedPastDueAmount;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }
}

/**
 * Represents a rental transaction containing multiple video rentals.
 */
class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer, LocalDate rentalDate) {
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    /**
     * Calculates the total price for this rental transaction.
     * 
     * @param rentalDays The number of days the videos are rented
     * @param currentDate The current date to check for overdue amounts
     * @return The total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        double baseFee = rentalDays * 1.0;
        double overdueFees = 0.0;
        
        for (VideoRental rental : rentals) {
            overdueFees += rental.calculateOwnedPastDueAmount(currentDate);
        }
        
        totalPrice = baseFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    // Getters and Setters
    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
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