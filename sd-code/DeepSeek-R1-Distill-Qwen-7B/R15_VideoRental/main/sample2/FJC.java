import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String id;
    private String accountNumber;
    private List<ActiveRental> activeRentalList;

public Customer() {
        this.activeRentalList = new ArrayList<>();
    }
    public Customer(String id, String accountNumber) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.activeRentalList = new ArrayList<>();
    }

    public void addRental(Tape tape) {
        LocalDate currentDate = LocalDate.now();
        LocalDate dueDate = currentDate.plusDays(14);
        LocalDate startDate = currentDate;

        for (ActiveRental rental : activeRentalList) {
            if (rental.getOverdueFee() > 0) {
                return false;
            }
        }

        for (ActiveRental rental : activeRentalList) {
            if (tapeId.equals(rental.getTapeId()) && rental.getReturnDate() == null) {
                return false;
            }
        }

        ActiveRental newRental = new ActiveRental(tapeId, startDate, dueDate, null);
        activeRentalList.add(newRental);
        return true;
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (ActiveRental rental : activeRentalList) {
            LocalDate startDate = rental.getStartDate();
            LocalDate dueDate = rental.getDueDate();
            LocalDate returnDate = rental.getReturnDate();

            int rentalDays = (returnDate - startDate).days();
            double baseFee = rentalDays * 1.0;
            double overdueFee = rental.getOverdueFee();
            total += baseFee + overdueFee;
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public List<ActiveRental> listUnreturnedTapes() {
        List<ActiveRental> unreturned = new ArrayList<>();
        for (ActiveRental rental : activeRentalList) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental);
            }
        }
        return unreturned;
    }
}

 class Tape {
    private String tapeId;
    private String dueDate;

public Tape() {
    }
    public Tape(String tapeId, String dueDate) {
        this.tapeId = tapeId;
        this.dueDate = dueDate;
    }

    public String getTapeId() {
        return tapeId;
    }

    public String getDueDate() {
        return dueDate;
    }
}

 class ActiveRental {
    private String tapeId;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double overdueFee;

public ActiveRental() {
    }
    public ActiveRental(String tapeId, LocalDate startDate, LocalDate dueDate, LocalDate returnDate) {
        this.tapeId = tapeId;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.overdueFee = calculateOverdueFee(returnDate, dueDate);
    }

    public String getTapeId() {
        return tapeId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getOverdueFee() {
        return overdueFee;
    }

    private double calculateOverdueFee(LocalDate returnDate, LocalDate dueDate) {
        if (returnDate == null) {
            return 0.0;
        }
        if (returnDate <= dueDate) {
            return 0.0;
        }
        LocalDate overdueStartDate = dueDate;
        LocalDate today = LocalDate.now();
        int daysOverdue = (today - overdueStartDate).days();
        return daysOverdue * 0.5;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:54:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample2\src\FJC.java:23: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample2\src\FJC.java:28: 错误: 找不到符号
            if (tapeId.equals(rental.getTapeId()) && rental.getReturnDate() == null) {
                ^
  符号:   变量 tapeId
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample2\src\FJC.java:29: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample2\src\FJC.java:33: 错误: 找不到符号
        ActiveRental newRental = new ActiveRental(tapeId, startDate, dueDate, null);
                                                  ^
  符号:   变量 tapeId
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample2\src\FJC.java:35: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample2\src\FJC.java:45: 错误: 二元运算符 '-' 的操作数类型错误
            int rentalDays = (returnDate - startDate).days();
                                         ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample2\src\FJC.java:121: 错误: 二元运算符 '<=' 的操作数类型错误
        if (returnDate <= dueDate) {
                       ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample2\src\FJC.java:126: 错误: 二元运算符 '-' 的操作数类型错误
        int daysOverdue = (today - overdueStartDate).days();
                                 ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
8 个错误
=== END COMPILE LOG ===*/
