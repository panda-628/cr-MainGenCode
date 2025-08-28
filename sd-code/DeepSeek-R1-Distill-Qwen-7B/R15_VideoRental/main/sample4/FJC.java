import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

 class VideoTape {
    private String barcodeId;
    private String dueDate;
    private Date returnDate;
    private Customer customer;

public VideoTape() {
        this.returnDate = null;
    }
    public VideoTape(String barcodeId, String dueDate, Customer customer) {
        this.barcodeId = barcodeId;
        this.dueDate = dueDate;
        this.customer = customer;
        this.returnDate = null;
    }

    public String getBarcodeId() {
        return barcodeId;
    }

    public void setBarcodeId(String barcodeId) {
        this.barcodeId = barcodeId;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getCustomerId() {
        return this.customer.getAccountNumber();
    }

    public Date getDueDate parses as a Date {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.parse(dueDate);
    }
}

 class Customer {
    private String accountNumber;
    private List<VideoTape> activeRentalTapes;
    private List<VideoTape> unreturnedTapes;
    private String idCard;

public Customer() {
        this.activeRentalTapes = new ArrayList<>();
        this.unreturnedTapes = new ArrayList<>();
    }
    public Customer(String accountNumber, String idCard) {
        this.accountNumber = accountNumber;
        this.idCard = idCard;
        this.activeRentalTapes = new ArrayList<>();
        this.unreturnedTapes = new ArrayList<>();
    }

    public String getPassword() {
        throw new UnsupportedOperationException("Password method not implemented");
    }

    public void addVideoRental(VideoTape tape) {
        if (activeRentalTapes.size() >= 20) {
            throw new IllegalArgumentException("Customer has reached maximum active rentals");
        }

        if (tape.getCustomer() != null) {
            throw new IllegalArgumentException("Customer already has this tape rented");
        }

        if (tape.getReturnDate() != null) {
            throw new IllegalArgumentException("Cannot add returned tape");
        }

        if (tape.getDueDate() <= Date.parse(tape.getDueDate())) {
            throw new IllegalArgumentException("Tape is past due and cannot be rented");
        }

        activeRentalTapes.add(tape);
        tape.setReturnDate(null);
    }

    public boolean checkTapeAvailability(VideoTape tape, Date currentDate) {
        for (VideoTape rt : activeRentalTapes) {
            if (rt.getReturnDate() == null && rt.getDueDate() > currentDate) {
                return false;
            }
        }
        return true;
    }

    public double calculatePastDueFee(VideoTape tape) {
        if (tape.getReturnDate() == null) {
            Date dueDate = parseDueDate(tape.getDueDate());
            Date now = new Date();
            long diff = now.getTime() - dueDate.getTime();
            if (diff < 0) {
                return 0.0;
            }
            return (diff / 86400000) * 0.5;
        } else if (tape.getReturnDate().after(parseDueDate(tape.getDueDate()))) {
            long diff = tape.getReturnDate().getTime() - parseDueDate(tape.getDueDate()).getTime();
            if (diff < 0) {
                return 0.0;
            }
            return (diff / 86400000) * 0.5;
        } else {
            return 0.0;
        }
    }

    public double calculateTotalPrice() {
        int rentalDays = activeRentalTapes.size();
        double baseFee = rentalDays * 1.0;

        double pastDueSum = 0.0;
        for (VideoTape tape : activeRentalTapes) {
            pastDueSum += calculatePastDueFee(tape);
        }

        double totalPrice = baseFee + pastDueSum;
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    public List<VideoTape> getAllUnreturnedTapes() {
        return unreturnedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:54:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample4\src\FJC.java:55: 错误: 需要';'
    public Date getDueDate parses as a Date {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample4\src\FJC.java:55: 错误: 需要';'
    public Date getDueDate parses as a Date {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample4\src\FJC.java:55: 错误: 需要';'
    public Date getDueDate parses as a Date {
                                           ^
3 个错误
=== END COMPILE LOG ===*/
