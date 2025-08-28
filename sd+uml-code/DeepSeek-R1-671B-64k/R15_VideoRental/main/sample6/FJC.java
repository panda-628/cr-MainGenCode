import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Represents a video tape available for rental.
 */
 class Tape {
    private String id;
    private String videoInformation;
    private List<VideoRental> rentals = new ArrayList<>();

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getVideoInformation() { return videoInformation; }
    public void setVideoInformation(String videoInformation) { this.videoInformation = videoInformation; }
    public List<VideoRental> getRentals() { return rentals; }

    /**
     * Add a video rental to this tape's rental history.
     * @param rental The video rental to add
     */
    public void addRental(VideoRental rental) {
        rentals.add(rental);
    }

    /**
     * Remove a video rental from this tape's rental history.
     * @param rental The video rental to remove
     */
    public void removeRental(VideoRental rental) {
        rentals.remove(rental);
    }

    /**
     * Check tape availability for a given date.
     * A tape is unavailable if it belongs to any active rental (return date is null).
     * @param currentDate The date to check availability for
     * @return true if available, false otherwise
     */
    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a video rental transaction for a specific tape.
 */
 class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;
    private Customer customer;
    private RentalTransaction rentalTransaction;

    public VideoRental(Tape tape, Date dueDate) {
        this.tape = tape;
        this.dueDate = dueDate;
    }

    // Getters and setters
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public double getOwnedPastDueAmount() { return ownedPastDueAmount; }
    public void setOwnedPastDueAmount(double ownedPastDueAmount) { this.ownedPastDueAmount = ownedPastDueAmount; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) {
        if (this.tape != null) {
            this.tape.removeRental(this);
        }
        this.tape = tape;
        if (tape != null) {
            tape.addRental(this);
        }
    }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public RentalTransaction getRentalTransaction() { return rentalTransaction; }
    public void setRentalTransaction(RentalTransaction rentalTransaction) { this.rentalTransaction = rentalTransaction; }

    /**
     * Calculate the past-due amount for this video rental.
     * If return date ≤ due date → overdue amount = 0.
     * If return date > due date → overdue fee = (return date - due date in days) × $0.5.
     * If not returned → overdue fee = (current date – due date in days) × $0.50.
     * @param currentDate The current date for calculation
     * @return Overdue fee rounded to two decimal places
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        Date comparisonDate = (returnDate != null) ? returnDate : currentDate;
        if (comparisonDate.before(dueDate) || comparisonDate.equals(dueDate)) {
            ownedPastDueAmount = 0.0;
            return 0.0;
        }
        
        long diffMillis = comparisonDate.getTime() - dueDate.getTime();
        long diffDays = TimeUnit.DAYS.convert(diffMillis, TimeUnit.MILLISECONDS);
        double fee = diffDays * 0.5;
        ownedPastDueAmount = Math.round(fee * 100.0) / 100.0;
        return ownedPastDueAmount;
    }
}

/**
 * Represents a customer who can rent video tapes.
 */
 class Customer {
    private String id;
    private List<VideoRental> rentals = new ArrayList<>();

    public Customer(String id) {
        this.id = id;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<VideoRental> getRentals() { return rentals; }

    /**
     * Add a video rental to this customer's rentals.
     * Maintains bidirectional relationship with VideoRental.
     * @param rental The video rental to add
     */
    public void addRental(VideoRental rental) {
        rentals.add(rental);
        rental.setCustomer(this);
    }

    /**
     * Remove a video rental from this customer's rentals.
     * Maintains bidirectional relationship with VideoRental.
     * @param rental The video rental to remove
     */
    public void removeRental(VideoRental rental) {
        rentals.remove(rental);
        rental.setCustomer(null);
    }

    /**
     * Add a video tape rental after verifying constraints.
     * @param tape The tape to rent
     * @param currentDate The current date for validation
     * @return true if rental added successfully, false otherwise
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (getUnreturnedTapes().size() >= 20) return false;
        if (calculateTotalPastDueAmount(currentDate) > 0) return false;
        if (!tape.isAvailable(currentDate)) return false;
        return true;
    }

    /**
     * List unreturned tapes for this customer.
     * @return List of unreturned tapes (empty if none)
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
     * Calculate total past-due amount for all rentals.
     * @param currentDate The current date for calculation
     * @return Total overdue amount rounded to two decimal places
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
    }
}

/**
 * Represents a rental transaction containing multiple video rentals.
 */
 class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals = new ArrayList<>();
    private Customer customer;

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
    }

    // Getters and setters
    public Date getRentalDate() { return rentalDate; }
    public void setRentalDate(Date rentalDate) { this.rentalDate = rentalDate; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public List<VideoRental> getRentals() { return rentals; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    /**
     * Add a video rental to this transaction.
     * Maintains bidirectional relationships.
     * @param rental The video rental to add
     */
    public void addRental(VideoRental rental) {
        rentals.add(rental);
        rental.setRentalTransaction(this);
        if (!customer.getRentals().contains(rental)) {
            customer.addRental(rental);
        }
    }

    /**
     * Calculate total price for this rental transaction.
     * Base fee = rentalDays × $1 per tape per day.
     * Total = base fee + customer's total past due amount.
     * @param rentalDays Number of rental days
     * @param currentDate Current date for overdue calculation
     * @return Total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseFee = rentals.size() * rentalDays * 1.0;
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }
}