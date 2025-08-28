import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Represents a video with a title, barcode ID, and availability status.
 */
 class Video {
    private String title;
    private String barcode;
    private boolean isAvailable;

public Video() {
        this.isAvailable = true;
    }
    public Video(String title, String barcode) {
        this.title = title;
        this.barcode = barcode;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBarcode() {
        return barcode;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailability(boolean availability) {
        isAvailable = availability;
    }
}

/**
 * Represents a rental transaction with a video, customer, rental date, due date, and return date.
 */
 class Rental {
    private Video video;
    private Customer customer;
    private Date rentalDate;
    private Date dueDate;
    private Date returnDate;

public Rental() {
    }
    public Rental(Video video, Customer customer, Date rentalDate, Date dueDate) {
        this.video = video;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
    }

    public Video getVideo() {
        return video;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Calculate the overdue fee for the rental.
     * @param currentDate The current date.
     * @return The overdue fee rounded to two decimal places.
     */
    public double calculateOverdueFee(Date currentDate) {
        if (returnDate == null) {
            return calculateOverdueFee(currentDate, dueDate);
        } else if (returnDate.before(dueDate)) {
            return 0.0;
        } else {
            long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
        }
    }

    private double calculateOverdueFee(Date currentDate, Date dueDate) {
        long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
        return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
    }

    /**
     * Calculate the total price for the rental.
     * @return The total price rounded to two decimal places.
     */
    public double getTotalPrice() {
        long rentalDays = (dueDate.getTime() - rentalDate.getTime()) / (24 * 60 * 60 * 1000);
        double baseFee = rentalDays * 1.0;
        double overdueFee = calculateOverdueFee(getReturnDate());
        return Math.round((baseFee + overdueFee) * 100.0) / 100.0;
    }
}

/**
 * Represents a customer with an account number, ID card, and a list of active rentals.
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

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public int getTotalRentals() {
        return rentals.size();
    }

    public double getPastDueAmount() {
        double totalPastDue = 0.0;
        for (Rental rental : rentals) {
            totalPastDue += rental.calculateOverdueFee(new Date());
        }
        return Math.round(totalPastDue * 100.0) / 100.0;
    }
}

/**
 * Manages the video inventory and availability.
 */
 class Inventory {
    private Map<String, Video> inventory;

    public Inventory() {
        this.inventory = new HashMap<>();
    }

    public void addVideo(Video video) {
        inventory.put(video.getBarcode(), video);
    }

    public boolean checkAvailability(String barcode) {
        Video video = inventory.get(barcode);
        return video != null && video.isAvailable();
    }

    public boolean rentVideo(String barcode, Customer customer) {
        if (customer.getTotalRentals() >= 20) {
            return false;
        }
        if (!checkAvailability(barcode)) {
            return false;
        }
        Video video = inventory.get(barcode);
        video.setAvailability(false);
        Date rentalDate = new Date();
        Date dueDate = new Date(rentalDate.getTime() + 7 * 24 * 60 * 60 * 1000); // 7 days
        Rental rental = new Rental(video, customer, rentalDate, dueDate);
        customer.addRental(rental);
        return true;
    }
}

/**
 * Manages the rental order for a customer.
 */
 class Order {
    private Customer customer;
    private List<String> videoBarcodes;

public Order() {
        this.videoBarcodes = new ArrayList<>();
    }
    public Order(Customer customer) {
        this.customer = customer;
        this.videoBarcodes = new ArrayList<>();
    }

    public void addVideo(String barcode) {
        videoBarcodes.add(barcode);
    }

    public double calculateTotalPrice() {
        double totalPrice = 0.0;
        for (String barcode : videoBarcodes) {
            Rental rental = new Rental(inventory.get(barcode), customer, new Date(), new Date(new Date().getTime() + 7 * 24 * 60 * 60 * 1000));
            totalPrice += rental.getTotalPrice();
        }
        return totalPrice;
    }

    public List<String> listUnreturnedTapes() {
        List<String> unreturnedTapes = new ArrayList<>();
        for (Rental rental : customer.getRentals()) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getVideo().getBarcode());
            }
        }
        return unreturnedTapes;
    }
}

/**
 * Handles payment processing and change calculation.
 */
 class Payment {
public Payment() {
    }
    public double processPayment(double amount) {
        // Process payment logic
        return amount;
    }

    public double calculateChange(double amount) {
        // Calculate change logic
        return amount;
    }
}

/**
 * Main class to run the system.
 */
 class VideoRentalSystem {
public VideoRentalSystem() {
    }
    public static void main(String[] args) throws ParseException {
        Inventory inventory = new Inventory();
        inventory.addVideo(new Video("Movie 1", "12345"));
        inventory.addVideo(new Video("Movie 2", "67890"));

        Customer customer = new Customer("123456", "ABC123");

        Order order = new Order(customer);
        order.addVideo("12345");
        order.addVideo("67890");

        double totalCost = order.calculateTotalPrice();
        Payment payment = new Payment();
        double change = payment.calculateChange(totalCost);

        System.out.println("Total Cost: $" + totalCost);
        System.out.println("Change: $" + change);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:34:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R15_VideoRental_sample5\src\FJC.java:220: 错误: 找不到符号
            Rental rental = new Rental(inventory.get(barcode), customer, new Date(), new Date(new Date().getTime() + 7 * 24 * 60 * 60 * 1000));
                                       ^
  符号:   变量 inventory
  位置: 类 Order
1 个错误
=== END COMPILE LOG ===*/
