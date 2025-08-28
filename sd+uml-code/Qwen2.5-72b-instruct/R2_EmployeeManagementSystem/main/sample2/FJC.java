import java.util.*;
import java.text.DecimalFormat;

/**
 * Abstract base class representing an Employee.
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
     * Adds a subordinate to the manager and updates the back-reference.
     * @param employee The employee to add as a subordinate.
     */
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
        if (employee instanceof Worker || employee instanceof SalesPeople) {
            employee.setDepartment(this.getDepartment());
        }
    }

    /**
     * Removes a subordinate from the manager and clears the back-reference.
     * @param employee The employee to remove as a subordinate.
     */
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
        employee.setDepartment(null);
    }

    /**
     * Calculates the total salary of the manager.
     * @return The manager's fixed salary.
     */
    @Override
    public double calculateSalary() {
        return salary;
    }

    /**
     * Gets the number of direct subordinates for the manager.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

/**
 * Class representing a SalesPerson.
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
     * Calculates the total salary of the salesperson.
     * @return The sum of fixed salary and commission.
     */
    @Override
    public double calculateSalary() {
        return salary + (amountOfSales * commissionPercentage / 100);
    }

    /**
     * Calculates the total commission for the salesperson.
     * @return The total commission amount.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage / 100;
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

    /**
     * Abstract method to calculate salary.
     */
    @Override
    public abstract double calculateSalary();
}

/**
 * Class representing a ShiftWorker.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    // Getters and Setters
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    /**
     * Calculates the total salary of the shift worker.
     * @return The sum of regular salary and holiday premium.
     */
    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHour() * getHourlyRates() + holidayPremium;
    }
}

/**
 * Class representing an OffShiftWorker.
 */
class OffShiftWorker extends Worker {
    /**
     * Calculates the total salary of the off-shift worker.
     * @return The regular salary based on weekly working hours and hourly rates.
     */
    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHour() * getHourlyRates();
    }
}

/**
 * Enum representing Department Types.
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
     * Adds an employee to the department and updates the back-reference.
     * @param employee The employee to add to the department.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setDepartment(type.toString());
        if (manager != null) {
            manager.addSubordinate(employee);
        }
    }

    /**
     * Removes an employee from the department and clears the back-reference.
     * @param employee The employee to remove from the department.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setDepartment(null);
        if (manager != null) {
            manager.removeSubordinate(employee);
        }
    }

    /**
     * Calculates the average weekly working hours for workers in the department.
     * @return The average weekly working hours, rounded to two decimal places.
     */
    public double getAverageWorkerWorkingHours() {
        List<Worker> workers = employees.stream()
                .filter(e -> e instanceof Worker)
                .map(e -> (Worker) e)
                .toList();

        if (workers.isEmpty()) {
            return 0.0;
        }

        double totalHours = workers.stream().mapToInt(Worker::getWeeklyWorkingHour).sum();
        double average = totalHours / workers.size();
        return Double.parseDouble(new DecimalFormat("#.##").format(average));
    }
}

/**
 * Class representing a Company.
 */
class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    // Getters and Setters
    public List<Employee> getEmployees() { return employees; }
    public List<Department> getDepartments() { return departments; }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = employees.stream().mapToDouble(Employee::calculateSalary).sum();
        return Double.parseDouble(new DecimalFormat("#.##").format(totalSalary));
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The total commission, rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = employees.stream()
                .filter(e -> e instanceof SalesPeople)
                .map(e -> (SalesPeople) e)
                .mapToDouble(SalesPeople::getTotalCommission)
                .sum();
        return Double.parseDouble(new DecimalFormat("#.##").format(totalCommission));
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
        return Double.parseDouble(new DecimalFormat("#.##").format(totalPremiums));
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:43:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
