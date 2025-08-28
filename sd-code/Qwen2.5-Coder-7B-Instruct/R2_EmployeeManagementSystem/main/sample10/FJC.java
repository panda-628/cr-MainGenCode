import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an Employee in the company.
 */
public abstract class Employee {
    private String name;
    private LocalDate dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;

public Employee() {
    }
    public Employee(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents a Worker in the company.
 */
 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;
    private List<LocalDate> holidayPermits;

    public Worker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department, double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker, List<LocalDate> holidayPermits) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        this.holidayPermits = holidayPermits;
    }

    // Getters and Setters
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

    public void setShiftWorker(boolean shiftWorker) {
        isShiftWorker = shiftWorker;
    }

    public List<LocalDate> getHolidayPermits() {
        return holidayPermits;
    }

    public void setHolidayPermits(List<LocalDate> holidayPermits) {
        this.holidayPermits = holidayPermits;
    }

    /**
     * Calculate the salary of a worker. For shift workers, include holiday premiums.
     * @return The total salary of the worker.
     */
    public BigDecimal calculateSalary() {
        BigDecimal baseSalary = BigDecimal.valueOf(weeklyWorkingHours * hourlyRate);
        BigDecimal holidayPremium = BigDecimal.ZERO;
        if (isShiftWorker) {
            holidayPremium = holidayPermits.stream()
                    .filter(date -> date.isSaturday() || date.isSunday())
                    .map(date -> BigDecimal.valueOf(2 * hourlyRate)) // Assuming a premium of 2x hourly rate for holidays
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        return baseSalary.add(holidayPremium).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a SalesPerson in the company.
 */
 class SalesPerson extends Employee {
    private BigDecimal fixedSalary;
    private BigDecimal amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department, BigDecimal fixedSalary, BigDecimal amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
    public BigDecimal getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(BigDecimal fixedSalary) {
        this.fixedSalary = fixedSalary;
    }

    public BigDecimal getAmountOfSales() {
        return amountOfSales;
    }

    public void setAmountOfSales(BigDecimal amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    /**
     * Calculate the salary of a sales person.
     * @return The total salary of the sales person.
     */
    public BigDecimal calculateSalary() {
        return fixedSalary.add(amountOfSales.multiply(BigDecimal.valueOf(commissionPercentage / 100))).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a Manager in the company.
 */
 class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    /**
     * Get the number of direct subordinate employees for a manager.
     * @return The number of direct subordinates.
     */
    public int getNumberOfDirectSubordinates() {
        return subordinates.size();
    }
}

/**
 * Represents a Department in the company.
 */
 class Department {
    private String name;
    private Manager manager;

public Department() {
    }
    public Department(String name, Manager manager) {
        this.name = name;
        this.manager = manager;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }
}

/**
 * Represents the Employee Management System.
 */
 class EmployeeManagementSystem {
    private List<Employee> employees;

    public EmployeeManagementSystem() {
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary of all employees, rounded to two decimal places.
     */
    public BigDecimal calculateTotalSalary() {
        return employees.stream()
                .map(Employee::calculateSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the average working hours per week for all workers in the delivery department.
     * @return The average working hours, rounded to two decimal places. Returns 0 if no workers in the delivery department.
     */
    public double calculateAverageWorkingHoursInDelivery() {
        List<Worker> workersInDelivery = employees.stream()
                .filter(worker -> worker instanceof Worker && worker.getDepartment().getName().equalsIgnoreCase("Delivery"))
                .map(worker -> (Worker) worker)
                .collect(Collectors.toList());

        if (workersInDelivery.isEmpty()) {
            return 0;
        }

        double totalHours = workersInDelivery.stream()
                .mapToDouble(Worker::getWeeklyWorkingHours)
                .sum();

        return totalHours / workersInDelivery.size();
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return The total commission amount, rounded to two decimal places.
     */
    public BigDecimal calculateTotalCommission() {
        return employees.stream()
                .filter(employee -> employee instanceof SalesPerson)
                .map(employee -> (SalesPerson) employee)
                .map(SalesPerson::calculateSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums, rounded to two decimal places. Returns 0 if no shift workers in any department.
     */
    public BigDecimal calculateTotalHolidayPremiums() {
        List<Worker> shiftWorkers = employees.stream()
                .filter(employee -> employee instanceof Worker && ((Worker) employee).isShiftWorker())
                .map(employee -> (Worker) employee)
                .collect(Collectors.toList());

        if (shiftWorkers.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal totalPremiums = shiftWorkers.stream()
                .map(worker -> worker.getHolidayPermits().stream()
                        .filter(date -> date.isSaturday() || date.isSunday())
                        .map(date -> BigDecimal.valueOf(2 * worker.getHourlyRate())) // Assuming a premium of 2x hourly rate for holidays
                        .reduce(BigDecimal.ZERO, BigDecimal::add))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalPremiums.setScale(2, RoundingMode.HALF_UP);
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:07:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample10\src\FJC.java:10: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample10\src\FJC.java:116: 错误: 找不到符号
                    .filter(date -> date.isSaturday() || date.isSunday())
                                        ^
  符号:   方法 isSaturday()
  位置: 类型为LocalDate的变量 date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample10\src\FJC.java:116: 错误: 找不到符号
                    .filter(date -> date.isSaturday() || date.isSunday())
                                                             ^
  符号:   方法 isSunday()
  位置: 类型为LocalDate的变量 date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample10\src\FJC.java:274: 错误: 方法引用无效
                .map(Employee::calculateSalary)
                     ^
  找不到符号
    符号:   方法 calculateSalary()
    位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample10\src\FJC.java:329: 错误: 找不到符号
                        .filter(date -> date.isSaturday() || date.isSunday())
                                            ^
  符号:   方法 isSaturday()
  位置: 类型为LocalDate的变量 date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample10\src\FJC.java:329: 错误: 找不到符号
                        .filter(date -> date.isSaturday() || date.isSunday())
                                                                 ^
  符号:   方法 isSunday()
  位置: 类型为LocalDate的变量 date
6 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
