import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing a generic employee.
 */
abstract class Employee {
    private String department;
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;

public Employee() {
    }
    public Employee(String department, String name, String dateOfBirth, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and Setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }

    public abstract double calculateSalary();
}

/**
 * Class representing a worker employee.
 */
class Worker extends Employee {
    private double hourlyRate;
    private double weeklyWorkingHours;
    private boolean isShiftWorker;

    public Worker(String department, String name, String dateOfBirth, String socialInsuranceNumber, double hourlyRate, double weeklyWorkingHours, boolean isShiftWorker) {
        super(department, name, dateOfBirth, socialInsuranceNumber);
        this.hourlyRate = hourlyRate;
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.isShiftWorker = isShiftWorker;
    }

    // Getters and Setters
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }

    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public void setWeeklyWorkingHours(double weeklyWorkingHours) { this.weeklyWorkingHours = weeklyWorkingHours; }

    public boolean isShiftWorker() { return isShiftWorker; }
    public void setShiftWorker(boolean shiftWorker) { isShiftWorker = shiftWorker; }

    @Override
    public double calculateSalary() {
        return weeklyWorkingHours * hourlyRate + (isShiftWorker ? 50 : 0); // Assuming a fixed premium for holiday work
    }
}

/**
 * Class representing a salesperson employee.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String department, String name, String dateOfBirth, String socialInsuranceNumber, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(department, name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    @Override
    public double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage);
    }
}

/**
 * Class representing a manager employee.
 */
class Manager extends Employee {
    private double fixedSalary;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String department, String name, String dateOfBirth, String socialInsuranceNumber, double fixedSalary) {
        super(department, name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }

    public List<Employee> getSubordinates() { return subordinates; }

    /**
     * Adds a subordinate employee to the manager.
     * @param employee The employee to be added as a subordinate.
     */
    public void addSubordinate(Employee employee) {
        this.subordinates.add(employee);
    }

    @Override
    public double calculateSalary() {
        return fixedSalary;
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
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }

    public List<Employee> getEmployees() { return employees; }

    /**
     * Adds an employee to the department and assigns the manager if applicable.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
        if (employee instanceof Manager) {
            this.manager = (Manager) employee;
        }
    }
}

/**
 * Class representing the company which manages all operations.
 */
class Company {
    private List<Employee> employees;

    public Company() {
        this.employees = new ArrayList<>();
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return The average working hours rounded to two decimal places, or 0 if none.
     */
    public double averageWorkingHoursInDelivery() {
        double totalHours = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && "Delivery".equals(employee.getDepartment())) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                count++;
            }
        }
        return count > 0 ? Math.round((totalHours / count) * 100.0) / 100.0 : 0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return The total commission amount rounded to two decimal places.
     */
    public double totalCommission() {
        double totalCommission = 0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                totalCommission += ((SalesPerson) employee).getAmountOfSales() * ((SalesPerson) employee).getCommissionPercentage();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums rounded to two decimal places, or 0 if none.
     */
    public double totalHolidayPremiums() {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                totalPremiums += 50; // Assuming a fixed premium amount
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A list of pairs containing manager's name and their subordinate count.
     */
    public List<String> subordinateCounts() {
        List<String> counts = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                counts.add(employee.getName() + ": " + ((Manager) employee).getSubordinates().size());
            }
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:28:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
