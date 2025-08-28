import java.util.Date;

 class Customer {
    private int customerId;
    private String customerName;
    private int numberOfRentals;
    // other fields and methods
    
    /**
     * Get the customer's ID.
     * @return The customer's ID.
     */
public Customer() {
    }
    public int getCustomerId() {
        return customerId;
    }
    
    /**
     * Set the customer's ID.
     * @param customerId The customer's ID to set.
     */
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
    
    /**
     * Get the customer's name.
     * @return The customer's name.
     */
    public String getCustomerName() {
        return customerName;
    }
    
    /**
     * Set the customer's name.
     * @param customerName The customer's name to set.
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    /**
     * Get the number of rentals for the customer.
     * @return The number of rentals for the customer.
     */
    public int getNumberOfRentals() {
        return numberOfRentals;
    }
    
    // other getter and setter methods
}

 class VideoTape {
    private int tapeId;
    private Date dueDate;
    private boolean isAvailable;
    // other fields and methods
    
    /**
     * Get the tape's ID.
     * @return The tape's ID.
     */
public VideoTape() {
    }
    public int getTapeId() {
        return tapeId;
    }
    
    /**
     * Set the tape's ID.
     * @param tapeId The tape's ID to set.
     */
    public void setTapeId(int tapeId) {
        this.tapeId = tapeId;
    }
    
    /**
     * Get the due date for the tape.
     * @return The due date for the tape.
     */
    public Date getDueDate() {
        return dueDate;
    }
    
    /**
     * Set the due date for the tape.
     * @param dueDate The due date to set.
     */
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
    
    /**
     * Check if the tape is available.
     * @return True if the tape is available, otherwise false.
     */
    public boolean isAvailable() {
        return isAvailable;
    }
    
    // other getter and setter methods
}

 class RentalTransaction {
    private int transactionId;
    private Date rentalDate;
    private Date returnDate;
    private double totalAmount;
    // other fields and methods
    
    /**
     * Get the transaction ID.
     * @return The transaction ID.
     */
public RentalTransaction() {
    }
    public int getTransactionId() {
        return transactionId;
    }
    
    /**
     * Set the transaction ID.
     * @param transactionId The transaction ID to set.
     */
    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }
    
    /**
     * Get the rental date.
     * @return The rental date.
     */
    public Date getRentalDate() {
        return rentalDate;
    }
    
    /**
     * Set the rental date.
     * @param rentalDate The rental date to set.
     */
    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }
    
    /**
     * Get the return date.
     * @return The return date.
     */
    public Date getReturnDate() {
        return returnDate;
    }
    
    // other getter and setter methods
    
    /**
     * Calculate the total price for the rental transaction.
     * @param rentalDays The number of days the rental lasted.
     * @param overdueFees The total overdue fees for all active rentals.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, double overdueFees) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPrice = baseRentalFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:59:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
