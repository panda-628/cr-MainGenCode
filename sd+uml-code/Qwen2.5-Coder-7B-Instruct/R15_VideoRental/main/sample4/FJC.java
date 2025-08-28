import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

 class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a video tape rental.
     * @param tape The tape to rent.
     * @param currentDate The current date.
     * @return true if the rental is processed, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Maximum 20 rentals allowed
        }

        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                return false; // No past-due rentals allowed
            }
        }

        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }

        VideoRental videoRental = new VideoRental(tape, currentDate);
        rentals.add(videoRental);
        return true;
    }

    /**
     * Gets the list of unreturned tapes for the customer.
     * @return A list of unreturned tapes. Returns an empty list if there are no unreturned tapes.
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
     * Calculates the total past-due amount for the customer.
     * @param currentDate The current date.
     * @return The total past-due amount.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDueAmount = 0.0;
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
}

class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    /**
     * Checks if the tape is available.
     * @param currentDate The current date.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        for (Customer customer : Customer.getCustomers()) {
            for (VideoRental rental : customer.getRentals()) {
                if (rental.getTape().getId().equals(this.id) && rental.getReturnDate() == null) {
                    return false; // Tape is not available
                }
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

    // Static list of customers for demonstration purposes
    private static List<Customer> customers = new ArrayList<>();

    public static List<Customer> getCustomers() {
        return customers;
    }
}

class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Tape tape, Date currentDate) {
        this.tape = tape;
        this.dueDate = new Date(currentDate.getTime() + 7 * 24 * 60 * 60 * 1000); // Due in 7 days
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
    }

    /**
     * Calculates the owned past-due amount for the rental.
     * @param currentDate The current date.
     * @return The owned past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            return 0.0; // Already returned
        }

        long dueDateMillis = dueDate.getTime();
        long currentDateMillis = currentDate.getTime();
        if (dueDateMillis > currentDateMillis) {
            return 0.0; // Not yet due
        }

        long overdueDays = (currentDateMillis - dueDateMillis) / (24 * 60 * 60 * 1000);
        return overdueDays * 0.5;
    }

    /**
     * Marks the rental as returned and calculates the past-due amount.
     * @param currentDate The current date.
     */
    public void returnTape(Date currentDate) {
        this.returnDate = currentDate;
        this.ownedPastDueAmount = calculateOwnedPastDueAmount(currentDate);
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
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer, Date rentalDate) {
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    /**
     * Calculates the total price of the rental transaction.
     * @param rentalDays The number of rental days.
     * @param currentDate The current date.
     * @return The total price.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        this.totalPrice = baseRentalFee + totalPastDueAmount;
        return this.totalPrice;
    }

    /**
     * Adds a video rental to the transaction.
     * @param videoRental The video rental to add.
     */
    public void addVideoRental(VideoRental videoRental) {
        this.rentals.add(videoRental);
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