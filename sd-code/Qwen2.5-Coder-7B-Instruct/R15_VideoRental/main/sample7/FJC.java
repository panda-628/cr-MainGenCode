import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

 class VideoRentalSystem {

    private List<Customer> customers;
    private List<Video> videos;
    private List<Rental> rentals;
    private List<Account> accounts;

    public VideoRentalSystem() {
        customers = new ArrayList<>();
        videos = new ArrayList<>();
        rentals = new ArrayList<>();
        accounts = new ArrayList<>();
    }

    // Getter and Setter methods

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Video> getVideos() {
        return videos;
    }

    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    // Method to calculate overdue amount
    public BigDecimal calculateOverdueFee(Rental rental) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date currentDate = new Date();
        Date dueDate = null;
        Date returnDate = null;

        try {
            dueDate = dateFormat.parse(rental.getDueDate());
            returnDate = rental.getReturnDate() != null ? dateFormat.parse(rental.getReturnDate()) : currentDate;
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format", e);
        }

        long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);

        if (overdueDays <= 0) {
            return BigDecimal.ZERO;
        } else {
            return new BigDecimal(overdueDays).multiply(new BigDecimal(0.5)).setScale(2, RoundingMode.HALF_UP);
        }
    }

    // Method to check tape availability
    public boolean isVideoAvailable(String videoId, String currentDate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        try {
            Date today = dateFormat.parse(currentDate);
            Video video = findVideoById(videoId);

            if (video == null || !video.isAvailable()) {
                return false;
            }

            List<Rental> activeRentals = findActiveRentalsByVideo(video);
            if (activeRentals.isEmpty()) {
                return true;
            }

            for (Rental rental : activeRentals) {
                if (rental.getReturnDate() == null) {
                    return false;
                }
            }

            return true;
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format", e);
        }
    }

    // Method to add a video tape rental
    public boolean addVideoRental(String customerId, String videoId, String currentDate, String dueDate) {
        Customer customer = findCustomerById(customerId);
        Video video = findVideoById(videoId);

        if (customer == null || video == null) {
            return false;
        }

        if (customer.getRentalCount() >= 20 || customer.getAccount().getBalance() > 0) {
            return false;
        }

        if (!isVideoAvailable(videoId, currentDate)) {
            return false;
        }

        Rental rental = new Rental(customer, video, currentDate, dueDate);
        customer.addRental(rental);
        video.setRental(rental);
        rentals.add(rental);

        return true;
    }

    // Method to calculate total price for a customer's rental transaction
    public BigDecimal calculateTotalPrice(String customerId) {
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal baseRentalFee = BigDecimal.ZERO;
        BigDecimal overdueFee = BigDecimal.ZERO;

        for (Rental rental : customer.getRentalCount() > 0 ? customer.getRentedVideos() : Collections.emptyList()) {
            baseRentalFee = baseRentalFee.add(new BigDecimal(1));
            overdueFee = overdueFee.add(calculateOverdueFee(rental));
        }

        return baseRentalFee.add(overdueFee).setScale(2, RoundingMode.HALF_UP);
    }

    // Method to list unreturned tapes for a customer
    public List<String> listUnreturnedTapes(String customerId) {
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            return Collections.emptyList();
        }

        List<String> unreturnedTapes = new ArrayList<>();
        for (Rental rental : customer.getRentedVideos()) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getVideo().getVideoId());
            }
        }

        return unreturnedTapes;
    }

    // Helper methods

    private Customer findCustomerById(String customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId().equals(customerId)) {
                return customer;
            }
        }
        return null;
    }

    private Video findVideoById(String videoId) {
        for (Video video : videos) {
            if (video.getVideoId().equals(videoId)) {
                return video;
            }
        }
        return null;
    }

    private List<Rental> findActiveRentalsByVideo(Video video) {
        List<Rental> activeRentals = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getVideo() == video && rental.getReturnDate() == null) {
                activeRentals.add(rental);
            }
        }
        return activeRentals;
    }
}

class Customer {
    private String customerId;
    private String name;
    private IdCard idCard;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String customerId, String name, IdCard idCard) {
        this.customerId = customerId;
        this.name = name;
        this.idCard = idCard;
        this.rentals = new ArrayList<>();
    }

    // Getter and Setter methods

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public IdCard getIdCard() {
        return idCard;
    }

    public void setIdCard(IdCard idCard) {
        this.idCard = idCard;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public int getRentalCount() {
        return rentals.size();
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public List<Video> getRentedVideos() {
        return rentals.stream().map(Rental::getVideo).toList();
    }
}

class Video {
    private String videoId;
    private String title;
    private boolean available;
    private Rental rental;

public Video() {
        this.available = true;
        this.rental = null;
    }
    public Video(String videoId, String title) {
        this.videoId = videoId;
        this.title = title;
        this.available = true;
        this.rental = null;
    }

    // Getter and Setter methods

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Rental getRental() {
        return rental;
    }

    public void setRental(Rental rental) {
        this.rental = rental;
    }
}

class Rental {
    private String rentalId;
    private Customer customer;
    private Video video;
    private String rentalDate;
    private String dueDate;
    private String returnDate;
    private BigDecimal overdueFee;

public Rental() {
        this.rentalId = UUID.randomUUID().toString();
        this.returnDate = null;
        this.overdueFee = BigDecimal.ZERO;
    }
    public Rental(Customer customer, Video video, String rentalDate, String dueDate) {
        this.rentalId = UUID.randomUUID().toString();
        this.customer = customer;
        this.video = video;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.overdueFee = BigDecimal.ZERO;
    }

    // Getter and Setter methods

    public String getRentalId() {
        return rentalId;
    }

    public void setRentalId(String rentalId) {
        this.rentalId = rentalId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(String rentalDate) {
        this.rentalDate = rentalDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public BigDecimal getOverdueFee() {
        return overdueFee;
    }

    public void setOverdueFee(BigDecimal overdueFee) {
        this.overdueFee = overdueFee;
    }
}

class IdCard {
    private String idCardNumber;

public IdCard() {
    }
    public IdCard(String idCardNumber) {
        this.idCardNumber = idCardNumber;
    }

    // Getter and Setter methods

    public String getIdCardNumber() {
        return idCardNumber;
    }

    public void setIdCardNumber(String idCardNumber) {
        this.idCardNumber = idCardNumber;
    }
}

class Account {
    private String accountId;
    private String customerId;
    private BigDecimal balance;
    private List<Rental> rentals;

public Account() {
        this.rentals = new ArrayList<>();
    }
    public Account(String accountId, String customerId, BigDecimal balance) {
        this.accountId = accountId;
        this.customerId = customerId;
        this.balance = balance;
        this.rentals = new ArrayList<>();
    }

    // Getter and Setter methods

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:34:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R15_VideoRental_sample7\src\FJC.java:116: 错误: 找不到符号
        if (customer.getRentalCount() >= 20 || customer.getAccount().getBalance() > 0) {
                                                       ^
  符号:   方法 getAccount()
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R15_VideoRental_sample7\src\FJC.java:142: 错误: 不兼容的类型: Object无法转换为Rental
        for (Rental rental : customer.getRentalCount() > 0 ? customer.getRentedVideos() : Collections.emptyList()) {
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R15_VideoRental_sample7\src\FJC.java:158: 错误: 不兼容的类型: Video无法转换为Rental
        for (Rental rental : customer.getRentedVideos()) {
                                                     ^
3 个错误
=== END COMPILE LOG ===*/
