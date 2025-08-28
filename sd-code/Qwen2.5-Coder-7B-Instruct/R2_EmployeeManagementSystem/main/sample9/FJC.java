import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
 * Represents an employee with common attributes.
 */
 class Employee {
    private String name;
    private Date dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;

    // Getters and Setters
public Employee() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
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
 * Represents a worker with attributes for weekly working hours and hourly rates.
 */
 class Worker extends Employee {
    private int weeklyWorkingHours;
    private double hourlyRates;

    // Getters and Setters
public Worker() {
    }
    public int getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(int weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public double getHourlyRates() {
        return hourlyRates;
    }

    public void setHourlyRates(double hourlyRates) {
        this.hourlyRates = hourlyRates;
    }

    /**
     * Calculate the salary for a worker.
     * @return The calculated salary.
     */
    public BigDecimal calculateSalary() {
        return new BigDecimal(weeklyWorkingHours * hourlyRates).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a shift worker with additional attributes for holiday premiums.
 */
 class ShiftWorker extends Worker {
    private double holidayPremiums;

    // Getters and Setters
public ShiftWorker() {
    }
    public double getHolidayPremiums() {
        return holidayPremiums;
    }

    public void setHolidayPremiums(double holidayPremiums) {
        this.holidayPremiums = holidayPremiums;
    }

    /**
     * Calculate the salary for a shift worker.
     * @return The calculated salary.
     */
    @Override
    public BigDecimal calculateSalary() {
        return super.calculateSalary().add(new BigDecimal(holidayPremiums)).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a sales person with attributes for fixed salary, amount of sales, and commission percentage.
 */
 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and Setters
public SalesPerson() {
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

    /**
     * Calculate the salary for a sales person.
     * @return The calculated salary.
     */
    public BigDecimal calculateSalary() {
        return new BigDecimal(fixedSalary + amountOfSales * commissionPercentage).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a manager with attributes for position and subordinates.
 */
 class Manager extends Employee {
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    // Getters and Setters
public Manager() {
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

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    /**
     * Add a subordinate to the manager.
     * @param employee The employee to add as a subordinate.
     */
    public void addSubordinate(Employee employee) {
        employee.setDepartment(this.getDepartment());
        this.subordinates.add(employee);
    }

    /**
     * Remove a subordinate from the manager.
     * @param employee The employee to remove as a subordinate.
     */
    public void removeSubordinate(Employee employee) {
        this.subordinates.remove(employee);
        employee.setDepartment(null);
    }
}

/**
 * Represents a department controlled by a manager.
 */
 class Department {
    private Manager manager;

    // Getters and Setters
public Department() {
    }
    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }
}

/**
 * Represents the company with methods to calculate various totals and averages.
 */
 class Company {
    private List<Employee> employees = new ArrayList<>();

    /**
     * Add an employee to the company.
     * @param employee The employee to add.
     */
public Company() {
    }
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Remove an employee from the company.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary.
     */
    public BigDecimal calculateTotalSalary() {
        return employees.stream()
                .map(Employee::calculateSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Find the average working hours per week for all workers in the delivery department.
     * @return The average working hours.
     */
    public BigDecimal calculateAverageWorkingHoursInDelivery() {
        List<Employee> deliveryEmployees = employees.stream()
                .filter(e -> e instanceof Worker && e.getDepartment().getManager() != null && e.getDepartment().getManager().getPosition().equals("Delivery Manager"))
                .collect(Collectors.toList());

        if (deliveryEmployees.isEmpty()) {
            return BigDecimal.ZERO;
        }

        int totalHours = deliveryEmployees.stream()
                .mapToInt(e -> ((Worker) e).getWeeklyWorkingHours())
                .sum();

        return new BigDecimal(totalHours).divide(new BigDecimal(deliveryEmployees.size()), 2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return The total commission.
     */
    public BigDecimal calculateTotalCommission() {
        return employees.stream()
                .filter(e -> e instanceof SalesPerson)
                .mapToDouble(e -> ((SalesPerson) e).calculateSalary().doubleValue())
                .sum()
                .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums.
     */
    public BigDecimal calculateTotalHolidayPremiums() {
        List<Employee> shiftWorkers = employees.stream()
                .filter(e -> e instanceof ShiftWorker && e.getDepartment().getManager() != null && e.getDepartment().getManager().getPosition().equals("Delivery Manager"))
                .collect(Collectors.toList());

        if (shiftWorkers.isEmpty()) {
            return BigDecimal.ZERO;
        }

        double totalPremiums = shiftWorkers.stream()
                .mapToDouble(e -> ((ShiftWorker) e).getHolidayPremiums())
                .sum();

        return new BigDecimal(totalPremiums).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A map with manager positions and their subordinate counts.
     */
    public Map<String, Integer> getSubordinateCountsPerManager() {
        Map<String, Integer> subordinateCounts = new HashMap<>();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                subordinateCounts.put(manager.getPosition(), manager.getSubordinates().size());
            }
        }
        return subordinateCounts;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:07:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample9\src\FJC.java:235: 错误: 方法引用无效
                .map(Employee::calculateSalary)
                     ^
  找不到符号
    符号:   方法 calculateSalary()
    位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample9\src\FJC.java:247: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample9\src\FJC.java:269: 错误: 无法取消引用double
                .setScale(2, RoundingMode.HALF_UP);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample9\src\FJC.java:279: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
4 个错误
=== END COMPILE LOG ===*/
