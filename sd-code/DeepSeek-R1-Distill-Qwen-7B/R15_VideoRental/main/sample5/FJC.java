import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String id;
    private String accountNum;
    private List<Tape> activeTapes;
    private int activeCount;

public Customer() {
        this.activeTapes = new ArrayList<>();
        this.activeCount = 0;
    }
    public Customer(String id, String accountNum) {
        this.id = id;
        this.accountNum = accountNum;
        this.activeTapes = new ArrayList<>();
        this.activeCount = 0;
    }

    public boolean addRental(Tape tape) {
        if (activeCount < 20 && tape.isAvailable()) {
            activeCount++;
            tape.setReturnDate(null);
            return true;
        }
        return false;
    }

    public boolean removeRental(Tape tape) {
        if (activeTapes.contains(tape)) {
            activeTapes.remove(tape);
            activeCount--;
            return true;
        }
        return false;
    }

    public boolean checkTapeAvailability(Tape tape) {
        return tape.isAvailable();
    }

    public double calculateTotal() {
        double total = 0.0;
        for (Tape tape : activeTapes) {
            LocalDate startDate = parse(tape.endDate);
            LocalDate endDate = parse(tape.dueDate);
            double baseFee = calculateDays(startDate, endDate);
            double pastDueFee = 0.0;
            if (tape.currentDate != null && tape.currentDate > endDate) {
                pastDueFee = calculateDays(tape.currentDate, endDate) * 0.5;
            }
            total += baseFee + pastDueFee;
        }
        return Math.round(total * 100) / 100.0;
    }

    public List<Tape> listUnreturnedTapes() {
        List<Tape> unreturned = new ArrayList<>();
        for (Tape tape : activeTapes) {
            if (tape.currentDate == null) {
                unreturned.add(tape);
            }
        }
        return unreturned;
    }

    private static LocalDate parse(String date) {
        return LocalDate.parse(date);
    }

    private static double calculateDays(LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            return 0.0;
        }
        return (endDate - startDate).days;
    }
}

 class Tape {
    private String id;
    private String barCode;
    private Customer customer;
    private LocalDate dueDate;
    private LocalDate currentDate;

public Tape() {
    }
    public Tape(String id, String barCode, Customer customer, LocalDate dueDate, LocalDate currentDate) {
        this.id = id;
        this.barCode = barCode;
        this.customer = customer;
        this.dueDate = dueDate;
        this.currentDate = currentDate;
    }

    public boolean isAvailable() {
        return currentDate == null;
    }

    public boolean isPastDue() {
        return currentDate != null && currentDate > dueDate;
    }

    public LocalDate getCurrentDate() {
        return currentDate;
    }

    public Tape getCurrentRental() {
        return new Rental(customer, this, currentDate, null);
    }

    public void setReturnDate(LocalDate date) {
        this.currentDate = date;
    }

    private static double calculateDays(LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            return 0.0;
        }
        return (endDate - startDate).days;
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private LocalDate startDate;
    private LocalDate endDate;

public Rental() {
    }
    public Rental(Customer customer, Tape tape, LocalDate startDate, LocalDate endDate) {
        this.customer = customer;
        this.tape = tape;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public boolean isPastDue() {
        return endDate > startDate;
    }

    public LocalDate getCurrentDate() {
        return LocalDate.now();
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:55:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:43: 错误: 找不到符号
            LocalDate startDate = parse(tape.endDate);
                                            ^
  符号:   变量 endDate
  位置: 类型为Tape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:44: 错误: dueDate 在 Tape 中是 private 访问控制
            LocalDate endDate = parse(tape.dueDate);
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:47: 错误: currentDate 在 Tape 中是 private 访问控制
            if (tape.currentDate != null && tape.currentDate > endDate) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:47: 错误: currentDate 在 Tape 中是 private 访问控制
            if (tape.currentDate != null && tape.currentDate > endDate) {
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:47: 错误: 二元运算符 '>' 的操作数类型错误
            if (tape.currentDate != null && tape.currentDate > endDate) {
                                                             ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:48: 错误: currentDate 在 Tape 中是 private 访问控制
                pastDueFee = calculateDays(tape.currentDate, endDate) * 0.5;
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:58: 错误: currentDate 在 Tape 中是 private 访问控制
            if (tape.currentDate == null) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:73: 错误: 二元运算符 '-' 的操作数类型错误
        return (endDate - startDate).days;
                        ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:97: 错误: 二元运算符 '>' 的操作数类型错误
        return currentDate != null && currentDate > dueDate;
                                                  ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:105: 错误: 不兼容的类型: Rental无法转换为Tape
        return new Rental(customer, this, currentDate, null);
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:116: 错误: 二元运算符 '-' 的操作数类型错误
        return (endDate - startDate).days;
                        ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R15_VideoRental_sample5\src\FJC.java:134: 错误: 二元运算符 '>' 的操作数类型错误
        return endDate > startDate;
                       ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
12 个错误
=== END COMPILE LOG ===*/
