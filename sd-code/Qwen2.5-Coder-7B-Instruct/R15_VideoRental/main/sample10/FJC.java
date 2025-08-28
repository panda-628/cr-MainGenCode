import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Represents a video rental system.
 */
 class VideoRentalSystem {
    private List<Customer> customers;
    private Inventory inventory;

    public VideoRentalSystem() {
        customers = new ArrayList<>();
        inventory = new Inventory();
    }

    /**
     * Adds a new customer to the system.
     * @param customer The customer to add.
     */
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Finds a customer by their account number.
     * @param accountNumber The account number of the customer.
     * @return The customer if found, otherwise null.
     */
    public Customer findCustomer(String accountNumber) {
        for (Customer customer : customers) {
            if (customer.getAccountNumber().equals(accountNumber)) {
                return customer;
            }
        }
        return null;
    }
}

/**
 * Represents a customer.
 */
 class Customer {
    private String accountNumber;
    private List<Rental> rentals;
    private String idCardNumber;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String accountNumber, String idCardNumber) {
        this.accountNumber = accountNumber;
        this.idCardNumber = idCardNumber;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a rental to the customer's list of rentals.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Removes a rental from the customer's list of rentals.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    /**
     * Calculates the total outstanding amount for all active rentals.
     * @return The total outstanding amount.
     */
    public double getOutstandingAmount() {
        return rentals.stream()
                .mapToDouble(r -> r.calculateOverdueFee(new Date()) + r.getRentalDays())
                .sum();
    }

    /**
     * Checks if the customer has any past-due rentals.
     * @return true if there are past-due rentals, false otherwise.
     */
    public boolean hasPastDueAmount() {
        return rentals.stream()
                .anyMatch(r -> r.calculateOverdueFee(new Date()) > 0);
    }

    // Getters and Setters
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

    public String getIdCardNumber() {
        return idCardNumber;
    }

    public void setIdCardNumber(String idCardNumber) {
        this.idCardNumber = idCardNumber;
    }
}

/**
 * Represents a video.
 */
 class Video {
    private String id;
    private String title;

public Video() {
    }
    public Video(String id, String title) {
        this.id = id;
        this.title = title;
    }

    /**
     * Checks if the video is available for rental on a given date.
     * @param dueDate The due date for the rental.
     * @return true if the video is available, false otherwise.
     */
    public boolean isAvailable(Date dueDate) {
        return Inventory.getInstance().isVideoAvailable(getId(), dueDate);
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}

/**
 * Represents a rental.
 */
 class Rental {
    private Date rentalDate;
    private Date dueDate;
    private Date returnDate;
    private Video video;
    private Customer customer;

public Rental() {
    }
    public Rental(Date rentalDate, Date dueDate, Video video, Customer customer) {
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.video = video;
        this.customer = customer;
    }

    /**
     * Calculates the overdue fee for the rental.
     * @param returnDate The actual return date of the rental.
     * @return The overdue fee, or 0 if not overdue.
     */
    public double calculateOverdueFee(Date returnDate) {
        if (returnDate == null) {
            return 0.0;
        }
        long diffInMillies = returnDate.getTime() - dueDate.getTime();
        long diffInDays = diffInMillies / (24 * 60 * 60 * 1000);
        if (diffInDays <= 0) {
            return 0.0;
        } else {
            return diffInDays * 0.5;
        }
    }

    /**
     * Returns the number of days the video was rented.
     * @return The number of rental days.
     */
    public int getRentalDays() {
        long diffInMillies = dueDate.getTime() - rentalDate.getTime();
        return (int) (diffInMillies / (24 * 60 * 60 * 1000));
    }

    /**
     * Returns the return date of the rental.
     * @return The return date.
     */
    public Date getReturnDate() {
        return returnDate;
    }

    /**
     * Returns the due date of the rental.
     * @return The due date.
     */
    public Date getDueDate() {
        return dueDate;
    }

    // Getters and Setters
    public Date getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

/**
 * Represents a video inventory.
 */
 class Inventory {
    private static Inventory instance;
    private Map<String, Video> videos;

    private Inventory() {
        videos = new HashMap<>();
    }

    public static Inventory getInstance() {
        if (instance == null) {
            instance = new Inventory();
        }
        return instance;
    }

    /**
     * Adds a video to the inventory.
     * @param video The video to add.
     */
    public void addVideo(Video video) {
        videos.put(video.getId(), video);
    }

    /**
     * Removes a video from the inventory.
     * @param video The video to remove.
     */
    public void removeVideo(Video video) {
        videos.remove(video.getId());
    }

    /**
     * Retrieves a video by its ID.
     * @param videoId The ID of the video.
     * @return The video if found, otherwise null.
     */
    public Video getVideoById(String videoId) {
        return videos.get(videoId);
    }

    /**
     * Checks if a video is available for rental on a given date.
     * @param videoId The ID of the video.
     * @param dueDate The due date for the rental.
     * @return true if the video is available, false otherwise.
     */
    public boolean isVideoAvailable(String videoId, Date dueDate) {
        Video video = getVideoById(videoId);
        if (video == null) {
            return false;
        }
        for (Rental rental : Customer.getInstance().getRentals()) {
            if (rental.getVideo().getId().equals(videoId) && rental.getReturnDate() == null) {
                return false;
            }
        }
        return video.isAvailable(dueDate);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:34:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R15_VideoRental_sample10\src\FJC.java:14: 错误: Inventory() 在 Inventory 中是 private 访问控制
        inventory = new Inventory();
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R15_VideoRental_sample10\src\FJC.java:286: 错误: 找不到符号
        for (Rental rental : Customer.getInstance().getRentals()) {
                                     ^
  符号:   方法 getInstance()
  位置: 类 Customer
2 个错误
=== END COMPILE LOG ===*/
