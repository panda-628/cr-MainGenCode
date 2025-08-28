import java.util.ArrayList;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;

/**
 * Represents a customer with rental information.
 */
class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a video tape rental for this customer if conditions are met.
     * @param tape The tape to rent.
     * @param currentDate Current date for availability check.
     * @return True if rental is successful, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) return false;
        if (calculateTotalPastDueAmount(currentDate) > 0) return false;
        if (!tape.isAvailable(currentDate)) return false;

        VideoRental rental = new VideoRental(new Date(), new Date());
        rental.setTape(tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves unreturned tapes for this customer.
     * @return List of Tape objects not yet returned.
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
     * Calculates total past-due amount for all rentals.
     * @param currentDate Current date for calculation.
     * @return Total past-due amount.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<VideoRental> getRentals() { return rentals; }
    public void setRentals(List<VideoRental> rentals) { this.rentals = rentals; }
}

/**
 * Represents a tape with video information.
 */
class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    /**
     * Checks if the tape is available for rental.
     * @param currentDate Current date to check availability.
     * @return True if available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : VideoRental.getRentalList()) {
            if (rental.getTape().getId().equals(this.id) && rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getVideoInformation() { return videoInformation; }
    public void setVideoInformation(String videoInformation) { this.videoInformation = videoInformation; }
}

/**
 * Represents a video rental with due and return dates.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;
    private static List<VideoRental> rentalList = new ArrayList<>();

    public VideoRental(Date rentalDate, Date dueDate) {
        this.dueDate = dueDate;
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
        this.tape = null;
        rentalList.add(this);
    }

    /**
     * Calculates past-due amount for this rental.
     * @param currentDate Current date for calculation.
     * @return Past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            if (returnDate.before(dueDate) || returnDate.equals(dueDate)) {
                return 0.0;
            } else {
                long diff = returnDate.getTime() - dueDate.getTime();
                int days = (int) (diff / (24 * 60 * 60 * 1000));
                return Math.round(days * 0.5 * 100.0) / 100.0;
            }
        } else {
            long diff = currentDate.getTime() - dueDate.getTime();
            int days = (int) (diff / (24 * 60 * 60 * 1000));
            return Math.round(days * 0.5 * 100.0) / 100.0;
        }
    }

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public double getOwnedPastDueAmount() { return ownedPastDueAmount; }
    public void setOwnedPastDueAmount(double ownedPastDueAmount) { this.ownedPastDueAmount = ownedPastDueAmount; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public static List<VideoRental> getRentalList() { return rentalList; }
}

/**
 * Represents a rental transaction with total price calculation.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    /**
     * Calculates total price including past-due fees.
     * @param rentalDays Number of days rented.
     * @param currentDate Current date for past-due calculations.
     * @return Total price rounded to two decimals.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseFee = rentalDays * 1.0;
        for (VideoRental rental : rentals) {
            baseFee += rental.calculateOwnedPastDueAmount(currentDate);
        }
        this.totalPrice = Math.round(baseFee * 100.0) / 100.0;
        return totalPrice;
    }

    public Date getRentalDate() { return rentalDate; }
    public void setRentalDate(Date rentalDate) { this.rentalDate = rentalDate; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public List<VideoRental> getRentals() { return rentals; }
    public void setRentals(List<VideoRental> rentals) { this.rentals = rentals; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}