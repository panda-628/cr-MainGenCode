import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an employee in the company.
 */
abstract class Employee {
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

    public abstract BigDecimal getSalary();
}

/**
 * Represents a worker in the company.
 */
abstract class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;
    private BigDecimal holidayPremiums;

    public Worker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker, BigDecimal holidayPremiums) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        this.holidayPremiums = holidayPremiums;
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

    public void setShiftWorker(boolean shiftWorker) {
        isShiftWorker = shiftWorker;
    }

    @Override
    public BigDecimal getSalary() {
        BigDecimal baseSalary = BigDecimal.valueOf(weeklyWorkingHours * hourlyRate);
        if (isShiftWorker) {
            baseSalary = baseSalary.add(holidayPremiums);
        }
        return baseSalary.setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a salesperson in the company.
 */
class SalesPerson extends Employee {
    private BigDecimal fixedSalary;
    private BigDecimal amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                       BigDecimal fixedSalary, BigDecimal amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

public SalesPerson() {
    }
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

    @Override
    public BigDecimal getSalary() {
        BigDecimal commission = amountOfSales.multiply(BigDecimal.valueOf(commissionPercentage / 100));
        return fixedSalary.add(commission).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a manager in the company.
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void addSubordinate(Employee subordinate) {
        if (!subordinates.contains(subordinate)) {
            subordinates.add(subordinate);
        }
    }

    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }

    @Override
    public BigDecimal getSalary() {
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a department in the company.
 */
class Department {
    private String name;
    private Manager manager;
    private List<Employee> employees;

public Department() {
        this.employees = new ArrayList<>();
    }
    public Department(String name, Manager manager) {
        this.name = name;
        this.manager = manager;
        this.employees = new ArrayList<>();
    }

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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            if (employee instanceof Manager) {
                ((Manager) employee).setDepartment(this);
            }
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (employee instanceof Manager) {
            ((Manager) employee).setDepartment(null);
        }
    }
}

/**
 * Represents the company.
 */
class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
        }
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(department);
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setDepartment(null);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public BigDecimal getTotalSalary() {
        return employees.stream()
                .map(Employee::getSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return The average working hours rounded to two decimal places, or 0 if there are no workers.
     */
    public double getAverageWorkingHoursPerWeekForDelivery() {
        List<Worker> deliveryWorkers = employees.stream()
                .filter(e -> e instanceof Worker && e.getDepartment() != null && e.getDepartment().getName().equals("Delivery"))
                .map(e -> (Worker) e)
                .collect(Collectors.toList());

        if (deliveryWorkers.isEmpty()) {
            return 0;
        }

        double totalWorkingHours = deliveryWorkers.stream()
                .mapToDouble(Worker::getWeeklyWorkingHours)
                .sum();

        return BigDecimal.valueOf(totalWorkingHours / deliveryWorkers.size())
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return The total commission amount rounded to two decimal places.
     */
    public BigDecimal getTotalCommissionAmount() {
        return employees.stream()
                .filter(e -> e instanceof SalesPerson)
                .map(e -> (SalesPerson) e)
                .map(SalesPerson::getSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums rounded to two decimal places, or 0 if there are no shift workers.
     */
    public BigDecimal getTotalHolidayPremiumsPaid() {
        List<Worker> shiftWorkers = employees.stream()
                .filter(e -> e instanceof Worker && ((Worker) e).isShiftWorker() && e.getDepartment() != null)
                .map(e -> (Worker) e)
                .collect(Collectors.toList());

        if (shiftWorkers.isEmpty()) {
            return BigDecimal.ZERO;
        }

        return shiftWorkers.stream()
                .map(Worker::getHolidayPremiums)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A map where the key is the manager and the value is the number of direct subordinates.
     */
    public Map<Manager, Integer> getDirectSubordinateCountForManager() {
        Map<Manager, Integer> subordinateCountMap = new HashMap<>();

        for (Manager manager : employees.stream()
                .filter(e -> e instanceof Manager)
                .map(e -> (Manager) e)
                .collect(Collectors.toList())) {
            subordinateCountMap.put(manager, manager.getSubordinates().size());
        }

        return subordinateCountMap;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:07:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample6\src\FJC.java:278: 错误: 找不到符号
            employee.setDepartment(department);
                                   ^
  符号:   变量 department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample6\src\FJC.java:349: 错误: 方法引用无效
                .map(Worker::getHolidayPremiums)
                     ^
  找不到符号
    符号:   方法 getHolidayPremiums()
    位置: 类 Worker
2 个错误
=== END COMPILE LOG ===*/
