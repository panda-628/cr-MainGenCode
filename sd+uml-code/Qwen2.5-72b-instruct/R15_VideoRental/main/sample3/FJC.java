import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
     * Adds a video tape rental to the customer's account.
     * @param tape The tape to be rented.
     * @param currentDate The current date.
     * @return True if the rental is processed, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, LocalDate currentDate) {
        if (rentals.size() >= 20) {
            return false;
        }
        double pastDueAmount = calculateTotalPastDueAmount(currentDate);
        if (pastDueAmount > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        VideoRental rental = new VideoRental(tape, currentDate);
        rentals.add(rental);
        tape.addRental(rental);
        return true;
    }

    /**
     * Retrieves a list of all unreturned tapes for the customer.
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
     * Calculates the total past-due amount for all active rentals of the customer.
     * @param currentDate The current date.
     * @return The total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        double totalPastDueAmount = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDueAmount * 100.0) / 100.0;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }
}

/**
 * Represents a video tape in the rental system.
 */
class Tape {
    private String id;
    private String videoInformation;
    private List<VideoRental> rentals;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
        this.rentals = new ArrayList<>();
    }

    /**
     * Checks if the tape is available for rental.
     * @param currentDate The current date.
     * @return True if the tape is available, false otherwise.
     */
    public boolean isAvailable(LocalDate currentDate) {
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a rental to the tape's list of rentals.
     * @param rental The rental to be added.
     */
    public void addRental(VideoRental rental) {
        rentals.add(rental);
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }
}

/**
 * Represents a video rental transaction.
 */
class VideoRental {
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double ownedPastDueAmount;
    private Tape tape;
    private Customer customer;

    public VideoRental(Tape tape, LocalDate dueDate) {
        this.tape = tape;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
    }

    /**
     * Calculates the past-due amount for the rental.
     * @param currentDate The current date.
     * @return The past-due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(LocalDate currentDate) {
        if (returnDate == null) {
            returnDate = currentDate;
        }
        if (returnDate.isBefore(dueDate) || returnDate.isEqual(dueDate)) {
            return 0.0;
        }
        long overdueDays = returnDate.toEpochDay() - dueDate.toEpochDay();
        double overdueFee = overdueDays * 0.5;
        return Math.round(overdueFee * 100.0) / 100.0;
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
        this.ownedPastDueAmount = calculateOwnedPastDueAmount(returnDate);
    }

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

/**
 * Represents a rental transaction in the video rental system.
 */
class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(LocalDate rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days the tapes are rented.
     * @param currentDate The current date.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        double totalPrice = baseRentalFee + totalPastDueAmount;
        this.totalPrice = Math.round(totalPrice * 100.0) / 100.0;
        return this.totalPrice;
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

    /**
     * Adds a video rental to the transaction.
     * @param rental The rental to be added.
     */
    public void addRental(VideoRental rental) {
        rentals.add(rental);
        rental.setCustomer(customer);
    }
}