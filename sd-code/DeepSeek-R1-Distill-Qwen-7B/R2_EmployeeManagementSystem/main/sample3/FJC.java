import java.util.ArrayList;
import java.util.List;

 class Employee {
    private String name;
    private Date dob;
    private String social;
    private Department department;
    private boolean isManager;
    private String position;

public Employee() {
    }
    public Employee(String name, Date dob, String social, Department department, boolean isManager, String position) {
        this.name = name;
        this.dob = dob;
        this.social = social;
        this.department = department;
        this.isManager = isManager;
        this.position = position;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }
    public String getSocial() { return social; }
    public void setSocial(String social) { this.social = social; }
    public boolean isManager() { return isManager; }
    public void setIsManager(boolean isManager) { this.isManager = isManager; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public double getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(double weeklyHours) { this.weeklyHours = weeklyHours; }
    public boolean isShift() { return isShift; }
    public void setIsShift(boolean isShift) { this.isShift = isShift; }

    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
}

 class Department {
    private String name;
    private List<Employee> employees;
    private Manager manager;

public Department() {
    }
    public Department(String name, List<Employee> employees, Manager manager) {
        this.name = name;
        this.employees = employees;
        this.manager = manager;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Employee> getEmployees() { return employees; }
    public void addEmployee(Employee e) { employees.add(e); }
    public void setManager(Manager m) { manager = m; }
}

 class Manager {
    private String position;
    private List<Employee> subordinates;
    private int subordinateCount;

public Manager() {
    }
    public Manager(String position, List<Employee> subordinates) {
        this.position = position;
        this.subordinates = subordinates;
        this.subordinateCount = subordinates.size();
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public List<Employee> getSubordinates() { return subordinates; }
    public void addSubordinate(Employee e) { subordinates.add(e); }
    public int getSubordinateCount() { return subordinates.size(); }
}

 class Worker extends Employee {
    private double weeklyHours;
    private double hourlyRate;
    private boolean isShift;

public Worker() {
        this.weeklyHours = weeklyHours;
        this.hourlyRate = hourlyRate;
    }
    public Worker(String name, Date dob, String social, Department department, boolean isManager, String position, boolean isShift) {
        super(name, dob, social, department, isManager, position);
        this.weeklyHours = weeklyHours;
        this.hourlyRate = hourlyRate;
        this.isShift = isShift;
    }

    public double getWorkerSalary() {
        return weeklyHours * hourlyRate + isShift ? shiftPremium : 0;
    }

    public void setShiftPremium(double shiftPremium) { this.shiftPremium = shiftPremium; }
}

 class SalesPerson extends Employee {
    private double salary;
    private double salesAmount;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, Date dob, String social, Department department, String position, double salary, double salesAmount, double commissionPercentage) {
        super(name, dob, social, department, false, position);
        this.salary = salary;
        this.salesAmount = salesAmount;
        this.commissionPercentage = commissionPercentage;
    }

    public double getSalesSalary() {
        return salary + salesAmount * commissionPercentage;
    }
}

 class ShiftWorker extends Worker {
    private double shiftPremium;

public ShiftWorker() {
    }
    public ShiftWorker(String name, Date dob, String social, Department department, boolean isShift, String position) {
        super(name, dob, social, department, false, position);
        this.isShift = isShift;
        this.shiftPremium = 100.0; // Fixed shift premium for this example
    }

    public double getShiftPremium() {
        return shiftPremium;
    }
}

 class EmployeeManager {
    private List<Employee> allEmployees;

public EmployeeManager() {
    }
    public void addEmployee(Employee e) {
        allEmployees.add(e);
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(allEmployees);
    }

    public Department getDeliveryDepartment() {
        // Assuming a method exists to get the delivery department
        return (Department) allEmployees.stream()
                .filter(e -> e.getDepartment().getName().equals("Delivery"))
                .findFirst()
                .orElse(null);
    }

    public double getTotalSalary() {
        double total = 0.0;
        for (Employee e : getAllEmployees()) {
            if (e.isManager()) {
                total += e.getSalary();
            } else if (e.isSales()) {
                total += e.getSalesSalary();
            } else if (e.isWorker() && e.getDepartment().getName().equals("Delivery")) {
                total += e.getWorkerSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double getAverageWeeklyHours() {
        List<Employee> deliveryEmployees = getDeliveryDepartment().getEmployees();
        int count = 0;
        double total = 0.0;
        for (Employee e : deliveryEmployees) {
            if (e.isWorker() && e.getDepartment().getName().equals("Delivery")) {
                count++;
                total += e.getWeeklyHours();
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double getTotalCommission() {
        double total = 0.0;
        for (Employee e : getAllEmployees()) {
            if (e.isSales()) {
                total += e.getSalesSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double getTotalHolidayPremium() {
        double total = 0.0;
        for (Employee e : getAllEmployees()) {
            if (e.isWorker() && e.getDepartment().getName().equals("Delivery")) {
                total += e.getShiftPremium();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public int[] getSubordinateCounts() {
        int[] counts = new int[allEmployees.stream().filter(e -> e.isManager()).count()];
        for (int i = 0; i < counts.length; i++) {
            counts[i] = getDeliveryDepartment().getSubordinateCount();
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:04:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:6: 错误: 找不到符号
    private Date dob;
            ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:12: 错误: 找不到符号
    public Employee(String name, Date dob, String social, Department department, boolean isManager, String position) {
                                 ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:24: 错误: 找不到符号
    public void setDob(Date dob) { this.dob = dob; }
                       ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:82: 错误: 找不到符号
    public Worker(String name, Date dob, String social, Department department, boolean isManager, String position, boolean isShift) {
                               ^
  符号:   类 Date
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:101: 错误: 找不到符号
    public SalesPerson(String name, Date dob, String social, Department department, String position, double salary, double salesAmount, double commissionPercentage) {
                                    ^
  符号:   类 Date
  位置: 类 SalesPerson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:116: 错误: 找不到符号
    public ShiftWorker(String name, Date dob, String social, Department department, boolean isShift, String position) {
                                    ^
  符号:   类 Date
  位置: 类 ShiftWorker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:32: 错误: 找不到符号
    public double getWeeklyHours() { return weeklyHours; }
                                            ^
  符号:   变量 weeklyHours
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:33: 错误: 找不到符号
    public void setWeeklyHours(double weeklyHours) { this.weeklyHours = weeklyHours; }
                                                         ^
  符号: 变量 weeklyHours
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:34: 错误: 找不到符号
    public boolean isShift() { return isShift; }
                                      ^
  符号:   变量 isShift
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:35: 错误: 找不到符号
    public void setIsShift(boolean isShift) { this.isShift = isShift; }
                                                  ^
  符号: 变量 isShift
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:37: 错误: 找不到符号
    public double getHourlyRate() { return hourlyRate; }
                                           ^
  符号:   变量 hourlyRate
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:38: 错误: 找不到符号
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
                                                       ^
  符号: 变量 hourlyRate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:90: 错误: 二元运算符 '+' 的操作数类型错误
        return weeklyHours * hourlyRate + isShift ? shiftPremium : 0;
                                        ^
  第一个类型:  double
  第二个类型: boolean
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:90: 错误: 找不到符号
        return weeklyHours * hourlyRate + isShift ? shiftPremium : 0;
                                                    ^
  符号:   变量 shiftPremium
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:93: 错误: 找不到符号
    public void setShiftPremium(double shiftPremium) { this.shiftPremium = shiftPremium; }
                                                           ^
  符号: 变量 shiftPremium
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:118: 错误: isShift 在 Worker 中是 private 访问控制
        this.isShift = isShift;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:141: 错误: 找不到符号
                .filter(e -> e.getDepartment().getName().equals("Delivery"))
                              ^
  符号:   方法 getDepartment()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:143: 错误: 不兼容的类型: Employee无法转换为Department
                .orElse(null);
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:150: 错误: 找不到符号
                total += e.getSalary();
                          ^
  符号:   方法 getSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:151: 错误: 找不到符号
            } else if (e.isSales()) {
                        ^
  符号:   方法 isSales()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:152: 错误: 找不到符号
                total += e.getSalesSalary();
                          ^
  符号:   方法 getSalesSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:153: 错误: 找不到符号
            } else if (e.isWorker() && e.getDepartment().getName().equals("Delivery")) {
                        ^
  符号:   方法 isWorker()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:153: 错误: 找不到符号
            } else if (e.isWorker() && e.getDepartment().getName().equals("Delivery")) {
                                        ^
  符号:   方法 getDepartment()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:154: 错误: 找不到符号
                total += e.getWorkerSalary();
                          ^
  符号:   方法 getWorkerSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:165: 错误: 找不到符号
            if (e.isWorker() && e.getDepartment().getName().equals("Delivery")) {
                 ^
  符号:   方法 isWorker()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:165: 错误: 找不到符号
            if (e.isWorker() && e.getDepartment().getName().equals("Delivery")) {
                                 ^
  符号:   方法 getDepartment()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:179: 错误: 找不到符号
            if (e.isSales()) {
                 ^
  符号:   方法 isSales()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:180: 错误: 找不到符号
                total += e.getSalesSalary();
                          ^
  符号:   方法 getSalesSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:189: 错误: 找不到符号
            if (e.isWorker() && e.getDepartment().getName().equals("Delivery")) {
                 ^
  符号:   方法 isWorker()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:189: 错误: 找不到符号
            if (e.isWorker() && e.getDepartment().getName().equals("Delivery")) {
                                 ^
  符号:   方法 getDepartment()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:190: 错误: 找不到符号
                total += e.getShiftPremium();
                          ^
  符号:   方法 getShiftPremium()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:197: 错误: 不兼容的类型: 从long转换到int可能会有损失
        int[] counts = new int[allEmployees.stream().filter(e -> e.isManager()).count()];
                                                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:199: 错误: 找不到符号
            counts[i] = getDeliveryDepartment().getSubordinateCount();
                                               ^
  符号:   方法 getSubordinateCount()
  位置: 类 Department
33 个错误
=== END COMPILE LOG ===*/
