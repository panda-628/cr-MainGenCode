import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing an employee.
 */
abstract class Employee {
    private String name;
    private String department;
    private String dateOfBirth;
    private String socialInsuranceNumber;

public Employee() {
    }
    public Employee(String name, String department, String dateOfBirth, String socialInsuranceNumber) {
        this.name = name;
        this.department = department;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    /**
     * Calculate the salary of the employee.
     * @return the salary of the employee.
     */
    public abstract double calculateSalary();

    /**
     * Get the type of employee.
     * @return the type of employee as string.
     */
    public abstract String getEmployeeType();
}

/**
 * Class representing a worker.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;

    public Worker(String name, String department, String dateOfBirth, String socialInsuranceNumber,
                  double weeklyWorkingHours, double hourlyRate) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
    }

    // Getters and Setters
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
        return weeklyWorkingHours * hourlyRate; // Base salary for worker
    }

    @Override
    public String getEmployeeType() {
        return "Worker";
    }
}

/**
 * Class representing a sales person.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, String department, String dateOfBirth, String socialInsuranceNumber,
                       double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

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

    @Override
    public double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage); // Salary for sales person
    }

    @Override
    public String getEmployeeType() {
        return "SalesPerson";
    }
}

/**
 * Class representing a manager.
 */
class Manager extends Employee {
    private double fixedSalary;
    private List<Employee> subordinates;

    public Manager(String name, String department, String dateOfBirth, String socialInsuranceNumber,
                   double fixedSalary) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    // Method to add subordinates
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    // Method to remove subordinates
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    @Override
    public double calculateSalary() {
        return fixedSalary; // Salary for manager
    }

    @Override
    public String getEmployeeType() {
        return "Manager";
    }

    /**
     * Get the number of direct subordinates.
     * @return the number of direct subordinates.
     */
    public int getDirectSubordinateCount() {
        return subordinates.size();
    }
}

/**
 * Class representing a department.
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
        this.manager.addSubordinate(manager); // Manager is added to their own subordinates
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

    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Add an employee to the department.
     * @param employee the employee to add.
     * @return a success message.
     */
    public String addEmployee(Employee employee) {
        employees.add(employee);
        return "Employee added successfully.";
    }

    /**
     * Calculate the total salary of all employees in the department.
     * @return total salary of employees, rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return Math.round(totalSalary * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Find average working hours per week for all workers in the department.
     * @return average working hours, rounded to two decimal places.
     */
    public double averageWorkingHoursForWorkers() {
        double totalHours = 0.0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                workerCount++;
            }
        }
        return workerCount == 0 ? 0 : Math.round((totalHours / workerCount) * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Determine the total commission amount for all salespeople in the department.
     * @return total commission amount, rounded to two decimal places.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                totalCommission += ((SalesPerson) employee).getAmountOfSales() * ((SalesPerson) employee).getCommissionPercentage();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the department.
     * @return total holiday premiums, rounded to two decimal places.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalPremiums += ((ShiftWorker) employee).calculateHolidayPremiums();
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0; // Retain two decimal places
    }
}

/**
 * Class representing a shift worker, inheriting from Worker.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String name, String department, String dateOfBirth, String socialInsuranceNumber,
                       double weeklyWorkingHours, double hourlyRate, double holidayPremium) {
        super(name, department, dateOfBirth, socialInsuranceNumber, weeklyWorkingHours, hourlyRate);
        this.holidayPremium = holidayPremium;
    }

    // Getters and Setters
public ShiftWorker() {
    }
    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    /**
     * Calculate holiday premiums for shift workers.
     * @return the holiday premiums.
     */
    public double calculateHolidayPremiums() {
        return holidayPremium; // Premiums for shift workers
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + holidayPremium; // Include holiday premiums in salary
    }

    @Override
    public String getEmployeeType() {
        return "ShiftWorker";
    }
}

/**
 * Class representing a non-shift worker, inheriting from Worker.
 */
class NonShiftWorker extends Worker {
    public NonShiftWorker(String name, String department, String dateOfBirth, String socialInsuranceNumber,
                          double weeklyWorkingHours, double hourlyRate) {
        super(name, department, dateOfBirth, socialInsuranceNumber, weeklyWorkingHours, hourlyRate);
    }

    @Override
public NonShiftWorker() {
    }
    public String getEmployeeType() {
        return "NonShiftWorker";
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:26:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
