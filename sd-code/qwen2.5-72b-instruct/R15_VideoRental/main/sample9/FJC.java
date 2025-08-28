import java.math.BigDecimal;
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
        this.activeRentals.add(rental);
    }

    public void removeRental(RentalTransaction rental) {
        this.activeRentals.remove(rental);
    }

    public boolean hasPastDueAmount(LocalDate currentDate) {
        return getTotalPastDueAmount(currentDate).compareTo(BigDecimal.ZERO) > 0;
    }

    public BigDecimal getTotalPastDueAmount(LocalDate currentDate) {
        BigDecimal totalPastDue = BigDecimal.ZERO;
        for (RentalTransaction rental : activeRentals) {
            totalPastDue = totalPastDue.add(rental.calculateTotalPrice(currentDate));
        }
        return totalPastDue;
    }
}

 class VideoTape {
    private String id;
    private String title;
    private RentalTransaction currentRental;

public VideoTape() {
    }
    public VideoTape(String id, String title) {
        this.id = id;
        this.title = title;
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

    public RentalTransaction getCurrentRental() {
        return currentRental;
    }

    public void setCurrentRental(RentalTransaction currentRental) {
        this.currentRental = currentRental;
    }

    public boolean isAvailable(LocalDate currentDate) {
        return currentRental == null || (currentRental.getReturnDate() != null && currentRental.getReturnDate().isBefore(currentDate));
    }

    public void markReturned(LocalDate returnDate) {
        if (currentRental != null) {
            currentRental.setReturnDate(returnDate);
        }
    }

    public BigDecimal calculateOverdueFee(LocalDate currentDate) {
        if (currentRental == null || currentRental.getReturnDate() == null) {
            return BigDecimal.ZERO;
        }
        LocalDate dueDate = currentRental.getDueDate();
        if (currentRental.getReturnDate().isAfter(dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, currentRental.getReturnDate());
            return BigDecimal.valueOf(overdueDays * 0.5).setScale(2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }
}

 class RentalTransaction {
    private Customer customer;
    private List<VideoTape> tapes;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

public RentalTransaction() {
        this.tapes = new ArrayList<>();
    }
    public RentalTransaction(Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.tapes = new ArrayList<>();
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<VideoTape> getTapes() {
        return tapes;
    }

    public void setTapes(List<VideoTape> tapes) {
        this.tapes = tapes;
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

    public void addTape(VideoTape tape) {
        tape.setCurrentRental(this);
        tapes.add(tape);
    }

    public void removeTape(VideoTape tape) {
        tape.setCurrentRental(null);
        tapes.remove(tape);
    }

    public BigDecimal calculateTotalPrice(LocalDate currentDate) {
        BigDecimal baseRentalFee = BigDecimal.valueOf(tapes.size() * (ChronoUnit.DAYS.between(rentalDate, dueDate) + 1)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal overdueFee = tapes.stream()
                .map(tape -> tape.calculateOverdueFee(currentDate))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return baseRentalFee.add(overdueFee).setScale(2, RoundingMode.HALF_UP);
    }

    public List<String> listUnreturnedTapes() {
        List<String> unreturnedTapes = new ArrayList<>();
        for (VideoTape tape : tapes) {
            if (tape.getCurrentRental().getReturnDate() == null) {
                unreturnedTapes.add(tape.getId());
            }
        }
        return unreturnedTapes;
    }
}

 class RentalService {
public RentalService() {
    }
    public boolean addRental(Customer customer, VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
        if (customer.getActiveRentals().size() >= 20 || customer.hasPastDueAmount(LocalDate.now())) {
            return false;
        }
        if (!tape.isAvailable(rentalDate)) {
            return false;
        }
        RentalTransaction rental = new RentalTransaction(customer, rentalDate, dueDate);
        rental.addTape(tape);
        customer.addRental(rental);
        return true;
    }

    public BigDecimal calculatePastDueAmount(VideoTape tape, LocalDate currentDate) {
        return tape.calculateOverdueFee(currentDate);
    }

    public boolean checkTapeAvailability(VideoTape tape, LocalDate currentDate) {
        return tape.isAvailable(currentDate);
    }

    public BigDecimal calculateTotalPrice(Customer customer, LocalDate currentDate) {
        return customer.getTotalPastDueAmount(currentDate);
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample9\src\FJC.java:180: 错误: 找不到符号
        BigDecimal baseRentalFee = BigDecimal.valueOf(tapes.size() * (ChronoUnit.DAYS.between(rentalDate, dueDate) + 1)).setScale(2, RoundingMode.HALF_UP);
                                                                                                                                     ^
  符号:   变量 RoundingMode
  位置: 类 RentalTransaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample9\src\FJC.java:180: 错误: 程序包ChronoUnit不存在
        BigDecimal baseRentalFee = BigDecimal.valueOf(tapes.size() * (ChronoUnit.DAYS.between(rentalDate, dueDate) + 1)).setScale(2, RoundingMode.HALF_UP);
                                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample9\src\FJC.java:184: 错误: 找不到符号
        return baseRentalFee.add(overdueFee).setScale(2, RoundingMode.HALF_UP);
                                                         ^
  符号:   变量 RoundingMode
  位置: 类 RentalTransaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample9\src\FJC.java:108: 错误: 程序包ChronoUnit不存在
            long overdueDays = ChronoUnit.DAYS.between(dueDate, currentRental.getReturnDate());
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample9\src\FJC.java:109: 错误: 找不到符号
            return BigDecimal.valueOf(overdueDays * 0.5).setScale(2, RoundingMode.HALF_UP);
                                                                     ^
  符号:   变量 RoundingMode
  位置: 类 VideoTape
5 个错误
=== END COMPILE LOG ===*/
