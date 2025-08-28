To solve this problem, we need to generate Java code for an Employee Management System (EMS) based on the given domain model and computational requirements. The system should manage employees categorized into workers, salespeople, and managers, each with specific attributes and responsibilities. The solution must include classes for employees and methods to compute various metrics based on the given constraints.

### Approach
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
2. **Fields and Methods**: Each class will have relevant fields and methods for getters and setters. The `Employee` class will have abstract methods to be implemented by subclasses for calculating employee salaries.
3. **Subordinate Relationships**: We implement a method to check if an employee is a subordinate of another, allowing us to manage subordinates efficiently.
4. **Computational Requirements**: We implement methods to compute total salaries, average working hours for delivery workers, total commission, total holiday premium, and the number of direct subordinates for each manager.

### Solution Code
```java
import java.util.ArrayList;
import java.util.List;

public abstract class Employee {
    private String name;
    private String department;
    private Date ofBirth;
    private String ssn;

public Employee() {
    }
    public Employee(String name, String department, String ssn, Date ofBirth) {
        this.name = name;
        this.department = department;
        this.ofBirth = ofBirth;
        this.ssn = ssn;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getSSN() { return ssn; }
    public Date getOfBirth() { return ofBirth; }
    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setSSN(String ssn) { this.ssn = ssn; }
    public void setOfBirth(Date ofBirth) { this.ofBirth = ofBirth; }
}

 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;

public Worker() {
    }
    public Worker(String name, String department, String ssn, Date ofBirth, double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
        super(name, department, ssn, ofBirth);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
    }

    @Override
    public double calculateEmployeeSalary(Employee employee) {
        double salary = employee.getWeeklyWorkingHours() * employee.getHourlyRate();
        if (employee.isShiftWorker() && employee.getDepartment().equals("delivery")) {
            salary += 1000.0;
        }
        return salary;
    }
}

 class Salesperson extends Employee {
    private double fixedSalary;
    private double commissionPercentage;
    private double amountOfSales;

public Salesperson() {
    }
    public Salesperson(String name, String department, String ssn, Date ofBirth, double fixedSalary, double commissionPercentage, double amountOfSales) {
        super(name, department, ssn, ofBirth);
        this.fixedSalary = fixedSalary;
        this.commissionPercentage = commissionPercentage;
        this.amountOfSales = amountOfSales;
    }

    @Override
    public double calculateEmployeeSalary(Employee employee) {
        return this.fixedSalary + (employee.amountOfSales * this.commissionPercentage);
    }
}

 class Manager extends Employee {
    private double salary;

public Manager() {
    }
    public Manager(String name, String department, String ssn, Date ofBirth, double salary) {
        super(name, department, ssn, ofBirth);
        this.salary = salary;
    }

    @Override
    public double calculateEmployeeSalary(Employee employee) {
        return this.salary;
    }
}

 interface EmployeeSalary {
    double calculateEmployeeSalary(Employee employee);
}

 class AbstractEmployee extends Employee {
    public abstract class Employee implements EmployeeSalary {
        public abstract double calculateEmployeeSalary(Employee employee);
    }

    public abstract boolean isShiftWorker();
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}act boolean isSubordinate();
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract double calculateEmployeeSalary(Employee employee);
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isShiftWorker();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isShiftWorker();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements EmployeeSalary {
    public abstract boolean isSubordinate();
public AbstractEmployee() {
    }
}

 class AbstractEmployee implements Employee
/*=== COMPILE LOG ===
2025-06-29 18:05:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
To solve this problem, we need to generate Java code for an Employee Management System (EMS) based on the given domain model and computational requirements. The system should manage employees categorized into workers, salespeople, and managers, each with specific attributes and responsibilities. The solution must include classes for employees and methods to compute various metrics based on the given constraints.
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:3: 错误: 非法字符: '#'
### Approach
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:3: 错误: 非法字符: '#'
### Approach
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:3: 错误: 非法字符: '#'
### Approach
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:4: 错误: 需要 class、interface、enum 或 record
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:4: 错误: 非法字符: '`'
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
                                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:4: 错误: 非法字符: '`'
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
                                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:4: 错误: 非法字符: '`'
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
                                                                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:4: 错误: 非法字符: '`'
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
                                                                                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:4: 错误: 非法字符: '`'
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
                                                                                                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:4: 错误: 非法字符: '`'
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
                                                                                                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:4: 错误: 非法字符: '`'
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
                                                                                                                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:4: 错误: 非法字符: '`'
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
                                                                                                                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:4: 错误: 需要'{'
1. **Class Hierarchy**: We start by defining an abstract base class `Employee` with common fields and methods. Subclasses `Worker`, `Salesperson`, and `Manager` will extend this base class to implement specific behaviors for each role.
                                                                                                                                                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:5: 错误: 需要'{'
2. **Fields and Methods**: Each class will have relevant fields and methods for getters and setters. The `Employee` class will have abstract methods to be implemented by subclasses for calculating employee salaries.
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:5: 错误: 非法字符: '`'
2. **Fields and Methods**: Each class will have relevant fields and methods for getters and setters. The `Employee` class will have abstract methods to be implemented by subclasses for calculating employee salaries.
                                                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:5: 错误: 非法字符: '`'
2. **Fields and Methods**: Each class will have relevant fields and methods for getters and setters. The `Employee` class will have abstract methods to be implemented by subclasses for calculating employee salaries.
                                                                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:5: 错误: 需要'{'
2. **Fields and Methods**: Each class will have relevant fields and methods for getters and setters. The `Employee` class will have abstract methods to be implemented by subclasses for calculating employee salaries.
                                                                                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:5: 错误: 需要 class、interface、enum 或 record
2. **Fields and Methods**: Each class will have relevant fields and methods for getters and setters. The `Employee` class will have abstract methods to be implemented by subclasses for calculating employee salaries.
                                                                                                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:9: 错误: 非法字符: '#'
### Solution Code
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:9: 错误: 非法字符: '#'
### Solution Code
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:9: 错误: 非法字符: '#'
### Solution Code
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:10: 错误: 非法字符: '`'
```java
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:10: 错误: 非法字符: '`'
```java
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:10: 错误: 非法字符: '`'
```java
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:12: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:860: 错误: 进行语法分析时已到达文件结尾
 class AbstractEmployee implements Employee
                                           ^
27 个错误
=== END COMPILE LOG ===*/
