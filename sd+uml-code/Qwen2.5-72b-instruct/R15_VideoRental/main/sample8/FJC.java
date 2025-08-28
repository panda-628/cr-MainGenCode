import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;

 class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a new rental to the customer's list of rentals.
     * @param tape The tape to be rented.
     * @param currentDate The current date.
     * @return true if the rental is processed successfully, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20 || calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        VideoRental rental = new VideoRental(tape, currentDate);
        rentals.add(rental);
        tape.addRental(rental);
        return true;
    }

    /**
     * Retrieves a list of all unreturned tapes.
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
     * @return The total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDueAmount = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDueAmount * 100.0) / 100.0;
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
    private List<VideoRental> rentals;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
        this.rentals = new ArrayList<>();
    }

    /**
     * Checks if the tape is available for rental.
     * @param currentDate The current date.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    // Method to add a rental to the tape's list
    public void addRental(VideoRental rental) {
        rentals.add(rental);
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

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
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
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
    }

    /**
     * Calculates the past-due amount for the rental.
     * @param currentDate The current date.
     * @return The past-due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null && returnDate.compareTo(dueDate) <= 0) {
            return 0.0;
        }
        long overdueDays = 0;
        if (returnDate == null) {
            overdueDays = daysBetween(dueDate, currentDate);
        } else {
            overdueDays = daysBetween(dueDate, returnDate);
        }
        return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
    }

    // Helper method to add days to a date
    private Date addDays(Date date, int days) {
        long millisecondsInAday = 1000 * 60 * 60 * 24;
        return new Date(date.getTime() + (days * millisecondsInAday));
    }

    // Helper method to calculate days between two dates
    private long daysBetween(Date startDate, Date endDate) {
        long millisecondsInAday = 1000 * 60 * 60 * 24;
        return (endDate.getTime() - startDate.getTime()) / millisecondsInAday;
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

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days the tapes are rented.
     * @param currentDate The current date.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        double total = baseRentalFee + totalPastDueAmount;
        return Math.round(total * 100.0) / 100.0;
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