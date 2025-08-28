import java.time.LocalDate;
import java.time.DateTimeFormatter;
import java.time.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

 class Tape {
    private String tapeId;
    private String barCodeId;
    private String title;
    private Customer rentedBy;
    private LocalDate dueDate;
    private LocalDate rentedDate;
    
public Tape() {
    }
    public Tape(String tapeId, String barCodeId, String title) {
        this.tapeId = tapeId;
        this.barCodeId = barCodeId;
        this.title = title;
    }
    
    public void setRentedBy(Customer customer) {
        this.rentedBy = customer;
    }
    
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    
    public void setRentedDate(LocalDate rentedDate) {
        this.rentedDate = rentedDate;
    }
    
    public String getTapeId() {
        return tapeId;
    }
    
    public String getBarCodeId() {
        return barCodeId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public Customer getRentedBy() {
        return rentedBy;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public LocalDate getRentedDate() {
        return rentedDate;
    }
    
    /**
     * Calculates the overdue fee for a tape rental.
     * @param returnDate The date the tape was returned.
     * @param dueDate The due date for this rental.
     * @return The overdue fee, rounded to two decimal places.
     */
    public double calculatePastDueFee(LocalDate returnDate, LocalDate dueDate) {
        if (returnDate == null) {
            return calculateOverdueDaysFromNow(dueDate);
        } else if (returnDate <= dueDate) {
            return 0.0;
        } else {
            return calculateOverdueDays(returnDate, dueDate) * 0.5;
        }
    }
    
    private double calculateOverdueDaysFromNow(LocalDate returnDate, LocalDate dueDate) {
        LocalDate today = LocalDate.now();
        return Math.max(0, (today - dueDate).toDays());
    }
    
    private double calculateOverdueDays(LocalDate returnDate, LocalDate dueDate) {
        return Math.max(0, (returnDate - dueDate).toDays());
    }
    
    public boolean checkTapeAvailability() {
        for (Tape Rental : getCustomerActiveRentals()) {
            if (getRentedDate() == null) {
                return false;
            }
        }
        return true;
    }
}

 class TapeRentals {
    private Customer customer;
    private List<Tape> tapes;
    
public TapeRentals() {
    }
    public TapeRentals(Customer customer, List<Tape> tapes) {
        this.customer = customer;
        this.tapes = tapes;
    }
    
    public void addTape(Tape tape) {
        tapes.add(tape);
    }
    
    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public List<Tape> getTapes() {
        return tapes;
    }
}

 class Customer {
    private String accountNumber;
    private String idCardNumber;
    private List<TapeRentals> activeRentals;
    private LocalDate dueDate;
    
public Customer() {
        this.activeRentals = new ArrayList<>();
        this.dueDate = null;
    }
    public Customer(String accountNumber, String idCardNumber) {
        this.accountNumber = accountNumber;
        this.idCardNumber = idCardNumber;
        this.activeRentals = new ArrayList<>();
        this.dueDate = null;
    }
    
    public void setActiveRentals(TapeRentals tapeRentals) {
        activeRentals = tapeRentals;
    }
    
    public void setActiveDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getIdCardNumber() {
        return idCardNumber;
    }
    
    public List<TapeRentals> getActiveRentals() {
        return activeRentals;
    }
    
    public void addVideoRental(Tape tape) {
        checkCustomerEligibility();
        checkTapeAvailability();
        addRental(tape);
    }
    
    private void checkCustomerEligibility() {
        int activeRentals = 0;
        for (TapeRentals tapeRentals : activeRentals) {
            activeRentals++;
        }
        if (activeRentals >= 20) {
            throw new Exception("Customer exceeds maximum rental limit.");
        }
        
        for (TapeRentals tapeRentals : activeRentals) {
            if (tapeRentals.getTapes().stream().anyMatch(tape -> tape.getRentedDate() == null)) {
                for (Tape tape : tapeRentals.getTapes()) {
                    double fee = tape.calculatePastDueFee(null, tape.getDueDate());
                    if (fee > 0) {
                        throw new Exception("Customer has overdue fees.");
                    }
                }
            }
        }
    }
    
    private void addRental(Tape tape) {
        TapeRentals newRentals = new TapeRentals(get, tape);
        activeRentals.add(newRentals);
        addToOrder(newRentals);
    }
    
    private void addToOrder(TapeRentals tapeRentals) {
        Order order = new Order(get, tapeRentals);
        notifyCustomer(order);
        updateCustomerOrder(tapeRentals);
        addTapeToOrder(order, tapeRentals);
    }
    
    private void notifyCustomer(Order order) {
        System.out.println("Rental order created: " + order);
    }
    
    private void updateCustomerOrder(TapeRentals tapeRentals) {
        for (Tape tape : tapeRentals.getTapes()) {
            if (tape.getRentedBy() == null) {
                tape.setRentedBy(get);
            }
        }
        dueDate = tapeRentals.getDueDate();
    }
    
    private void addTapeToOrder(Order order, TapeRentals tapeRentals) {
        order.setRentedTapes(tapeRentals.getTapes());
        order.setRentalDate(new LocalDate());
    }
}

 class Order {
    private Customer customer;
    private List<Tape> rentedTapes;
    private LocalDate rentalDate;
    
public Order() {
    }
    public Order(Customer customer, List<Tape> rentedTapes, LocalDate rentalDate) {
        this.customer = customer;
        this.rentedTapes = rentedTapes;
        this.rentalDate = rentalDate;
    }
    
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    public void setRentedTapes(List<Tape> tapes) {
        rentedTapes = tapes;
    }
    
    public void setRentalDate(LocalDate date) {
        rentalDate = date;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public List<Tape> getRentedTapes() {
        return rentedTapes;
    }
    
    public void finishRental(Tape tape) {
        tape.setRentedBy(customer);
        tape.setRentedDate(rentalDate);
        addToOrder(rentalDate);
        return;
    }
    
    public void returnTape(Tape tape) {
        tape.setRentedBy(null);
        removeTape(tape);
        addToOrder(rentalDate);
    }
    
    private void addToOrder(rentalDate) {
        Order newOrder = new Order(customer, new ArrayList<>(), rentalDate);
        System.out.println("Tape returned: " + tape);
        notifyCustomer(newOrder);
        updateCustomerOrder(newOrder);
    }
    
    private void notifyCustomer(Order order) {
        System.out.println("Order processed: " + order);
    }
}

 class ComputationalRequirements {
public ComputationalRequirements() {
    }
    public double calculatePastDueFee(LocalDate returnDate, LocalDate dueDate) {
        if (returnDate == null) {
            return calculateOverdueDaysFromNow(dueDate);
        } else if (returnDate <= dueDate) {
            return 0.0;
        } else {
            return calculateOverdueDays(returnDate, dueDate) * 0.5;
        }
    }
    
    private double calculateOverdueDaysFromNow(LocalDate returnDate, LocalDate dueDate) {
        LocalDate today = LocalDate.now();
        return Math.max(0, (today - dueDate).toDays());
    }
    
    private double calculateOverdueDays(LocalDate returnDate, LocalDate dueDate) {
        return Math.max(0, (returnDate - dueDate).toDays());
    }
    
    public boolean checkTapeAvailability(Tape tape) {
        for (TapeRentals tapeRentals : getCustomerActiveRentals()) {
            if (tapeRentals.getTapes().stream().anyMatch(tape -> tape.getRentedDate() == null)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean addVideoRental(Tape tape) {
        if (customer.getActiveRentals().size() >= 20) {
            throw new Exception("Maximum number of active rentals exceeded.");
        }
        
        for (TapeRentals tapeRentals : activeRentals) {
            for (Tape tapeRented : tapeRentals.getTapes()) {
                if (tapeRented.getRentedDate() == null) {
                    double fee = tapeRented.calculatePastDueFee(null, tapeRented.getDueDate());
                    if (fee > 0) {
                        throw new Exception("Customer has overdue fees.");
                    }
                }
            }
        }
        
        addRental(tape);
        return true;
    }
    
    public double calculateTotalPrice() {
        double total = 0;
        for (TapeRentals tapeRentals : activeRentals) {
            double base = tapeRentals.getTapes().size() * 1.0;
            double fee = 0.0;
            for (Tape tape : tapeRentals.getTapes()) {
                fee += tape.calculatePastDueFee(null, tape.getDueDate());
            }
            total += base + fee;
        }
        return Math.round(total * 100.0) / 100.0;
    }
    
    public List<Tape> listUnreturnedTapes() {
        List<Tape> unreturnedTapes = new ArrayList<>();
        for (TapeRentals tapeRentals : activeRentals) {
            for (Tape tape : tapeRentals.getTapes()) {
                if (tape.getRentedDate() == null) {
                    unreturnedTapes.add(tape);
                }
            }
        }
        return unreturnedTapes;
    }
}

// Example Javadoc comments for methods
/**
 * Calculates the past due fee for a video rental based on the return date and due date.
 * @param returnDate The date the tape was returned.
 * @param dueDate The due date for this rental.
 * @return The past due fee rounded to two decimal places.
 */
public double calculatePastDueFee(LocalDate returnDate, LocalDate dueDate) {
    // Implementation
}

/**
 * Checks if a tape is available for rent. A tape is unavailable if it belongs to any active rental with a null return date.
 * @param tape The tape to check.
 * @return true if the tape is available, false otherwise.
 */
public boolean checkTapeAvailability(Tape tape) {
    // Implementation
}

/**
 * Adds a new video tape rental. Verifies the customer has fewer than 20 active rentals and no past due amounts.
 * Also verifies the tape is available. Returns true if all checks pass, false otherwise.
 */
public boolean addVideoRental(Tape tape) {
    // Implementation
}

/**
 * Calculates the total price for a customer's rental transaction, including base rental fee and overdue fees.
 * @param customer The customer.
 * @return The total price rounded to two decimal places.
 */
public double calculateTotalPrice() {
    // Implementation
}

/**
 * Lists all unreturned tapes for a customer. Returns an empty list if the customer has no active rentals.
 */
public List<Tape> listUnreturnedTapes() {
    // Implementation
}
/*=== COMPILE LOG ===
2025-06-29 17:53:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample10\src\FJC.java:256: 错误: 需要<标识符>
    private void addToOrder(rentalDate) {
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample10\src\FJC.java:350: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public double calculatePastDueFee(LocalDate returnDate, LocalDate dueDate) {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
2 个错误
=== END COMPILE LOG ===*/
