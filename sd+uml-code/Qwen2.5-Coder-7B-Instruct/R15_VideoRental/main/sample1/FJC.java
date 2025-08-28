import java.text.DecimalFormat;
import java.util.*;

 class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    public boolean addVideoTapeRental(Tape tape, Date currentDate) throws Exception {
        if (rentals.size() >= 20) {
            throw new Exception("Customer cannot have more than 20 rentals.");
        }

        if (calculateTotalPastDueAmount(currentDate) > 0) {
            throw new Exception("Customer has past-due amount.");
        }

        if (!tape.isAvailable(currentDate)) {
            throw new Exception("Tape is not available.");
        }

        VideoRental rental = new VideoRental(tape, currentDate);
        rentals.add(rental);
        return true;
    }

    public List<Tape> getUnreturnedTapes() {
        List<Tape> unreturnedTapes = new ArrayList<>();
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getTape());
            }
        }
        return unreturnedTapes;
    }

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

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : RentalTransaction.getActiveRentals()) {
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

    public VideoRental(Tape tape, Date currentDate) {
        this.dueDate = new Date(currentDate.getTime() + 7 * 24 * 60 * 60 * 1000); // Add 7 days for due date
        this.returnDate = null;
        this.tape = tape;
    }

    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            return 0;
        }

        long dueDateInMillis = dueDate.getTime();
        long currentDateInMillis = currentDate.getTime();
        if (dueDateInMillis > currentDateInMillis) {
            return 0;
        }

        long overdueDays = (currentDateInMillis - dueDateInMillis) / (24 * 60 * 60 * 1000);
        return overdueDays * 0.5;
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

    private static List<VideoRental> activeRentals = new ArrayList<>();

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0;
    }

    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        this.totalPrice = baseRentalFee + totalPastDueAmount;
        return totalPrice;
    }

    public void addVideoRental(VideoRental rental) {
        rentals.add(rental);
        activeRentals.add(rental);
    }

    public static List<VideoRental> getActiveRentals() {
        return activeRentals;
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