import java.util.ArrayList;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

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

    public String getId() {
        return id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public boolean addVideoTapeRental(Tape tape, String currentDate) throws ParseException {
        // Check if customer has less than 20 rentals
        if (rentals.size() >= 20) {
            return false;
        }

        // Check if customer has any past-due amount
        double pastDue = calculateTotalPastDueAmount(currentDate);
        if (pastDue > 0) {
            return false;
        }

        // Check if tape is available
        if (!tape.isAvailable(currentDate)) {
            return false;
        }

        // Create a new VideoRental and add it
        VideoRental rental = new VideoRental(tape);
        rentals.add(rental);
        return true;
    }

    public List<Tape> getUnreturnedTapes() {
        List<Tape> unreturned = new ArrayList<>();
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getTape());
            }
        }
        return unreturned;
    }

    public double calculateTotalPastDueAmount(String currentDate) throws ParseException {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
    }
}

/**
 * Represents a video tape that can be rented.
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

    public String getVideoInformation() {
        return videoInformation;
    }

    public boolean isAvailable(String currentDate) throws ParseException {
        // Check all VideoRentals to see if this tape is currently rented and not returned
        // (This would typically involve querying a database or collection of all VideoRentals)
        // For simplicity, we'll assume a static list of VideoRentals
        for (VideoRental rental : VideoRental.getActiveRentals()) {
            if (rental.getTape().getId().equals(this.id) && rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a video rental transaction.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;
    private static List<VideoRental> allRentals = new ArrayList<>();

    public VideoRental(Tape tape) {
        this.tape = tape;
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
        allRentals.add(this);
    }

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

    public Tape getTape() {
        return tape;
    }

    public static List<VideoRental> getActiveRentals() {
        return allRentals;
    }

    public double calculateOwnedPastDueAmount(String currentDate) throws ParseException {
        if (returnDate != null) {
            // Already returned, no past due
            return 0.0;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date current = sdf.parse(currentDate);
        Date due = getDueDate();

        if (due == null) {
            // No due date set
            return 0.0;
        }

        if (current.before(due) || current.equals(due)) {
            // Not overdue
            return 0.0;
        }

        long diff = current.getTime() - due.getTime();
        int daysOverdue = (int) (diff / (1000 * 60 * 60 * 24));
        double fee = daysOverdue * 0.5;

        this.ownedPastDueAmount = Math.round(fee * 100.0) / 100.0;
        return this.ownedPastDueAmount;
    }
}

/**
 * Represents a rental transaction with total price calculation.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer, Date rentalDate) {
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double calculateTotalPrice(int rentalDays, String currentDate) throws ParseException {
        double baseFee = rentalDays * 1.0;
        double pastDue = customer.calculateTotalPastDueAmount(currentDate);
        this.totalPrice = baseFee + pastDue;
        return Math.round(this.totalPrice * 100.0) / 100.0;
    }
}