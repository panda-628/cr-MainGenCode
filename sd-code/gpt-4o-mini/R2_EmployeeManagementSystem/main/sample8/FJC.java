import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee in the company.
 */
abstract class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;

    // Constructor
public Employee() {
    }
    public Employee(String name, String dateOfBirth, String socialInsuranceNumber) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
    
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) {
        this.department = department;
        if (department != null) {
            department.addEmployee(this);
        }
    }

    /**
     * Calculate the salary of the employee.
     * @return The salary of the employee.
     */
    public abstract double calculateSalary();
}

/**
 * Represents a worker in the company.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;

public Worker() {
    }
    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
    }

    // Getters and Setters
    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public void setWeeklyWorkingHours(double weeklyWorkingHours) { this.weeklyWorkingHours = weeklyWorkingHours; }
    
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }

    @Override
    public double calculateSalary() {
        return weeklyWorkingHours * hourlyRate; // No holiday premiums considered
    }
}

/**
 * Represents a salesperson in the company.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, String dateOfBirth, String socialInsuranceNumber, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber);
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
 * Represents a manager in the company.
 */
class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public List<Employee> getSubordinates() { return subordinates; }

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
        employee.setDepartment(null); // Remove existing department reference
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    @Override
    public double calculateSalary() {
        return fixedSalary;
    }
}

/**
 * Represents a department within the company.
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
    public void setManager(Manager manager) {
        this.manager = manager;
        if (manager != null) {
            manager.setDepartment(this);
        }
    }

    public List<Employee> getEmployees() { return employees; }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setDepartment(this);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setDepartment(null);
    }
}

/**
 * Represents the company which manages employees and their salary calculations.
 */
class Company {
    private List<Employee> employees;

    public Company() {
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (employee.getDepartment() != null) {
            employee.getDepartment().removeEmployee(employee);
        }
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return Total salary of all employees rounded to two decimal places.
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
     * @return Average working hours rounded to two decimal places, or 0 if no workers found.
     */
    public double averageWorkingHoursInDelivery() {
        double totalHours = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && employee.getDepartment() != null && "Delivery".equals(employee.getDepartment().getName())) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                count++;
            }
        }
        return count > 0 ? Math.round((totalHours / count) * 100.0) / 100.0 : 0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return Total commission amount rounded to two decimal places.
     */
    public double totalCommissionForSalespeople() {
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
     * @return Total holiday premiums rounded to two decimal places, or 0 if no shift workers found.
     */
    public double totalHolidayPremiumsForShiftWorkers() {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                // Assuming holiday premium is a fixed value for this example
                totalPremiums += ((Worker) employee).getWeeklyWorkingHours() > 40 ? 50 : 0; // Example condition
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A list of counts of subordinates for each manager.
     */
    public List<Integer> getSubordinateCountsForManagers() {
        List<Integer> counts = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                counts.add(((Manager) employee).getSubordinates().size());
            }
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:40:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
