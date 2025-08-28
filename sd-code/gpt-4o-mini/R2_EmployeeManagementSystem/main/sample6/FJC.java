import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee in the company.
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
    private boolean isShiftWorker;

    public Worker(String name, String department, String dateOfBirth, String socialInsuranceNumber, double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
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

    public boolean isShiftWorker() {
        return isShiftWorker;
    }

    public void setShiftWorker(boolean shiftWorker) {
        isShiftWorker = shiftWorker;
    }

    /**
     * Calculate the salary of the worker.
     * @return The salary of the worker, including holiday premiums if applicable.
     */
    @Override
    public double calculateSalary() {
        double baseSalary = weeklyWorkingHours * hourlyRate;
        double holidayPremiums = isShiftWorker ? (0.1 * baseSalary) : 0; // Example premium calculation
        return Math.round((baseSalary + holidayPremiums) * 100.0) / 100.0; // Retain two decimal places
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
    public SalesPerson(String name, String department, String dateOfBirth, String socialInsuranceNumber, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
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

    /**
     * Calculate the salary of the salesperson.
     * @return The salary of the salesperson.
     */
    @Override
    public double calculateSalary() {
        double commission = amountOfSales * commissionPercentage;
        return Math.round((fixedSalary + commission) * 100.0) / 100.0; // Retain two decimal places
    }
}

/**
 * Represents a manager in the company.
 */
class Manager extends Employee {
    private double fixedSalary;
    private List<Employee> subordinates;
    private String position;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String department, String dateOfBirth, String socialInsuranceNumber, double fixedSalary, String position) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.position = position;
        this.subordinates = new ArrayList<>();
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

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    /**
     * Calculate the salary of the manager.
     * @return The salary of the manager.
     */
    @Override
    public double calculateSalary() {
        return Math.round(fixedSalary * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Get the number of direct subordinate employees.
     * @return The count of direct subordinates.
     */
    public int getNumberOfSubordinates() {
        return subordinates.size();
    }
}

/**
 * Represents a department in the company.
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

    public void addEmployee(Employee employee) {
        employees.add(employee);
        if (employee instanceof Manager) {
            ((Manager) employee).addSubordinate(employee);
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (employee instanceof Manager) {
            ((Manager) employee).removeSubordinate(employee);
        }
    }

    /**
     * Calculate the total salary of all employees in the department.
     * @return The total salary of all employees in the department.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return Math.round(totalSalary * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Find the average working hours per week for all workers in the delivery department.
     * @return The average working hours, or 0 if no workers in delivery.
     */
    public double findAverageWorkingHours() {
        double totalHours = 0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && "Delivery".equals(getName())) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                workerCount++;
            }
        }
        return workerCount == 0 ? 0 : Math.round((totalHours / workerCount) * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Determine the total commission amount for all salespeople in the department.
     * @return Total commission of all salespeople.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                totalCommission += ((SalesPerson) employee).getAmountOfSales() * ((SalesPerson) employee).getCommissionPercentage();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the department.
     * @return Total holiday premiums of all shift workers.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                totalPremiums += ((Worker) employee).calculateSalary() * 0.1; // Example premium calculation
            }
        }
        return totalPremiums; // Already retained two decimal places in Worker salary calculation
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:31:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
