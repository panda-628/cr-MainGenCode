import java.util.*;
import java.text.DecimalFormat;

/**
 * Abstract class representing an Employee.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;
    private Manager manager;

    // Getters and Setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }

    /**
     * Abstract method to calculate the salary of an employee.
     * @return The calculated salary of the employee.
     */
    public abstract double calculateSalary();
}

/**
 * Class representing a Manager.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public List<Employee> getSubordinates() { return subordinates; }

    /**
     * Adds a subordinate to the manager and updates the subordinate's manager reference.
     * @param employee The employee to add as a subordinate.
     */
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
        employee.setManager(this);
    }

    /**
     * Removes a subordinate from the manager and clears the subordinate's manager reference.
     * @param employee The employee to remove as a subordinate.
     */
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
        employee.setManager(null);
    }

    /**
     * Gets the number of direct subordinate employees for the manager.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}

/**
 * Class representing SalesPeople.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    /**
     * Calculates the total commission for the salesperson.
     * @return The total commission amount.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage / 100;
    }

    @Override
    public double calculateSalary() {
        return salary + getTotalCommission();
    }
}

/**
 * Abstract class representing a Worker.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    // Getters and Setters
    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }

    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }

    @Override
    public double calculateSalary() {
        return weeklyWorkingHour * hourlyRates;
    }
}

/**
 * Class representing ShiftWorker.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    // Getters and Setters
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + holidayPremium;
    }
}

/**
 * Class representing OffShiftWorker.
 */
class OffShiftWorker extends Worker {
}

/**
 * Enum representing DepartmentType.
 */
enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}

/**
 * Class representing a Department.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    // Getters and Setters
    public DepartmentType getType() { return type; }
    public void setType(DepartmentType type) { this.type = type; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }

    public List<Employee> getEmployees() { return employees; }

    /**
     * Adds an employee to the department and updates the employee's department reference.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setDepartment(type.toString());
    }

    /**
     * Removes an employee from the department and clears the employee's department reference.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setDepartment(null);
    }

    /**
     * Calculates the average weekly working hours for workers in the delivery department.
     * @return The average weekly working hours, or 0 if no workers are present.
     */
    public double getAverageWorkerWorkingHours() {
        if (type != DepartmentType.DELIVERY) return 0;

        List<Worker> workers = employees.stream()
                .filter(e -> e instanceof Worker)
                .map(e -> (Worker) e)
                .toList();

        if (workers.isEmpty()) return 0;

        double totalHours = workers.stream().mapToInt(Worker::getWeeklyWorkingHour).sum();
        return totalHours / workers.size();
    }
}

/**
 * Class representing a Company.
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
     * @return The total salary, rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
        return roundToTwoDecimals(totalSalary);
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The total commission amount, rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = employees.stream()
                .filter(e -> e instanceof SalesPeople)
                .map(e -> (SalesPeople) e)
                .mapToDouble(SalesPeople::getTotalCommission)
                .sum();
        return roundToTwoDecimals(totalCommission);
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums, rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .map(e -> (ShiftWorker) e)
                .mapToDouble(ShiftWorker::getHolidayPremium)
                .sum();
        return roundToTwoDecimals(totalPremiums);
    }

    /**
     * Utility method to round a number to two decimal places.
     * @param value The value to round.
     * @return The rounded value.
     */
    private double roundToTwoDecimals(double value) {
        DecimalFormat df = new DecimalFormat("#.##");
        return Double.parseDouble(df.format(value));
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:43:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
