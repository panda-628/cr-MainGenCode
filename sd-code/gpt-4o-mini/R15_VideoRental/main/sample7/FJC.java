import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Calendar;

class Customer {
    private String id;
    private String name;
    private String accountNumber;
    private List<RentalTransaction> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id, String name, String accountNumber) {
        this.id = id;
        this.name = name;
        this.accountNumber = accountNumber;
        this.rentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public List<RentalTransaction> getRentals() {
        return rentals;
    }

    public void addRental(RentalTransaction rental) {
        rentals.add(rental);
    }

    public void removeRental(RentalTransaction rental) {
        rentals.remove(rental);
    }

    public boolean hasPastDueAmount() {
        for (RentalTransaction rental : rentals) {
            if (rental.calculatePastDueAmount() > 0) {
                return true;
            }
        }
        return false;
    }
}

class VideoTape {
    private String id;
    private String title;
    private boolean isAvailable;
    private List<RentalTransaction> rentalHistory;

public VideoTape() {
        this.isAvailable = true;
        this.rentalHistory = new ArrayList<>();
    }
    public VideoTape(String id, String title) {
        this.id = id;
        this.title = title;
        this.isAvailable = true;
        this.rentalHistory = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rent() {
        isAvailable = false;
    }

    public void returnTape() {
        isAvailable = true;
    }

    public void addRentalTransaction(RentalTransaction rental) {
        rentalHistory.add(rental);
    }

    public List<RentalTransaction> getRentalHistory() {
        return rentalHistory;
    }
}

class RentalTransaction {
    private Customer customer;
    private VideoTape videoTape;
    private Date rentalDate;
    private Date dueDate;
    private Date returnDate;

public RentalTransaction() {
    }
    public RentalTransaction(Customer customer, VideoTape videoTape, Date rentalDate, Date dueDate) {
        this.customer = customer;
        this.videoTape = videoTape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.videoTape.rent();
        this.customer.addRental(this);
    }

    public void returnTape(Date returnDate) {
        this.returnDate = returnDate;
        this.videoTape.returnTape();
    }

    public double calculatePastDueAmount() {
        if (returnDate != null) {
            if (returnDate.before(dueDate)) {
                return 0.0;
            } else {
                long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
                return Math.round(overdueDays * 0.5 * 100.0) / 100.0; // round to two decimal places
            }
        } else {
            // if not returned yet, calculate overdue based on current date
            Date currentDate = new Date();
            long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0; // round to two decimal places
        }
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public static boolean isTapeAvailable(VideoTape tape) {
        return tape.isAvailable();
    }
}

class RentalSystem {
    private List<VideoTape> videoTapes;
    private List<Customer> customers;

    public RentalSystem() {
        videoTapes = new ArrayList<>();
        customers = new ArrayList<>();
    }

    public void addVideoTape(VideoTape tape) {
        videoTapes.add(tape);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public boolean addRental(Customer customer, VideoTape tape) {
        if (customer.getRentals().size() < 20 && !customer.hasPastDueAmount() && RentalTransaction.isTapeAvailable(tape)) {
            Date rentalDate = new Date();
            Calendar cal = Calendar.getInstance();
            cal.setTime(rentalDate);
            cal.add(Calendar.DAY_OF_MONTH, 7); // Assuming a 7-day rental
            Date dueDate = cal.getTime();
            new RentalTransaction(customer, tape, rentalDate, dueDate);
            return true;
        }
        return false;
    }

    public double calculateTotalPrice(Customer customer) {
        double total = 0.0;
        for (RentalTransaction rental : customer.getRentals()) {
            long rentalDays = (rental.returnDate == null ? (new Date().getTime() - rental.rentalDate.getTime()) : (rental.returnDate.getTime() - rental.rentalDate.getTime())) / (1000 * 60 * 60 * 24);
            total += rentalDays * 1.0; // $1 per day
            total += rental.calculatePastDueAmount();
        }
        return Math.round(total * 100.0) / 100.0; // round to two decimal places
    }

    public List<VideoTape> listUnreturnedTapes(Customer customer) {
        List<VideoTape> unreturnedTapes = new ArrayList<>();
        for (RentalTransaction rental : customer.getRentals()) {
            if (!rental.isReturned()) {
                unreturnedTapes.add(rental.videoTape);
            }
        }
        return unreturnedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:29:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample7\src\FJC.java:176: 错误: returnDate 在 RentalTransaction 中是 private 访问控制
            long rentalDays = (rental.returnDate == null ? (new Date().getTime() - rental.rentalDate.getTime()) : (rental.returnDate.getTime() - rental.rentalDate.getTime())) / (1000 * 60 * 60 * 24);
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample7\src\FJC.java:176: 错误: rentalDate 在 RentalTransaction 中是 private 访问控制
            long rentalDays = (rental.returnDate == null ? (new Date().getTime() - rental.rentalDate.getTime()) : (rental.returnDate.getTime() - rental.rentalDate.getTime())) / (1000 * 60 * 60 * 24);
                                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample7\src\FJC.java:176: 错误: returnDate 在 RentalTransaction 中是 private 访问控制
            long rentalDays = (rental.returnDate == null ? (new Date().getTime() - rental.rentalDate.getTime()) : (rental.returnDate.getTime() - rental.rentalDate.getTime())) / (1000 * 60 * 60 * 24);
                                                                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample7\src\FJC.java:176: 错误: rentalDate 在 RentalTransaction 中是 private 访问控制
            long rentalDays = (rental.returnDate == null ? (new Date().getTime() - rental.rentalDate.getTime()) : (rental.returnDate.getTime() - rental.rentalDate.getTime())) / (1000 * 60 * 60 * 24);
                                                                                                                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R15_VideoRental_sample7\src\FJC.java:187: 错误: videoTape 在 RentalTransaction 中是 private 访问控制
                unreturnedTapes.add(rental.videoTape);
                                          ^
5 个错误
=== END COMPILE LOG ===*/
