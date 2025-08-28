import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String id;
    private String name;
    private List<Rental> activeRentals;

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

    public List<Rental> getActiveRentals() {
        return activeRentals;
    }

    public void addRental(Rental rental) {
        activeRentals.add(rental);
    }

    public void removeRental(Rental rental) {
        activeRentals.remove(rental);
    }

    public boolean hasLessThanTwentyRentals() {
        return activeRentals.size() < 20;
    }

    public boolean hasNoPastDueAmount(LocalDate currentDate) {
        for (Rental rental : activeRentals) {
            if (rental.calculateOverdueFee(currentDate).compareTo(BigDecimal.ZERO) > 0) {
                return false;
            }
        }
        return true;
    }
}

 class VideoTape {
    private String id;
    private String title;
    private boolean isAvailable;

public VideoTape() {
        this.isAvailable = true;
    }
    public VideoTape(String id, String title) {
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

    public boolean isAvailable(LocalDate currentDate) {
        // Simplified check for availability
        return isAvailable;
    }
}

 class Rental {
    private Customer customer;
    private VideoTape tape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private BigDecimal overdueFee;

public Rental() {
        this.returnDate = null;
        this.overdueFee = BigDecimal.ZERO;
    }
    public Rental(Customer customer, VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.overdueFee = BigDecimal.ZERO;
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
    }

    public BigDecimal getOverdueFee() {
        return overdueFee;
    }

    public void setOverdueFee(BigDecimal overdueFee) {
        this.overdueFee = overdueFee;
    }

    public BigDecimal calculateOverdueFee(LocalDate currentDate) {
        if (returnDate == null) {
            returnDate = currentDate;
        }
        if (returnDate.isAfter(dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
            return new BigDecimal(overdueDays).multiply(new BigDecimal("0.5")).setScale(2, BigDecimal.ROUND_HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.overdueFee = calculateOverdueFee(returnDate);
    }
}

 class RentalService {
public RentalService() {
    }
    public BigDecimal calculatePastDueAmount(Rental rental, LocalDate currentDate) {
        return rental.calculateOverdueFee(currentDate);
    }

    public boolean checkTapeAvailability(VideoTape tape, LocalDate currentDate) {
        return tape.isAvailable(currentDate);
    }

    public boolean addVideoTapeRental(Customer customer, VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
        if (!customer.hasLessThanTwentyRentals() || !customer.hasNoPastDueAmount(rentalDate) || !tape.isAvailable(rentalDate)) {
            return false;
        }
        Rental rental = new Rental(customer, tape, rentalDate, dueDate);
        customer.addRental(rental);
        tape.setAvailable(false);
        return true;
    }

    public BigDecimal calculateTotalPrice(Customer customer, LocalDate currentDate) {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Rental rental : customer.getActiveRentals()) {
            long rentalDays = ChronoUnit.DAYS.between(rental.getRentalDate(), rental.getDueDate());
            BigDecimal baseRentalFee = new BigDecimal(rentalDays).setScale(2, BigDecimal.ROUND_HALF_UP);
            BigDecimal overdueFee = rental.calculateOverdueFee(currentDate);
            totalPrice = totalPrice.add(baseRentalFee).add(overdueFee);
        }
        return totalPrice;
    }

    public List<String> listUnreturnedTapes(Customer customer) {
        List<String> unreturnedTapes = new ArrayList<>();
        for (Rental rental : customer.getActiveRentals()) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getTape().getId());
            }
        }
        return unreturnedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample4\src\FJC.java:170: 错误: 程序包ChronoUnit不存在
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample4\src\FJC.java:204: 错误: 程序包ChronoUnit不存在
            long rentalDays = ChronoUnit.DAYS.between(rental.getRentalDate(), rental.getDueDate());
                                        ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample4\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
2 个错误
=== END COMPILE LOG ===*/
