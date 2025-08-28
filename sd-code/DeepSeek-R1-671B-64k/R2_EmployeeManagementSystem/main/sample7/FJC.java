import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 enum Department {
    PRODUCTION, CONTROL, DELIVERY
}

/**
 * Abstract base class for all employee types in the company.
 * Contains common employee information and bidirectional manager relationship.
 */
public abstract class Employee {
    private Department department;
    private String name;
    private LocalDate dateOfBirth;
    private String socialInsuranceNumber;
    private Manager manager;

public Employee() {
    }
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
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

    public Manager getManager() {
        return manager;
    }

    /**
     * Sets the manager for this employee and maintains bidirectional relationship.
     * @param manager The new manager for this employee
     */
    public void setManager(Manager manager) {
        if (this.manager == manager) {
            return;
        }
        Manager oldManager = this.manager;
        this.manager = null;
        if (oldManager != null) {
            oldManager.removeSubordinate(this);
        }
        this.manager = manager;
        if (manager != null) {
            manager.addSubordinate(this);
        }
    }

    /**
     * Calculates the salary for this employee.
     * @return The calculated salary
     */
    public abstract double calculateSalary();
}

/**
 * Represents a worker employee with hourly compensation.
 */
 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;

public Worker() {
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

    @Override
    public double calculateSalary() {
        return weeklyWorkingHours * hourlyRate;
    }
}

/**
 * Represents a shift worker with holiday premium compensation.
 */
 class ShiftWorker extends Worker {
    private double holidayHoursWorked;
    private double holidayPremiumRate;

    public ShiftWorker() {
        // Default holiday premium rate (could be configured externally)
        holidayPremiumRate = 1.5; // 1.5x hourly rate
    }

    @Override
    public void setDepartment(Department department) {
        if (department != Department.DELIVERY) {
            throw new IllegalArgumentException("Shift workers can only work in the delivery department");
        }
        super.setDepartment(department);
    }

    public double getHolidayHoursWorked() {
        return holidayHoursWorked;
    }

    public void setHolidayHoursWorked(double holidayHoursWorked) {
        this.holidayHoursWorked = holidayHoursWorked;
    }

    public double getHolidayPremiumRate() {
        return holidayPremiumRate;
    }

    public void setHolidayPremiumRate(double holidayPremiumRate) {
        this.holidayPremiumRate = holidayPremiumRate;
    }

    /**
     * Calculates holiday premium amount.
     * @return Holiday premium amount
     */
    public double getHolidayPremium() {
        return holidayHoursWorked * hourlyRate * holidayPremiumRate;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + getHolidayPremium();
    }
}

/**
 * Represents a non-shift worker with no holiday premiums.
 */
 class NonShiftWorker extends Worker {
    // Weekend and holiday permits don't affect salary calculation
public NonShiftWorker() {
    }
}

/**
 * Represents a sales employee with commission-based compensation.
 */
 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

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

    @Override
    public double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage);
    }

    /**
     * Calculates commission amount.
     * @return Commission amount
     */
    public double getCommissionAmount() {
        return amountOfSales * commissionPercentage;
    }
}

/**
 * Represents a manager with fixed salary and subordinate management.
 */
 class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

public Manager() {
    }
    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public List<Employee> getSubordinates() {
        return new ArrayList<>(subordinates);
    }

    /**
     * Adds a subordinate and maintains bidirectional relationship.
     * @param employee Subordinate to add
     */
    public void addSubordinate(Employee employee) {
        if (!subordinates.contains(employee)) {
            subordinates.add(employee);
            if (employee.getManager() != this) {
                employee.setManager(this);
            }
        }
    }

    /**
     * Removes a subordinate and maintains bidirectional relationship.
     * @param employee Subordinate to remove
     */
    public void removeSubordinate(Employee employee) {
        if (subordinates.remove(employee)) {
            if (employee.getManager() == this) {
                employee.setManager(null);
            }
        }
    }

    @Override
    public double calculateSalary() {
        return fixedSalary;
    }
}

/**
 * Represents the company and contains methods for business calculations.
 */
 class Company {
    private List<Employee> employees = new ArrayList<>();

public Company() {
    }
    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return Total salary amount rounded to two decimal places
     */
    public double calculateTotalSalary() {
        double total = employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds average working hours per week for workers in delivery department.
     * @return Average hours rounded to two decimal places, 0 if no workers found
     */
    public double calculateAverageWorkingHoursInDelivery() {
        double totalHours = 0;
        int count = 0;
        for (Employee e : employees) {
            if (e.getDepartment() == Department.DELIVERY && e instanceof Worker) {
                totalHours += ((Worker) e).getWeeklyWorkingHours();
                count++;
            }
        }
        if (count == 0) return 0.0;
        double avg = totalHours / count;
        return Math.round(avg * 100.0) / 100.0;
    }

    /**
     * Calculates total commission amount for all salespeople.
     * @return Total commission amount rounded to two decimal places
     */
    public double calculateTotalCommission() {
        double total = employees.stream()
                .filter(e -> e instanceof SalesPerson)
                .mapToDouble(e -> ((SalesPerson) e).getCommissionAmount())
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculates total holiday premiums paid to all shift workers.
     * @return Total premiums rounded to two decimal places, 0 if no shift workers
     */
    public double calculateTotalHolidayPremiums() {
        double total = employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .mapToDouble(e -> ((ShiftWorker) e).getHolidayPremium())
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Gets the number of direct subordinates for each manager.
     * @return Map with managers as keys and subordinate counts as values
     */
    public Map<Manager, Integer> getNumberOfSubordinatesPerManager() {
        Map<Manager, Integer> result = new HashMap<>();
        for (Employee e : employees) {
            if (e instanceof Manager) {
                Manager m = (Manager) e;
                result.put(m, m.getSubordinates().size());
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:25:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample7\src\FJC.java:15: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample7\src\FJC.java:154: 错误: hourlyRate 在 Worker 中是 private 访问控制
        return holidayHoursWorked * hourlyRate * holidayPremiumRate;
                                    ^
2 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
