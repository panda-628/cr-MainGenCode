import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Represents a video tape rental.
 */
 class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    /**
     * Constructor for VideoRental.
     * @param dueDate The due date of the rental.
     * @param tape The tape being rented.
     */
    public VideoRental(Date dueDate, Tape tape) {
        this.dueDate = dueDate;
        this.tape = tape;
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
    }

    /**
     * Calculates the owned past-due amount for the rental.
     * @param currentDate The current date.
     * @return The owned past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            long diffInMillies = currentDate.getTime() - dueDate.getTime();
            long diffInDays = diffInMillies / (24 * 60 * 60 * 1000);
            return Math.max(diffInDays, 0) * 0.5;
        } else {
            return 0.0;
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
    }
}

/**
 * Represents a video tape.
 */
 class Tape {
    private String id;
    private String videoInformation;

    /**
     * Constructor for Tape.
     * @param id The unique ID of the tape.
     * @param videoInformation The information about the video.
     */
    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    /**
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The current date.
     * @return True if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        // Assume there is a method to get all active rentals for a tape
        List<VideoRental> activeRentals = TapeInventory.getActiveRentals(this);
        for (VideoRental rental : activeRentals) {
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
}

/**
 * Represents a customer.
 */
 class Customer {
    private String id;
    private List<VideoRental> rentals;

    /**
     * Constructor for Customer.
     * @param id The unique ID of the customer.
     */
    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a video tape rental for the customer.
     * @param tape The tape to be rented.
     * @param currentDate The current date.
     * @return True if the rental is added successfully, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false;
        }

        List<VideoRental> pastDueRentals = this.getUnreturnedTapes();
        for (VideoRental rental : pastDueRentals) {
            if (rental.calculateOwnedPastDueAmount(currentDate) > 0) {
                return false;
            }
        }

        if (!tape.isAvailable(currentDate)) {
            return false;
        }

        VideoRental rental = new VideoRental(currentDate, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Returns a list of unreturned tapes.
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
     * Calculates the total past-due amount for all active rentals.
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

/**
 * Represents a rental transaction.
 */
 class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    /**
     * Constructor for RentalTransaction.
     * @param rentalDate The date of the rental.
     * @param customer The customer who rented the tapes.
     */
    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days the tapes were rented for.
     * @param currentDate The current date.
     * @return The total price.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        this.totalPrice = baseRentalFee + totalPastDueAmount;
        return totalPrice;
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

/**
 * Represents the tape inventory.
 */
 class TapeInventory {
    private static List<Tape> tapes = new ArrayList<>();

    /**
     * Adds a tape to the inventory.
     * @param tape The tape to add.
     */
    public static void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Retrieves all active rentals for a tape.
     * @param tape The tape to check.
     * @return A list of active rentals.
     */
    public static List<VideoRental> getActiveRentals(Tape tape) {
        List<VideoRental> activeRentals = new ArrayList<>();
        for (VideoRental rental : RentalTransaction.getAllRentals()) {
            if (rental.getTape().getId().equals(tape.getId())) {
                activeRentals.add(rental);
            }
        }
        return activeRentals;
    }

    /**
     * Retrieves all rentals.
     * @return A list of all rentals.
     */
    public static List<VideoRental> getAllRentals() {
        List<VideoRental> rentals = new ArrayList<>();
        for (Customer customer : Customer.getAllCustomers()) {
            rentals.addAll(customer.getRentals());
        }
        return rentals;
    }

    /**
     * Retrieves all customers.
     * @return A list of all customers.
     */
    public static List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        // Assume there is a method to get all customers in the system
        return customers;
    }
}