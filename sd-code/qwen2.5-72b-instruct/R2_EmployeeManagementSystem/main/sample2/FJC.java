import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all employees.
 */
class Employee {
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
}

/**
 * Worker class extends Employee.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;

    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, String department,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
    }

    // Getters and Setters
    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public void setWeeklyWorkingHours(double weeklyWorkingHours) { this.weeklyWorkingHours = weeklyWorkingHours; }
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
    public boolean isShiftWorker() { return isShiftWorker; }
    public void setShiftWorker(boolean shiftWorker) { isShiftWorker = shiftWorker; }

    /**
     * Calculate the salary of a worker.
     * @return The total salary including holiday premiums for shift workers.
     */
    public double calculateSalary() {
        double baseSalary = weeklyWorkingHours * hourlyRate;
        double holidayPremium = isShiftWorker ? 100 : 0; // Example premium
        return Math.round((baseSalary + holidayPremium) * 100.0) / 100.0;
    }
}

/**
 * SalesPerson class extends Employee.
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
     * @return The total salary including commission.
     */
    public double calculateSalary() {
        double commission = amountOfSales * (commissionPercentage / 100);
        return Math.round((fixedSalary + commission) * 100.0) / 100.0;
    }
}

/**
 * Manager class extends Employee.
 */
class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates;

    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, String department,
                   double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public List<Employee> getSubordinates() { return subordinates; }

    /**
     * Add a subordinate to the manager.
     * @param subordinate The employee to add as a subordinate.
     */
    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
    }

    /**
     * Remove a subordinate from the manager.
     * @param subordinate The employee to remove as a subordinate.
     */
    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }

    /**
     * Calculate the salary of a manager.
     * @return The fixed salary of the manager.
     */
    public double calculateSalary() {
        return Math.round(fixedSalary * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinates.
     * @return The count of direct subordinates.
     */
    public int getSubordinateCount() {
        return subordinates.size();
    }
}

/**
 * Department class represents a department in the company.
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
 * Company class represents the entire company.
 */
class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    // Getters and Setters
    public List<Department> getDepartments() { return departments; }

    /**
     * Add a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Remove a department from the company.
     * @param department The department to remove.
     */
    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof Worker) {
                    totalSalary += ((Worker) employee).calculateSalary();
                } else if (employee instanceof SalesPerson) {
                    totalSalary += ((SalesPerson) employee).calculateSalary();
                } else if (employee instanceof Manager) {
                    totalSalary += ((Manager) employee).calculateSalary();
                }
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Find the average working hours per week for all workers in the delivery department.
     * @return The average working hours rounded to two decimal places.
     */
    public double findAverageWorkingHoursInDelivery() {
        double totalHours = 0;
        int workerCount = 0;
        for (Department department : departments) {
            if ("Delivery".equalsIgnoreCase(department.getName())) {
                for (Employee employee : department.getEmployees()) {
                    if (employee instanceof Worker) {
                        totalHours += ((Worker) employee).getWeeklyWorkingHours();
                        workerCount++;
                    }
                }
            }
        }
        return workerCount > 0 ? Math.round((totalHours / workerCount) * 100.0) / 100.0 : 0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return The total commission rounded to two decimal places.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof SalesPerson) {
                    SalesPerson salesPerson = (SalesPerson) employee;
                    totalCommission += salesPerson.getAmountOfSales() * (salesPerson.getCommissionPercentage() / 100);
                }
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums rounded to two decimal places.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                    totalPremiums += 100; // Example premium
                }
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:38:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
