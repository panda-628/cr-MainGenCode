/**
 * Class representing a customer.
 */
 class Customer {
    private int customerId;
    private String customerName;
    private int rentedTapes;

    // Getter and setter methods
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

    public int getRentedTapes() {
        return rentedTapes;
    }

    public void setRentedTapes(int rentedTapes) {
        this.rentedTapes = rentedTapes;
    }

    /**
     * Calculate the past-due amount for a video rental.
     * @param returnDate The return date of the video tape
     * @param dueDate The due date of the video tape
     * @return The overdue fee rounded to two decimal places
     */
    public double calculateOverdueAmount(String returnDate, String dueDate) {
        double overdueAmount = 0.0;
        if (returnDate != null && !returnDate.isEmpty()) {
            if (returnDate.compareTo(dueDate) <= 0) {
                overdueAmount = 0.0;
            } else {
                int overdueDays = (int) ((new Date(returnDate).getTime() - new Date(dueDate).getTime()) / (1000 * 60 * 60 * 24));
                overdueAmount = overdueDays * 0.5;
            }
        } else {
            int overdueDays = (int) ((new Date().getTime() - new Date(dueDate).getTime()) / (1000 * 60 * 60 * 24));
            overdueAmount = overdueDays * 0.5;
        }
        return Math.round(overdueAmount * 100.0) / 100.0;
    }

    /**
     * Add a video tape rental for the customer.
     * @param rentalDays The number of days the tape will be rented
     * @param overdueFees The current overdue fees for all active rentals
     * @return True if the rental is processed; otherwise, false
     */
    public boolean addVideoTapeRental(int rentalDays, double overdueFees) {
        if (rentedTapes < 20 && overdueFees == 0.0) {
            return true;
        }
        return false;
    }

    /**
     * Calculate the total price for a customer's rental transaction.
     * @param rentalDays The number of days the tape will be rented
     * @param overdueFees The current overdue fees for all active rentals
     * @return The total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays, double overdueFees) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPrice = baseRentalFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }

    /**
     * List unreturned tapes for a customer.
     * @return A list of unreturned tape IDs
     */
    public List<String> listUnreturnedTapes() {
        // Method implementation to retrieve unreturned tape IDs
    }
}

/**
 * Class representing a video tape.
 */
 class VideoTape {
    private String tapeId;
    private String title;
    private String status;
    private String rentalDate;
    private String returnDate;
    private String dueDate;

    // Getter and setter methods
public VideoTape() {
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(String rentalDate) {
        this.rentalDate = rentalDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Check tape availability for a given date.
     * @param currentDate The current date
     * @return True if the tape is available; otherwise, false
     */
    public boolean checkTapeAvailability(String currentDate) {
        // Method implementation to check tape availability
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:33:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R15_VideoRental_sample10\src\FJC.java:85: 错误: 找不到符号
    public List<String> listUnreturnedTapes() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R15_VideoRental_sample10\src\FJC.java:46: 错误: 找不到符号
                int overdueDays = (int) ((new Date(returnDate).getTime() - new Date(dueDate).getTime()) / (1000 * 60 * 60 * 24));
                                              ^
  符号:   类 Date
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R15_VideoRental_sample10\src\FJC.java:46: 错误: 找不到符号
                int overdueDays = (int) ((new Date(returnDate).getTime() - new Date(dueDate).getTime()) / (1000 * 60 * 60 * 24));
                                                                               ^
  符号:   类 Date
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R15_VideoRental_sample10\src\FJC.java:50: 错误: 找不到符号
            int overdueDays = (int) ((new Date().getTime() - new Date(dueDate).getTime()) / (1000 * 60 * 60 * 24));
                                          ^
  符号:   类 Date
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R15_VideoRental_sample10\src\FJC.java:50: 错误: 找不到符号
            int overdueDays = (int) ((new Date().getTime() - new Date(dueDate).getTime()) / (1000 * 60 * 60 * 24));
                                                                 ^
  符号:   类 Date
  位置: 类 Customer
5 个错误
=== END COMPILE LOG ===*/
