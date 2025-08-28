import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;
    private String department;
    private String dateOfBirth;
    private String sin;
    private Manager manager;

public Employee() {
    }
    public Employee(String name, String department, String dateOfBirth, String sin) {
        this.name = name;
        this.department = department;
        this.dateOfBirth = dateOfBirth;
        this.sin = sin;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getSin() { return sin; }
    public void setSin(String sin) { this.sin = sin; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }
}

/**
 * Represents a worker who may be a shift worker or non-shift worker.
 */
class Worker extends Employee {
    private double weeklyWorkingHour;
    private double hourlyRate;

public Worker() {
    }
    public Worker(String name, String department, String dateOfBirth, String sin, double weeklyWorkingHour, double hourlyRate) {
        super(name, department, dateOfBirth, sin);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRate = hourlyRate;
    }

    // Getters and setters
    public double getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(double weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }

    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
}

/**
 * Represents a shift worker who may receive holiday premiums.
 */
class ShiftWorker extends Worker {
    private double holidayPremiums;

public ShiftWorker() {
    }
    public ShiftWorker(String name, String department, String dateOfBirth, String sin, double weeklyWorkingHour, double hourlyRate, double holidayPremiums) {
        super(name, department, dateOfBirth, sin, weeklyWorkingHour, hourlyRate);
        this.holidayPremiums = holidayPremiums;
    }

    // Getters and setters
    public double getHolidayPremiums() { return holidayPremiums; }
    public void setHolidayPremiums(double holidayPremiums) { this.holidayPremiums = holidayPremiums; }
}

/**
 * Represents a non-shift worker.
 */
class NonShiftWorker extends Worker {
public NonShiftWorker() {
    }
    public NonShiftWorker(String name, String department, String dateOfBirth, String sin, double weeklyWorkingHour, double hourlyRate) {
        super(name, department, dateOfBirth, sin, weeklyWorkingHour, hourlyRate);
    }
}

/**
 * Represents a sales person with commission information.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, String department, String dateOfBirth, String sin, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, department, dateOfBirth, sin);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and setters
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }
}

/**
 * Represents a manager with subordinates.
 */
class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String department, String dateOfBirth, String sin, double fixedSalary, String position) {
        super(name, department, dateOfBirth, sin);
        this.fixedSalary = fixedSalary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and setters
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public List<Employee> getSubordinates() { return subordinates; }

    public void addSubordinate(Employee employee) {
        this.subordinates.add(employee);
        employee.setManager(this);
    }
}

/**
 * Represents a department managed by a manager.
 */
class Department {
    private String name;
    private Manager manager;

public Department() {
    }
    public Department(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }
}

/**
 * Represents the company managing employees and departments.
 */
class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    // Getters and setters
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    /**
     * Adds an employee to the company.
     * @param employee the employee to add
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    /**
     * Adds a department to the company.
     * @param department the department to add
     */
    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return the total salary rounded to two decimal places
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                total += worker.getWeeklyWorkingHour() * worker.getHourlyRate();
                if (employee instanceof ShiftWorker) {
                    ShiftWorker shiftWorker = (ShiftWorker) employee;
                    total += shiftWorker.getHolidayPremiums();
                }
            } else if (employee instanceof SalesPerson) {
                SalesPerson salesPerson = (SalesPerson) employee;
                total += salesPerson.getFixedSalary() + (salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage());
            } else if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                total += manager.getFixedSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds the average working hours per week for workers in the delivery department.
     * @return the average hours rounded to two decimal places, or 0 if no workers
     */
    public double findAverageWorkingHoursDelivery() {
        double totalHours = 0.0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && employee.getDepartment().equals("delivery")) {
                Worker worker = (Worker) employee;
                totalHours += worker.getWeeklyWorkingHour();
                workerCount++;
            }
        }
        if (workerCount == 0) {
            return 0.0;
        }
        return Math.round((totalHours / workerCount) * 100.0) / 100.0;
    }

    /**
     * Calculates the total commission amount for all salespeople.
     * @return the total commission rounded to two decimal places
     */
    public double calculateTotalCommission() {
        double totalCommission = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                SalesPerson salesPerson = (SalesPerson) employee;
                totalCommission += salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculates the total holiday premiums paid to shift workers.
     * @return the total premiums rounded to two decimal places, or 0 if none
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                ShiftWorker shiftWorker = (ShiftWorker) employee;
                totalPremiums += shiftWorker.getHolidayPremiums();
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Gets the number of direct subordinate employees for a manager.
     * @param manager the manager to check
     * @return the number of subordinates
     */
    public int getNumberOfSubordinates(Manager manager) {
        return manager.getSubordinates().size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:12:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
