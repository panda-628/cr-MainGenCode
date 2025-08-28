import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee in the company. This is an abstract class that other employee types extend.
 */
abstract class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;

public Employee() {
    }
    public Employee(String name, String dateOfBirth, String socialInsuranceNumber) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public abstract double calculateSalary();
}

/**
 * Represents a worker who may be a shift worker or non-shift worker.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShift;
    private double holidayPremium;

    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, 
                  double weeklyWorkingHours, double hourlyRate, boolean isShift, double holidayPremium) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShift = isShift;
        this.holidayPremium = holidayPremium;
    }

    // Getters and setters
public Worker() {
    }
    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public void setWeeklyWorkingHours(double weeklyWorkingHours) { this.weeklyWorkingHours = weeklyWorkingHours; }
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
    public boolean isShift() { return isShift; }
    public void setShift(boolean shift) { isShift = shift; }
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    @Override
    public double calculateSalary() {
        return (weeklyWorkingHours * hourlyRate) + holidayPremium;
    }
}

/**
 * Represents a salesperson with fixed salary and commission details.
 */
class Salesperson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public Salesperson(String name, String dateOfBirth, String socialInsuranceNumber, 
                       double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and setters
public Salesperson() {
    }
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
 * Represents a manager who oversees other employees and a department.
 */
class Manager extends Employee {
    private double fixedSalary;
    private List<Employee> subordinates;
    private String position;
    private Department department;

    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, 
                   double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.subordinates = new ArrayList<>();
        this.position = position;
    }

    // Getters and setters
public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }
    public List<Employee> getSubordinates() { return subordinates; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    @Override
    public double calculateSalary() {
        return fixedSalary;
    }

    /**
     * Adds an employee as a subordinate and sets their department to this manager's department.
     * @param employee the employee to add as subordinate
     */
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
        employee.setDepartment(this.department);
    }

    /**
     * Removes an employee from the subordinates list.
     * @param employee the employee to remove
     */
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    /**
     * Gets the number of direct subordinates.
     * @return the count of subordinates
     */
    public int getNumberOfDirectSubordinates() {
        return subordinates.size();
    }
}

/**
 * Represents a department within the company, which has a manager and a name.
 */
class Department {
    private String name;
    private Manager manager;

public Department() {
        this.manager = null;
    }
    public Department(String name) {
        this.name = name;
        this.manager = null;
    }

    // Getters and setters
    public String getName() { return name; }
    public Manager getManager() { return manager; }
    public void setManager(Manager manager) {
        this.manager = manager;
        if (manager != null) {
            manager.setDepartment(this);
        }
    }
}

/**
 * Represents the company which contains employees and departments.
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
     * @return the total salary with two decimal places
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee employee : employees) {
            total += employee.calculateSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds the average working hours per week for all workers in the delivery department.
     * @return the average hours, or 0.0 if there are no workers in the delivery department
     */
    public double findAverageWorkingHours() {
        double totalHours = 0.0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                if (worker.getDepartment() != null && worker.getDepartment().getName().equals("delivery")) {
                    totalHours += worker.getWeeklyWorkingHours();
                    workerCount++;
                }
            }
        }
        if (workerCount == 0) {
            return 0.0;
        }
        double average = totalHours / workerCount;
        return Math.round(average * 100.0) / 100.0;
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return the total commission with two decimal places
     */
    public double calculateTotalCommission() {
        double total = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Salesperson) {
                Salesperson salesperson = (Salesperson) employee;
                total += salesperson.getAmountOfSales() * salesperson.getCommissionPercentage();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return the total holiday premiums with two decimal places
     */
    public double calculateTotalHolidayPremiums() {
        double total = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                if (worker.isShift()) {
                    total += worker.getHolidayPremium();
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Gets the number of direct subordinate employees for each manager.
     * @param manager the manager to get subordinates count for
     * @return the number of direct subordinates
     */
    public int getNumberOfDirectSubordinates(Manager manager) {
        return manager.getNumberOfDirectSubordinates();
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:16:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
