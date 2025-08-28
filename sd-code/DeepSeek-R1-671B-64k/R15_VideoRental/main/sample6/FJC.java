import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a video tape available for rental.
 */
 class Video {
    private String barCodeId;
    private String title;
    private List<VideoRental> rentals = new ArrayList<>();

public Video() {
    }
    public Video(String barCodeId, String title) {
        this.barCodeId = barCodeId;
        this.title = title;
    }

    public String getBarCodeId() {
        return barCodeId;
    }

    public void setBarCodeId(String barCodeId) {
        this.barCodeId = barCodeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Checks if this video tape is available for rental on a given date.
     * A tape is unavailable if it belongs to any active rental with no return date.
     *
     * @param currentDate the date to check availability (format "yyyy-MM-dd")
     * @return true if the tape is available, false otherwise
     */
    public boolean isAvailable(String currentDate) {
        return rentals.stream().noneMatch(rental -> 
            rental.getReturnDate() == null && 
            DateUtils.compare(currentDate, rental.getRentalDate()) >= 0
        );
    }

    /**
     * Adds a rental record for this video and maintains bidirectional relationship.
     *
     * @param rental the video rental to add
     */
    public void addRental(VideoRental rental) {
        this.rentals.add(rental);
    }
}

/**
 * Represents a customer who can rent videos.
 */
 class Customer {
    private String accountNumber;
    private String name;
    private String idCard;
    private List<VideoRental> rentals = new ArrayList<>();

public Customer() {
    }
    public Customer(String accountNumber, String name, String idCard) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.idCard = idCard;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Adds a video rental for this customer.
     * Maintains bidirectional relationship and verifies constraints.
     *
     * @param video the video to rent
     * @param rentalDate the rental date (format "yyyy-MM-dd")
     * @param rentalDays number of days to rent
     * @return true if rental was added successfully, false if constraints violated
     */
    public boolean rentVideo(Video video, String rentalDate, int rentalDays) {
        if (getActiveRentalCount() >= 20) return false;
        if (calculateTotalOverdueFees(rentalDate) > 0) return false;
        if (!video.isAvailable(rentalDate)) return false;

        VideoRental rental = new VideoRental(video, this, rentalDate, rentalDays);
        rentals.add(rental);
        video.addRental(rental);
        return true;
    }

    /**
     * Calculates total overdue fees for active rentals as of a specific date.
     *
     * @param asOfDate calculation date (format "yyyy-MM-dd")
     * @return total overdue fees rounded to 2 decimals
     */
    public double calculateTotalOverdueFees(String asOfDate) {
        return rentals.stream()
            .filter(rental -> rental.getReturnDate() == null)
            .mapToDouble(rental -> rental.calculateOverdueFee(asOfDate))
            .reduce(0.0, Double::sum);
    }

    /**
     * Lists unreturned video tapes rented by this customer.
     *
     * @return list of unreturned videos
     */
    public List<Video> listUnreturnedTapes() {
        return rentals.stream()
            .filter(rental -> rental.getReturnDate() == null)
            .map(VideoRental::getVideo)
            .collect(Collectors.toList());
    }

    /**
     * Calculates total price for a new rental transaction including overdue fees.
     *
     * @param newRentals the new rentals to be added
     * @param currentDate the calculation date (format "yyyy-MM-dd")
     * @return total price rounded to 2 decimals
     */
    public double calculateTotalPrice(List<VideoRental> newRentals, String currentDate) {
        double baseFee = newRentals.stream()
            .mapToDouble(rental -> rental.getRentalDays() * 1.0)
            .sum();
        double overdueFees = calculateTotalOverdueFees(currentDate);
        return Math.round((baseFee + overdueFees) * 100) / 100.0;
    }

    private int getActiveRentalCount() {
        return (int) rentals.stream()
            .filter(rental -> rental.getReturnDate() == null)
            .count();
    }
}

/**
 * Represents a rental transaction for a single video tape.
 */
 class VideoRental {
    private String id;
    private Video video;
    private Customer customer;
    private String rentalDate;
    private String dueDate;
    private String returnDate;
    private int rentalDays;
    private boolean overdueFeePaid;

public VideoRental() {
    }
    public VideoRental(Video video, Customer customer, String rentalDate, int rentalDays) {
        this.video = video;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.rentalDays = rentalDays;
        this.dueDate = DateUtils.addDays(rentalDate, rentalDays);
    }

    // Getters and setters for all properties
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Video getVideo() { return video; }
    public void setVideo(Video video) { this.video = video; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public String getRentalDate() { return rentalDate; }
    public void setRentalDate(String rentalDate) { this.rentalDate = rentalDate; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }
    public int getRentalDays() { return rentalDays; }
    public void setRentalDays(int rentalDays) { this.rentalDays = rentalDays; }
    public boolean isOverdueFeePaid() { return overdueFeePaid; }
    public void setOverdueFeePaid(boolean overdueFeePaid) { this.overdueFeePaid = overdueFeePaid; }

    /**
     * Calculates overdue fee for this rental as of a specific date.
     *
     * @param asOfDate calculation date (format "yyyy-MM-dd")
     * @return overdue fee rounded to 2 decimals
     */
    public double calculateOverdueFee(String asOfDate) {
        String comparisonDate = (returnDate != null) ? returnDate : asOfDate;
        if (DateUtils.compare(comparisonDate, dueDate) <= 0) return 0.0;
        
        long daysOverdue = DateUtils.daysBetween(dueDate, comparisonDate);
        double fee = daysOverdue * 0.5;
        return Math.round(fee * 100) / 100.0;
    }
}

/**
 * Utility class for date operations (format: yyyy-MM-dd).
 */
 class DateUtils {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

public DateUtils() {
    }
    public static int compare(String date1, String date2) {
        LocalDate d1 = LocalDate.parse(date1, FORMATTER);
        LocalDate d2 = LocalDate.parse(date2, FORMATTER);
        return d1.compareTo(d2);
    }

    public static String addDays(String date, int days) {
        LocalDate d = LocalDate.parse(date, FORMATTER);
        return d.plusDays(days).format(FORMATTER);
    }

    public static long daysBetween(String start, String end) {
        LocalDate startDate = LocalDate.parse(start, FORMATTER);
        LocalDate endDate = LocalDate.parse(end, FORMATTER);
        return ChronoUnit.DAYS.between(startDate, endDate);
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:35:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
