import java.util.*;

/**
 * Represents the Employee Management System.
 */
 class EmployeeManagementSystem {

    private List<Employee> employees;
    private List<Department> departments;

    /**
     * Constructs a new instance of EmployeeManagementSystem.
     */
    public EmployeeManagementSystem() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    /**
     * Adds an employee to the system.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Adds a department to the system.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary of all employees, rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalSalary += ((Worker) employee).calculateSalary();
            } else if (employee instanceof SalesPeople) {
                totalSalary += ((SalesPeople) employee).getSalary();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The total commission amount, rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).getTotalCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums, rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalHolidayPremiums = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalHolidayPremiums += ((ShiftWorker) employee).getHolidayPremium();
            }
        }
        return Math.round(totalHolidayPremiums * 100.0) / 100.0;
    }
}

/**
 * Represents an Employee.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    // Getters and setters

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

    // Abstract methods to be implemented by subclasses
    public abstract double calculateSalary();
}

/**
 * Represents a Manager.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    // Getters and setters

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
     * Gets the number of direct subordinate employees for this manager.
     * @return The number of direct subordinate employees.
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
 * Represents a SalesPeople.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and setters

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
     * Calculates the total commission amount for this salesperson.
     * @return The total commission amount.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}

/**
 * Represents a Worker.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    // Getters and setters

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

    // Abstract methods to be implemented by subclasses
    public abstract double calculateSalary();
}

/**
 * Represents a ShiftWorker.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    // Getters and setters

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHour() * getHourlyRates() + getHolidayPremium();
    }
}

/**
 * Represents an OffShiftWorker.
 */
class OffShiftWorker extends Worker {
    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHour() * getHourlyRates();
    }
}

/**
 * Represents a Department.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees;

    // Getters and setters

    public DepartmentType getType() {
        return type;
    }

    public void setType(DepartmentType type) {
        this.type = type;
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

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Calculates the average working hours per week for all workers in this department.
     * @return The average working hours per week, rounded to two decimal places.
     */
    public double getAverageWorkerWorkingHours() {
        if (employees == null || employees.isEmpty()) {
            return 0.0;
        }
        int totalWorkingHours = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalWorkingHours += ((Worker) employee).getWeeklyWorkingHour();
            }
        }
        return Math.round((double) totalWorkingHours / employees.size() * 100.0) / 100.0;
    }
}

/**
 * Represents the DepartmentType enum.
 */
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}
/*=== COMPILE LOG ===
2025-06-28 22:23:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
