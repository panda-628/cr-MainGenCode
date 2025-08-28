import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Represents a customer who can rent video tapes.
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
}

/**
 * Represents a video tape available for rental.
 */
class VideoTape {
    private String id;
    private boolean isRented;

public VideoTape() {
        this.isRented = false;
    }
    public VideoTape(String id) {
        this.id = id;
        this.isRented = false;
    }

    public String getId() {
        return id;
    }

    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean rented) {
        isRented = rented;
    }
}

/**
 * Represents a rental transaction for a customer renting video tapes.
 */
class RentalTransaction {
    private Customer customer;
    private VideoTape videoTape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

public RentalTransaction() {
        this.rentalDate = LocalDate.now();
        this.returnDate = null;
    }
    public RentalTransaction(Customer customer, VideoTape videoTape) {
        this.customer = customer;
        this.videoTape = videoTape;
        this.rentalDate = LocalDate.now();
        this.dueDate = rentalDate.plusDays(7); // Assume a rental period of 7 days
        this.returnDate = null;
    }

    public Customer getCustomer() {
        return customer;
    }

    public VideoTape getVideoTape() {
        return videoTape;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void markAsReturned() {
        this.returnDate = LocalDate.now();
        videoTape.setRented(false);
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isOverdue() {
        return returnDate == null && LocalDate.now().isAfter(dueDate);
    }
}

/**
 * Service class that manages rental transactions.
 */
class RentalService {
    private List<VideoTape> videoTapes;

    public RentalService() {
        this.videoTapes = new ArrayList<>();
    }

    public void addVideoTape(VideoTape tape) {
        videoTapes.add(tape);
    }

    /**
     * Calculates the past-due amount for a video rental.
     * @param rental The rental transaction to calculate overdue fees for.
     * @return The overdue fee rounded to two decimal places.
     */
    public double calculatePastDueAmount(RentalTransaction rental) {
        LocalDate returnDate = rental.getReturnDate();
        LocalDate dueDate = rental.getDueDate();
        long overdueDays = returnDate == null ? LocalDate.now().toEpochDay() - dueDate.toEpochDay() : returnDate.toEpochDay() - dueDate.toEpochDay();

        if (overdueDays <= 0) {
            return 0.0;
        }
        return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
    }

    /**
     * Checks if a tape is available for rental.
     * @param tape The video tape to check for availability.
     * @return True if the tape is available, otherwise false.
     */
    public boolean checkTapeAvailability(VideoTape tape) {
        return !tape.isRented();
    }

    /**
     * Adds a video tape rental if customer has less than 20 rentals and the tape is available.
     * @param customer The customer renting the tape.
     * @param tape The video tape being rented.
     * @return True if the rental was processed successfully, otherwise false.
     */
    public boolean addVideoTapeRental(Customer customer, VideoTape tape) {
        if (customer.getRentals().size() >= 20 || !checkTapeAvailability(tape)) {
            return false;
        }
        RentalTransaction rental = new RentalTransaction(customer, tape);
        customer.addRental(rental);
        tape.setRented(true);
        return true;
    }

    /**
     * Calculates the total price for a customer's rental transaction.
     * @param customer The customer whose total price is to be calculated.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(Customer customer) {
        double totalPrice = 0.0;
        for (RentalTransaction rental : customer.getRentals()) {
            long rentalDays = rental.getReturnDate() == null ? LocalDate.now().toEpochDay() - rental.getRentalDate().toEpochDay() : rental.getReturnDate().toEpochDay() - rental.getRentalDate().toEpochDay();
            totalPrice += rentalDays * 1.0; // $1.00 per day
            totalPrice += calculatePastDueAmount(rental);
        }
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    /**
     * Lists all unreturned tapes rented by a customer.
     * @param customer The customer whose unreturned tapes are to be retrieved.
     * @return A list of unreturned video tapes.
     */
    public List<VideoTape> listUnreturnedTapes(Customer customer) {
        return customer.getRentals().stream()
                .filter(rental -> rental.getReturnDate() == null)
                .map(RentalTransaction::getVideoTape)
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:29:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample5\src\FJC.java:169: 错误: 找不到符号
            long rentalDays = rental.getReturnDate() == null ? LocalDate.now().toEpochDay() - rental.getRentalDate().toEpochDay() : rental.getReturnDate().toEpochDay() - rental.getRentalDate().toEpochDay();
                                                                                                    ^
  符号:   方法 getRentalDate()
  位置: 类型为RentalTransaction的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample5\src\FJC.java:169: 错误: 找不到符号
            long rentalDays = rental.getReturnDate() == null ? LocalDate.now().toEpochDay() - rental.getRentalDate().toEpochDay() : rental.getReturnDate().toEpochDay() - rental.getRentalDate().toEpochDay();
                                                                                                                                                                                ^
  符号:   方法 getRentalDate()
  位置: 类型为RentalTransaction的变量 rental
2 个错误
=== END COMPILE LOG ===*/
