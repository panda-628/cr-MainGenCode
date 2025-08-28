import java.util.ArrayList;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Represents a customer in the video rental system.
 */
class Customer {
    private String customerId;
    private String idCard;
    private List<RentalTransaction> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String customerId, String idCard) {
        this.customerId = customerId;
        this.idCard = idCard;
        this.rentals = new ArrayList<>();
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getIdCard() {
        return idCard;
    }

    public List<RentalTransaction> getRentals() {
        return rentals;
    }

    public void addRental(RentalTransaction transaction) {
        rentals.add(transaction);
    }

    /**
     * Lists all unreturned tapes for this customer.
     * 
     * @return A list of unreturned tape IDs.
     */
    public List<String> listUnreturnedTapes() {
        List<String> unreturnedTapes = new ArrayList<>();
        for (RentalTransaction rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getTape().getTapeId());
            }
        }
        return unreturnedTapes;
    }

    /**
     * Calculates the total price for the customer's rentals, including overdue fees.
     * 
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice() {
        double total = 0.0;
        for (RentalTransaction rental : rentals) {
            total += rental.getRentalDays() * 1.0; // Base rental fee
            total += rental.calculateOverdueFee();
        }
        return Math.round(total * 100.0) / 100.0; // Round to two decimal places
    }
}

/**
 * Represents a video tape in the rental system.
 */
class Tape {
    private String tapeId;
    private boolean isRented;
    private Date dueDate;
    private RentalTransaction rentalTransaction;

public Tape() {
        this.isRented = false;
    }
    public Tape(String tapeId) {
        this.tapeId = tapeId;
        this.isRented = false;
    }

    public String getTapeId() {
        return tapeId;
    }

    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean rented) {
        isRented = rented;
    }

    public RentalTransaction getRentalTransaction() {
        return rentalTransaction;
    }

    public void setRentalTransaction(RentalTransaction rentalTransaction) {
        this.rentalTransaction = rentalTransaction;
    }

    /**
     * Checks if the tape is available for rental.
     * 
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable() {
        return !isRented;
    }

    /**
     * Calculates the overdue fee based on the return date.
     * 
     * @param returnDate The return date of the tape.
     * @return The overdue fee rounded to two decimal places.
     */
    public double calculateOverdueFee(Date returnDate) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        if (returnDate != null && dueDate != null) {
            if (!returnDate.after(dueDate)) {
                return 0.0; // No overdue fee
            }
            long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
        } else if (dueDate != null) {
            Date currentDate = new Date();
            long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
        }
        return 0.0;
    }
}

/**
 * Represents a rental transaction for a tape rented by a customer.
 */
class RentalTransaction {
    private Customer customer;
    private Tape tape;
    private Date rentalDate;
    private Date returnDate;
    private int rentalDays;

public RentalTransaction() {
    }
    public RentalTransaction(Customer customer, Tape tape, Date rentalDate, int rentalDays) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.rentalDays = rentalDays;
        this.tape.setRented(true);
        this.tape.setRentalTransaction(this);
        this.customer.addRental(this);
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void markAsReturned(Date returnDate) {
        this.returnDate = returnDate;
        this.tape.setRented(false);
        this.tape.setRentalTransaction(null);
    }

    /**
     * Calculates the overdue fee for this rental transaction.
     * 
     * @return The overdue fee rounded to two decimal places.
     */
    public double calculateOverdueFee() {
        return tape.calculateOverdueFee(returnDate);
    }
}

/**
 * Represents the video rental system that manages customers and tapes.
 */
class VideoRentalSystem {
    private Map<String, Customer> customers;
    private Map<String, Tape> tapes;

    public VideoRentalSystem() {
        customers = new HashMap<>();
        tapes = new HashMap<>();
    }

    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }

    public void addTape(Tape tape) {
        tapes.put(tape.getTapeId(), tape);
    }

    /**
     * Adds a video tape rental for a customer if eligible.
     * 
     * @param customerId The ID of the customer.
     * @param tapeId The ID of the tape.
     * @param rentalDays The number of rental days.
     * @return true if the rental was successfully added, false otherwise.
     */
    public boolean addRental(String customerId, String tapeId, int rentalDays) {
        Customer customer = customers.get(customerId);
        Tape tape = tapes.get(tapeId);

        if (customer == null || tape == null || customer.getRentals().size() >= 20 || customer.calculateTotalPrice() > 0) {
            return false; // Rental not allowed
        }

        if (!tape.isAvailable()) {
            return false; // Tape not available
        }

        new RentalTransaction(customer, tape, new Date(), rentalDays);
        return true; // Rental successfully added
    }

    /**
     * Returns a tape and updates rental records.
     * 
     * @param customerId The ID of the customer returning the tape.
     * @param tapeId The ID of the tape being returned.
     * @return A message indicating the result of the return operation.
     */
    public String returnTape(String customerId, String tapeId) {
        Customer customer = customers.get(customerId);
        Tape tape = tapes.get(tapeId);

        if (customer != null && tape != null) {
            for (RentalTransaction rental : customer.getRentals()) {
                if (rental.getTape().getTapeId().equals(tapeId) && rental.getReturnDate() == null) {
                    rental.markAsReturned(new Date());
                    return "Tape returned successfully.";
                }
            }
        }
        return "Return operation failed.";
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:02:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
