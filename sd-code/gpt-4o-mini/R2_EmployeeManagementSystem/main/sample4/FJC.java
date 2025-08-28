import java.util.ArrayList;
import java.util.List;

/**
 * Represents a general employee with common attributes.
 */
class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;

    // Getters and setters
public Employee() {
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) {
        this.department = department;
        if (!department.getEmployees().contains(this)) {
            department.addEmployee(this);
        }
    }
}

/**
 * Represents a worker with specific attributes.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;

    // Getters and setters
    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public void setWeeklyWorkingHours(double weeklyWorkingHours) { this.weeklyWorkingHours = weeklyWorkingHours; }

    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }

    public boolean isShiftWorker() { return isShiftWorker; }
    public void setShiftWorker(boolean shiftWorker) { isShiftWorker = shiftWorker; }

    /**
     * Calculate the weekly salary of the worker.
     * @return The calculated weekly salary.
     */
    public double calculateSalary() {
        double salary = weeklyWorkingHours * hourlyRate;
        if (isShiftWorker) {
            salary += calculateHolidayPremium();
        }
        return salary;
    }

    /**
     * Calculate holiday premiums for shift workers.
     * @return The holiday premium amount.
     */
    private double calculateHolidayPremium() {
        // Assuming a fixed amount for simplicity
        return 50.0; // Placeholder for holiday premium
    }
}

/**
 * Represents a salesperson with specific attributes.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and setters
public SalesPerson() {
    }
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    /**
     * Calculate the total salary of the salesperson.
     * @return The total salary including commissions.
     */
    public double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage);
    }
}

/**
 * Represents a manager who manages subordinates.
 */
class Manager extends Employee {
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    // Getters and setters
public Manager() {
    }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public List<Employee> getSubordinates() { return subordinates; }

    /**
     * Add a subordinate employee to the manager.
     * @param employee The employee to be added as a subordinate.
     */
    public void addSubordinate(Employee employee) {
        if (!subordinates.contains(employee)) {
            subordinates.add(employee);
            employee.setDepartment(null); // Clear department reference if needed
        }
    }

    /**
     * Get the number of direct subordinates for this manager.
     * @return The count of direct subordinates.
     */
    public int getNumberOfSubordinates() {
        return subordinates.size();
    }

    /**
     * Calculate the salary of the manager.
     * @return The salary of the manager.
     */
    public double calculateSalary() {
        return 0; // Placeholder, should be set based on some fixed logic
    }
}

/**
 * Represents a department which holds employees.
 */
class Department {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private Manager manager;

    // Getters and setters
public Department() {
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Employee> getEmployees() { return employees; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) {
        this.manager = manager;
        if (!employees.contains(manager)) {
            addEmployee(manager);
        }
    }

    /**
     * Add an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this); // Set back-reference
        }
    }

    /**
     * Calculate total salary of all employees in the department.
     * @return Total salary rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalSalary += ((Worker) employee).calculateSalary();
            } else if (employee instanceof SalesPerson) {
                totalSalary += ((SalesPerson) employee).calculateSalary();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).calculateSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Calculate average working hours of workers in the delivery department.
     * @return Average working hours rounded to two decimal places.
     */
    public double calculateAverageWorkingHours() {
        double totalHours = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                count++;
            }
        }
        return count > 0 ? Math.round((totalHours / count) * 100.0) / 100.0 : 0;
    }

    /**
     * Calculate total commission for all salespeople in the department.
     * @return Total commission rounded to two decimal places.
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
     * Calculate total holiday premiums for all shift workers in the department.
     * @return Total holiday premium rounded to two decimal places.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremium = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                totalPremium += ((Worker) employee).calculateHolidayPremium();
            }
        }
        return Math.round(totalPremium * 100.0) / 100.0; // Retain two decimal places
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:08:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R2_EmployeeManagementSystem_sample4\src\FJC.java:229: 错误: calculateHolidayPremium() 在 Worker 中是 private 访问控制
                totalPremium += ((Worker) employee).calculateHolidayPremium();
                                                   ^
1 个错误
=== END COMPILE LOG ===*/
