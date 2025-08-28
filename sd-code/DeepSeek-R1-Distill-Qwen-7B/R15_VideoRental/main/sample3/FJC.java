import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

 class Customer {
    private String id;
    private long accountNumber;
    private List<Rental> activeRentalList;

public Customer() {
        this.activeRentalList = new ArrayList<>();
    }
    public Customer(String id, long accountNumber) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.activeRentalList = new ArrayList<>();
    }

    public String getId() { return id; }
    public long getAccountNumber() { return accountNumber; }
    public List<Rental> getActiveRentalList() { return activeRentalList; }
    public void setActiveRentalList(List<Rental> list) { this.activeRentalList = list; }
    public void addRental(Rental rental) { activeRentalList.add(rental); }
}

 class Tape {
    private int barCode;
    private List<Rental> activeRentalList;

public Tape() {
        this.activeRentalList = new ArrayList<>();
    }
    public Tape(int barCode) {
        this.barCode = barCode;
        this.activeRentalList = new ArrayList<>();
    }

    public int getBarCode() { return barCode; }
    public List<Rental> getActiveRentalList() { return activeRentalList; }
    public void setActiveRentalList(List<Rental> list) { this.activeRentalList = list; }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private Date dueDate;
    private Date returnDate;

public Rental() {
    }
    public Rental(Customer customer, Tape tape, Date dueDate, Date returnDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    public Customer getCustomer() { return customer; }
    public Tape getTape() { return tape; }
    public Date getDueDate() { return dueDate; }
    public Date getReturnDate() { return returnDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
}

 class Customer {
    @Override
public Customer() {
    }
    public void addVideoRental(Tape tape, String barcode) {
        if (getActiveRentalList().size() >= 20) {
            return;
        }

        for (Rental rental : getActiveRentalList()) {
            if (isRentalAlreadyPresent(rental, tape, barcode)) {
                return;
            }
        }

        for (Rental rental : getActiveRentalList()) {
            if (isRentalPastDue(rental)) {
                return;
            }
        }

        Date now = new Date();
        Date due = new Date(now.getTime() + 7 * 24 * 60 * 60 * 1000);
        Rental newRental = new Rental(getCustomer(), tape, due, null);
        addRental(newRental);
    }

    private boolean isRentalAlreadyPresent(Rental rental, Tape tape, String barcode) {
        for (Rental r : getActiveRentalList()) {
            if (r.getTape().getBarCode() == tape.getBarCode() &&
                r.getCustomer().getId() == getCustomer().getId() &&
                r.getCustomer().getAccountNumber() == getCustomer().getAccountNumber()) {
                return true;
            }
        }
        return false;
    }

    private boolean isRentalPastDue(Rental rental) {
        return rental.getReturnDate() == null || rental.getReturnDate() > rental.getDueDate();
    }
}

 class Tape {
    @Override
public Tape() {
    }
    public boolean isAvailable() {
        for (Rental rental : getActiveRentalList()) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }
}

 class Rental {
public Rental() {
    }
    public double calculateOverdueFee() {
        if (returnDate == null) {
            long dueTime = dueDate.getTime();
            long nowTime = System.currentTimeMillis();
            long days = (nowTime - dueTime) / (24 * 60 * 60 * 1000);
            return days * 0.50;
        } else if (returnDate.getTime() > dueDate.getTime()) {
            long days = (returnDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
            return days * 0.50;
        } else {
            return 0.0;
        }
    }

    public boolean isPastDue() {
        return returnDate == null || returnDate > dueDate;
    }
}

 class Customer {
    @Override
public Customer() {
    }
    public double calculateTotalPrice() {
        double total = 0.0;
        for (Rental rental : getActiveRentalList()) {
            int days = calculateDays(rental.getDueDate(), rental.getReturnDate());
            total += days * 1.0;
            total += rental.getOverdueFee();
        }
        return Math.round(total * 100) / 100.0;
    }

    private static int calculateDays(Date due, Date returnDate) {
        if (returnDate == null) {
            return 0;
        }
        if (due == null || returnDate == null) {
            return 0;
        }
        if (returnDate.getTime() <= due.getTime()) {
            return 0;
        }
        long diff = returnDate.getTime() - due.getTime();
        return (int) (diff / (24 * 60 * 60 * 1000));
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:54:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample3\src\FJC.java:59: 错误: 类重复: Customer
 class Customer {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample3\src\FJC.java:100: 错误: 类重复: Tape
 class Tape {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample3\src\FJC.java:112: 错误: 类重复: Rental
 class Rental {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample3\src\FJC.java:132: 错误: 类重复: Customer
 class Customer {
 ^
4 个错误
=== END COMPILE LOG ===*/
public Customer() {
}
public Tape() {
}
public Rental() {
}
public Customer() {
}
