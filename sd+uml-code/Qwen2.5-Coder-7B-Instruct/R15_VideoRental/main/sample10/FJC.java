import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a customer.
 */
 class Customer {
    private String id;
    private List<VideoRental> rentals = new ArrayList<>();

    /**
     * Adds a video tape rental to the customer's list of rentals.
     * @param tape The tape to rent.
     * @param currentDate The current date.
     * @return true if the rental is processed, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false;
        }
        if (customerHasOwedAmount()) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        VideoRental rental = new VideoRental(tape, currentDate);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of all tapes rented by the customer that have not been returned.
     * @return List of unreturned tapes.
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
     * Calculates the total past-due amount for all active rentals.
     * @param currentDate The current date.
     * @return Total past-due amount.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDueAmount = 0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return totalPastDueAmount;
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

    private boolean customerHasOwedAmount() {
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a video tape.
 */
 class Tape {
    private String id;
    private String videoInformation;

    /**
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The current date.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null && rental.getTape().getId().equals(id)) {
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
}

/**
 * Represents a video tape rental.
 */
 class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    /**
     * Constructs a new VideoRental.
     * @param tape The tape rented.
     * @param currentDate The current date.
     */
    public VideoRental(Tape tape, Date currentDate) {
        this.dueDate = calculateDueDate(currentDate);
        this.returnDate = null;
        this.tape = tape;
    }

    /**
     * Calculates the due date for the rental.
     * @param currentDate The current date.
     * @return The due date.
     */
    private Date calculateDueDate(Date currentDate) {
        // Assuming due date is 7 days from the current date for simplicity
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentDate);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        return calendar.getTime();
    }

    /**
     * Calculates the past-due amount for the rental itself.
     * @param currentDate The current date.
     * @return The owned past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            return 0;
        }
        long dueTime = dueDate.getTime();
        long currentTime = currentDate.getTime();
        if (currentTime > dueTime) {
            long overdueTime = currentTime - dueTime;
            long overdueDays = TimeUnit.DAYS.convert(overdueTime, TimeUnit.MILLISECONDS);
            return overdueDays * 0.5;
        }
        return 0;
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
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals = new ArrayList<>();
    private Customer customer;

    /**
     * Constructs a new RentalTransaction.
     * @param rentalDate The rental date.
     * @param customer The customer performing the rental.
     */
    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of rental days.
     * @param currentDate The current date.
     * @return The total price.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1;
        double totalDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        return baseRentalFee + totalDueAmount;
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