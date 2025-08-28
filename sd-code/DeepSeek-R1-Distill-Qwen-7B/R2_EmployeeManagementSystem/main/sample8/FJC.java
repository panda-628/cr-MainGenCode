import java.util.ArrayList;
import java.util.List;

 class Employee {
    private String name;
    private String department;
    private Date dob;
    private String socialInsuranceNumber;

public Employee() {
    }
    public Employee(String name, String department, Date dob, String socialInsuranceNumber) {
        this.name = name;
        this.department = department;
        this.dob = dob;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getDob() { return dob; }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
}

 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;
    private double premiumHours;

    public Worker(String name, String department, Date dob, String socialInsuranceNumber, double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker, double premiumHours) {
        super(name, department, dob, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        this.premiumHours = premiumHours;
    }

    public boolean isShiftWorker() { return isShiftWorker; }
    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public double getHourlyRate() { return hourlyRate; }
    public double getPremiumHours() { return premiumHours; }
}

 class Salesperson extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

public Salesperson() {
    }
    public Salesperson(String name, String department, Date dob, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
        super(name, department, dob, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    public double getSalary() { return salary; }
    public double getAmountOfSales() { return amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
}

 class Manager extends Employee {
    private Department controllingDepartment;

public Manager() {
    }
    public Manager(String name, String department, Date dob, String socialInsuranceNumber, Department controllingDepartment) {
        super(name, department, dob, socialInsuranceNumber);
        this.controlingDepartment = controllingDepartment;
    }

    public Department getControllingDepartment() { return controllingDepartment; }
}

 class Department {
    private Manager controllingManager;

public Department() {
    }
    public Department(String name, Manager controllingManager) {
        this.name = name;
        this.controlingManager = controllingManager;
    }

    public String getName() { return name; }
    public Manager getControllerManager() { return controllingManager; }
}

 class EmployeeManager {
    private List<Employee> employees = new ArrayList<>();

public EmployeeManager() {
    }
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public double totalSalary() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof Worker) {
                Worker worker = (Worker) e;
                total += worker.getWeeklyWorkingHours() * worker.getHourlyRate() + worker.getPremiumHours() * worker.getHourlyRate();
            } else if (e instanceof Salesperson) {
                Salesperson salesperson = (Salesperson) e;
                total += salesperson.getSalary() + salesperson.getAmountOfSales() * salesperson.getCommissionPercentage();
            } else if (e instanceof Manager) {
                total += e.getSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double averageWorkingHoursInDelivery() {
        List<Employee> deliveryWorkers = new ArrayList<>();
        for (Employee e : employees) {
            if (e instanceof Worker && ((Employee) e).department.equals("Delivery")) {
                deliveryWorkers.add((Worker) e);
            }
        }
        if (deliveryWorkers.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Worker w : deliveryWorkers) {
            sum += w.getWeeklyWorkingHours();
        }
        return sum / deliveryWorkers.size();
    }

    public double totalCommission() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof Salesperson) {
                Salesperson s = (Salesperson) e;
                total += s.getAmountOfSales() * s.getCommissionPercentage();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double totalHolidayPremium() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof Worker) {
                Worker worker = (Worker) e;
                total += worker.getPremiumHours() * worker.getHourlyRate();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public int numberOfDirectSubordinates(Manager manager) {
        return manager.getSubordinates().size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:04:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:7: 错误: 找不到符号
    private Date dob;
            ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:10: 错误: 找不到符号
    public Employee(String name, String department, Date dob, String socialInsuranceNumber) {
                                                    ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:29: 错误: 找不到符号
    public Worker(String name, String department, Date dob, String socialInsuranceNumber, double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker, double premiumHours) {
                                                  ^
  符号:   类 Date
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:48: 错误: 找不到符号
    public Salesperson(String name, String department, Date dob, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
                                                       ^
  符号:   类 Date
  位置: 类 Salesperson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:63: 错误: 找不到符号
    public Manager(String name, String department, Date dob, String socialInsuranceNumber, Department controllingDepartment) {
                                                   ^
  符号:   类 Date
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:65: 错误: 找不到符号
        this.controlingDepartment = controllingDepartment;
            ^
  符号: 变量 controlingDepartment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:75: 错误: 找不到符号
        this.name = name;
            ^
  符号: 变量 name
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:76: 错误: 找不到符号
        this.controlingManager = controllingManager;
            ^
  符号: 变量 controlingManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:79: 错误: 找不到符号
    public String getName() { return name; }
                                     ^
  符号:   变量 name
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:100: 错误: 找不到符号
                total += e.getSalary();
                          ^
  符号:   方法 getSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:109: 错误: department 在 Employee 中是 private 访问控制
            if (e instanceof Worker && ((Employee) e).department.equals("Delivery")) {
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:117: 错误: 不兼容的类型: Employee无法转换为Worker
        for (Worker w : deliveryWorkers) {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample8\src\FJC.java:146: 错误: 找不到符号
        return manager.getSubordinates().size();
                      ^
  符号:   方法 getSubordinates()
  位置: 类型为Manager的变量 manager
13 个错误
=== END COMPILE LOG ===*/
