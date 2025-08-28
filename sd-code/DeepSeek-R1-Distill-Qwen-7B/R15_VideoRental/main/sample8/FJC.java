import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Calendar;
import java.util.Collections;

 class Customer {
    private String accountNumber;
    private String idCard;
    private List<Tape> activeTapes;

public Customer() {
        this.activeTapes = new ArrayList<>();
    }
    public Customer(String accountNumber, String idCard) {
        this.accountNumber = accountNumber;
        this.idCard = idCard;
        this.activeTapes = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        if (this.activeTapes.size() >= 20) {
            throw new Exception("Maximum 20 active rentals allowed.");
        }
        if (!tape.isAvailable()) {
            throw new Exception("Tape is not available for rental.");
        }
        this.activeTapes.add(tape);
    }

    public void removeTape(Tape tape) {
        this.activeTapes.remove(tape);
    }

    public List<Tape> getActiveTapes() {
        return new ArrayList<>(this.activeTapes);
    }

    // Getters and Setters
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }
    public List<Tape> getActiveTapes() { return activeTapes; }
    public void setActiveTapes(List<Tape> activeTapes) { this.activeTapes = activeTapes; }
}

 class Tape {
    private String id;

public Tape() {
    }
    public Tape(String id) {
        this.id = id;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}

 class VideoInventory {
    private List<Tape> tapes;

    public VideoInventory() {
        this.tapes = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        this.tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        this.tapes.remove(tape);
    }

    // Getters
    public List<Tape> getTapes() { return tapes; }
    public int getTapeCount() { return tapes.size(); }
}

 class Transaction {
    private Customer customer;
    private Date rentalStart;
    private Date returnDate;
    private List<Tape> activeTapes;

public Transaction() {
    }
    public Transaction(Customer customer, Date rentalStart, Date returnDate, List<Tape> activeTapes) {
        this.customer = customer;
        this.rentalStart = rentalStart;
        this.returnDate = returnDate;
        this.activeTapes = activeTapes;
    }

    public void addRental(Tape tape) {
        if (this.activeTapes.size() >= 20) {
            throw new Exception("Maximum 20 active rentals allowed.");
        }
        if (!tape.isAvailable()) {
            throw new Exception("Tape is not available for rental.");
        }
        if (!this.customer.getActiveTapes().contains(tape)) {
            throw new Exception("Tape is already rented.");
        }
        this.activeTapes.add(tape);
        // Calculate fees
        double totalFee = (this.rentalStart - this.rentalStart).days * 1.0;
        for (Tape tape : this.activeTapes) {
            if (tape.getReturnDate() == null) {
                // Calculate overdue fee
                Date dueDate = new SimpleDateFormat("yyyy-MM-dd").parse(tape.getDueDate());
                if (this.returnDate == null) {
                    double daysOverdue = (this.returnDate - dueDate).days;
                    totalFee += daysOverdue * 0.5;
                }
            }
        }
        this.totalFee = Math.round(totalFee * 100.0) / 100.0;
    }

    public double getTotalFee() { return totalFee; }
    public void listUnreturnedTapes() {
        List<Tape> unreturned = new ArrayList<>();
        for (Tape tape : this.activeTapes) {
            if (tape.getReturnDate() == null) {
                unreturned.add(tape);
            }
        }
        return unreturned;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Date getRentalStart() { return rentalStart; }
    public void setRentalStart(Date rentalStart) { this.rentalStart = rentalStart; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public List<Tape> getActiveTapes() { return activeTapes; }
    public void setActiveTapes(List<Tape> activeTapes) { this.activeTapes = activeTapes; }
    public double getTotalFee() { return totalFee; }
}

 class VideoInventoryManager {
    private VideoInventory videoInventory;

public VideoInventoryManager() {
    }
    public VideoInventory getVideoInventory() {
        return new VideoInventory();
    }

    public void addVideoTape(Tape tape) {
        videoInventory.addTape(tape);
    }

    public void removeVideoTape(Tape tape) {
        videoInventory.removeTape(tape);
    }

    public boolean isTapeAvailable(Tape tape) {
        return !videoInventory.getTapes().contains(tape);
    }
}

// Helper methods for date calculations
private static java.util.Date subtractDates(java.util.Date date1, java.util.Date date2) {
    java.util.Calendar calendar = new java.util.Calendar();
    calendar.setTime(date1.getTime());
    calendar.add(Calendar.DAYS, -date2.getTime());
    return calendar.toDate();
}

private static double calculateDaysBetween(java.util.Date date1, java.util.Date date2) {
    java.util.Calendar c1 = new java.utilorianCalendar();
    java.util.Calendar c2 = new java.utilorianCalendar();
    c1.setTime(date1.getTime());
    c2.setTime(date2.getTime());
    int days = c2.get(Calendar.DAYS_ELAPSED_SINCE_C certainTime) - c1.get(Calendar.DAYS_ELAPSED_SINCE_CertainTime);
    return Math.max(0, days);
}

// Example implementation of past-due calculation
private static double calculateOverdueFee(Tape tape, java.util.Date returnDate, java.util.Date dueDate) {
    if (returnDate == null) {
        java.util.Date currentDate = java.util.Date.now();
        java.util.Date dueDateFuture = dueDate;
        double daysOverdue = calculateDaysBetween(dueDateFuture, currentDate);
        return daysOverdue * 0.5;
    } else if (returnDate > dueDate) {
        double daysOverdue = calculateDaysBetween(returnDate, dueDate);
        return daysOverdue * 0.5;
    }
    return 0.0;
}
/*=== COMPILE LOG ===
2025-06-29 17:53:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample8\src\FJC.java:160: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
private static java.util.Date subtractDates(java.util.Date date1, java.util.Date date2) {
               ^
  （请使用 --enable-preview 以启用 隐式声明的类）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample8\src\FJC.java:172: 错误: 不是语句
    int days = c2.get(Calendar.DAYS_ELAPSED_SINCE_C certainTime) - c1.get(Calendar.DAYS_ELAPSED_SINCE_CertainTime);
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample8\src\FJC.java:172: 错误: 需要')'或','
    int days = c2.get(Calendar.DAYS_ELAPSED_SINCE_C certainTime) - c1.get(Calendar.DAYS_ELAPSED_SINCE_CertainTime);
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample8\src\FJC.java:172: 错误: 需要';'
    int days = c2.get(Calendar.DAYS_ELAPSED_SINCE_C certainTime) - c1.get(Calendar.DAYS_ELAPSED_SINCE_CertainTime);
                                                               ^
4 个错误
=== END COMPILE LOG ===*/
