import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a video tape.
 */
 class Video {
    private String id;
    private String title;
    private Date dueDate;

    /**
     * Constructs a new Video object.
     *
     * @param id    The unique ID of the video.
     * @param title The title of the video.
     */
public Video() {
    }
    public Video(String id, String title) {
        this.id = id;
        this.title = title;
    }

    /**
     * Gets the unique ID of the video.
     *
     * @return The video ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the title of the video.
     *
     * @return The video title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the due date for the video.
     *
     * @param dueDate The due date.
     */
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Calculates the overdue amount for this video.
     *
     * @param returnDate The actual return date of the video.
     * @return The overdue amount, rounded to two decimal places.
     */
    public BigDecimal calculateOverdueAmount(Date returnDate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date currentDate = new Date();
        if (returnDate == null) {
            try {
                returnDate = dateFormat.parse(dateFormat.format(currentDate));
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        if (returnDate.compareTo(dueDate) <= 0) {
            return BigDecimal.ZERO;
        } else {
            long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
            BigDecimal overdueFee = new BigDecimal(overdueDays * 0.5).setScale(2, RoundingMode.HALF_UP);
            return overdueFee;
        }
    }
}

/**
 * Represents a customer.
 */
 class Customer {
    private String accountNumber;
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Constructs a new Customer object.
     *
     * @param accountNumber The account number of the customer.
     */
public Customer() {
    }
    public Customer(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    /**
     * Gets the account number of the customer.
     *
     * @return The customer's account number.
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Adds a rental to the customer's list of rentals.
     *
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Gets the list of rentals for the customer.
     *
     * @return The list of rentals.
     */
    public List<Rental> getRentals() {
        return rentals;
    }

    /**
     * Checks if the customer has any past-due rentals.
     *
     * @return true if there are past-due rentals, false otherwise.
     */
    public boolean hasPastDueRentals() {
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                return true;
            }
        }
        return false;
    }

    /**
     * Calculates the total overdue amount for this customer.
     *
     * @return The total overdue amount, rounded to two decimal places.
     */
    public BigDecimal calculateTotalOverdueAmount() {
        BigDecimal totalOverdueAmount = BigDecimal.ZERO;
        for (Rental rental : rentals) {
            totalOverdueAmount = totalOverdueAmount.add(rental.calculateOverdueAmount());
        }
        return totalOverdueAmount;
    }
}

/**
 * Represents a rental transaction.
 */
 class Rental {
    private Video video;
    private Customer customer;
    private Date rentalDate;
    private Date returnDate;

    /**
     * Constructs a new Rental object.
     *
     * @param video      The video being rented.
     * @param customer The customer renting the video.
     */
public Rental() {
        this.rentalDate = new Date();
    }
    public Rental(Video video, Customer customer) {
        this.video = video;
        this.customer = customer;
        this.rentalDate = new Date();
    }

    /**
     * Gets the video being rented.
     *
     * @return The rented video.
     */
    public Video getVideo() {
        return video;
    }

    /**
     * Gets the customer renting the video.
     *
     * @return The renting customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Gets the rental date.
     *
     * @return The rental date.
     */
    public Date getRentalDate() {
        return rentalDate;
    }

    /**
     * Gets the return date.
     *
     * @return The return date.
     */
    public Date getReturnDate() {
        return returnDate;
    }

    /**
     * Sets the return date for this rental.
     *
     * @param returnDate The return date.
     */
    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Calculates the overdue amount for this rental.
     *
     * @return The overdue amount, rounded to two decimal places.
     */
    public BigDecimal calculateOverdueAmount() {
        return video.calculateOverdueAmount(getReturnDate());
    }
}

/**
 * Represents a video store.
 */
 class VideoStore {
    private List<Video> inventory = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    /**
     * Adds a video to the inventory.
     *
     * @param video The video to add.
     */
public VideoStore() {
    }
    public void addVideo(Video video) {
        inventory.add(video);
    }

    /**
     * Adds a customer to the store.
     *
     * @param customer The customer to add.
     */
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Checks if a video is available for rental on a given date.
     *
     * @param videoId The ID of the video to check.
     * @return true if the video is available, false otherwise.
     */
    public boolean isVideoAvailable(String videoId) {
        for (Video video : inventory) {
            if (video.getId().equals(videoId) && video.getDueDate() == null) {
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a video tape rental for a customer.
     *
     * @param videoId The ID of the video to rent.
     * @param customerId The ID of the customer renting the video.
     * @return true if the rental was successful, false otherwise.
     */
    public boolean addVideoRental(String videoId, String customerId) {
        Video video = getVideoById(videoId);
        Customer customer = getCustomerById(customerId);
        if (video == null || customer == null) {
            return false;
        }
        if (customer.getRentals().size() >= 20 || customer.hasPastDueRentals()) {
            return false;
        }
        if (!isVideoAvailable(videoId)) {
            return false;
        }
        Rental rental = new Rental(video, customer);
        customer.addRental(rental);
        return true;
    }

    /**
     * Gets a video by its ID.
     *
     * @param videoId The ID of the video.
     * @return The video with the given ID, or null if not found.
     */
    public Video getVideoById(String videoId) {
        for (Video video : inventory) {
            if (video.getId().equals(videoId)) {
                return video;
            }
        }
        return null;
    }

    /**
     * Gets a customer by their ID.
     *
     * @param customerId The ID of the customer.
     * @return The customer with the given ID, or null if not found.
     */
    public Customer getCustomerById(String customerId) {
        for (Customer customer : customers) {
            if (customer.getAccountNumber().equals(customerId)) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Calculates the total price for a customer's rental transaction.
     *
     * @param customerId The ID of the customer.
     * @return The total price, rounded to two decimal places.
     */
    public BigDecimal calculateTotalPrice(String customerId) {
        Customer customer = getCustomerById(customerId);
        if (customer == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Rental rental : customer.getRentals()) {
            long rentalDays = (rental.getReturnDate().getTime() - rental.getRentalDate().getTime()) / (24 * 60 * 60 * 1000);
            BigDecimal baseRentalFee = new BigDecimal(rentalDays * 1).setScale(2, RoundingMode.HALF_UP);
            totalPrice = totalPrice.add(baseRentalFee);
        }
        totalPrice = totalPrice.add(customer.calculateTotalOverdueAmount());
        return totalPrice;
    }

    /**
     * Lists unreturned tapes for a customer.
     *
     * @param customerId The ID of the customer.
     * @return The list of unreturned tapes.
     */
    public List<String> listUnreturnedTapes(String customerId) {
        Customer customer = getCustomerById(customerId);
        List<String> unreturnedTapes = new ArrayList<>();
        for (Rental rental : customer.getRentals()) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getVideo().getId());
            }
        }
        return unreturnedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:34:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R15_VideoRental_sample8\src\FJC.java:261: 错误: 找不到符号
            if (video.getId().equals(videoId) && video.getDueDate() == null) {
                                                      ^
  符号:   方法 getDueDate()
  位置: 类型为Video的变量 video
1 个错误
=== END COMPILE LOG ===*/
