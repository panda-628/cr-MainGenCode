import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing an employee.
 */
class Employee {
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

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}

/**
 * Class representing a worker.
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
        double holidayPremium = isShiftWorker ? baseSalary * 0.2 : 0; // Assuming 20% premium
        return Math.round((baseSalary + holidayPremium) * 100.0) / 100.0;
    }
}

/**
 * Class representing a salesperson.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, String dateOfBirth, String socialInsuranceNumber, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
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
 * Class representing a manager.
 */
class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, String position) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public List<Employee> getSubordinates() { return subordinates; }

    /**
     * Add a subordinate to the manager.
     * @param subordinate The employee to add as a subordinate.
     */
    public void addSubordinate(Employee subordinate) {
        if (!subordinates.contains(subordinate)) {
            subordinates.add(subordinate);
        }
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
        return Math.round(getFixedSalary() * 100.0) / 100.0;
    }

    public double getFixedSalary() {
        // Assuming a fixed salary for managers
        return 5000.0;
    }
}

/**
 * Class representing a department.
 */
class Department {
    private String name;
    private Manager manager;

public Department() {
    }
    public Department(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Manager getManager() { return manager; }

    /**
     * Assign a manager to the department.
     * @param manager The manager to assign.
     */
    public void assignManager(Manager manager) {
        this.manager = manager;
        manager.setDepartment(this);
    }
}

/**
 * Utility class for company-wide calculations.
 */
 class Company {
    private List<Employee> employees;

    public Company() {
        this.employees = new ArrayList<>();
    }

    // Add an employee to the company
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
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
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculate the average working hours per week for workers in the delivery department.
     * @return The average working hours rounded to two decimal places, or 0 if no workers exist.
     */
    public double calculateAverageWorkingHoursForDeliveryWorkers() {
        double totalHours = 0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && "delivery".equalsIgnoreCase(employee.getDepartment().getName())) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                workerCount++;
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
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                SalesPerson salesPerson = (SalesPerson) employee;
                totalCommission += salesPerson.getAmountOfSales() * (salesPerson.getCommissionPercentage() / 100);
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate the total holiday premiums paid to shift workers in the delivery department.
     * @return The total holiday premiums rounded to two decimal places, or 0 if no shift workers exist.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && "delivery".equalsIgnoreCase(employee.getDepartment().getName()) && ((Worker) employee).isShiftWorker()) {
                totalPremiums += ((Worker) employee).calculateSalary() - (((Worker) employee).getWeeklyWorkingHours() * ((Worker) employee).getHourlyRate());
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinates for each manager.
     * @return A string representation of each manager and their subordinate count.
     */
    public String getSubordinateCounts() {
        StringBuilder result = new StringBuilder();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                result.append(manager.getName()).append(": ").append(manager.getSubordinates().size()).append(" subordinates\n");
            }
        }
        return result.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:36:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
