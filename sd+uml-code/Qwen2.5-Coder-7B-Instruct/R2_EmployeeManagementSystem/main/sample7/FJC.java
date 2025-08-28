import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Company class managing the employees and departments.
 */
 class Company {
    private List<Employee> employees;
    private List<Department> departments;

    /**
     * Constructor for Company.
     */
    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        return employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The total commission rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        return employees.stream()
                .filter(employee -> employee instanceof SalesPeople)
                .mapToDouble(employee -> ((SalesPeople) employee).getTotalCommission())
                .sum();
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        return employees.stream()
                .filter(employee -> employee instanceof ShiftWorker)
                .mapToDouble(employee -> ((ShiftWorker) employee).getHolidayPremium())
                .sum();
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

/**
 * Department class managing employees and a manager.
 */
 class Department {
    private DepartmentType type;
    private List<Employee> employees;
    private Manager manager;

    /**
     * Constructor for Department.
     * @param type The type of the department.
     */
    public Department(DepartmentType type) {
        this.type = type;
        this.employees = new ArrayList<>();
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    /**
     * Sets the manager of the department.
     * @param manager The manager to be set.
     */
    public void setManager(Manager manager) {
        this.manager = manager;
    }

    /**
     * Calculates the average working hours per week for all workers in the department.
     * @return The average working hours rounded to two decimal places, or 0 if no workers.
     */
    public double getAverageWorkerWorkingHours() {
        List<Worker> workers = employees.stream()
                .filter(employee -> employee instanceof Worker)
                .map(employee -> (Worker) employee)
                .toList();

        if (workers.isEmpty()) {
            return 0;
        }

        return workers.stream()
                .mapToInt(Worker::getWeeklyWorkingHour)
                .average()
                .orElse(0);
    }
}

/**
 * Employee abstract class with basic employee information.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    /**
     * Constructor for Employee.
     * @param department The department of the employee.
     * @param name The name of the employee.
     * @param birthDate The birth date of the employee.
     * @param socialInsuranceNumber The social insurance number of the employee.
     */
    public Employee(String department, String name, Date birthDate, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    /**
     * Calculates the salary of the employee.
     * @return The salary.
     */
    public abstract double calculateSalary();
}

/**
 * Manager class extending Employee with manager specific information.
 */
 class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    /**
     * Constructor for Manager.
     * @param department The department of the manager.
     * @param name The name of the manager.
     * @param birthDate The birth date of the manager.
     * @param socialInsuranceNumber The social insurance number of the manager.
     * @param salary The salary of the manager.
     * @param position The position of the manager.
     */
    public Manager(String department, String name, Date birthDate, String socialInsuranceNumber, double salary, String position) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    /**
     * Adds a subordinate to the manager.
     * @param subordinate The subordinate to be added.
     */
    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
    }

    /**
     * Gets the number of direct subordinate employees for the manager.
     * @return The number of subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    /**
     * Calculates the salary of the manager.
     * @return The salary.
     */
    @Override
    public double calculateSalary() {
        return salary;
    }
}

/**
 * SalesPeople class extending Employee with salesperson specific information.
 */
 class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    /**
     * Constructor for SalesPeople.
     * @param department The department of the salesperson.
     * @param name The name of the salesperson.
     * @param birthDate The birth date of the salesperson.
     * @param socialInsuranceNumber The social insurance number of the salesperson.
     * @param salary The salary of the salesperson.
     * @param amountOfSales The amount of sales made by the salesperson.
     * @param commissionPercentage The commission percentage of the salesperson.
     */
    public SalesPeople(String department, String name, Date birthDate, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    /**
     * Calculates the total commission for the salesperson.
     * @return The total commission.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }

    /**
     * Calculates the salary of the salesperson.
     * @return The salary.
     */
    @Override
    public double calculateSalary() {
        return salary + getTotalCommission();
    }
}

/**
 * Worker abstract class extending Employee with worker specific information.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    /**
     * Constructor for Worker.
     * @param department The department of the worker.
     * @param name The name of the worker.
     * @param birthDate The birth date of the worker.
     * @param socialInsuranceNumber The social insurance number of the worker.
     * @param weeklyWorkingHour The weekly working hours of the worker.
     * @param hourlyRates The hourly rates of the worker.
     */
    public Worker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    /**
     * Gets the weekly working hours of the worker.
     * @return The weekly working hours.
     */
    public int getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    /**
     * Gets the hourly rates of the worker.
     * @return The hourly rates.
     */
    public double getHourlyRates() {
        return hourlyRates;
    }

    /**
     * Calculates the salary of the worker.
     * @return The salary.
     */
    @Override
    public abstract double calculateSalary();
}

/**
 * ShiftWorker class extending Worker with shift worker specific information.
 */
 class ShiftWorker extends Worker {
    private double holidayPremium;

    /**
     * Constructor for ShiftWorker.
     * @param department The department of the shift worker.
     * @param name The name of the shift worker.
     * @param birthDate The birth date of the shift worker.
     * @param socialInsuranceNumber The social insurance number of the shift worker.
     * @param weeklyWorkingHour The weekly working hours of the shift worker.
     * @param hourlyRates The hourly rates of the shift worker.
     * @param holidayPremium The holiday premium of the shift worker.
     */
    public ShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    /**
     * Gets the holiday premium of the shift worker.
     * @return The holiday premium.
     */
    public double getHolidayPremium() {
        return holidayPremium;
    }

    /**
     * Calculates the salary of the shift worker.
     * @return The salary.
     */
    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHour() * getHourlyRates() + getHolidayPremium();
    }
}

/**
 * OffShiftWorker class extending Worker with off-shift worker specific information.
 */
 class OffShiftWorker extends Worker {
    /**
     * Constructor for OffShiftWorker.
     * @param department The department of the off-shift worker.
     * @param name The name of the off-shift worker.
     * @param birthDate The birth date of the off-shift worker.
     * @param socialInsuranceNumber The social insurance number of the off-shift worker.
     * @param weeklyWorkingHour The weekly working hours of the off-shift worker.
     * @param hourlyRates The hourly rates of the off-shift worker.
     */
    public OffShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
    }

    /**
     * Calculates the salary of the off-shift worker.
     * @return The salary.
     */
    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHour() * getHourlyRates();
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:28:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
