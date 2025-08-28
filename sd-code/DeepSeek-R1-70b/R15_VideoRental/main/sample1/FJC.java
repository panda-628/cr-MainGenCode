import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can rent videos.
 */
class Customer {
    private String idCard;
    private String accountNumber;
    private String name;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String idCard, String accountNumber, String name) {
        this.idCard = idCard;
        this.accountNumber = accountNumber;
        this.name = name;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    /**
     * Adds a new rental for this customer if all conditions are met.
     * @param video The video to be rented.
     * @param dueDate The due date of the rental in "yyyy-MM-dd" format.
     * @return True if the rental is successfully added, false otherwise.
     */
    public boolean addRental(Video video, String dueDate) {
        if (rentals.size() >= 20) {
            return false;
        }
        for (Rental rental : rentals) {
            if (rental.calculatePastDue(LocalDate.now().toString()) > 0) {
                return false;
            }
        }
        if (!video.isAvailable()) {
            return false;
        }
        Rental newRental = new Rental();
        newRental.setStartDate(LocalDate.now().toString());
        newRental.setDueDate(dueDate);
        newRental.setReturnDate(null);
        newRental.setCustomer(this);
        newRental.setVideo(video);
        this.rentals.add(newRental);
        video.getRentals().add(newRental);
        return true;
    }

    /**
     * Calculates the total price for all active rentals of this customer.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice() {
        double totalPrice = 0.0;
        for (Rental rental : rentals) {
            LocalDate startDate = LocalDate.parse(rental.getStartDate());
            LocalDate dueDate = LocalDate.parse(rental.getDueDate());
            long rentalDays = ChronoUnit.DAYS.between(startDate, dueDate);
            totalPrice += rentalDays * 1.0;

            double overdueFee = rental.calculatePastDue(LocalDate.now().toString());
            totalPrice += overdueFee;
        }
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    /**
     * Lists the bar codes of all unreturned tapes for this customer.
     * @return A list of bar code IDs of unreturned tapes.
     */
    public List<String> listUnreturnedTapes() {
        List<String> unreturned = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getVideo().getBarCodeId());
            }
        }
        return unreturned;
    }
}

/**
 * Represents a video tape available for rental.
 */
class Video {
    private String barCodeId;
    private String title;
    private double dailyPrice;
    private List<Rental> rentals;

public Video() {
        this.rentals = new ArrayList<>();
    }
    public Video(String barCodeId, String title, double dailyPrice) {
        this.barCodeId = barCodeId;
        this.title = title;
        this.dailyPrice = dailyPrice;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public String getBarCodeId() { return barCodeId; }
    public void setBarCodeId(String barCodeId) { this.barCodeId = barCodeId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    /**
     * Checks if the video is currently available for rental.
     * @return True if available, false otherwise.
     */
    public boolean isAvailable() {
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a rental transaction of a video tape.
 */
class Rental {
    private String startDate;
    private String dueDate;
    private String returnDate;
    private Customer customer;
    private Video video;

    public Rental() {}

    // Getters and Setters
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Video getVideo() { return video; }
    public void setVideo(Video video) { this.video = video; }

    /**
     * Calculates the past-due fee for this rental.
     * @param currentDateString The current date in "yyyy-MM-dd" format.
     * @return The past-due fee rounded to two decimal places.
     */
    public double calculatePastDue(String currentDateString) {
        LocalDate dueDate = LocalDate.parse(this.dueDate);
        LocalDate returnDate = this.returnDate == null ? null : LocalDate.parse(this.returnDate);
        LocalDate currentDate = LocalDate.parse(currentDateString);

        if (returnDate != null) {
            if (returnDate.isAfter(dueDate)) {
                long days = ChronoUnit.DAYS.between(dueDate, returnDate);
                return Math.round(days * 0.5 * 100.0) / 100.0;
            } else {
                return 0.0;
            }
        } else {
            long days = ChronoUnit.DAYS.between(dueDate, currentDate);
            if (days < 0) {
                days = 0;
            }
            double fee = days * 0.5;
            return Math.round(fee * 100.0) / 100.0;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:39:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
