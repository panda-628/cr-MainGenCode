import java.util.*;
import java.text.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents a customer in the video rental system.
 */
class Customer {
    private String id;
    private List<RentalTransaction> rentals = new ArrayList<>();

public Customer() {
    }
    public Customer(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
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
}

/**
 * Represents a video tape in the rental system.
 */
class VideoTape {
    private String barcodeId;
    private boolean isAvailable = true;

public VideoTape() {
    }
    public VideoTape(String barcodeId) {
        this.barcodeId = barcodeId;
    }

    public String getBarcodeId() {
        return barcodeId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

/**
 * Represents a rental transaction for a customer renting a video tape.
 */
class RentalTransaction {
    private Customer customer;
    private VideoTape tape;
    private Date rentalDate;
    private Date dueDate;
    private Date returnDate;

public RentalTransaction() {
    }
    public RentalTransaction(Customer customer, VideoTape tape, Date rentalDate, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.customer.addRental(this);
        this.tape.setAvailable(false);
    }

    public void returnTape(Date returnDate) {
        this.returnDate = returnDate;
        this.tape.setAvailable(true);
    }

    public double calculatePastDueAmount() {
        if (returnDate != null) {
            long overdueDays = (returnDate.after(dueDate) ? 
                (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24) : 0);
            return round(overdueDays * 0.5);
        } else {
            long overdueDays = (new Date().getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            return round(overdueDays * 0.5);
        }
    }

    private double round(double value) {
        BigDecimal bd = new BigDecimal(value);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

    public VideoTape getTape() {
        return tape;
    }

    public Date getReturnDate() {
        return returnDate;
    }
}

/**
 * Represents the video rental system functionalities.
 */
class VideoRentalSystem {
    private List<VideoTape> inventory = new ArrayList<>();
    private Map<String, Customer> customers = new HashMap<>();

public VideoRentalSystem() {
    }
    public void addVideoTape(VideoTape tape) {
        inventory.add(tape);
    }

    public void addCustomer(Customer customer) {
        customers.put(customer.getId(), customer);
    }

    public boolean checkTapeAvailability(VideoTape tape) {
        return tape.isAvailable();
    }

    public boolean addVideoRental(Customer customer, VideoTape tape, Date rentalDate, Date dueDate) {
        if (customer.getRentals().size() < 20 && checkTapeAvailability(tape)) {
            new RentalTransaction(customer, tape, rentalDate, dueDate);
            return true;
        }
        return false;
    }

    public double calculateTotalPrice(Customer customer, int rentalDays) {
        double baseRentalFee = rentalDays * 1.0;
        double totalOverdueFees = customer.getRentals().stream()
            .mapToDouble(RentalTransaction::calculatePastDueAmount)
            .sum();
        return round(baseRentalFee + totalOverdueFees);
    }

    private double round(double value) {
        BigDecimal bd = new BigDecimal(value);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

    public List<VideoTape> listUnreturnedTapes(Customer customer) {
        List<VideoTape> unreturnedTapes = new ArrayList<>();
        for (RentalTransaction rental : customer.getRentals()) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getTape());
            }
        }
        return unreturnedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:09:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
