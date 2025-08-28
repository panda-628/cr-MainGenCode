import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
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
     * Adds a video tape rental to the customer's account.
     * @param tape The tape to be rented.
     * @param currentDate The current date.
     * @return True if the rental is processed successfully, otherwise false.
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
     * Retrieves a list of all unreturned tapes for the customer.
     * @return A list of unreturned tapes.
     */
    public List<Tape> getUnreturnedTapes() {
        return rentals.stream()
                .filter(rental -> rental.getReturnDate() == null)
                .map(VideoRental::getTape)
                .collect(Collectors.toList());
    }

    /**
     * Calculates the total past-due amount for all active rentals of the customer.
     * @param currentDate The current date.
     * @return The total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        return rentals.stream()
                .mapToDouble(rental -> rental.calculateOwnedPastDueAmount(currentDate))
                .sum();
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
     * Checks if the tape is available for rental based on the current date.
     * @param currentDate The current date.
     * @return True if the tape is available, otherwise false.
     */
    public boolean isAvailable(Date currentDate) {
        return rentals.stream()
                .filter(rental -> rental.getReturnDate() == null)
                .noneMatch(rental -> rental.getDueDate().before(currentDate));
    }

    // Helper method to add a rental to the tape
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
    private Customer customer;

    public VideoRental(Tape tape, Date rentalDate) {
        this.tape = tape;
        this.customer = tape.getCustomer();
        this.dueDate = addDays(rentalDate, 7); // Assuming a 7-day rental period
        this.returnDate = null;
        this.ownedPastDueAmount = 0;
    }

    /**
     * Calculates the past-due amount for a specific rental.
     * @param currentDate The current date.
     * @return The past-due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null && returnDate.before(dueDate)) {
            return 0;
        }
        if (returnDate == null) {
            returnDate = currentDate;
        }
        long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        if (overdueDays < 0) {
            overdueDays = 0;
        }
        return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
    }

    // Helper method to add days to a date
    private Date addDays(Date date, int days) {
        long time = date.getTime();
        time += (1000 * 60 * 60 * 24 * days);
        return new Date(time);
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

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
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
     * Calculates the total price for a customer's rental transaction.
     * @param rentalDays The number of days the tapes are rented.
     * @param currentDate The current date.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double pastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        double total = baseRentalFee + pastDueAmount;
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