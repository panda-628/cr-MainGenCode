import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.stream.Collectors;

/**
 * Represents an abstract Employee with common attributes.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;
    private Manager manager;

    public Employee(String department, String name, Date birthDate, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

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

    // Abstract method for salary calculation
    public abstract double calculateSalary();

    // Method to add this employee to a department
    public void addToDepartment(Department department) {
        department.addEmployee(this);
        this.setDepartment(department.getType().toString());
    }
}

/**
 * Represents a Manager who extends Employee.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    public Manager(String department, String name, Date birthDate, String socialInsuranceNumber, double salary, String position) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public List<Employee> getSubordinates() { return subordinates; }
    public void setSubordinates(List<Employee> subordinates) { this.subordinates = subordinates; }

    // Method to add subordinate
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
        employee.setManager(this);
    }

    // Method to calculate number of direct subordinates
    public int getDirectSubordinateCount() {
        return subordinates.size();
    }

    @Override
    public double calculateSalary() {
        return this.salary;
    }
}

/**
 * Represents a SalesPerson who extends Employee.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPeople(String department, String name, Date birthDate, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    // Method to calculate total commission
    public double calculateTotalCommission() {
        return this.amountOfSales * this.commissionPercentage;
    }

    @Override
    public double calculateSalary() {
        return this.salary + this.calculateTotalCommission();
    }
}

/**
 * Represents a Worker who extends Employee.
 */
abstract class Worker extends Employee {
    protected int weeklyWorkingHour;
    protected double hourlyRates;

    public Worker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    // Getters and Setters
    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }
    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }
}

/**
 * Represents a ShiftWorker who extends Worker.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    // Getters and Setters
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    @Override
    public double calculateSalary() {
        return super.getWeeklyWorkingHour() * super.getHourlyRates() + this.holidayPremium;
    }
}

/**
 * Represents an OffShiftWorker who extends Worker.
 */
class OffShiftWorker extends Worker {
    public OffShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
    }

    @Override
    public double calculateSalary() {
        return super.getWeeklyWorkingHour() * super.getHourlyRates();
    }
}

/**
 * Represents a Department within the company.
 */
class Department {
    private DepartmentType type;
    private List<Employee> employees;

    public Department(DepartmentType type) {
        this.type = type;
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
    public DepartmentType getType() { return type; }
    public void setType(DepartmentType type) { this.type = type; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    // Method to add an employee to the department
    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setDepartment(this.type.toString());
    }

    // Method to calculate average working hours for workers in the department
    public double getAverageWorkerWorkingHours() {
        List<Worker> workers = employees.stream()
                .filter(e -> e instanceof Worker)
                .map(e -> (Worker) e)
                .collect(Collectors.toList());

        if (workers.isEmpty()) {
            return 0.0;
        }

        double totalHours = workers.stream()
                .mapToInt(Worker::getWeeklyWorkingHour)
                .sum();

        return Math.round(totalHours / workers.size() * 100.0) / 100.0;
    }
}

/**
 * Represents the Company, which manages Employees and Departments.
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
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    // Method to add an employee to the company
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    // Method to add a department to the company
    public void addDepartment(Department department) {
        departments.add(department);
    }

    // Method to calculate total employee salary
    public double calculateTotalEmployeeSalary() {
        return employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
    }

    // Method to calculate total sales people commission
    public double calculateTotalSalesPeopleCommission() {
        return employees.stream()
                .filter(e -> e instanceof SalesPeople)
                .mapToDouble(e -> ((SalesPeople) e).calculateTotalCommission())
                .sum();
    }

    // Method to calculate total shift worker holiday premiums
    public double calculateTotalShiftWorkerHolidayPremiums() {
        Department deliveryDept = departments.stream()
                .filter(d -> d.getType() == DepartmentType.DELIVERY)
                .findFirst()
                .orElse(null);

        if (deliveryDept == null) {
            return 0.0;
        }

        List<ShiftWorker> shiftWorkers = deliveryDept.getEmployees().stream()
                .filter(e -> e instanceof ShiftWorker)
                .map(e -> (ShiftWorker) e)
                .collect(Collectors.toList());

        if (shiftWorkers.isEmpty()) {
            return 0.0;
        }

        double totalPremiums = shiftWorkers.stream()
                .mapToDouble(ShiftWorker::getHolidayPremium)
                .sum();

        return Math.round(totalPremiums * 100.0) / 100.0;
    }
}

// Enum for Department types
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}
/*=== COMPILE LOG ===
2025-06-28 18:10:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
