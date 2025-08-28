import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

class Customer {
    private String id;
    private String accountNumber;
    private List<VideoTape> rentedTapes = new ArrayList<>();
    private String idCard;

public Customer() {
    }
    public Customer(String id, String accountNumber, String idCard) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.idCard = idCard;
    }

    public boolean addRental(VideoTape tape) {
        if (rentedTapes.size() < 20 && tape.checkAvailability() && calculatePastDueAmount() == 0) {
            rentedTapes.add(tape);
            tape.setAvailable(false);
            return true;
        }
        return false;
    }

    public double calculatePastDueAmount() {
        double totalPastDue = 0.0;
        for (VideoTape tape : rentedTapes) {
            totalPastDue += tape.calculateOverdueFee();
        }
        return totalPastDue;
    }

    public List<VideoTape> listUnreturnedTapes() {
        List<VideoTape> unreturnedTapes = new ArrayList<>();
        for (VideoTape tape : rentedTapes) {
            if (!tape.isAvailable()) {
                unreturnedTapes.add(tape);
            }
        }
        return unreturnedTapes;
    }

    public String getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public List<VideoTape> getRentedTapes() {
        return rentedTapes;
    }

    // Other getters and setters
}

class VideoTape {
    private String id;
    private String title;
    private boolean isAvailable;
    private String dueDate;

public VideoTape() {
        this.isAvailable = true;
    }
    public VideoTape(String id, String title) {
        this.id = id;
        this.title = title;
        this.isAvailable = true;
    }

    public boolean checkAvailability() {
        return isAvailable;
    }

    public double calculateOverdueFee() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date currentDate = new Date();
        try {
            if (dueDate != null) {
                Date due = sdf.parse(dueDate);
                if (currentDate.after(due)) {
                    long overdueDays = (currentDate.getTime() - due.getTime()) / (1000 * 60 * 60 * 24);
                    return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    // Other getters and setters
}

class RentalTransaction {
    private Customer customer;
    private List<VideoTape> tapesRented;
    private int rentalDays;
    private double totalPrice;

public RentalTransaction() {
    }
    public RentalTransaction(Customer customer, List<VideoTape> tapesRented, int rentalDays) {
        this.customer = customer;
        this.tapesRented = tapesRented;
        this.rentalDays = rentalDays;
    }

    public double calculateTotalPrice() {
        double baseRentalFee = rentalDays * 1.0;
        double overdueFees = customer.calculatePastDueAmount();
        totalPrice = Math.round((baseRentalFee + overdueFees) * 100.0) / 100.0;
        return totalPrice;
    }

    // Other getters and setters
}

class VideoRentalSystem {
    private List<Customer> customers = new ArrayList<>();
    private List<VideoTape> videoInventory = new ArrayList<>();

public VideoRentalSystem() {
    }
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void addVideoTape(VideoTape tape) {
        videoInventory.add(tape);
    }

    public boolean checkTapeAvailability(String tapeId) {
        for (VideoTape tape : videoInventory) {
            if (tape.getId().equals(tapeId) && tape.checkAvailability()) {
                return true;
            }
        }
        return false;
    }

    // Other getters and setters
}
/*=== COMPILE LOG ===
2025-06-30 10:29:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample6\src\FJC.java:37: 错误: 找不到符号
            if (!tape.isAvailable()) {
                     ^
  符号:   方法 isAvailable()
  位置: 类型为VideoTape的变量 tape
1 个错误
=== END COMPILE LOG ===*/
