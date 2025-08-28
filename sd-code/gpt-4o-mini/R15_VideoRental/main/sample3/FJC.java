import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * Represents a customer in the video rental system.
 */
class Customer {
    private String id;
    private String name;
    private List<RentalTransaction> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.rentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<RentalTransaction> getRentals() {
        return rentals;
    }

    public void addRental(RentalTransaction rental) {
        this.rentals.add(rental);
    }

    public void removeRental(RentalTransaction rental) {
        this.rentals.remove(rental);
    }

    /**
     * Calculates the total overdue fees for the customer's active rentals.
     * @return Total overdue fees rounded to two decimal places.
     */
    public double calculateTotalOverdueFees() {
        double totalOverdueFees = 0.0;
        for (RentalTransaction rental : rentals) {
            totalOverdueFees += rental.calculateOverdueFee();
        }
        return roundToTwoDecimalPlaces(totalOverdueFees);
    }

    /**
     * Rounds a given amount to two decimal places.
     * @param amount Amount to round.
     * @return Rounded amount.
     */
    private double roundToTwoDecimalPlaces(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }
}

/**
 * Represents a video tape in the inventory.
 */
class VideoTape {
    private String id;
    private String title;
    private boolean isRented;

public VideoTape() {
        this.isRented = false;
    }
    public VideoTape(String id, String title) {
        this.id = id;
        this.title = title;
        this.isRented = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isRented() {
        return isRented;
    }

    public void rent() {
        this.isRented = true;
    }

    public void returnTape() {
        this.isRented = false;
    }
}

/**
 * Represents a rental transaction for a video tape.
 */
class RentalTransaction {
    private Customer customer;
    private VideoTape videoTape;
    private Date rentalDate;
    private Date returnDate;
    private int rentalDays;

public RentalTransaction() {
    }
    public RentalTransaction(Customer customer, VideoTape videoTape, int rentalDays) {
        this.customer = customer;
        this.videoTape = videoTape;
        this.rentalDays = rentalDays;
        this.rentalDate = new Date(); // Current date
        this.videoTape.rent();
    }

    public void returnTape(Date returnDate) {
        this.returnDate = returnDate;
        this.videoTape.returnTape();
    }

    /**
     * Calculates the overdue fee for this rental transaction.
     * @return Overdue fee rounded to two decimal places.
     */
    public double calculateOverdueFee() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date dueDate = new Date(rentalDate.getTime() + (rentalDays * 24 * 60 * 60 * 1000)); // Due date calculation
        double overdueFee = 0.0;

        if (returnDate != null) {
            if (returnDate.after(dueDate)) {
                long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
                overdueFee = overdueDays * 0.5;
            }
        } else {
            long overdueDays = (new Date().getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
            overdueFee = overdueDays * 0.5;
        }

        return roundToTwoDecimalPlaces(overdueFee);
    }

    private double roundToTwoDecimalPlaces(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }
}

/**
 * Represents the video rental system that manages rentals and inventory.
 */
class VideoRentalSystem {
    private List<VideoTape> inventory;

    public VideoRentalSystem() {
        this.inventory = new ArrayList<>();
    }

    public void addVideoTape(VideoTape tape) {
        this.inventory.add(tape);
    }

    /**
     * Checks if a tape is available for rental on the current date.
     * @param tape The video tape to check.
     * @return True if available, otherwise false.
     */
    public boolean checkTapeAvailability(VideoTape tape) {
        if (tape.isRented()) {
            return false;
        }
        return true;
    }

    /**
     * Adds a video tape rental for a customer.
     * @param customer The customer renting the tape.
     * @param tape The tape being rented.
     * @param rentalDays The number of days to rent the tape.
     * @return True if the rental is successful, otherwise false.
     */
    public boolean addVideoTapeRental(Customer customer, VideoTape tape, int rentalDays) {
        if (customer.getRentals().size() >= 20) {
            return false; // Max rentals exceeded
        }
        if (customer.calculateTotalOverdueFees() > 0) {
            return false; // Past due amount exists
        }
        if (!checkTapeAvailability(tape)) {
            return false; // Tape not available
        }

        RentalTransaction rentalTransaction = new RentalTransaction(customer, tape, rentalDays);
        customer.addRental(rentalTransaction);
        return true;
    }

    /**
     * Calculates the total price for a customer's rental transaction.
     * @param customer The customer whose rentals are being calculated.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice(Customer customer) {
        double baseRentalFee = customer.getRentals().stream()
                .mapToDouble(rental -> rentalDays * 1.0).sum(); // Assuming rentalDays is available
        double overdueFees = customer.calculateTotalOverdueFees();
        return roundToTwoDecimalPlaces(baseRentalFee + overdueFees);
    }

    private double roundToTwoDecimalPlaces(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }

    /**
     * Lists all unreturned tapes for a customer.
     * @param customer The customer whose unreturned tapes are to be listed.
     * @return A list of unreturned tapes.
     */
    public List<VideoTape> listUnreturnedTapes(Customer customer) {
        List<VideoTape> unreturnedTapes = new ArrayList<>();
        for (RentalTransaction rental : customer.getRentals()) {
            if (rental.returnDate == null) {
                unreturnedTapes.add(rental.videoTape);
            }
        }
        return unreturnedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:29:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample3\src\FJC.java:204: 错误: 找不到符号
                .mapToDouble(rental -> rentalDays * 1.0).sum(); // Assuming rentalDays is available
                                       ^
  符号:   变量 rentalDays
  位置: 类 VideoRentalSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample3\src\FJC.java:221: 错误: returnDate 在 RentalTransaction 中是 private 访问控制
            if (rental.returnDate == null) {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample3\src\FJC.java:222: 错误: videoTape 在 RentalTransaction 中是 private 访问控制
                unreturnedTapes.add(rental.videoTape);
                                          ^
3 个错误
=== END COMPILE LOG ===*/
