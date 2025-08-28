import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a customer with an ID and a list of video rentals.
 */
class Customer {
    private String id;
    private List<RentalTransaction> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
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

    /**
     * Lists all unreturned tapes for the customer.
     * @return A list of unreturned video tapes.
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
     * Calculates the total overdue amount for the customer.
     * @return Total overdue amount for unreturned tapes.
     */
    public double calculateTotalOverdue() {
        double total = 0.0;
        for (RentalTransaction rental : rentals) {
            total += rental.calculateOverdueAmount();
        }
        return total;
    }
}

/**
 * Represents a video tape with an ID and availability status.
 */
class VideoTape {
    private String id;
    private boolean available;

public VideoTape() {
    }
    public VideoTape(String id) {
        this.id = id;
        this.available = true; // Initially available
    }

    public String getId() {
        return id;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

/**
 * Represents a rental transaction for a video tape.
 */
class RentalTransaction {
    private VideoTape videoTape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

public RentalTransaction() {
    }
    public RentalTransaction(VideoTape videoTape, LocalDate rentalDate, int rentalDays) {
        this.videoTape = videoTape;
        this.rentalDate = rentalDate;
        this.dueDate = rentalDate.plusDays(rentalDays);
        this.videoTape.setAvailable(false); // Mark as rented
    }

    public VideoTape getVideoTape() {
        return videoTape;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void returnTape(LocalDate returnDate) {
        this.returnDate = returnDate;
        videoTape.setAvailable(true); // Mark as available
    }

    /**
     * Calculates the overdue amount for this rental.
     * @return Overdue fee calculated based on the return date.
     */
    public double calculateOverdueAmount() {
        if (returnDate == null) {
            returnDate = LocalDate.now(); // Assume current date if not returned
        }
        if (!returnDate.isAfter(dueDate)) {
            return 0.0; // Not overdue
        }
        long overdueDays = returnDate.toEpochDay() - dueDate.toEpochDay();
        return Math.round(overdueDays * 0.5 * 100.0) / 100.0; // Round to two decimal places
    }
}

/**
 * Manages the video rental system for customers and video tapes.
 */
class VideoRentalSystem {
    private List<VideoTape> videoTapes;
    private List<Customer> customers;

    public VideoRentalSystem() {
        videoTapes = new ArrayList<>();
        customers = new ArrayList<>();
    }

    public void addVideoTape(VideoTape tape) {
        videoTapes.add(tape);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Checks if a tape is available for rental on a given date.
     * @param tapeId The ID of the tape to check.
     * @return true if available, false otherwise.
     */
    public boolean isTapeAvailable(String tapeId) {
        Optional<VideoTape> tape = videoTapes.stream().filter(t -> t.getId().equals(tapeId)).findFirst();
        if (tape.isPresent()) {
            return tape.get().isAvailable();
        }
        return false;
    }

    /**
     * Adds a rental for a customer if they meet the rental conditions.
     * @param customer The customer renting the tape.
     * @param tapeId The ID of the tape to rent.
     * @param rentalDays The number of days for the rental.
     * @return true if rental is successful, false otherwise.
     */
    public boolean addRental(Customer customer, String tapeId, int rentalDays) {
        if (customer.getRentals().size() >= 20 || customer.calculateTotalOverdue() > 0) {
            return false; // Customer has reached limit or has overdue fees
        }

        if (!isTapeAvailable(tapeId)) {
            return false; // Tape is not available
        }

        VideoTape tape = videoTapes.stream().filter(t -> t.getId().equals(tapeId)).findFirst().orElse(null);
        RentalTransaction rental = new RentalTransaction(tape, LocalDate.now(), rentalDays);
        customer.addRental(rental);
        return true;
    }

    /**
     * Calculates the total price for a customer's rental transaction.
     * @param customer The customer whose rentals are to be calculated.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice(Customer customer) {
        double total = 0.0;
        for (RentalTransaction rental : customer.getRentals()) {
            long rentalDays = LocalDate.now().toEpochDay() - rental.getRentalDate().toEpochDay();
            total += rentalDays * 1.0; // $1 per day
            total += rental.calculateOverdueAmount(); // Add overdue fees
        }
        return Math.round(total * 100.0) / 100.0; // Round to two decimal places
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:29:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample9\src\FJC.java:195: 错误: 找不到符号
            long rentalDays = LocalDate.now().toEpochDay() - rental.getRentalDate().toEpochDay();
                                                                   ^
  符号:   方法 getRentalDate()
  位置: 类型为RentalTransaction的变量 rental
1 个错误
=== END COMPILE LOG ===*/
