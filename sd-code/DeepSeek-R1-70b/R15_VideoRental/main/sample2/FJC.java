import java.time.LocalDate;
import java.time.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String accountNumber;
    private String idCardBarcode;
    private List<RentalTransaction> activeRentals;

public Customer() {
        this.activeRentals = new ArrayList<>();
    }
    public Customer(String accountNumber, String idCardBarcode) {
        this.accountNumber = accountNumber;
        this.idCardBarcode = idCardBarcode;
        this.activeRentals = new ArrayList<>();
    }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getIdCardBarcode() { return idCardBarcode; }
    public void setIdCardBarcode(String idCardBarcode) { this.idCardBarcode = idCardBarcode; }
    public List<RentalTransaction> getActiveRentals() { return activeRentals; }
    public void setActiveRentals(List<RentalTransaction> activeRentals) { this.activeRentals = activeRentals; }

    public void addRentalTransaction(RentalTransaction transaction) {
        this.activeRentals.add(transaction);
    }

    public void removeRentalTransaction(RentalTransaction transaction) {
        this.activeRentals.remove(transaction);
    }
}

 class VideoTape {
    private String barcodeId;
    private String title;

public VideoTape() {
    }
    public VideoTape(String barcodeId, String title) {
        this.barcodeId = barcodeId;
        this.title = title;
    }

    public String getBarcodeId() { return barcodeId; }
    public void setBarcodeId(String barcodeId) { this.barcodeId = barcodeId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        VideoTape videoTape = (VideoTape) obj;
        return Objects.equals(barcodeId, videoTape.barcodeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(barcodeId);
    }
}

 class RentalTransaction {
    private Customer customer;
    private VideoTape videoTape;
    private String rentalDate;
    private String dueDate;
    private String returnDate;
    private double pastDueFee;

    public RentalTransaction() {}

    public RentalTransaction(Customer customer, VideoTape videoTape, String rentalDate, String dueDate) {
        this.customer = customer;
        this.videoTape = videoTape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.pastDueFee = 0.0;
    }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public VideoTape getVideoTape() { return videoTape; }
    public void setVideoTape(VideoTape videoTape) { this.videoTape = videoTape; }
    public String getRentalDate() { return rentalDate; }
    public void setRentalDate(String rentalDate) { this.rentalDate = rentalDate; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }
    public double getPastDueFee() { return pastDueFee; }
    public void setPastDueFee(double pastDueFee) { this.pastDueFee = pastDueFee; }

    public double calculatePastDueFee(String asOfDate) {
        if (this.returnDate != null) {
            LocalDate returnDate = LocalDate.parse(this.returnDate);
            LocalDate dueDate = LocalDate.parse(this.dueDate);
            if (returnDate.isAfter(dueDate)) {
                long days = ChronoUnit.DAYS.between(dueDate, returnDate);
                this.pastDueFee = days * 0.5;
            } else {
                this.pastDueFee = 0;
            }
        } else {
            LocalDate asOf = LocalDate.parse(asOfDate);
            LocalDate dueDate = LocalDate.parse(this.dueDate);
            if (asOf.isAfter(dueDate) || asOf.equals(dueDate)) {
                long days = ChronoUnit.DAYS.between(dueDate, asOf);
                this.pastDueFee = days * 0.5;
            } else {
                this.pastDueFee = 0;
            }
        }
        return Math.round(this.pastDueFee * 100.0) / 100.0;
    }

    private long daysBetween(String startDate, String endDate) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        return ChronoUnit.DAYS.between(start, end);
    }
}

 class Store {
    private List<VideoTape> videoTapes;
    private List<RentalTransaction> rentalTransactions;

    public Store() {
        this.videoTapes = new ArrayList<>();
        this.rentalTransactions = new ArrayList<>();
    }

    public List<VideoTape> getVideoTapes() { return videoTapes; }
    public void setVideoTapes(List<VideoTape> videoTapes) { this.videoTapes = videoTapes; }
    public List<RentalTransaction> getRentalTransactions() { return rentalTransactions; }
    public void setRentalTransactions(List<RentalTransaction> rentalTransactions) { this.rentalTransactions = rentalTransactions; }

    public void addVideoTape(VideoTape tape) {
        this.videoTapes.add(tape);
    }

    public void addRentalTransaction(RentalTransaction transaction) {
        this.rentalTransactions.add(transaction);
    }

    public boolean checkTapeAvailability(VideoTape tape, String currentDate) {
        for (RentalTransaction transaction : this.rentalTransactions) {
            if (transaction.getVideoTape().equals(tape) && transaction.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    public boolean addVideoTapeRental(Customer customer, VideoTape tape, String rentalDate, String dueDate) {
        if (customer.getActiveRentals().size() >= 20) {
            return false;
        }

        for (RentalTransaction transaction : customer.getActiveRentals()) {
            if (transaction.getPastDueFee() > 0) {
                return false;
            }
        }

        if (!checkTapeAvailability(tape, rentalDate)) {
            return false;
        }

        RentalTransaction rental = new RentalTransaction(customer, tape, rentalDate, dueDate);
        rental.calculatePastDueFee(rentalDate);

        this.addRentalTransaction(rental);
        customer.addRentalTransaction(rental);

        return true;
    }

    public void returnVideoTape(RentalTransaction transaction, String returnDate) {
        transaction.setReturnDate(returnDate);
        transaction.calculatePastDueFee(returnDate);

        Customer customer = transaction.getCustomer();
        customer.removeRentalTransaction(transaction);
    }

    public double calculateTotalPrice(Customer customer, String currentDate) {
        double totalPrice = 0.0;

        for (RentalTransaction transaction : customer.getActiveRentals()) {
            long rentalDays = 0;
            if (transaction.getReturnDate() != null) {
                rentalDays = transaction.daysBetween(transaction.getRentalDate(), transaction.getReturnDate());
            } else {
                rentalDays = transaction.daysBetween(transaction.getRentalDate(), currentDate);
            }
            double baseFee = rentalDays * 1.0;

            transaction.calculatePastDueFee(currentDate);
            double pastDueFee = transaction.getPastDueFee();

            totalPrice += baseFee + pastDueFee;
        }

        return Math.round(totalPrice * 100.0) / 100.0;
    }

    public List<VideoTape> listUnreturnedTapes(Customer customer) {
        List<VideoTape> unreturned = new ArrayList<>();
        for (RentalTransaction transaction : customer.getActiveRentals()) {
            if (transaction.getReturnDate() == null) {
                unreturned.add(transaction.getVideoTape());
            }
        }
        return unreturned;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:16:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample2\src\FJC.java:2: 错误: 找不到符号
import java.time.ChronoUnit;
                ^
  符号:   类 ChronoUnit
  位置: 程序包 java.time
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample2\src\FJC.java:98: 错误: 程序包ChronoUnit不存在
                long days = ChronoUnit.DAYS.between(dueDate, returnDate);
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample2\src\FJC.java:107: 错误: 程序包ChronoUnit不存在
                long days = ChronoUnit.DAYS.between(dueDate, asOf);
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample2\src\FJC.java:119: 错误: 程序包ChronoUnit不存在
        return ChronoUnit.DAYS.between(start, end);
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample2\src\FJC.java:52: 错误: 找不到符号
        return Objects.equals(barcodeId, videoTape.barcodeId);
               ^
  符号:   变量 Objects
  位置: 类 VideoTape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample2\src\FJC.java:57: 错误: 找不到符号
        return Objects.hash(barcodeId);
               ^
  符号:   变量 Objects
  位置: 类 VideoTape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample2\src\FJC.java:192: 错误: daysBetween(String,String) 在 RentalTransaction 中是 private 访问控制
                rentalDays = transaction.daysBetween(transaction.getRentalDate(), transaction.getReturnDate());
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample2\src\FJC.java:194: 错误: daysBetween(String,String) 在 RentalTransaction 中是 private 访问控制
                rentalDays = transaction.daysBetween(transaction.getRentalDate(), currentDate);
                                        ^
8 个错误
=== END COMPILE LOG ===*/
