import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents an employee in the company.
 */
abstract class Employee {
    private String name;
    private String dateOfBirth;
    private String sin;
    private Department department;
    private Manager manager;

public Employee() {
    }
    public Employee(String name, String dateOfBirth, String sin, Department department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.sin = sin;
        this.department = department;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getSin() { return sin; }
    public void setSin(String sin) { this.sin = sin; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }

    public abstract double calculateSalary();
}

/**
 * Represents a department in the company.
 */
class Department {
    private String name;
    private Manager manager;

public Department() {
    }
    public Department(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }
}

/**
 * Represents a manager in the company.
 */
class Manager extends Employee {
    private double salary;
    private List<Employee> subordinates;

    public Manager(String name, String dateOfBirth, String sin, 
                   Department department, double salary) {
        super(name, dateOfBirth, sin, department);
        this.salary = salary;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public List<Employee> getSubordinates() { return subordinates; }
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
        employee.setManager(this);
    }

    @Override
    public double calculateSalary() {
        return salary;
    }

    /**
     * Returns the number of direct subordinate employees.
     * @return The count of direct subordinates.
     */
    public int getNumberOfSubordinates() {
        return subordinates.size();
    }
}

/**
 * Represents a worker in the company. This is an abstract class with specific worker types.
 */
abstract class Worker extends Employee {
    protected double weeklyWorkingHours;
    protected double hourlyRate;

    public Worker(String name, String dateOfBirth, String sin, 
                  Department department, double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, sin, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
    }

    // Getters and Setters
public Worker() {
    }
    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public void setWeeklyWorkingHours(double weeklyWorkingHours) { 
        this.weeklyWorkingHours = weeklyWorkingHours; 
    }

    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
}

/**
 * Represents a shift worker who may receive holiday premiums.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String name, String dateOfBirth, String sin, 
                       Department department, double weeklyWorkingHours, 
                       double hourlyRate, double holidayPremium) {
        super(name, dateOfBirth, sin, department, weeklyWorkingHours, hourlyRate);
        this.holidayPremium = holidayPremium;
    }

    // Getters and Setters
public ShiftWorker() {
    }
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    @Override
    public double calculateSalary() {
        return (getWeeklyWorkingHours() * getHourlyRate()) + getHolidayPremium();
    }
}

/**
 * Represents a non-shift worker.
 */
class NonShiftWorker extends Worker {
    public NonShiftWorker(String name, String dateOfBirth, String sin, 
                          Department department, double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, sin, department, weeklyWorkingHours, hourlyRate);
    }

    @Override
public NonShiftWorker() {
    }
    public double calculateSalary() {
        return getWeeklyWorkingHours() * getHourlyRate();
    }
}

/**
 * Represents a sales person in the company.
 */
class Salesperson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public Salesperson(String name, String dateOfBirth, String sin, 
                       Department department, double fixedSalary, 
                       double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, sin, department);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
public Salesperson() {
    }
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { 
        this.commissionPercentage = commissionPercentage; 
    }

    @Override
    public double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage);
    }
}

/**
 * Represents the company that manages all employees and departments.
 */
class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    // Getters and Setters
    public List<Employee> getEmployees() { return employees; }
    public void addEmployee(Employee employee) { employees.add(employee); }

    public List<Department> getDepartments() { return departments; }
    public void addDepartment(Department department) { departments.add(department); }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary with two decimal places.
     */
    public double calculateTotalSalary() {
        return employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return The average working hours with two decimal places.
     */
    public double calculateAverageWorkingHoursDeliveryDepartment() {
        List<Worker> deliveryWorkers = employees.stream()
                .filter(e -> e instanceof Worker)
                .map(e -> (Worker) e)
                .filter(w -> w.getDepartment().getName().equals("Delivery"))
                .collect(Collectors.toList());

        if (deliveryWorkers.isEmpty()) {
            return 0.0;
        }

        double totalHours = deliveryWorkers.stream()
                .mapToDouble(Worker::getWeeklyWorkingHours)
                .sum();

        return Math.round(totalHours / deliveryWorkers.size() * 100.0) / 100.0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return The total commission with two decimal places.
     */
    public double calculateTotalCommission() {
        return employees.stream()
                .filter(e -> e instanceof Salesperson)
                .map(e -> (Salesperson) e)
                .mapToDouble(s -> s.getAmountOfSales() * s.getCommissionPercentage())
                .sum();
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums with two decimal places.
     */
    public double calculateTotalHolidayPremiums() {
        return employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .map(e -> (ShiftWorker) e)
                .mapToDouble(ShiftWorker::getHolidayPremium)
                .sum();
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A map where the key is the manager and the value is the count of subordinates.
     */
    public java.util.Map<Manager, Integer> getNumberOfSubordinatesPerManager() {
        java.util.Map<Manager, Integer> managerSubordinateCount = new java.util.HashMap<>();
        employees.stream()
                .filter(e -> e instanceof Manager)
                .map(e -> (Manager) e)
                .forEach(manager -> managerSubordinateCount.put(manager, manager.getNumberOfSubordinates()));
        return managerSubordinateCount;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:12:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
