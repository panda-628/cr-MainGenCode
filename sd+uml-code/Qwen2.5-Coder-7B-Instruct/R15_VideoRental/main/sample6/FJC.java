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
     * Adds a video tape rental to the customer's list of rentals, verifying the customer has <20 rentals and no past-due amount.
     * @param tape The tape to be rented.
     * @param currentDate The current date.
     * @return true if the rental is processed, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false;
        }
        for (VideoRental rental : rentals) {
            if (rental.calculateOwnedPastDueAmount(currentDate) > 0) {
                return false;
            }
        }
        VideoRental videoRental = new VideoRental(tape, currentDate);
        rentals.add(videoRental);
        tape.setRental(videoRental);
        return true;
    }

    /**
     * Retrieves a list of all tapes rented by the customer that have not been returned.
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
     * Checks if the tape is available for a given date.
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

    public void setId(String id) {
        this.id = id;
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
        this.dueDate = new Date(currentDate.getTime() + 7 * 24 * 60 * 60 * 1000); // 7 days from today
        this.tape = tape;
        this.tape.setRental(this);
    }

    /**
     * Calculates the past-due amount for the rental.
     * @param currentDate The current date.
     * @return The past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            return 0;
        }
        long dueDateMillis = dueDate.getTime();
        long currentDateMillis = currentDate.getTime();
        if (currentDateMillis > dueDateMillis) {
            long overdueDays = (currentDateMillis - dueDateMillis) / (24 * 60 * 60 * 1000);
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

 class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(List<VideoRental> rentals, Customer customer, Date currentDate) {
        this.rentalDate = currentDate;
        this.rentals = rentals;
        this.customer = customer;
        this.totalPrice = calculateTotalPrice(rentals.size(), currentDate);
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of rental days.
     * @param currentDate The current date.
     * @return The total price.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        return baseRentalFee + totalPastDueAmount;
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