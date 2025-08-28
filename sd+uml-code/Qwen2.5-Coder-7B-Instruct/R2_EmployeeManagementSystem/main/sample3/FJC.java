import java.util.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents an employee with common properties.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    // Getters and Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }
}

/**
 * Represents a manager with additional properties for salary and position.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    public Manager() {
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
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
     * Get the count of direct subordinate employees.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

/**
 * Represents a salesperson with additional properties for salary, amount of sales, and commission percentage.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and Setters
    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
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
     * Calculate the total commission for the salesperson.
     * @return The total commission.
     */
    public double getTotalCommission() {
        return BigDecimal.valueOf(amountOfSales * commissionPercentage).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}

/**
 * Represents a worker with additional properties for weekly working hours and hourly rates.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    // Getters and Setters
    public int getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    public void setWeeklyWorkingHour(int weeklyWorkingHour) {
        this.weeklyWorkingHour = weeklyWorkingHour;
    }

    public double getHourlyRates() {
        return hourlyRates;
    }

    public void setHourlyRates(double hourlyRates) {
        this.hourlyRates = hourlyRates;
    }
}

/**
 * Represents a shift worker with additional property for holiday premium.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    // Getters and Setters
    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

/**
 * Represents an off-shift worker.
 */
class OffShiftWorker extends Worker {
}

/**
 * Represents a company with a list of employees and departments.
 */
class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    // Getters and Setters
    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary.
     */
    public double calculateTotalEmployeeSalary() {
        return employees.stream()
                .mapToDouble(e -> e instanceof Manager ? ((Manager) e).getSalary() :
                        e instanceof SalesPeople ? ((SalesPeople) e).getSalary() :
                                e instanceof ShiftWorker ? ((ShiftWorker) e).getWeeklyWorkingHour() * ((ShiftWorker) e).getHourlyRates() + ((ShiftWorker) e).getHolidayPremium() :
                                        ((Worker) e).getWeeklyWorkingHour() * ((Worker) e).getHourlyRates())
                .sum();
    }

    /**
     * Calculate the total commission for all salespeople in the company.
     * @return The total commission.
     */
    public double calculateTotalSalesPeopleCommission() {
        return employees.stream()
                .filter(e -> e instanceof SalesPeople)
                .mapToDouble(e -> ((SalesPeople) e).getTotalCommission())
                .sum();
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        return employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .mapToDouble(e -> ((ShiftWorker) e).getHolidayPremium())
                .sum();
    }
}

/**
 * Represents a department with a type and a list of employees.
 */
class Department {
    private DepartmentType type;
    private List<Employee> employees;

    public Department(DepartmentType type) {
        this.type = type;
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
    public DepartmentType getType() {
        return type;
    }

    public void setType(DepartmentType type) {
        this.type = type;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Calculate the average working hours per week for all workers in the delivery department.
     * @return The average working hours.
     */
    public double getAverageWorkerWorkingHours() {
        if (type == DepartmentType.DELIVERY) {
            List<Worker> workers = employees.stream()
                    .filter(e -> e instanceof Worker)
                    .map(e -> (Worker) e)
                    .toList();
            if (!workers.isEmpty()) {
                return BigDecimal.valueOf(workers.stream()
                        .mapToInt(Worker::getWeeklyWorkingHour)
                        .sum())
                        .divide(BigDecimal.valueOf(workers.size()), 2, RoundingMode.HALF_UP)
                        .doubleValue();
            }
        }
        return 0.0;
    }
}

/**
 * Enum representing the type of department.
 */
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}
/*=== COMPILE LOG ===
2025-06-28 22:27:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
