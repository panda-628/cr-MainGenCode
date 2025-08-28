import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Customer {
    private String id;
    private String name;
    private List<RentalTransaction> activeRentals;

public Customer() {
        this.activeRentals = new ArrayList<>();
    }
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.activeRentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<RentalTransaction> getActiveRentals() {
        return activeRentals;
    }

    public void addRental(RentalTransaction rental) {
        activeRentals.add(rental);
    }

    public void removeRental(RentalTransaction rental) {
        activeRentals.remove(rental);
    }

    public boolean hasPastDueAmount() {
        for (RentalTransaction rental : activeRentals) {
            if (rental.getPastDueAmount().compareTo(BigDecimal.ZERO) > 0) {
                return true;
            }
        }
        return false;
    }
}

class VideoTape {
    private String barCodeId;
    private String title;
    private List<RentalTransaction> activeRentals;

public VideoTape() {
        this.activeRentals = new ArrayList<>();
    }
    public VideoTape(String barCodeId, String title) {
        this.barCodeId = barCodeId;
        this.title = title;
        this.activeRentals = new ArrayList<>();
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

    public List<RentalTransaction> getActiveRentals() {
        return activeRentals;
    }

    public boolean isAvailable(LocalDate currentDate) {
        for (RentalTransaction rental : activeRentals) {
            if (rental.getReturnDate() == null || rental.getReturnDate().isAfter(currentDate)) {
                return false;
            }
        }
        return true;
    }
}

class RentalTransaction {
    private Customer customer;
    private VideoTape tape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private BigDecimal pastDueAmount;

public RentalTransaction() {
        this.returnDate = null;
        this.pastDueAmount = BigDecimal.ZERO;
    }
    public RentalTransaction(Customer customer, VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.pastDueAmount = BigDecimal.ZERO;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public VideoTape getTape() {
        return tape;
    }

    public void setTape(VideoTape tape) {
        this.tape = tape;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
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
        this.pastDueAmount = calculatePastDueAmount();
    }

    public BigDecimal getPastDueAmount() {
        return pastDueAmount;
    }

    public void setPastDueAmount(BigDecimal pastDueAmount) {
        this.pastDueAmount = pastDueAmount;
    }

    public BigDecimal calculateTotalPrice() {
        int rentalDays = (int) ChronoUnit.DAYS.between(rentalDate, dueDate);
        BigDecimal baseRentalFee = BigDecimal.valueOf(rentalDays).multiply(BigDecimal.ONE);
        BigDecimal total = baseRentalFee.add(pastDueAmount);
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal calculatePastDueAmount() {
        if (returnDate == null) {
            return BigDecimal.ZERO;
        }
        if (returnDate.isBefore(dueDate) || returnDate.equals(dueDate)) {
            return BigDecimal.ZERO;
        }
        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return BigDecimal.valueOf(overdueDays).multiply(BigDecimal.valueOf(0.5)).setScale(2, RoundingMode.HALF_UP);
    }
}

class RentalService {
public RentalService() {
    }
    public boolean addRental(Customer customer, VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
        if (customer.getActiveRentals().size() >= 20 || customer.hasPastDueAmount()) {
            return false;
        }
        if (!tape.isAvailable(rentalDate)) {
            return false;
        }
        RentalTransaction rental = new RentalTransaction(customer, tape, rentalDate, dueDate);
        customer.addRental(rental);
        tape.getActiveRentals().add(rental);
        return true;
    }

    public List<String> listUnreturnedTapes(Customer customer) {
        List<String> unreturnedTapes = new ArrayList<>();
        for (RentalTransaction rental : customer.getActiveRentals()) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getTape().getBarCodeId());
            }
        }
        return unreturnedTapes;
    }

    public BigDecimal calculatePastDueAmount(VideoTape tape) {
        LocalDate currentDate = LocalDate.now();
        for (RentalTransaction rental : tape.getActiveRentals()) {
            if (rental.getReturnDate() == null) {
                rental.setReturnDate(currentDate);
            }
            return rental.calculatePastDueAmount();
        }
        return BigDecimal.ZERO;
    }

    public boolean checkTapeAvailability(VideoTape tape, LocalDate currentDate) {
        return tape.isAvailable(currentDate);
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:45:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample8\src\FJC.java:164: 错误: 程序包ChronoUnit不存在
        int rentalDays = (int) ChronoUnit.DAYS.between(rentalDate, dueDate);
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample8\src\FJC.java:177: 错误: 程序包ChronoUnit不存在
        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample8\src\FJC.java:212: 错误: calculatePastDueAmount() 在 RentalTransaction 中是 private 访问控制
            return rental.calculatePastDueAmount();
                         ^
3 个错误
=== END COMPILE LOG ===*/
