import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can rent videos.
 */
class Customer {
    private String accountNumber;
    private String idCard;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String accountNumber, String idCard) {
        this.accountNumber = accountNumber;
        this.idCard = idCard;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }

    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    /**
     * Checks if the customer has any past-due amounts.
     * @return true if the customer has any past-due amounts, false otherwise.
     */
    public boolean hasPastDue() {
        for (Rental rental : rentals) {
            if (rental.calculatePastDueFee() > 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * Lists all unreturned tapes for this customer.
     * @return A list of video IDs that haven't been returned.
     */
    public List<String> listUnreturnedTapes() {
        List<String> unreturned = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getVideo().getVideoId());
            }
        }
        return unreturned;
    }
}

/**
 * Represents a video tape in the store.
 */
class Video {
    private String videoId;
    private String title;
    private boolean isAvailable;
    private Rental currentRental;

public Video() {
        this.isAvailable = true;
        this.currentRental = null;
    }
    public Video(String videoId, String title) {
        this.videoId = videoId;
        this.title = title;
        this.isAvailable = true;
        this.currentRental = null;
    }

    // Getters and Setters
    public String getVideoId() { return videoId; }
    public void setVideoId(String videoId) { this.videoId = videoId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public Rental getCurrentRental() { return currentRental; }
    public void setCurrentRental(Rental currentRental) { this.currentRental = currentRental; }
}

/**
 * Represents a rental transaction.
 */
class Rental {
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private Customer customer;
    private Video video;

public Rental() {
        this.returnDate = null;
    }
    public Rental(LocalDate startDate, LocalDate dueDate, Customer customer, Video video) {
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.customer = customer;
        this.video = video;
    }

    // Getters and Setters
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Video getVideo() { return video; }
    public void setVideo(Video video) { this.video = video; }

    /**
     * Calculates the past-due fee for this rental.
     * @param current_date The current date to consider if returnDate is null.
     * @return The past-due fee rounded to two decimal places.
     */
    public double calculatePastDueFee(LocalDate current_date) {
        LocalDate returnDate = this.returnDate != null ? this.returnDate : current_date;
        if (returnDate.isBefore(this.dueDate) || returnDate.equals(this.dueDate)) {
            return 0.0;
        }
        long overdueDays = java.time.temporal.ChronoUnit.DAYS.between(this.dueDate, returnDate);
        return Math.round((overdueDays * 0.5) * 100.0) / 100.0;
    }
}

/**
 * Manages the video rental store operations.
 */
class Store {
    private List<Video> inventory;

    public Store() {
        this.inventory = new ArrayList<>();
    }

    // Getters and Setters
    public List<Video> getInventory() { return inventory; }
    public void setInventory(List<Video> inventory) { this.inventory = inventory; }

    /**
     * Checks if a video tape is available for rental.
     * @param videoId The ID of the video to check.
     * @return true if the video is available, false otherwise.
     */
    public boolean isTapeAvailable(String videoId) {
        for (Video video : inventory) {
            if (video.getVideoId().equals(videoId)) {
                return video.isAvailable();
            }
        }
        return false;
    }

    /**
     * Adds a new video tape to the inventory.
     * @param video The video to add.
     */
    public void addVideoToInventory(Video video) {
        this.inventory.add(video);
    }

    /**
     * Processes a video tape rental.
     * @param customer The customer renting the video.
     * @param videoId The ID of the video to rent.
     * @param startDate The start date of the rental.
     * @param dueDate The due date of the rental.
     * @return true if the rental was successful, false otherwise.
     */
    public boolean addVideoTapeRental(Customer customer, String videoId, LocalDate startDate, LocalDate dueDate) {
        if (customer.getRentals().size() >= 20) {
            return false;
        }
        if (customer.hasPastDue()) {
            return false;
        }

        Video video = findVideo(videoId);
        if (video == null || !video.isAvailable()) {
            return false;
        }

        Rental rental = new Rental(startDate, dueDate, customer, video);
        customer.getRentals().add(rental);
        video.setAvailable(false);
        video.setCurrentRental(rental);
        return true;
    }

    private Video findVideo(String videoId) {
        for (Video video : inventory) {
            if (video.getVideoId().equals(videoId)) {
                return video;
            }
        }
        return null;
    }

    /**
     * Processes the return of a rented video.
     * @param videoId The ID of the video being returned.
     * @param returnDate The date the video is being returned.
     */
    public void processReturn(String videoId, LocalDate returnDate) {
        Video video = findVideo(videoId);
        if (video != null && video.getCurrentRental() != null) {
            Rental rental = video.getCurrentRental();
            rental.setReturnDate(returnDate);
            video.setAvailable(true);
            video.setCurrentRental(null);
        }
    }

    /**
     * Calculates the total price for a customer's transaction.
     * @param customer The customer whose transaction is being calculated.
     * @param currentDate The current date to consider for overdue fees.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(Customer customer, LocalDate currentDate) {
        double totalPrice = 0.0;
        for (Rental rental : customer.getRentals()) {
            long rentalDays = java.time.temporal.ChronoUnit.DAYS.between(rental.getStartDate(), rental.getDueDate());
            totalPrice += rentalDays * 1.0;
            if (rental.getReturnDate() == null) {
                totalPrice += rental.calculatePastDueFee(currentDate);
            }
        }
        return Math.round(totalPrice * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:09:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample4\src\FJC.java:36: 错误: 无法将类 Rental中的方法 calculatePastDueFee应用到给定类型;
            if (rental.calculatePastDueFee() > 0) {
                      ^
  需要: LocalDate
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
