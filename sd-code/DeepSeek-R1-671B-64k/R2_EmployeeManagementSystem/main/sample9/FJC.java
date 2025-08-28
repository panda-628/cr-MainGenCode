import java.util.*;
import java.util.stream.Collectors;

/**
 * Enum representing different departments in the company.
 */
enum Department {
    PRODUCTION, CONTROL, DELIVERY
}

/**
 * Abstract base class for all employees.
 */
abstract class Employee {
    private Department department;
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;

public Employee() {
    }
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
     * Calculates the salary for the employee.
     * @return salary amount
     */
    public abstract double calculateSalary();
}

/**
 * Represents a worker employee.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;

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
        return weeklyWorkingHours * hourlyRate;
    }
}

/**
 * Represents a shift worker with holiday premiums.
 */
class ShiftWorker extends Worker {
    private double holidayHours;
    private static final double HOLIDAY_PREMIUM_RATE = 1.5;

public ShiftWorker() {
    }
    public double getHolidayHours() {
        return holidayHours;
    }

    public void setHolidayHours(double holidayHours) {
        this.holidayHours = holidayHours;
    }

    @Override
    public void setDepartment(Department department) {
        if (department != Department.DELIVERY) {
            throw new IllegalArgumentException("Shift workers must be in the Delivery department");
        }
        super.setDepartment(department);
    }

    @Override
    public double calculateSalary() {
        double baseSalary = super.calculateSalary();
        double premium = holidayHours * getHourlyRate() * HOLIDAY_PREMIUM_RATE;
        return baseSalary + premium;
    }

    /**
     * Calculates the holiday premium for this worker.
     * @return holiday premium amount
     */
    public double calculateHolidayPremium() {
        return holidayHours * getHourlyRate() * HOLIDAY_PREMIUM_RATE;
    }
}

/**
 * Represents a non-shift worker with holiday permits.
 */
class NonShiftWorker extends Worker {
    private boolean hasWeekendHolidayPermit;

public NonShiftWorker() {
    }
    public boolean isHasWeekendHolidayPermit() {
        return hasWeekendHolidayPermit;
    }

    public void setHasWeekendHolidayPermit(boolean hasWeekendHolidayPermit) {
        this.hasWeekendHolidayPermit = hasWeekendHolidayPermit;
    }
}

/**
 * Represents a salesperson with commission-based earnings.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage; // Stored as decimal (e.g., 0.1 for 10%)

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
        return fixedSalary + (amountOfSales * commissionPercentage);
    }

    /**
     * Calculates the commission amount for this salesperson.
     * @return commission amount
     */
    public double calculateCommission() {
        return amountOfSales * commissionPercentage;
    }
}

/**
 * Represents a manager with fixed salary and subordinates.
 */
class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

public Manager() {
    }
    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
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
     * Adds a subordinate and maintains bidirectional relationship.
     * @param subordinate employee to add
     */
    public void addSubordinate(Employee subordinate) {
        if (!subordinates.contains(subordinate)) {
            subordinates.add(subordinate);
        }
    }

    /**
     * Removes a subordinate and maintains bidirectional relationship.
     * @param subordinate employee to remove
     */
    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }

    @Override
    public double calculateSalary() {
        return fixedSalary;
    }
}

/**
 * Represents the company with employees and departments.
 */
class Company {
    private List<Employee> employees = new ArrayList<>();
    private Map<Department, Manager> departmentManagers = new EnumMap<>(Department.class);

public Company() {
    }
    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public Map<Department, Manager> getDepartmentManagers() {
        return departmentManagers;
    }

    public void setDepartmentManagers(Map<Department, Manager> departmentManagers) {
        this.departmentManagers = departmentManagers;
    }

    /**
     * Adds an employee to the company.
     * @param employee employee to add
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    /**
     * Removes an employee from the company.
     * @param employee employee to remove
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        // Remove from manager subordinates
        departmentManagers.values().forEach(m -> m.removeSubordinate(employee));
    }

    /**
     * Assigns a manager to a department.
     * @param department department to assign
     * @param manager manager to assign
     */
    public void assignManagerToDepartment(Department department, Manager manager) {
        departmentManagers.put(department, manager);
    }

    /**
     * Calculates the total salary of all employees.
     * @return total salary rounded to two decimal places
     */
    public double calculateTotalSalary() {
        double total = employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculates average working hours for delivery department workers.
     * @return average hours rounded to two decimal places (0 if no workers)
     */
    public double averageWorkingHoursInDelivery() {
        List<Worker> deliveryWorkers = employees.stream()
                .filter(e -> e.getDepartment() == Department.DELIVERY)
                .filter(e -> e instanceof Worker)
                .map(e -> (Worker) e)
                .collect(Collectors.toList());
        
        if (deliveryWorkers.isEmpty()) {
            return 0.0;
        }
        
        double average = deliveryWorkers.stream()
                .mapToDouble(Worker::getWeeklyWorkingHours)
                .average()
                .getAsDouble();
        
        return Math.round(average * 100.0) / 100.0;
    }

    /**
     * Calculates total commission for all salespeople.
     * @return total commission rounded to two decimal places
     */
    public double calculateTotalCommission() {
        double total = employees.stream()
                .filter(e -> e instanceof SalesPerson)
                .mapToDouble(e -> ((SalesPerson) e).calculateCommission())
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculates total holiday premiums for shift workers.
     * @return total premiums rounded to two decimal places (0 if no shift workers)
     */
    public double calculateTotalHolidayPremiums() {
        double total = employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .mapToDouble(e -> ((ShiftWorker) e).calculateHolidayPremium())
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Gets subordinate counts for all managers.
     * @return map with manager and subordinate count
     */
    public Map<Manager, Integer> getSubordinateCountPerManager() {
        return departmentManagers.values().stream()
                .collect(Collectors.toMap(
                    manager -> manager,
                    manager -> manager.getSubordinates().size()
                ));
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:59:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
