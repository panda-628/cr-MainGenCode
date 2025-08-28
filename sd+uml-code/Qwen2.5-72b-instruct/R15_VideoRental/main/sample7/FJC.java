import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.math.BigDecimal;
import java.math.RoundingMode;

 class Customer {
    private String id;
    private List<VideoRental> rentals = new ArrayList<>();

    public Customer(String id) {
        this.id = id;
    }

    /**
     * Add a video tape rental to the customer's account.
     * @param tape The tape to be rented.
     * @param currentDate The current date.
     * @return true if the rental is processed successfully, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false;
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        VideoRental rental = new VideoRental(tape, currentDate);
        rentals.add(rental);
        tape.setRental(rental);
        return true;
    }

    /**
     * Get a list of unreturned tapes for the customer.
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
     * Calculate the total past-due amount for the customer.
     * @param currentDate The current date.
     * @return The total past-due amount.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDueAmount = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return roundToTwoDecimalPlaces(totalPastDueAmount);
    }

    private double roundToTwoDecimalPlaces(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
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

 class Tape {
    private String id;
    private String videoInformation;
    private VideoRental rental;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    /**
     * Check if the tape is available for rental.
     * @param currentDate The current date.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        if (rental == null) {
            return true;
        }
        return rental.getReturnDate() != null;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    public void setVideoInformation(String videoInformation) {
        this.videoInformation = videoInformation;
    }

    public VideoRental getRental() {
        return rental;
    }

    public void setRental(VideoRental rental) {
        this.rental = rental;
    }
}

 class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Tape tape, Date currentDate) {
        this.tape = tape;
        this.dueDate = addDays(currentDate, 7); // Assuming a 7-day rental period
    }

    /**
     * Calculate the past-due amount for the video rental.
     * @param currentDate The current date.
     * @return The past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null && returnDate.compareTo(dueDate) <= 0) {
            return 0.0;
        }
        int overdueDays = 0;
        if (returnDate == null) {
            overdueDays = daysBetween(dueDate, currentDate);
        } else {
            overdueDays = daysBetween(dueDate, returnDate);
        }
        return roundToTwoDecimalPlaces(overdueDays * 0.5);
    }

    private Date addDays(Date date, int days) {
        long time = date.getTime();
        time += (days * 24 * 60 * 60 * 1000);
        return new Date(time);
    }

    private int daysBetween(Date startDate, Date endDate) {
        long start = startDate.getTime();
        long end = endDate.getTime();
        return (int) ((end - start) / (1000 * 60 * 60 * 24));
    }

    private double roundToTwoDecimalPlaces(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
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

 class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals = new ArrayList<>();
    private Customer customer;

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
    }

    /**
     * Calculate the total price for the rental transaction.
     * @param rentalDays The number of days the tapes are rented.
     * @param currentDate The current date.
     * @return The total price.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDueAmount = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        totalPrice = baseRentalFee + totalPastDueAmount;
        return roundToTwoDecimalPlaces(totalPrice);
    }

    private double roundToTwoDecimalPlaces(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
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