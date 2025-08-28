import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Customer {
    private final String id;
    private final List<VideoRental> rentals;
    
    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a new video tape rental to the customer's list.
     * @param tape The video tape to rent.
     * @param currentDate The current date.
     * @return true if added successfully, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (getActiveRentals().size() >= 20) {
            return false;
        }
        VideoRental videoRental = new VideoRental(currentDate, null, 0, tape);
        if (tape.isAvailable(currentDate)) {
            add(videoRental);
            return true;
        }
        return false;
    }

    /**
     * Gets all unrelinquished video tapes.
     * @return List of unrelinquished tapes.
     */
    public List<Tape> getUnreturnedTapes() {
        return getRentals().stream()
                .filter(tapeRental -> tapeRental.returnDate == null)
                .collect(Collectors.toList());
    }

    /**
     * Computes the total past-due amount for all active rentals.
     * @param currentDate The current date.
     * @return Total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        return getRentals().stream()
                .mapToDouble(videoRental -> videoRental.getOwnedPastDueAmount())
                .sum();
    }

    // Helper methods...
}

 class Tape {
    private final String id;
    private final String videoInformation;
    
    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    /**
     * Checks if the tape is available for rent.
     * @param currentDate The current date.
     * @return true if available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        return getRentals().stream()
                .filter(videoRental -> videoRental.returnDate == null)
                .count() == 0;
    }
}

 class VideoRental {
    private final Date dueDate;
    private final Date returnDate;
    private final double ownedPastDueAmount;
    private final Tape tape;
    
    public VideoRental(Date dueDate, Date returnDate, double ownedPastDueAmount, Tape tape) {
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.ownedPastDueAmount = ownedPastDueAmount;
        this.tape = tape;
    }

    /**
     * Computes the owned past due amount for the rental.
     * @param currentDate The current date.
     * @return Calculated owned past due amount.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            return (currentDate - dueDate).days * 0.5;
        } else if (returnDate > dueDate) {
            return (returnDate - dueDate).days * 0.5;
        }
        return 0;
    }
}

 class RentalTransaction {
    private final Date rentalDate;
    private final double totalPrice;
    private final List<VideoRental> rentals;
    private final Customer customer;
    
    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days rented.
     * @param currentDate The current date.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseFee = rentalDays * 1.0;
        double pastDueAmount = getRentals().stream()
                .mapToDouble(videoRental -> videoRental.calculateOwnedPastDueAmount(currentDate))
                .sum();
        return Math.round((baseFee + pastDueAmount) * 100.0) / 100.0;
    }
}