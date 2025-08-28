import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with rental history.
 */
 class Customer {
    private String accountNumber;
    private List<Rental> rentals;
    private double pastDueAmount;

public Customer() {
        this.rentals = new ArrayList<>();
        this.pastDueAmount = 0.0;
    }
    public Customer(String accountNumber) {
        this.accountNumber = accountNumber;
        this.rentals = new ArrayList<>();
        this.pastDueAmount = 0.0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public double getPastDueAmount() {
        return pastDueAmount;
    }

    public void setPastDueAmount(double pastDueAmount) {
        this.pastDueAmount = pastDueAmount;
    }

    /**
     * Adds a rental to the customer's list of rentals.
     * @param rental The rental to add.
     * @return true if the rental was successfully added, false otherwise.
     */
    public boolean addRental(Rental rental) {
        if (rentals.size() < 20 && pastDueAmount == 0) {
            rentals.add(rental);
            return true;
        }
        return false;
    }

    /**
     * Removes a rental from the customer's list of rentals.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    /**
     * Checks if the customer has an available tape for rental on the given date.
     * @param video The video tape to check.
     * @param currentDate The current date.
     * @return true if the tape is available, false otherwise.
     */
    public boolean hasAvailableTape(Video video, LocalDate currentDate) {
        return Inventory.getInstance().isTapeAvailable(video, currentDate);
    }

    /**
     * Checks if the customer can rent a new tape.
     * @return true if the customer can rent, false otherwise.
     */
    public boolean canRental() {
        return rentals.size() < 20 && pastDueAmount == 0;
    }
}

/**
 * Represents a video rental transaction.
 */
 class Rental {
    private Video video;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double baseFee;
    private double overdueFee;

public Rental() {
        this.overdueFee = 0.0;
        this.returnDate = null;
    }
    public Rental(Video video, LocalDate dueDate) {
        this.video = video;
        this.dueDate = dueDate;
        this.baseFee = (dueDate.toEpochDay() - LocalDate.now().toEpochDay()) * 1.0;
        this.overdueFee = 0.0;
        this.returnDate = null;
    }

    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public void setBaseFee(double baseFee) {
        this.baseFee = baseFee;
    }

    public double getOverdueFee() {
        return overdueFee;
    }

    public void setOverdueFee(double overdueFee) {
        this.overdueFee = overdueFee;
    }

    /**
     * Adds an overdue fee to the rental.
     * @param fee The overdue fee to add.
     */
    public void addOverdueFee(double fee) {
        this.overdueFee += fee;
    }

    /**
     * Calculates the total fee for the rental, including overdue fees.
     * @return The total fee.
     */
    public double getTotalFee() {
        return baseFee + overdueFee;
    }

    /**
     * Marks the rental as returned with the given return date.
     * @param returnDate The return date.
     */
    public void markAsReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
        if (returnDate.isAfter(dueDate)) {
            int overdueDays = (int) (returnDate.toEpochDay() - dueDate.toEpochDay());
            this.overdueFee = overdueDays * 0.5;
        }
    }

    /**
     * Checks if the rental is overdue.
     * @return true if the rental is overdue, false otherwise.
     */
    public boolean isOverdue() {
        return returnDate == null && LocalDate.now().isAfter(dueDate);
    }

    /**
     * Checks if the rental has been returned.
     * @return true if the rental has been returned, false otherwise.
     */
    public boolean isReturned() {
        return returnDate != null;
    }
}

/**
 * Represents a video tape.
 */
 class Video {
    private String id;
    private String title;
    private boolean isAvailable;

public Video() {
        this.isAvailable = true;
    }
    public Video(String id, String title) {
        this.id = id;
        this.title = title;
        this.isAvailable = true;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    /**
     * Checks if the video is available for rental on the given date.
     * @param currentDate The current date.
     * @return true if the video is available, false otherwise.
     */
    public boolean isAvailable(LocalDate currentDate) {
        return Inventory.getInstance().isTapeAvailable(this, currentDate);
    }
}

/**
 * Represents a video tape inventory.
 */
 class Inventory {
    private static Inventory instance;
    private List<Video> videos;

    private Inventory() {
        this.videos = new ArrayList<>();
        // Initialize inventory with some videos
        videos.add(new Video("001", "Video 1"));
        videos.add(new Video("002", "Video 2"));
    }

    public static Inventory getInstance() {
        if (instance == null) {
            instance = new Inventory();
        }
        return instance;
    }

    public Video getVideoById(String id) {
        for (Video video : videos) {
            if (video.getId().equals(id)) {
                return video;
            }
        }
        return null;
    }

    /**
     * Checks if a video tape is available for rental.
     * @param video The video tape to check.
     * @param currentDate The current date.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isTapeAvailable(Video video, LocalDate currentDate) {
        return video.isAvailable();
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:51:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
