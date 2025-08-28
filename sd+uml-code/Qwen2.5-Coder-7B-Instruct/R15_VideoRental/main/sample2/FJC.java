import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents a customer in the rental system.
 */
 class Customer {
    private String id;
    private List<VideoRental> rentals = new ArrayList<>();

    /**
     * Adds a video tape rental for the customer.
     * @param tape The tape to be rented.
     * @param currentDate The current date of the rental.
     * @return true if the rental is processed successfully, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) return false;
        if (tape.calculateOwnedPastDueAmount(currentDate) > 0) return false;
        if (!tape.isAvailable(currentDate)) return false;

        VideoRental videoRental = new VideoRental();
        videoRental.setDueDate(new Date(currentDate.getTime() + 7 * 24 * 60 * 60 * 1000)); // 7 days default rental period
        videoRental.setTape(tape);
        rentals.add(videoRental);
        return true;
    }

    /**
     * Retrieves a list of all tapes rented by this customer that have not been returned.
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
     * Calculates the total past-due amount for this customer based on the current date.
     * @param currentDate The current date.
     * @return The total past-due amount.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDueAmount = 0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return BigDecimal.valueOf(totalPastDueAmount).setScale(2, RoundingMode.HALF_UP).doubleValue();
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
 * Represents a video tape in the rental system.
 */
 class Tape {
    private String id;
    private String videoInformation;
    private List<VideoRental> rentedBy = new ArrayList<>();

    /**
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The current date.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : rentedBy) {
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

    public List<VideoRental> getRentedBy() {
        return rentedBy;
    }

    public void setRentedBy(List<VideoRental> rentedBy) {
        this.rentedBy = rentedBy;
    }
}

/**
 * Represents a video rental transaction in the rental system.
 */
 class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    /**
     * Calculates the past-due amount for this rental based on the current date.
     * @param currentDate The current date.
     * @return The past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            long days overdue = (currentDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
            return BigDecimal.valueOf(overdue * 0.5).setScale(2, RoundingMode.HALF_UP).doubleValue();
        } else {
            return 0;
        }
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
        tape.getRentedBy().add(this);
    }
}

/**
 * Represents a rental transaction in the rental system.
 */
 class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    /**
     * Calculates the total price for this rental transaction based on the rental days and the current date.
     * @param rentalDays The number of rental days.
     * @param currentDate The current date.
     * @return The total price.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalOverdueFee = 0;
        for (VideoRental rental : rentals) {
            totalOverdueFee += rental.calculateOwnedPastDueAmount(currentDate);
        }
        totalPrice = baseRentalFee + totalOverdueFee;
        return BigDecimal.valueOf(totalPrice).setScale(2, RoundingMode.HALF_UP).doubleValue();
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