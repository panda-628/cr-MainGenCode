import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;

 class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a video tape rental to the customer's rentals.
     * @param tape The tape to be rented.
     * @param currentDate The current date.
     * @return true if the rental is processed, false otherwise.
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Customer can have a maximum of 20 rentals
        }
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                return false; // Customer has outstanding rentals
            }
        }
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }
        VideoRental newRental = new VideoRental(currentDate, tape);
        rentals.add(newRental);
        return true;
    }

    /**
     * Returns a list of unreturned tapes for the customer.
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
     * Calculates the total past-due amount for the customer's rentals as of the given date.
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

    // Getters and setters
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
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The current date.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : Customer.getRentals()) {
            if (rental.getTape().getId().equals(id) && rental.getReturnDate() == null) {
                return false; // Tape is part of an active rental
            }
        }
        return true;
    }

    // Getters and setters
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

    public VideoRental(Date dueDate, Tape tape) {
        this.dueDate = dueDate;
        this.tape = tape;
        this.returnDate = null;
        this.ownedPastDueAmount = 0;
    }

    /**
     * Calculates the owned past-due amount for the rental as of the given date.
     * @param currentDate The current date.
     * @return The owned past-due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            return 0; // Rental has been returned
        }
        if (currentDate.after(dueDate)) {
            int overdueDays = calculateDaysDifference(currentDate, dueDate);
            return overdueDays * 0.5; // Overdue fee is $0.5 per day
        }
        return 0; // Rental is not overdue
    }

    private int calculateDaysDifference(Date date1, Date date2) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        try {
            return (int) ((date1.getTime() - date2.getTime()) / (24 * 60 * 60 * 1000));
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // Getters and setters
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

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0;
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of rental days.
     * @param currentDate The current date.
     * @return The total price.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1; // Base rental fee is $1 per day
        double totalPastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        this.totalPrice = baseRentalFee + totalPastDueAmount;
        return totalPrice;
    }

    // Getters and setters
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