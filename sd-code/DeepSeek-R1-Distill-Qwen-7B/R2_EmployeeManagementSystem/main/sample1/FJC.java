import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all employee types.
 */
public abstract class Employee {
    private String name;
    private String department;
    private String position; // Only for Managers

public Employee() {
    }
    public Employee(String name, String department, String position) {
        this.name = name;
        this.department = department;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}

/**
 * Represents a Worker in the company.
 */
 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;
    private String department;

    public Worker(String name, String department, double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
        super(name, department, null);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        this.department = department;
    }

    public double getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(double weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public boolean isShiftWorker() {
        return isShiftWorker;
    }

    public void setIsShiftWorker(boolean isShiftWorker) {
        this.isShiftWorker = isShiftWorker;
    }

    public double getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double calculateSalary() {
        double premium = 0;
        if (isShiftWorker && department.equals("delivery")) {
            // Assuming a fixed holiday premium rate
            premium = 100; // Example premium calculation
        }
        return weeklyWorkingHours * hourlyRate + premium;
    }

    @Override
    public String toString() {
        return String.format("Worker - Name: %s, Department: %s, Hours: %.2f, Rate: %.2f, Premium: %.2f", 
                name, department, weeklyWorkingHours, hourlyRate, premium);
    }
}

/**
 * Represents a Salesperson in the company.
 */
 class Salesperson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public Salesperson() {
    }
    public Salesperson(String name, String department, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, department, null);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
    }

    public double getAmountOfSales() {
        return amountOfSales;
    }

    public void setAmountOfSales(double amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    public double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage);
    }

    @Override
    public String toString() {
        return String.format("Salesperson - Name: %s, Department: %s, Salary: %.2f, Sales: %.2f, Commission: %.2f", 
                name, department, fixedSalary, amountOfSales, commissionPercentage * amountOfSales);
    }
}

/**
 * Represents a Manager in the company.
 */
 class Manager extends Employee {
    private List<Employee> subordinates;

public Manager() {
    }
    public Manager(String name, String department, String position) {
        super(name, department, position);
    }

    public void addSubordinate(Employee subordinate) {
        if (!subordinates.contains(subordinate)) {
            subordinates.add(subordinate);
        }
        // Ensure the subordinate's manager is set
        subordinate.setPosition(position);
    }

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void calculateSalary() {
        double salary = super.getHourlyRate(); // Assuming position is manager
        return salary;
    }

    public int countSubordinates() {
        return subordinates.size();
    }

    @Override
    public String toString() {
        return String.format("Manager - Name: %s, Department: %s, Position: %s, Subordinates: %d", 
                name, department, position, subordinates.size());
    }
}

/**
 * Computes total salary for all employees.
 */
 class EmployeeManager {
public EmployeeManager() {
    }
    public static double totalSalary() {
        double total = 0;

        // Calculate workers' salary
        for (Employee employee : getWorkers()) {
            if (employee.getPosition() == null && !employee.isSubordinate()) {
                total += calculateWorkerSalary(employee);
            }
        }

        // Calculate salespeople's salary
        for (Employee employee : getSalespeople()) {
            total += calculateSalespersonSalary(employee);
        }

        // Calculate managers' salary
        for (Employee employee : getManagers()) {
            total += calculateManagerSalary(employee);
        }

        return Math.round(total * 100.0) / 100.0;
    }

    private static double calculateWorkerSalary(Employee employee) {
        return employee.getWeeklyWorkingHours() * employee.getHourlyRate() + 
               (employee.isShiftWorker() && employee.getDepartment().equals("delivery")) ? 100 : 0;
    }

    private static double calculateSalespersonSalary(Employee employee) {
        return employee.getFixedSalary() + 
               (employee.getAmountOfSales() * employee.getCommissionPercentage());
    }

    private static double calculateManagerSalary(Employee employee) {
        return employee.getHourlyRate();
    }

    public static double averageWorkingHoursOfWorkersInDelivery() {
        List<Employee> deliveryWorkers = new ArrayList<>();
        for (Employee employee : getWorkers()) {
            if (employee.getDepartment().equals("delivery")) {
                deliveryWorkers.add(employee);
            }
        }
        if (deliveryWorkers.isEmpty()) {
            return 0;
        }
        double totalHours = 0;
        for (Employee employee : deliveryWorkers) {
            totalHours += employee.getWeeklyWorkingHours();
        }
        return Math.round(totalHours * 100.0) / 100.0 / deliveryWorkers.size();
    }

    public static double totalCommission() {
        double total = 0;
        for (Employee employee : getSalespeople()) {
            total += employee.getAmountOfSales() * employee.getCommissionPercentage();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public static double totalHolidayPremiums() {
        double total = 0;
        for (Employee employee : getWorkers()) {
            if (employee.isShiftWorker() && employee.getDepartment().equals("delivery")) {
                total += 100;
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public static int countSubordinates() {
        for (Manager manager : getManagers()) {
            return manager.getSubordinates().size();
        }
        return 0;
    }
}

 interface JavadocComment {
    public static void main(String[] args) {
        // Example usage
        // Create employees and add them to respective categories
        // Calculate total salary
        // Calculate average working hours in delivery
        // Calculate total commission
        // Calculate total holiday premium
        // Get number of subordinates
    }
}

// Example implementation of Javadoc comments
/*=== COMPILE LOG ===
2025-06-29 18:03:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:7: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:84: 错误: Worker中的getDepartment()无法覆盖Employee中的getDepartment()
public Employee() {
    }
    public double getDepartment() {
                  ^
  返回类型double与String不兼容
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:85: 错误: 不兼容的类型: String无法转换为double
        return department;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:104: 错误: name 在 Employee 中是 private 访问控制
                name, department, weeklyWorkingHours, hourlyRate, premium);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:104: 错误: 找不到符号
                name, department, weeklyWorkingHours, hourlyRate, premium);
                                                                  ^
  符号:   变量 premium
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:154: 错误: name 在 Employee 中是 private 访问控制
                name, department, fixedSalary, amountOfSales, commissionPercentage * amountOfSales);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:154: 错误: department 在 Employee 中是 private 访问控制
                name, department, fixedSalary, amountOfSales, commissionPercentage * amountOfSales);
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:173: 错误: position 在 Employee 中是 private 访问控制
        subordinate.setPosition(position);
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:185: 错误: 找不到符号
        double salary = super.getHourlyRate(); // Assuming position is manager
                             ^
  符号: 方法 getHourlyRate()
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:186: 错误: 不兼容的类型: 意外的返回值
        return salary;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:196: 错误: name 在 Employee 中是 private 访问控制
                name, department, position, subordinates.size());
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:196: 错误: department 在 Employee 中是 private 访问控制
                name, department, position, subordinates.size());
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:196: 错误: position 在 Employee 中是 private 访问控制
                name, department, position, subordinates.size());
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:208: 错误: 找不到符号
        for (Employee employee : getWorkers()) {
                                 ^
  符号:   方法 getWorkers()
  位置: 类 EmployeeManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:209: 错误: 找不到符号
            if (employee.getPosition() == null && !employee.isSubordinate()) {
                                                           ^
  符号:   方法 isSubordinate()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:215: 错误: 找不到符号
        for (Employee employee : getSalespeople()) {
                                 ^
  符号:   方法 getSalespeople()
  位置: 类 EmployeeManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:220: 错误: 找不到符号
        for (Employee employee : getManagers()) {
                                 ^
  符号:   方法 getManagers()
  位置: 类 EmployeeManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:228: 错误: 找不到符号
        return employee.getWeeklyWorkingHours() * employee.getHourlyRate() + 
                       ^
  符号:   方法 getWeeklyWorkingHours()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:228: 错误: 找不到符号
        return employee.getWeeklyWorkingHours() * employee.getHourlyRate() + 
                                                          ^
  符号:   方法 getHourlyRate()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:229: 错误: 找不到符号
               (employee.isShiftWorker() && employee.getDepartment().equals("delivery")) ? 100 : 0;
                        ^
  符号:   方法 isShiftWorker()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:233: 错误: 找不到符号
        return employee.getFixedSalary() + 
                       ^
  符号:   方法 getFixedSalary()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:234: 错误: 找不到符号
               (employee.getAmountOfSales() * employee.getCommissionPercentage());
                        ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:234: 错误: 找不到符号
               (employee.getAmountOfSales() * employee.getCommissionPercentage());
                                                      ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:238: 错误: 找不到符号
        return employee.getHourlyRate();
                       ^
  符号:   方法 getHourlyRate()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:243: 错误: 找不到符号
        for (Employee employee : getWorkers()) {
                                 ^
  符号:   方法 getWorkers()
  位置: 类 EmployeeManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:253: 错误: 找不到符号
            totalHours += employee.getWeeklyWorkingHours();
                                  ^
  符号:   方法 getWeeklyWorkingHours()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:260: 错误: 找不到符号
        for (Employee employee : getSalespeople()) {
                                 ^
  符号:   方法 getSalespeople()
  位置: 类 EmployeeManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:261: 错误: 找不到符号
            total += employee.getAmountOfSales() * employee.getCommissionPercentage();
                             ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:261: 错误: 找不到符号
            total += employee.getAmountOfSales() * employee.getCommissionPercentage();
                                                           ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:268: 错误: 找不到符号
        for (Employee employee : getWorkers()) {
                                 ^
  符号:   方法 getWorkers()
  位置: 类 EmployeeManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:269: 错误: 找不到符号
            if (employee.isShiftWorker() && employee.getDepartment().equals("delivery")) {
                        ^
  符号:   方法 isShiftWorker()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:277: 错误: 找不到符号
        for (Manager manager : getManagers()) {
                               ^
  符号:   方法 getManagers()
  位置: 类 EmployeeManager
32 个错误
=== END COMPILE LOG ===*/
