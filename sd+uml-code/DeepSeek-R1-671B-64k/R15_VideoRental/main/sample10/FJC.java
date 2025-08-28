import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a customer in the video rental system.
 */
 class Customer {
    private String id;
    private List<VideoRental> rentals = new ArrayList<>();

    public Customer(String id) {
        this.id = id;
    }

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

    /**
     * Adds a new video tape rental for this customer after validating constraints.
     * 
     * @param tape The tape to be rented
     * @param rentalDays Number of days for rental
     * @param currentDate The current date in "yyyy-MM-dd" format
     * @return true if rental was added successfully, false otherwise
     */
    public boolean addVideoTapeRental(Tape tape, int rentalDays, String currentDate) {
        if (rentals.size() >= 20) {
            return false;
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        
        LocalDate dueDate = LocalDate.parse(currentDate).plusDays(rentalDays);
        VideoRental rental = new VideoRental(tape, dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE));
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves unreturned tapes for this customer.
     * 
     * @return List of unreturned tapes
     */
    public List<Tape> getUnreturnedTapes() {
        return rentals.stream()
            .filter(rental -> rental.getReturnDate() == null)
            .map(VideoRental::getTape)
            .collect(Collectors.toList());
    }

    /**
     * Calculates the total past due amount for all rentals.
     * 
     * @param currentDate The current date in "yyyy-MM-dd" format
     * @return Total past due amount rounded to 2 decimal places
     */
    public double calculateTotalPastDueAmount(String currentDate) {
        return rentals.stream()
            .mapToDouble(rental -> rental.calculateOwnedPastDueAmount(currentDate))
            .sum();
    }
}

/**
 * Represents a video tape in the inventory.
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
     * Checks if the tape is available for rental on a given date.
     * 
     * @param currentDate The date to check availability in "yyyy-MM-dd" format
     * @return true if available, false otherwise
     */
    public boolean isAvailable(String currentDate) {
        // Availability depends on active rentals from the entire system
        // This implementation assumes external tracking of rentals
        return true; // Simplified for core logic demonstration
    }
}

/**
 * Represents a video rental transaction for a customer.
 */
 class VideoRental {
    private String dueDate;
    private String returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Tape tape, String dueDate) {
        this.tape = tape;
        this.dueDate = dueDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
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

    /**
     * Calculates the past due amount for this rental.
     * 
     * @param currentDate The current date in "yyyy-MM-dd" format
     * @return Past due amount rounded to 2 decimal places
     */
    public double calculateOwnedPastDueAmount(String currentDate) {
        LocalDate due = LocalDate.parse(dueDate);
        LocalDate now = LocalDate.parse(currentDate);
        long overdueDays = 0;

        if (returnDate != null) {
            LocalDate returnLocalDate = LocalDate.parse(returnDate);
            if (returnLocalDate.isAfter(due)) {
                overdueDays = ChronoUnit.DAYS.between(due, returnLocalDate);
            }
        } else {
            if (now.isAfter(due)) {
                overdueDays = ChronoUnit.DAYS.between(due, now);
            }
        }

        double fee = overdueDays * 0.5;
        ownedPastDueAmount = Math.round(fee * 100.0) / 100.0;
        return ownedPastDueAmount;
    }
}

/**
 * Represents a complete rental transaction.
 */
 class RentalTransaction {
    private String rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals = new ArrayList<>();
    private Customer customer;

    public RentalTransaction(Customer customer, String rentalDate) {
        this.customer = customer;
        this.rentalDate = rentalDate;
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(String rentalDate) {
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
     * Calculates the total price for this rental transaction.
     * 
     * @param rentalDays Number of days for rental
     * @param currentDate The current date in "yyyy-MM-dd" format
     * @return Total price rounded to 2 decimal places
     */
    public double calculateTotalPrice(int rentalDays, String currentDate) {
        double baseFee = rentals.size() * rentalDays * 1.0;
        double pastDue = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = Math.round((baseFee + pastDue) * 100.0) / 100.0;
        return totalPrice;
    }
}