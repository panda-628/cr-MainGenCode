import java.util.ArrayList;
import java.util.List;

 class Employee {
    private String name;
    private Date dob;
    private String sisn;
    private String department;
    private boolean isShiftWorker;

public Employee() {
    }
    public Employee(String name, Date dob, String sisn, String department, boolean isShiftWorker) {
        this.name = name;
        this.dob = dob;
        this.sisn = sisn;
        this.department = department;
        this.isShiftWorker = isShiftWorker;
    }

    public void setName(String name) { this.name = name; }
    public String getName() { return name; }

    public void setDob(Date dob) { this.dob = dob; }
    public Date getDob() { return dob; }

    public void setSisn(String sisn) { this.sisn = sisn; }
    public String getSisn() { return sisn; }

    public void setDepartment(String department) { this.department = department; }
    public String getDepartment() { return department; }

    public boolean isShiftWorker() { return isShiftWorker; }
    public void setIsShiftWorker(boolean isShiftWorker) { this.isShiftWorker = isShiftWorker; }
}

 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;

public Worker() {
    }
    public Worker(String name, Date dob, String sisn, String department, double weeklyWorkingHours, double hourlyRate) {
        super(name, dob, sisn, department, true);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
    }

    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public void setWeeklyWorkingHours(double weeklyWorkingHours) { this.weeklyWorkingHours = weeklyWorkingHours; }
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
}

 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, Date dob, String sisn, String department, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dob, sisn, department, false);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }
    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }
}

 class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

public Manager() {
    }
    public Manager(String name, Date dob, String sisn, String department, String position, List<Employee> subordinates) {
        super(name, dob, sisn, department, false);
        this.position = position;
        this.subordinates = subordinates;
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public int getSubordinateCount() { return subordinates.size(); }
}

 class Department {
    private Employee manager;
    private List<Employee> employees;

public Department() {
    }
    public Department(Employee manager, List<Employee> employees) {
        this.manager = manager;
        this.employees = employees;
    }

    public void addEmployee(Employee employee) { this.employees.add(employee); }
    public List<Employee> getEmployees() { return employees; }
    public boolean isManager(String managerName) {
        for (Employee emp : getEmployees()) {
            if (emp.getName().equals(managerName)) {
                return true;
            }
        }
        return false;
    }
}

 class Company {
    private List<Employee> employees;

public Company() {
    }
    public Company(List<Employee> employees) {
        this.employees = employees;
    }

    public double totalSalary() {
        double total = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                total += calculateWorkerSalary((Worker) employee);
            } else if (employee instanceof SalesPerson) {
                total += calculateSalespersonSalary((SalesPerson) employee);
            } else if (employee instanceof Manager) {
                total += calculateManagerSalary((Manager) employee);
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    private double calculateWorkerSalary(Employee employee) {
        return employee.getHourlyRate() * employee.getWeeklyWorkingHours() + 
               (employee.isShiftWorker() ? 0.15 : 0);
    }

    private double calculateSalespersonSalary(Employee employee) {
        return employee.getFixedSalary() + 
               (employee.getAmountOfSales() * employee.getCommissionPercentage());
    }

    private double calculateManagerSalary(Employee employee) {
        return employee.getFixedSalary();
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:04:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:6: 错误: 找不到符号
    private Date dob;
            ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:11: 错误: 找不到符号
    public Employee(String name, Date dob, String sisn, String department, boolean isShiftWorker) {
                                 ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:22: 错误: 找不到符号
    public void setDob(Date dob) { this.dob = dob; }
                       ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:23: 错误: 找不到符号
    public Date getDob() { return dob; }
           ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:39: 错误: 找不到符号
    public Worker(String name, Date dob, String sisn, String department, double weeklyWorkingHours, double hourlyRate) {
                               ^
  符号:   类 Date
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:56: 错误: 找不到符号
    public SalesPerson(String name, Date dob, String sisn, String department, double fixedSalary, double amountOfSales, double commissionPercentage) {
                                    ^
  符号:   类 Date
  位置: 类 SalesPerson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:75: 错误: 找不到符号
    public Manager(String name, Date dob, String sisn, String department, String position, List<Employee> subordinates) {
                                ^
  符号:   类 Date
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:129: 错误: 找不到符号
        return employee.getHourlyRate() * employee.getWeeklyWorkingHours() + 
                       ^
  符号:   方法 getHourlyRate()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:129: 错误: 找不到符号
        return employee.getHourlyRate() * employee.getWeeklyWorkingHours() + 
                                                  ^
  符号:   方法 getWeeklyWorkingHours()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:134: 错误: 找不到符号
        return employee.getFixedSalary() + 
                       ^
  符号:   方法 getFixedSalary()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:135: 错误: 找不到符号
               (employee.getAmountOfSales() * employee.getCommissionPercentage());
                        ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:135: 错误: 找不到符号
               (employee.getAmountOfSales() * employee.getCommissionPercentage());
                                                      ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:139: 错误: 找不到符号
        return employee.getFixedSalary();
                       ^
  符号:   方法 getFixedSalary()
  位置: 类型为Employee的变量 employee
13 个错误
=== END COMPILE LOG ===*/
