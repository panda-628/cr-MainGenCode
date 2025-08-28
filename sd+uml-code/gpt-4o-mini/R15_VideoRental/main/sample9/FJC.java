import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false; // Maximum rentals reached
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false; // Past due amount exists
        }
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape is not available
        }
        
        VideoRental rental = new VideoRental(currentDate, tape);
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
        double totalPastDue = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return totalPastDue;
    }
}

class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    public String getId() {
        return id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    public boolean isAvailable(Date currentDate) {
        // Check if this tape is part of any active rental
        return true; // Logic to check active rentals should be implemented
    }
}

class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private Tape tape;

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        this.dueDate = calculateDueDate(rentalDate);
        this.returnDate = null; // Not returned yet
    }

    private Date calculateDueDate(Date rentalDate) {
        // Assuming a rental period of 7 days
        long sevenDaysInMillis = 7 * 24 * 60 * 60 * 1000;
        return new Date(rentalDate.getTime() + sevenDaysInMillis);
    }

    public Tape getTape() {
        return tape;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            // Tape has been returned
            return 0.0;
        }
        long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        if (overdueDays > 0) {
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0; // Overdue fee calculation
        }
        return 0.0;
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

    public void addRental(VideoRental rental) {
        rentals.add(rental);
    }

    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double totalPastDue = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + totalPastDue;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to two decimal places
    }
}