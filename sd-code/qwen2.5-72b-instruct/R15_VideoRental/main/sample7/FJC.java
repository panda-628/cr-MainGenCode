import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String customerId;
    private String accountNumber;
    private String idCardBarcode;
    private List<RentalTransaction> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String customerId, String accountNumber, String idCardBarcode) {
        this.customerId = customerId;
        this.accountNumber = accountNumber;
        this.idCardBarcode = idCardBarcode;
        this.rentals = new ArrayList<>();
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getIdCardBarcode() {
        return idCardBarcode;
    }

    public void setIdCardBarcode(String idCardBarcode) {
        this.idCardBarcode = idCardBarcode;
    }

    public List<RentalTransaction> getRentals() {
        return rentals;
    }

    public void setRentals(List<RentalTransaction> rentals) {
        this.rentals = rentals;
    }

    public boolean addRental(RentalTransaction rental) {
        if (rentals.size() < 20) {
            rentals.add(rental);
            return true;
        }
        return false;
    }

    public boolean removeRental(RentalTransaction rental) {
        return rentals.remove(rental);
    }

    public int getNumberOfRentals() {
        return rentals.size();
    }

    public BigDecimal calculateTotalPrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (RentalTransaction rental : rentals) {
            totalPrice = totalPrice.add(rental.getTotalPrice());
        }
        return totalPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    public List<String> listUnreturnedTapes() {
        List<String> unreturnedTapes = new ArrayList<>();
        for (RentalTransaction rental : rentals) {
            for (VideoTape tape : rental.getVideoTapes()) {
                if (tape.getReturnDate() == null) {
                    unreturnedTapes.add(tape.getTapeId());
                }
            }
        }
        return unreturnedTapes;
    }
}

 class VideoTape {
    private String tapeId;
    private String title;
    private int rentalDays;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private BigDecimal overdueFee;

public VideoTape() {
        this.returnDate = null;
        this.overdueFee = BigDecimal.ZERO;
    }
    public VideoTape(String tapeId, String title, int rentalDays, LocalDate dueDate) {
        this.tapeId = tapeId;
        this.title = title;
        this.rentalDays = rentalDays;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.overdueFee = BigDecimal.ZERO;
    }

    public String getTapeId() {
        return tapeId;
    }

    public void setTapeId(String tapeId) {
        this.tapeId = tapeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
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

    public boolean isAvailable(LocalDate currentDate) {
        return returnDate != null || (returnDate == null && !currentDate.isBefore(dueDate));
    }

    public BigDecimal calculateOverdueFee(LocalDate currentDate) {
        if (returnDate == null) {
            returnDate = currentDate;
        }
        if (returnDate.isAfter(dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
            return BigDecimal.valueOf(overdueDays * 0.5).setScale(2, BigDecimal.ROUND_HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    public void markAsReturned(LocalDate currentDate) {
        setReturnDate(currentDate);
        setOverdueFee(calculateOverdueFee(currentDate));
    }
}

 class RentalTransaction {
    private String transactionId;
    private Customer customer;
    private List<VideoTape> videoTapes;
    private BigDecimal totalPrice;
    private BigDecimal paymentAmount;
    private BigDecimal change;

public RentalTransaction() {
        this.videoTapes = new ArrayList<>();
        this.totalPrice = BigDecimal.ZERO;
        this.paymentAmount = BigDecimal.ZERO;
        this.change = BigDecimal.ZERO;
    }
    public RentalTransaction(String transactionId, Customer customer) {
        this.transactionId = transactionId;
        this.customer = customer;
        this.videoTapes = new ArrayList<>();
        this.totalPrice = BigDecimal.ZERO;
        this.paymentAmount = BigDecimal.ZERO;
        this.change = BigDecimal.ZERO;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<VideoTape> getVideoTapes() {
        return videoTapes;
    }

    public void setVideoTapes(List<VideoTape> videoTapes) {
        this.videoTapes = videoTapes;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(BigDecimal paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public BigDecimal getChange() {
        return change;
    }

    public void setChange(BigDecimal change) {
        this.change = change;
    }

    public boolean addVideoTape(VideoTape tape) {
        if (customer.getNumberOfRentals() < 20 && tape.isAvailable(LocalDate.now())) {
            videoTapes.add(tape);
            return true;
        }
        return false;
    }

    public BigDecimal calculateTotalPrice() {
        BigDecimal baseRentalFee = BigDecimal.ZERO;
        for (VideoTape tape : videoTapes) {
            baseRentalFee = baseRentalFee.add(BigDecimal.valueOf(tape.getRentalDays()));
        }
        BigDecimal overdueFees = BigDecimal.ZERO;
        for (RentalTransaction rental : customer.getRentals()) {
            for (VideoTape tape : rental.getVideoTapes()) {
                overdueFees = overdueFees.add(tape.getOverdueFee());
            }
        }
        totalPrice = baseRentalFee.add(overdueFees).setScale(2, BigDecimal.ROUND_HALF_UP);
        return totalPrice;
    }

    public void processTransaction(BigDecimal paymentAmount) {
        setTotalPrice(calculateTotalPrice());
        setPaymentAmount(paymentAmount);
        setChange(paymentAmount.subtract(totalPrice));
    }
}

 class RentalService {
public RentalService() {
    }
    public static BigDecimal calculatePastDueAmount(VideoTape tape, LocalDate currentDate) {
        if (tape.getReturnDate() == null) {
            tape.setReturnDate(currentDate);
        }
        if (tape.getReturnDate().isAfter(tape.getDueDate())) {
            long overdueDays = ChronoUnit.DAYS.between(tape.getDueDate(), tape.getReturnDate());
            return BigDecimal.valueOf(overdueDays * 0.5).setScale(2, BigDecimal.ROUND_HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    public static boolean checkTapeAvailability(VideoTape tape, LocalDate currentDate) {
        return tape.isAvailable(currentDate);
    }

    public static boolean addVideoTapeRental(Customer customer, VideoTape tape, LocalDate currentDate) {
        if (customer.getNumberOfRentals() < 20 && tape.isAvailable(currentDate) && customer.calculateTotalPrice().compareTo(BigDecimal.ZERO) == 0) {
            RentalTransaction rental = new RentalTransaction("TR" + System.currentTimeMillis(), customer);
            if (rental.addVideoTape(tape)) {
                customer.addRental(rental);
                return true;
            }
        }
        return false;
    }

    public static BigDecimal calculateTotalPriceForCustomer(Customer customer) {
        return customer.calculateTotalPrice();
    }

    public static List<String> listUnreturnedTapesForCustomer(Customer customer) {
        return customer.listUnreturnedTapes();
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample7\src\FJC.java:162: 错误: 程序包ChronoUnit不存在
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample7\src\FJC.java:275: 错误: 程序包ChronoUnit不存在
            long overdueDays = ChronoUnit.DAYS.between(tape.getDueDate(), tape.getReturnDate());
                                         ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample7\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
2 个错误
=== END COMPILE LOG ===*/
