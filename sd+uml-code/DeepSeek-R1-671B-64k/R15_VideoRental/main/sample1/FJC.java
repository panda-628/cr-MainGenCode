import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a customer of the video rental store.
 */
 class Customer {
    private String id;
    private List<VideoRental> rentals = new ArrayList<>();

    /**
     * Adds a video rental for this customer after validating constraints.
     *
     * @param tape        The tape to be rented
     * @param currentDate The current date (yyyy-MM-dd)
     * @param rentalDays  The number of days for the rental period
     * @return true if rental is successfully added, false otherwise
     * @throws IllegalArgumentException if tape or currentDate is null
     */
    public boolean addVedioTapeRental(Tape tape, LocalDate currentDate, int rentalDays) {
        if (tape == null) {
            throw new IllegalArgumentException("Tape cannot be null");
        }
        if (currentDate == null) {
            throw new IllegalArgumentException("Current date cannot be null");
        }

        // Check constraints
        if (getUnreturnedTapes().size() >= 20) {
            return false;
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }

        // Create and add rental
        VideoRental rental = new VideoRental(tape, currentDate.plusDays(rentalDays));
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves all unreturned tapes for this customer.
     *
     * @return List of unreturned tapes (empty list if none)
     */
    public List<Tape> getUnreturnedTapes() {
        return rentals.stream()
            .filter(rental -> rental.getReturnDate() == null)
            .map(VideoRental::getTape)
            .collect(Collectors.toList());
    }

    /**
     * Calculates total past-due amount for all rentals as of current date.
     *
     * @param currentDate The current date (yyyy-MM-dd)
     * @return Total past-due amount rounded to two decimal places
     * @throws IllegalArgumentException if currentDate is null
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        if (currentDate == null) {
            throw new IllegalArgumentException("Current date cannot be null");
        }
        return rentals.stream()
            .mapToDouble(rental -> rental.calculateOwnedPastDueAmount(currentDate))
            .reduce(0.0, Double::sum);
    }

    // Getters and setters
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
 * Represents a video tape in the inventory.
 */
 class Tape {
    private String id;
    private String videoInformation;
    private VideoRental activeRental;

    /**
     * Checks tape availability for a given date.
     *
     * @param currentDate The date to check availability (yyyy-MM-dd)
     * @return true if available, false otherwise
     * @throws IllegalArgumentException if currentDate is null
     */
    public boolean isAvailable(LocalDate currentDate) {
        if (currentDate == null) {
            throw new IllegalArgumentException("Current date cannot be null");
        }
        return activeRental == null;
    }

    // Getters and setters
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

    public VideoRental getActiveRental() {
        return activeRental;
    }

    void setActiveRental(VideoRental rental) {
        this.activeRental = rental;
    }
}

/**
 * Represents a single video rental instance.
 */
 class VideoRental {
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Tape tape, LocalDate dueDate) {
        this.tape = tape;
        this.dueDate = dueDate;
        if (tape != null && returnDate == null) {
            tape.setActiveRental(this);
        }
    }

    /**
     * Calculates past-due amount as of current date.
     *
     * @param currentDate The current date (yyyy-MM-dd)
     * @return Past-due amount rounded to two decimal places
     * @throws IllegalArgumentException if currentDate is null
     */
    public double calculateOwnedPastDueAmount(LocalDate currentDate) {
        if (currentDate == null) {
            throw new IllegalArgumentException("Current date cannot be null");
        }

        LocalDate effectiveReturnDate = (returnDate != null) ? returnDate : currentDate;
        if (effectiveReturnDate.isAfter(dueDate)) {
            int daysOverdue = Period.between(dueDate, effectiveReturnDate).getDays();
            ownedPastDueAmount = Math.round(daysOverdue * 0.5 * 100) / 100.0;
        } else {
            ownedPastDueAmount = 0.0;
        }
        return ownedPastDueAmount;
    }

    // Getters and setters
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
        if (this.returnDate == null && returnDate != null && tape != null) {
            tape.setActiveRental(null);
        }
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
 * Represents a rental transaction.
 */
 class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals = new ArrayList<>();
    private Customer customer;

    /**
     * Calculates total price for the transaction.
     *
     * @param rentalDays  Number of rental days
     * @param currentDate Transaction date (yyyy-MM-dd)
     * @return Total price rounded to two decimal places
     * @throws IllegalArgumentException if currentDate is null
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        if (currentDate == null) {
            throw new IllegalArgumentException("Current date cannot be null");
        }

        double baseFee = rentalDays * rentals.size() * 1.0;
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = Math.round((baseFee + overdueFees) * 100) / 100.0;
        return totalPrice;
    }

    // Getters and setters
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