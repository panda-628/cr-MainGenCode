import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Customer {
    private String id;
    private List<VideoRental> rentals;

    /**
     * Adds a video tape rental to the customer.
     * @param tape The tape to be rented.
     * @param currentDate The current date.
     * @return true if the rental is processed, false otherwise.
     * @throws IllegalArgumentException If the customer has more than 20 rentals or has past-due amounts.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            throw new IllegalArgumentException("Customer has reached the maximum number of rentals (20).");
        }
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                throw new IllegalArgumentException("Customer has past-due amount.");
            }
        }
        if (!tape.isAvailable(currentDate)) {
            throw new IllegalArgumentException("Tape is not available.");
        }
        VideoRental videoRental = new VideoRental();
        videoRental.setDueDate(new Date());
        videoRental.setTape(tape);
        rentals.add(videoRental);
        return true;
    }

    /**
     * Retrieves a list of unreturned tapes for the customer.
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
     * Calculates the total past-due amount for the customer.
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

    /**
     * Checks if the tape is available for rental.
     * @param currentDate The current date.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : RentalTransaction.getRentals()) {
            if (rental.getTape().getId().equals(id) && rental.getReturnDate() == null) {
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

 class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    /**
     * Calculates the past-due amount for a specific rental.
     * @param currentDate The current date.
     * @return The past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            return 0;
        }
        long differenceInTime = currentDate.getTime() - dueDate.getTime();
        long differenceInDays = differenceInTime / (1000 * 60 * 60 * 24);
        if (differenceInDays < 0) {
            differenceInDays = 0;
        }
        return differenceInDays * 0.5;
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

    /**
     * Calculates the total price for a rental transaction.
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