import java.util.ArrayList;
import java.util.List;

 class Customer {
    private int customerId;
    private String customerName;
    private List<RentalTransaction> rentalTransactions;

public Customer() {
    }
    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<RentalTransaction> getRentalTransactions() {
        return rentalTransactions;
    }

    public void setRentalTransactions(List<RentalTransaction> rentalTransactions) {
        this.rentalTransactions = rentalTransactions;
    }

    /**
     * Calculate the total price for a customer's rental transaction.
     * @param rentalDays Number of days the rental was for
     * @return The total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays) {
        double baseRentalFee = rentalDays * 1.0;
        double totalOverdueFees = 0.0;
        for (RentalTransaction rt : rentalTransactions) {
            totalOverdueFees += rt.getCurrentOverdueFee();
        }
        return Math.round((baseRentalFee + totalOverdueFees) * 100.0) / 100.0;
    }

    /**
     * List unreturned tapes for a customer.
     * @return A list of unreturned tapes rented by the customer
     */
    public List<VideoTape> listUnreturnedTapes() {
        List<VideoTape> unreturnedTapes = new ArrayList<>();
        for (RentalTransaction rt : rentalTransactions) {
            if (rt.getReturnDate() == null) {
                unreturnedTapes.add(rt.getVideoTape());
            }
        }
        return unreturnedTapes;
    }
}

 class VideoTape {
    private int tapeId;
    private String barcodeId;
    private boolean available;

public VideoTape() {
    }
    public int getTapeId() {
        return tapeId;
    }

    public void setTapeId(int tapeId) {
        this.tapeId = tapeId;
    }

    public String getBarcodeId() {
        return barcodeId;
    }

    public void setBarcodeId(String barcodeId) {
        this.barcodeId = barcodeId;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Check tape availability for a given date.
     * @param currentDate The current date
     * @return true if the tape is available, otherwise false
     */
    public boolean checkAvailability(String currentDate) {
        // Logic to check if the tape is available for the given date
    }
}

 class RentalTransaction {
    private int transactionId;
    private Customer customer;
    private VideoTape videoTape;
    private String dueDate;
    private String returnDate;

public RentalTransaction() {
    }
    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public VideoTape getVideoTape() {
        return videoTape;
    }

    public void setVideoTape(VideoTape videoTape) {
        this.videoTape = videoTape;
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

    /**
     * Calculate the past-due amount for a video rental.
     * @param currentDate The current date
     * @return The overdue fee rounded to two decimal places
     */
    public double calculatePastDueAmount(String currentDate) {
        double overdueFee = 0.0;
        if (returnDate != null && !returnDate.isEmpty()) {
            if (returnDate.compareTo(dueDate) <= 0) {
                overdueFee = 0.0;
            } else {
                int overdueDays = // Logic to calculate the number of overdue days
                overdueFee = overdueDays * 0.5;
            }
        } else {
            int overdueDays = // Logic to calculate the number of overdue days
            overdueFee = overdueDays * 0.5;
        }
        return Math.round(overdueFee * 100.0) / 100.0;
    }
}

 class VideoInventory {
    private List<VideoTape> tapes;

public VideoInventory() {
    }
    public List<VideoTape> getTapes() {
        return tapes;
    }

    public void setTapes(List<VideoTape> tapes) {
        this.tapes = tapes;
    }

    /**
     * Add a video tape rental.
     * @param customer The customer renting the tape
     * @param videoTape The tape being rented
     * @param currentDate The current date
     * @return true if all checks pass and the rental is processed, otherwise false
     */
    public boolean addVideoTapeRental(Customer customer, VideoTape videoTape, String currentDate) {
        // Logic to verify customer rentals and tape availability
    }

    /**
     * Update the video inventory file with the new availability of tapes.
     */
    public void updateInventory() {
        // Logic to update the video inventory file
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:33:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R15_VideoRental_sample8\src\FJC.java:42: 错误: 找不到符号
            totalOverdueFees += rt.getCurrentOverdueFee();
                                  ^
  符号:   方法 getCurrentOverdueFee()
  位置: 类型为RentalTransaction的变量 rt
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R15_VideoRental_sample8\src\FJC.java:160: 错误: 不兼容的类型: 从double转换到int可能会有损失
                overdueFee = overdueDays * 0.5;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R15_VideoRental_sample8\src\FJC.java:164: 错误: 不兼容的类型: 从double转换到int可能会有损失
            overdueFee = overdueDays * 0.5;
                       ^
3 个错误
=== END COMPILE LOG ===*/
