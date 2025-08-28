import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all employees.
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
}

/**
 * Represents a worker in the company.
 */
 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;

    public Worker(String name, String dateOfBirth, String socialInsuranceNumber,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
    }

    // Getters and Setters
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
     * Calculates the salary of a worker.
     * @return The total salary of the worker, including holiday premiums for shift workers.
     */
    public double calculateSalary() {
        double baseSalary = weeklyWorkingHours * hourlyRate;
        if (isShiftWorker && "Delivery".equals(getDepartment().getName())) {
            return Math.round((baseSalary + 100) * 100.0) / 100.0; // Assuming $100 premium for simplicity
        }
        return Math.round(baseSalary * 100.0) / 100.0;
    }
}

/**
 * Represents a salesperson in the company.
 */
 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, String dateOfBirth, String socialInsuranceNumber,
                       double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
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
     * Calculates the salary of a salesperson.
     * @return The total salary, including commission.
     */
    public double calculateSalary() {
        double commission = amountOfSales * (commissionPercentage / 100);
        return Math.round((fixedSalary + commission) * 100.0) / 100.0;
    }
}

/**
 * Represents a manager in the company.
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
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    /**
     * Adds a subordinate to the manager's list of subordinates.
     * @param subordinate The subordinate to add.
     */
    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
    }

    /**
     * Removes a subordinate from the manager's list of subordinates.
     * @param subordinate The subordinate to remove.
     */
    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }

    /**
     * Calculates the salary of a manager.
     * @return The fixed salary of the manager.
     */
    public double calculateSalary() {
        return Math.round(10000 * 100.0) / 100.0; // Example fixed salary
    }

    /**
     * Gets the number of direct subordinates for the manager.
     * @return The count of direct subordinates.
     */
    public int getSubordinateCount() {
        return subordinates.size();
    }
}

/**
 * Represents a department in the company.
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
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Manager getManager() {
        return manager;
    }

    /**
     * Assigns a manager to the department.
     * @param manager The manager to assign.
     */
    public void assignManager(Manager manager) {
        this.manager = manager;
    }
}

/**
 * Utility class for computational requirements.
 */
 class CompanyUtils {
    /**
     * Calculates the total salary of all employees in the company.
     * @param employees A list of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
public CompanyUtils() {
    }
    public static double calculateTotalSalary(List<Employee> employees) {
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
     * Calculates the average weekly working hours for workers in the delivery department.
     * @param employees A list of all employees in the company.
     * @return The average weekly working hours, rounded to two decimal places.
     */
    public static double calculateAverageWorkingHoursInDelivery(List<Employee> employees) {
        double totalHours = 0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && "Delivery".equals(employee.getDepartment().getName())) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                workerCount++;
            }
        }
        return workerCount > 0 ? Math.round((totalHours / workerCount) * 100.0) / 100.0 : 0;
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @param employees A list of all employees in the company.
     * @return The total commission amount, rounded to two decimal places.
     */
    public static double calculateTotalCommission(List<Employee> employees) {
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
     * Calculates the total holiday premiums paid to shift workers in the delivery department.
     * @param employees A list of all employees in the company.
     * @return The total holiday premiums, rounded to two decimal places.
     */
    public static double calculateTotalHolidayPremiums(List<Employee> employees) {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && "Delivery".equals(employee.getDepartment().getName())) {
                Worker worker = (Worker) employee;
                if (worker.isShiftWorker()) {
                    totalPremiums += 100; // Assuming $100 premium for simplicity
                }
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:33:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
