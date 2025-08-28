import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing an employee.
 */
abstract class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private String department;

public Employee() {
    }
    public Employee(String name, String dateOfBirth, String socialInsuranceNumber, String department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    /**
     * Abstract method to calculate salary.
     * @return The calculated salary of the employee.
     */
    public abstract double calculateSalary();
}

/**
 * Subclass representing a worker.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;
    private double holidayPremiums;

    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, String department,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker, double holidayPremiums) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        this.holidayPremiums = holidayPremiums;
    }

    // Getters and Setters
    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public void setWeeklyWorkingHours(double weeklyWorkingHours) { this.weeklyWorkingHours = weeklyWorkingHours; }

    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }

    public boolean isShiftWorker() { return isShiftWorker; }
    public void setShiftWorker(boolean shiftWorker) { isShiftWorker = shiftWorker; }

    public double getHolidayPremiums() { return holidayPremiums; }
    public void setHolidayPremiums(double holidayPremiums) { this.holidayPremiums = holidayPremiums; }

    /**
     * Calculate the salary of a worker.
     * @return The total salary, including holiday premiums for shift workers.
     */
    @Override
    public double calculateSalary() {
        double baseSalary = weeklyWorkingHours * hourlyRate;
        return isShiftWorker ? baseSalary + holidayPremiums : baseSalary;
    }
}

/**
 * Subclass representing a salesperson.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, String dateOfBirth, String socialInsuranceNumber, String department,
                       double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
public SalesPerson() {
    }
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    /**
     * Calculate the salary of a salesperson.
     * @return The total salary, including commission from sales.
     */
    @Override
    public double calculateSalary() {
        return fixedSalary + (amountOfSales * (commissionPercentage / 100));
    }
}

/**
 * Subclass representing a manager.
 */
class Manager extends Employee {
    private double fixedSalary;
    private List<Employee> subordinates;
    private String position;

    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, String department,
                   double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.subordinates = new ArrayList<>();
        this.position = position;
    }

    // Getters and Setters
public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }

    public List<Employee> getSubordinates() { return subordinates; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    /**
     * Add a subordinate to the manager.
     * @param subordinate The subordinate to add.
     */
    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
    }

    /**
     * Remove a subordinate from the manager.
     * @param subordinate The subordinate to remove.
     */
    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }

    /**
     * Calculate the salary of a manager.
     * @return The fixed salary of the manager.
     */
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
     * Add an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Remove an employee from the department.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }
}

/**
 * Utility class to perform calculations.
 */
class CompanyUtils {
    /**
     * Calculate the total salary of all employees in the company.
     * @param employees A list of all employees.
     * @return The total salary, rounded to two decimal places.
     */
public CompanyUtils() {
    }
    public static double calculateTotalSalary(List<Employee> employees) {
        double totalSalary = employees.stream().mapToDouble(Employee::calculateSalary).sum();
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculate the average working hours per week for all workers in the delivery department.
     * @param employees A list of all employees.
     * @return The average working hours, rounded to two decimal places. Returns 0 if no workers are in the delivery department.
     */
    public static double calculateAverageWorkingHoursInDelivery(List<Employee> employees) {
        List<Worker> deliveryWorkers = employees.stream()
                .filter(e -> e instanceof Worker && "delivery".equalsIgnoreCase(e.getDepartment()))
                .map(e -> (Worker) e)
                .toList();

        if (deliveryWorkers.isEmpty()) return 0.0;

        double totalHours = deliveryWorkers.stream().mapToDouble(Worker::getWeeklyWorkingHours).sum();
        double averageHours = totalHours / deliveryWorkers.size();
        return Math.round(averageHours * 100.0) / 100.0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @param employees A list of all employees.
     * @return The total commission amount, rounded to two decimal places.
     */
    public static double calculateTotalCommissionAmount(List<Employee> employees) {
        double totalCommission = employees.stream()
                .filter(SalesPerson.class::isInstance)
                .map(SalesPerson.class::cast)
                .mapToDouble(s -> s.getAmountOfSales() * (s.getCommissionPercentage() / 100))
                .sum();
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @param employees A list of all employees.
     * @return The total holiday premiums, rounded to two decimal places. Returns 0 if no shift workers exist.
     */
    public static double calculateTotalHolidayPremiums(List<Employee> employees) {
        double totalPremiums = employees.stream()
                .filter(Worker.class::isInstance)
                .map(Worker.class::cast)
                .filter(Worker::isShiftWorker)
                .mapToDouble(Worker::getHolidayPremiums)
                .sum();
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @param managers A list of all managers.
     * @return A map where the key is the manager's name and the value is the number of direct subordinates.
     */
    public static String getNumberOfDirectSubordinates(List<Manager> managers) {
        StringBuilder result = new StringBuilder();
        for (Manager manager : managers) {
            int count = manager.getSubordinates().size();
            result.append(manager.getName()).append(": ").append(count).append(" subordinates\n");
        }
        return result.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:27:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
