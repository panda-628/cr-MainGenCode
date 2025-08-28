import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing an Employee in the company.
 */
abstract class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;

public Employee() {
    }
    public Employee(String name, String dateOfBirth, String socialInsuranceNumber, Department department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    /**
     * Abstract method to calculate salary for each employee type.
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

    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, Department department,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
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
     * Calculate the salary for the worker.
     * @return The total salary including holiday premiums if applicable.
     */
    @Override
    public double calculateSalary() {
        double salary = weeklyWorkingHours * hourlyRate;
        if (isShiftWorker) {
            salary += calculateHolidayPremiums(weeklyWorkingHours);
        }
        return Math.round(salary * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Calculate holiday premiums for shift workers.
     * @param hours The number of hours worked.
     * @return The total holiday premiums.
     */
    private double calculateHolidayPremiums(double hours) {
        // Assuming some logic to calculate holiday premiums
        return hours * 1.5; // Example: 50% premium on hours worked
    }
}

/**
 * Represents a salesperson in the company.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, String dateOfBirth, String socialInsuranceNumber, Department department,
                       double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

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

    /**
     * Calculate the salary for the salesperson.
     * @return The total salary including commissions.
     */
    @Override
    public double calculateSalary() {
        double commission = amountOfSales * commissionPercentage / 100;
        return Math.round((fixedSalary + commission) * 100.0) / 100.0; // Retain two decimal places
    }
}

/**
 * Represents a manager in the company.
 */
class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates;

    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, Department department,
                   double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

public Manager() {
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
     * Calculate the salary for the manager.
     * @return The salary of the manager.
     */
    @Override
    public double calculateSalary() {
        return Math.round(fixedSalary * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Get the number of direct subordinates.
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
        employee.setDepartment(this);
        if (manager != null) {
            manager.addSubordinate(employee);
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (manager != null) {
            manager.removeSubordinate(employee);
        }
    }

    /**
     * Calculate total salary for all employees in the department.
     * @return Total salary of employees in the department.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return Math.round(totalSalary * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Find average working hours per week for all workers in the department.
     * @return Average weekly working hours, or 0 if no workers.
     */
    public double findAverageWorkingHours() {
        double totalHours = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                count++;
            }
        }
        return count > 0 ? Math.round((totalHours / count) * 100.0) / 100.0 : 0.0; // Retain two decimal places
    }
}

/**
 * Represents the company containing multiple departments.
 */
class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculate total salaries of all employees in the company.
     * @return Total salaries of all employees.
     */
    public double calculateTotalSalaries() {
        double totalSalaries = 0;
        for (Department department : departments) {
            totalSalaries += department.calculateTotalSalary();
        }
        return Math.round(totalSalaries * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Calculate total commission for all salespeople in the company.
     * @return Total commission amount.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof SalesPerson) {
                    totalCommission += ((SalesPerson) employee).getAmountOfSales() * 
                                       ((SalesPerson) employee).getCommissionPercentage() / 100;
                }
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return Total holiday premiums.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                    totalPremiums += ((Worker) employee).calculateSalary() - ( ((Worker) employee).getWeeklyWorkingHours() * ((Worker) employee).getHourlyRate() );
                }
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0; // Retain two decimal places
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:53:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
