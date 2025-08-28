import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Represents a customer who can rent videos.
 */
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

    public boolean addVideoTapeRental(Tape tape, LocalDate currentDate, int rentalDays) {
        if (rentals.size() >= 20) {
            return false;
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }

        VideoRental rental = new VideoRental(
            currentDate.plusDays(rentalDays),
            null,
            tape
        );
        rentals.add(rental);
        return true;
    }

    public List<Tape> getUnreturnedTapes() {
        List<Tape> unreturned = new ArrayList<>();
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getTape());
            }
        }
        return unreturned;
    }

    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
    }
}

/**
 * Represents a video tape that can be rented.
 */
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

    public boolean isAvailable(LocalDate currentDate) {
        for (Customer customer : Customer.getallCustomers()) {
            for (VideoRental rental : customer.getRentals()) {
                if (rental.getTape().getId().equals(this.id) && rental.getReturnDate() == null) {
                    return false;
                }
            }
        }
        return true;
    }
}

/**
 * Represents a video rental with due date and return date.
 */
class VideoRental {
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(LocalDate dueDate, LocalDate returnDate, Tape tape) {
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.tape = tape;
        this.ownedPastDueAmount = 0.0;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public Tape getTape() {
        return tape;
    }

    public double calculateOwnedPastDueAmount(LocalDate currentDate) {
        if (returnDate != null) {
            if (returnDate.isAfter(dueDate)) {
                long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                ownedPastDueAmount = overdueDays * 0.5;
            } else {
                ownedPastDueAmount = 0.0;
            }
        } else {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, currentDate);
            ownedPastDueAmount = overdueDays * 0.5;
        }
        return Math.round(ownedPastDueAmount * 100.0) / 100.0;
    }
}

/**
 * Represents a rental transaction with total price and associated rentals.
 */
class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(LocalDate rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    public void addRental(VideoRental rental) {
        rentals.add(rental);
    }

    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        double baseFee = rentalDays * 1.0;
        double pastDue = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseFee + pastDue;
        return Math.round(totalPrice * 100.0) / 100.0;
    }
}