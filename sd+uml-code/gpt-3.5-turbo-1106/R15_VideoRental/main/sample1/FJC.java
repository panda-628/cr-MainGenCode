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

    /**
     * Add a video tape rental for the customer.
     * @param tape The tape to be rented.
     * @param currentDate The current date.
     * @return True if rental is processed, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false;
        }
        
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        
        VideoRental rental = new VideoRental(currentDate, null, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Get a list of unreturned tapes for the customer.
     * @return List of unreturned tapes.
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
     * Calculate the total past due amount for the customer.
     * @param currentDate The current date.
     * @return Total past due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDueAmount = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDueAmount * 100.0) / 100.0;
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
     * Check if the tape is available for rental on the given date.
     * @param currentDate The current date.
     * @return True if tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : getRentals()) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }
}

class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Date dueDate, Date returnDate, Tape tape) {
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.tape = tape;
        this.ownedPastDueAmount = 0.0;
    }

    /**
     * Calculate the past due amount for the video rental.
     * @param currentDate The current date.
     * @return Past due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null && returnDate.compareTo(dueDate) <= 0) {
            return 0.0;
        } else {
            long overdueDays;
            if (returnDate == null) {
                overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            } else {
                overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            }
            double overdueFee = overdueDays * 0.5;
            return Math.round(overdueFee * 100.0) / 100.0;
        }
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
    }

    /**
     * Calculate the total price for the rental transaction.
     * @param rentalDays The number of days rented.
     * @param currentDate The current date.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalOverdueFees = 0.0;
        for (VideoRental rental : customer.getRentals()) {
            totalOverdueFees += rental.calculateOwnedPastDueAmount(currentDate);
        }
        totalPrice = baseRentalFee + totalOverdueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }
}