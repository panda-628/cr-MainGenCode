import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee in the company.
 */
abstract class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;

public Employee() {
    }
    public Employee(String name, String dateOfBirth, String socialInsuranceNumber) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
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

    public abstract double calculateSalary();

    public abstract String getEmployeeType();
}

/**
 * Represents a worker in the company.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;

    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
        super(name, dateOfBirth, socialInsuranceNumber);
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

    public void setShiftWorker(boolean isShiftWorker) {
        this.isShiftWorker = isShiftWorker;
    }

    /**
     * Calculates the salary for the worker based on their hours and rate.
     * @return The calculated salary with holiday premiums if applicable, rounded to two decimal places.
     */
    @Override
    public double calculateSalary() {
        double holidayPremium = isShiftWorker ? 50.0 : 0.0; // Example premium
        return Math.round((weeklyWorkingHours * hourlyRate + holidayPremium) * 100.0) / 100.0;
    }

    @Override
    public String getEmployeeType() {
        return "Worker";
    }
}

/**
 * Represents a salesperson in the company.
 */
class SalesPerson extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, String dateOfBirth, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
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
     * Calculates the salary for the salesperson based on their base salary and sales commission.
     * @return The calculated salary rounded to two decimal places.
     */
    @Override
    public double calculateSalary() {
        return Math.round((salary + amountOfSales * commissionPercentage) * 100.0) / 100.0;
    }

    @Override
    public String getEmployeeType() {
        return "SalesPerson";
    }
}

/**
 * Represents a manager in the company.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, double salary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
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
     * Calculates the salary for the manager based on their fixed salary.
     * @return The manager's salary rounded to two decimal places.
     */
    @Override
    public double calculateSalary() {
        return Math.round(salary * 100.0) / 100.0;
    }

    /**
     * Gets the number of direct subordinate employees for the manager.
     * @return The number of direct subordinates.
     */
    public int getNumberOfSubordinates() {
        return subordinates.size();
    }

    @Override
    public String getEmployeeType() {
        return "Manager";
    }
}

/**
 * Represents a department in the company.
 */
class Department {
    private String name;
    private List<Employee> employees;

public Department() {
        this.employees = new ArrayList<>();
    }
    public Department(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }
}

/**
 * Represents the company that manages employees and their salaries.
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
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Finds the average working hours per week for all workers in the delivery department.
     * @param department The department to check for workers.
     * @return The average working hours rounded to two decimal places, or 0 if no workers.
     */
    public double averageWorkingHoursInDepartment(Department department) {
        double totalHours = 0.0;
        int workerCount = 0;

        for (Employee employee : department.getEmployees()) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                workerCount++;
            }
        }

        return workerCount > 0 ? Math.round((totalHours / workerCount) * 100.0) / 100.0 : 0.0;
    }

    /**
     * Determines the total commission amount for all salespeople in the company.
     * @return The total commission rounded to two decimal places.
     */
    public double totalCommissionForSalesPeople() {
        double totalCommission = 0.0;

        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                totalCommission += ((SalesPerson) employee).getAmountOfSales() * ((SalesPerson) employee).getCommissionPercentage();
            }
        }

        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculates total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums rounded to two decimal places.
     */
    public double totalHolidayPremiumsForShiftWorkers() {
        double totalPremiums = 0.0;

        for (Employee employee : employees) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                totalPremiums += 50.0; // Example premium amount for simplicity
            }
        }

        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Gets the number of direct subordinate employees for each manager.
     * @return A list of integers representing the number of subordinates for each manager.
     */
    public List<Integer> getSubordinateCountsForManagers() {
        List<Integer> subordinateCounts = new ArrayList<>();

        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                subordinateCounts.add(((Manager) employee).getNumberOfSubordinates());
            }
        }

        return subordinateCounts;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:23:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
