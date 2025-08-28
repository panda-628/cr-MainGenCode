import java.util.Date;
import java.util.List;

 class Customer {
    private int customerId;
    private String name;
    private int numberOfTapesOutstanding;

    // Getter and setter methods for all private properties

    /**
     * Check if the customer has exceeded the maximum number of tapes outstanding on rental.
     * @return true if the customer has fewer than 20 tapes outstanding, false otherwise.
     */
public Customer() {
    }
    public boolean checkOutstandingTapesLimit() {
        return numberOfTapesOutstanding < 20;
    }
}

 class VideoTape {
    private int tapeId;
    private String barCodeId;
    private Date dueDate;
    private Date returnDate;

    // Getter and setter methods for all private properties

    /**
     * Calculate the past-due amount for the video rental.
     * @return The overdue fee rounded to two decimal places.
     */
public VideoTape() {
    }
    public double calculateOverdueFee() {
        if (returnDate != null) {
            if (returnDate.compareTo(dueDate) <= 0) {
                return 0.00;
            } else {
                long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
                return Math.round(overdueDays * 0.50 * 100.0) / 100.0;
            }
        } else {
            long overdueDays = (new Date().getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            return Math.round(overdueDays * 0.50 * 100.0) / 100.0;
        }
    }
}

 class RentalTransaction {
    private int transactionId;
    private Customer customer;
    private List<VideoTape> rentedTapes;

    // Getter and setter methods for all private properties

    /**
     * Calculate the total price for a customer's rental transaction.
     * @return The total price rounded to two decimal places.
     */
public RentalTransaction() {
    }
    public double calculateTotalPrice() {
        int rentalDays = 0; // Calculate rental days based on rentedTapes return dates
        double baseRentalFee = rentalDays * 1.00;
        double totalOverdueFees = 0.00;
        for (VideoTape tape : rentedTapes) {
            totalOverdueFees += tape.calculateOverdueFee();
        }
        return Math.round((baseRentalFee + totalOverdueFees) * 100.0) / 100.0;
    }

    /**
     * List unreturned tapes for a customer.
     * @return A list of unreturned tapes for the customer.
     */
    public List<VideoTape> listUnreturnedTapes() {
        // Logic to retrieve unreturned tapes for the customer
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:00:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
