import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * Represents a customer who can rent video tapes.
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
     * @param tape The tape to rent.
     * @param currentDate The current date.
     * @return True if rental is successful, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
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
        VideoRental rental = new VideoRental(new Date(), null, 0.0, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of tapes that have not been returned by this customer.
     * @return List of unreturned tapes.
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
     * @param currentDate The current date.
     * @return Total past-due amount.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<VideoRental> getRentals() { return rentals; }
    public void setRentals(List<VideoRental> rentals) { this.rentals = rentals; }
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

    /**
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The current date.
     * @return True if available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Assume there's a list of all VideoRental instances
        // For simplicity, this implementation checks all rentals
        // In a real system, this would query a database or collection
        for (VideoRental rental : VideoRental.getAllRentals()) {
            if (rental.getTape().getId().equals(this.id) && rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getVideoInformation() { return videoInformation; }
    public void setVideoInformation(String videoInformation) { this.videoInformation = videoInformation; }
}

/**
 * Represents a video rental with associated due and return dates.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Date dueDate, Date returnDate, double ownedPastDueAmount, Tape tape) {
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.ownedPastDueAmount = ownedPastDueAmount;
        this.tape = tape;
    }

    /**
     * Calculates the past-due amount for this rental.
     * @param currentDate The current date.
     * @return The past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            // Already returned, no past-due
            return 0.0;
        }
        
        // Calculate overdue days
        long diff = currentDate.getTime() - dueDate.getTime();
        int overdueDays = (int) (diff / (1000 * 60 * 60 * 24));
        if (overdueDays < 0) {
            overdueDays = 0;
        }
        
        double fee = overdueDays * 0.5;
        return Math.round(fee * 100.0) / 100.0;
    }

    // Getters and Setters
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public double getOwnedPastDueAmount() { return ownedPastDueAmount; }
    public void setOwnedPastDueAmount(double ownedPastDueAmount) { this.ownedPastDueAmount = ownedPastDueAmount; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }

    private static List<VideoRental> allRentals = new ArrayList<>();
    public static List<VideoRental> getAllRentals() { return allRentals; }
}

/**
 * Represents a rental transaction with associated rentals and pricing.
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
     * Calculates the total price for this transaction.
     * @param rentalDays Number of days rented.
     * @param currentDate The current date.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseFee = rentalDays * 1.0;
        double pastDue = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseFee + pastDue;
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    // Getters and Setters
    public Date getRentalDate() { return rentalDate; }
    public void setRentalDate(Date rentalDate) { this.rentalDate = rentalDate; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public List<VideoRental> getRentals() { return rentals; }
    public void setRentals(List<VideoRental> rentals) { this.rentals = rentals; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}

 class VideoRentalSystem {
    public static void main(String[] args) {
        try {
            // Example usage
            Date currentDate = new SimpleDateFormat("yyyy-MM-dd").parse("2023-10-01");
            
            Customer customer = new Customer("C123");
            Tape tape = new Tape("T456", "Example Video");
            
            boolean rentalAdded = customer.addVideoTapeRental(tape, currentDate);
            System.out.println("Rental added: " + rentalAdded);
            
            List<Tape> unreturned = customer.getUnreturnedTapes();
            System.out.println("Unreturned tapes: " + unreturned.size());
            
            double pastDue = customer.calculateTotalPastDueAmount(currentDate);
            System.out.println("Total past due: $" + pastDue);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}