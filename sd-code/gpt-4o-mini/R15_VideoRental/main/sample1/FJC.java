import java.util.*;
import java.text.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents a customer in the video rental system.
 */
class Customer {
    private String accountId;
    private String idCard;
    private List<RentalTransaction> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String accountId, String idCard) {
        this.accountId = accountId;
        this.idCard = idCard;
        this.rentals = new ArrayList<>();
    }

    public String getAccountId() {
        return accountId;
    }

    public String getIdCard() {
        return idCard;
    }

    public List<RentalTransaction> getRentals() {
        return rentals;
    }

    public void addRental(RentalTransaction rental) {
        rentals.add(rental);
    }

    public void removeRental(RentalTransaction rental) {
        rentals.remove(rental);
    }
    
    /**
     * Lists unreturned tapes for the customer.
     * @return A list of unreturned tapes rented by the customer.
     */
    public List<VideoTape> listUnreturnedTapes() {
        List<VideoTape> unreturnedTapes = new ArrayList<>();
        for (RentalTransaction rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getVideoTape());
            }
        }
        return unreturnedTapes;
    }

    /**
     * Calculate the total overdue amount for this customer.
     * @return Total overdue amount rounded to two decimal places.
     */
    public BigDecimal calculateTotalOverdue() {
        BigDecimal totalOverdue = BigDecimal.ZERO;
        for (RentalTransaction rental : rentals) {
            totalOverdue = totalOverdue.add(rental.calculateOverdue());
        }
        return totalOverdue.setScale(2, RoundingMode.HALF_UP);
    }

    public boolean hasPastDue() {
        return calculateTotalOverdue().compareTo(BigDecimal.ZERO) > 0;
    }
}

/**
 * Represents a video tape in the rental system.
 */
class VideoTape {
    private String barcode;
    private boolean isAvailable;

public VideoTape() {
    }
    public VideoTape(String barcode) {
        this.barcode = barcode;
        this.isAvailable = true; // Initially available
    }

    public String getBarcode() {
        return barcode;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

/**
 * Represents a rental transaction for a video tape.
 */
class RentalTransaction {
    private VideoTape videoTape;
    private Date rentalDate;
    private Date dueDate;
    private Date returnDate;

public RentalTransaction() {
    }
    public RentalTransaction(VideoTape videoTape, Date rentalDate, Date dueDate) {
        this.videoTape = videoTape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null; // Not returned yet
        videoTape.setAvailable(false); // Mark as rented
    }

    public VideoTape getVideoTape() {
        return videoTape;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void returnTape(Date returnDate) {
        this.returnDate = returnDate;
        videoTape.setAvailable(true); // Mark as available
    }

    /**
     * Calculate the overdue amount for this rental.
     * @return Overdue amount rounded to two decimal places.
     */
    public BigDecimal calculateOverdue() {
        if (returnDate != null) {
            if (returnDate.compareTo(dueDate) <= 0) {
                return BigDecimal.ZERO; // No overdue
            } else {
                long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
                return BigDecimal.valueOf(overdueDays * 0.5).setScale(2, RoundingMode.HALF_UP);
            }
        } else {
            // If not returned yet
            long overdueDays = (new Date().getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            return BigDecimal.valueOf(overdueDays * 0.5).setScale(2, RoundingMode.HALF_UP);
        }
    }
}

/**
 * Represents the video rental system.
 */
class RentalSystem {
    private List<VideoTape> videoInventory;
    private List<Customer> customers;

    public RentalSystem() {
        this.videoInventory = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    public void addVideoTape(VideoTape tape) {
        videoInventory.add(tape);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Adds a video tape rental for a customer.
     * @param customer The customer who is renting the tape.
     * @param videoTape The tape to be rented.
     * @param rentalDays Number of days for rental.
     * @return True if rental was successful, otherwise false.
     */
    public boolean addVideoTapeRental(Customer customer, VideoTape videoTape, int rentalDays) {
        if (customer.getRentals().size() >= 20 || customer.hasPastDue() || !videoTape.isAvailable()) {
            return false; // Cannot rent
        }
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, rentalDays);
        RentalTransaction rental = new RentalTransaction(videoTape, new Date(), cal.getTime());
        customer.addRental(rental);
        return true;
    }

    /**
     * Calculates the total price for a customer's rental transaction.
     * @param customer The customer whose rentals are being calculated.
     * @return Total price rounded to two decimal places.
     */
    public BigDecimal calculateTotalPrice(Customer customer) {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (RentalTransaction rental : customer.getRentals()) {
            if (rental.getReturnDate() == null) {
                long rentalDays = (new Date().getTime() - rental.getVideoTape().getBarcode().hashCode()) / (1000 * 60 * 60 * 24);
                totalPrice = totalPrice.add(BigDecimal.valueOf(rentalDays * 1)); // Assuming $1/day
            }
        }
        totalPrice = totalPrice.add(customer.calculateTotalOverdue());
        return totalPrice.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Checks if a tape is available for renting on a given date.
     * @param videoTape The tape to check for availability.
     * @return True if available, otherwise false.
     */
    public boolean isTapeAvailable(VideoTape videoTape) {
        return videoTape.isAvailable();
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:58:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
