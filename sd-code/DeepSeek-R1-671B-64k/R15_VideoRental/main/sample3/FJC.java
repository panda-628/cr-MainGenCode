import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String accountNumber;
    private String idCard;
    private List<RentalTransaction> rentalHistory = new ArrayList<>();
    private List<RentalItem> activeRentals = new ArrayList<>();

public Customer() {
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public List<RentalTransaction> getRentalHistory() {
        return rentalHistory;
    }

    public void setRentalHistory(List<RentalTransaction> rentalHistory) {
        this.rentalHistory = rentalHistory;
    }

    public List<RentalItem> getActiveRentals() {
        return activeRentals;
    }

    public void setActiveRentals(List<RentalItem> activeRentals) {
        this.activeRentals = activeRentals;
    }

    /**
     * Add an active rental item to customer's record.
     * Maintains bidirectional relationship with RentalItem.
     * @param item RentalItem to add to active rentals
     */
    public void addActiveRental(RentalItem item) {
        if (!activeRentals.contains(item)) {
            activeRentals.add(item);
            item.setCustomer(this);
        }
    }

    /**
     * Remove rental item from active rentals.
     * Maintains bidirectional relationship with RentalItem.
     * @param item RentalItem to remove
     */
    public void removeActiveRental(RentalItem item) {
        if (activeRentals.remove(item)) {
            item.setCustomer(null);
        }
    }

    /**
     * List unreturned tapes for this customer.
     * Retrieves bar codes of all tapes in active rentals.
     * @return List of bar codes of unreturned tapes
     */
    public List<String> listUnreturnedTapes() {
        List<String> tapeIds = new ArrayList<>();
        for (RentalItem item : activeRentals) {
            tapeIds.add(item.getTape().getBarCode());
        }
        return tapeIds;
    }

    /**
     * Return a tape by its bar code.
     * @param barCode Bar code of tape to return
     * @param returnDateStr Return date in "yyyy-MM-dd" format
     * @return true if tape found and updated, false otherwise
     */
    public boolean returnTape(String barCode, String returnDateStr) {
        for (RentalItem item : activeRentals) {
            if (item.getTape().getBarCode().equals(barCode)) {
                item.setReturnDate(LocalDate.parse(returnDateStr));
                removeActiveRental(item);
                return true;
            }
        }
        return false;
    }
}

 class VideoTape {
    private String barCode;
    private List<RentalItem> rentalHistory = new ArrayList<>();

public VideoTape() {
    }
    public VideoTape(String barCode) {
        this.barCode = barCode;
    }

    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
    }

    public List<RentalItem> getRentalHistory() {
        return rentalHistory;
    }

    public void setRentalHistory(List<RentalItem> rentalHistory) {
        this.rentalHistory = rentalHistory;
    }

    /**
     * Add rental item to tape's history.
     * Maintains bidirectional relationship with RentalItem.
     * @param item RentalItem to add to history
     */
    public void addRentalItem(RentalItem item) {
        if (!rentalHistory.contains(item)) {
            rentalHistory.add(item);
            item.setTape(this);
        }
    }

    /**
     * Check tape availability for a specific date.
     * @param dateStr Date to check in "yyyy-MM-dd" format
     * @return true if tape is available, false if rented out
     */
    public boolean isAvailable(String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        for (RentalItem item : rentalHistory) {
            LocalDate rentalDate = item.getRentalDate();
            LocalDate returnDate = item.getReturnDate();
            
            if (!rentalDate.isAfter(date) && 
                (returnDate == null || returnDate.isAfter(date))) {
                return false;
            }
        }
        return true;
    }
}

 class RentalItem {
    private VideoTape tape;
    private Customer customer;
    private RentalTransaction transaction;
    private LocalDate dueDate;
    private LocalDate returnDate;

public RentalItem() {
    }
    public RentalItem(VideoTape tape, RentalTransaction transaction, LocalDate dueDate) {
        this.tape = tape;
        this.transaction = transaction;
        this.dueDate = dueDate;
        tape.addRentalItem(this);
    }

    public VideoTape getTape() {
        return tape;
    }

    public void setTape(VideoTape tape) {
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public RentalTransaction getTransaction() {
        return transaction;
    }

    public void setTransaction(RentalTransaction transaction) {
        this.transaction = transaction;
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
    
    public LocalDate getRentalDate() {
        return transaction != null ? transaction.getRentalDate() : null;
    }

    /**
     * Calculate overdue fee for this rental item.
     * @param currentDateStr Current date in "yyyy-MM-dd" format
     * @return Overdue fee rounded to 2 decimal places
     */
    public double calculateOverdueFee(String currentDateStr) {
        LocalDate effectiveReturnDate = returnDate;
        if (effectiveReturnDate == null) {
            effectiveReturnDate = LocalDate.parse(currentDateStr);
        }

        if (effectiveReturnDate.isAfter(dueDate)) {
            long daysOverdue = ChronoUnit.DAYS.between(dueDate, effectiveReturnDate);
            double fee = daysOverdue * 0.5;
            return Math.round(fee * 100.0) / 100.0;
        }
        return 0.0;
    }
}

 class RentalTransaction {
    private Customer customer;
    private LocalDate rentalDate;
    private List<RentalItem> items = new ArrayList<>();

public RentalTransaction() {
    }
    public RentalTransaction(Customer customer, String rentalDateStr) {
        this.customer = customer;
        this.rentalDate = LocalDate.parse(rentalDateStr);
        customer.getRentalHistory().add(this);
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public List<RentalItem> getItems() {
        return items;
    }

    public void setItems(List<RentalItem> items) {
        this.items = items;
    }

    /**
     * Add video tape to transaction after validation.
     * @param tape Video tape to rent
     * @param currentDate Current date in "yyyy-MM-dd" format
     * @return true if all checks pass and tape added, false otherwise
     */
    public boolean addVideoTape(VideoTape tape, String currentDate) {
        // Check active rentals count
        if (customer.getActiveRentals().size() >= 20) {
            return false;
        }
        
        // Check for overdue amounts
        double totalOverdue = 0.0;
        for (RentalItem item : customer.getActiveRentals()) {
            totalOverdue += item.calculateOverdueFee(currentDate);
        }
        if (totalOverdue > 0) {
            return false;
        }
        
        // Check tape availability
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        
        // Create rental item (7-day rental period)
        LocalDate dueDate = rentalDate.plusDays(7);
        RentalItem newItem = new RentalItem(tape, this, dueDate);
        items.add(newItem);
        customer.addActiveRental(newItem);
        return true;
    }

    /**
     * Calculate total price for this transaction.
     * @param currentDate Current date in "yyyy-MM-dd" format
     * @return Total price rounded to 2 decimal places
     */
    public double calculateTotalPrice(String currentDate) {
        // Base rental fee ($1/day for 7 days per tape)
        double baseFee = items.size() * 7.0;
        
        // Overdue fees from all active rentals
        double overdueFees = 0.0;
        for (RentalItem item : customer.getActiveRentals()) {
            overdueFees += item.calculateOverdueFee(currentDate);
        }
        
        double total = baseFee + overdueFees;
        return Math.round(total * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:26:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
