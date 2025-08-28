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
            return false; // Cannot have more than 20 rentals
        }
        
        double pastDueAmount = calculateTotalPastDueAmount(currentDate);
        if (pastDueAmount > 0) {
            return false; // Cannot rent if there are past-due amounts
        }
        
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape must be available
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

    public String getId() {
        return id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    public boolean isAvailable(Date currentDate) {
        // Check if the tape is not rented (for simplicity, assume it always checks rentals)
        // Actual implementation would check against all rentals
        return true; // Placeholder for actual availability logic
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setVideoInformation(String videoInformation) {
        this.videoInformation = videoInformation;
    }
}

class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private Tape tape;

    public VideoRental(Date rentalDate, Tape tape) {
        this.tape = tape;
        // Assuming rental period is 7 days for the example.
        this.dueDate = addDays(rentalDate, 7);
        this.returnDate = null;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public Tape getTape() {
        return tape;
    }

    public double calculateOwnedPastDueAmount(Date currentDate) {
        double overdueAmount = 0.0;
        if (returnDate != null) {
            if (returnDate.after(dueDate)) {
                long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
                overdueAmount = overdueDays * 0.5;
            }
        } else {
            long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            if (overdueDays > 0) {
                overdueAmount = overdueDays * 0.5;
            }
        }
        return Math.round(overdueAmount * 100.0) / 100.0; // Round to two decimal places
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    private Date addDays(Date date, int days) {
        long milliseconds = date.getTime();
        milliseconds += days * 24 * 60 * 60 * 1000; // Convert days to milliseconds
        return new Date(milliseconds);
    }
}

class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Customer customer, List<VideoRental> rentals) {
        this.customer = customer;
        this.rentals = rentals;
        this.rentalDate = new Date();
    }

    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0; // $1 per day
        double totalPastDueFees = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseRentalFee + totalPastDueFees;
        return Math.round(totalPrice * 100.0) / 100.0; // Round to two decimal places
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }
}