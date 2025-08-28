import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Abstract base class for all employees.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    // Getters and Setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }

    /**
     * Abstract method to calculate salary.
     * @return The calculated salary for the employee.
     */
    public abstract BigDecimal calculateSalary();
}

/**
 * Manager class extends Employee.
 */
class Manager extends Employee {
    private BigDecimal salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    // Getters and Setters
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public List<Employee> getSubordinates() { return subordinates; }

    /**
     * Adds a subordinate to the manager.
     * @param subordinate The subordinate to add.
     */
    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
    }

    /**
     * Removes a subordinate from the manager.
     * @param subordinate The subordinate to remove.
     */
    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }

    /**
     * Calculates the manager's salary.
     * @return The manager's fixed salary.
     */
    @Override
    public BigDecimal calculateSalary() {
        return salary;
    }

    /**
     * Gets the count of direct subordinates.
     * @return The number of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

/**
 * SalesPeople class extends Employee.
 */
class SalesPeople extends Employee {
    private BigDecimal salary;
    private BigDecimal amountOfSales;
    private BigDecimal commissionPercentage;

    // Getters and Setters
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }

    public BigDecimal getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(BigDecimal amountOfSales) { this.amountOfSales = amountOfSales; }

    public BigDecimal getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(BigDecimal commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    /**
     * Calculates the salesperson's total salary.
     * @return The total salary including commission.
     */
    @Override
    public BigDecimal calculateSalary() {
        BigDecimal commission = amountOfSales.multiply(commissionPercentage).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return salary.add(commission);
    }

    /**
     * Calculates the total commission for the salesperson.
     * @return The total commission amount.
     */
    public BigDecimal getTotalCommission() {
        return amountOfSales.multiply(commissionPercentage).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
}

/**
 * Abstract Worker class extends Employee.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private BigDecimal hourlyRates;

    // Getters and Setters
    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }

    public BigDecimal getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(BigDecimal hourlyRates) { this.hourlyRates = hourlyRates; }
}

/**
 * ShiftWorker class extends Worker.
 */
class ShiftWorker extends Worker {
    private BigDecimal holidayPremium;

    // Getters and Setters
    public BigDecimal getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(BigDecimal holidayPremium) { this.holidayPremium = holidayPremium; }

    /**
     * Calculates the shift worker's total salary.
     * @return The total salary including holiday premiums.
     */
    @Override
    public BigDecimal calculateSalary() {
        BigDecimal baseSalary = BigDecimal.valueOf(getWeeklyWorkingHour()).multiply(getHourlyRates());
        return baseSalary.add(holidayPremium);
    }
}

/**
 * OffShiftWorker class extends Worker.
 */
class OffShiftWorker extends Worker {
    /**
     * Calculates the off-shift worker's total salary.
     * @return The total salary without holiday premiums.
     */
    @Override
    public BigDecimal calculateSalary() {
        return BigDecimal.valueOf(getWeeklyWorkingHour()).multiply(getHourlyRates());
    }
}

/**
 * Department class represents a department in the company.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    // Getters and Setters
    public DepartmentType getType() { return type; }
    public void setType(DepartmentType type) { this.type = type; }

    public Manager getManager() { return manager; }

    /**
     * Sets the manager for the department and updates the bidirectional relationship.
     * @param manager The manager to set.
     */
    public void setManager(Manager manager) {
        if (this.manager != null) {
            this.manager.removeSubordinate(this.manager);
        }
        this.manager = manager;
        if (manager != null) {
            manager.addSubordinate(this.manager);
        }
    }

    public List<Employee> getEmployees() { return employees; }

    /**
     * Adds an employee to the department and updates the bidirectional relationship.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setDepartment(type.toString());
    }

    /**
     * Removes an employee from the department and updates the bidirectional relationship.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setDepartment(null);
    }

    /**
     * Calculates the average weekly working hours for workers in the delivery department.
     * @return The average working hours, or 0 if no workers are present.
     */
    public double getAverageWorkerWorkingHours() {
        if (type != DepartmentType.DELIVERY) {
            return 0;
        }
        double totalHours = 0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }
        return workerCount > 0 ? roundToTwoDecimalPlaces(totalHours / workerCount) : 0;
    }

    private double roundToTwoDecimalPlaces(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}

/**
 * Company class represents the entire company.
 */
class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    // Getters and Setters
    public List<Department> getDepartments() { return departments; }
    public List<Employee> getEmployees() { return employees; }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public BigDecimal calculateTotalEmployeeSalary() {
        BigDecimal totalSalary = BigDecimal.ZERO;
        for (Employee employee : employees) {
            totalSalary = totalSalary.add(employee.calculateSalary());
        }
        return totalSalary.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculates the total commission for all salespeople in the company.
     * @return The total commission rounded to two decimal places.
     */
    public BigDecimal calculateTotalSalesPeopleCommission() {
        BigDecimal totalCommission = BigDecimal.ZERO;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission = totalCommission.add(((SalesPeople) employee).getTotalCommission());
            }
        }
        return totalCommission.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums rounded to two decimal places.
     */
    public BigDecimal calculateTotalShiftWorkerHolidayPremiums() {
        BigDecimal totalPremiums = BigDecimal.ZERO;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalPremiums = totalPremiums.add(((ShiftWorker) employee).getHolidayPremium());
            }
        }
        return totalPremiums.setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Enum representing department types.
 */
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}
/*=== COMPILE LOG ===
2025-07-02 15:43:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
