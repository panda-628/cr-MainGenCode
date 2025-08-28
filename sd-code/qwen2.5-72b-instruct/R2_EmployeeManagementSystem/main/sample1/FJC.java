import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing an employee.
 */
class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private String department;

    // Constructor
public Employee() {
    }
    public Employee(String name, String dateOfBirth, String socialInsuranceNumber, String department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}

/**
 * Worker class extending Employee.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;

    // Constructor
    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, String department,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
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
     * Calculate the salary of a worker.
     * @return The total salary including holiday premiums for shift workers.
     */
    public double calculateSalary() {
        double baseSalary = weeklyWorkingHours * hourlyRate;
        if (isShiftWorker) {
            return baseSalary + calculateHolidayPremium();
        }
        return baseSalary;
    }

    /**
     * Calculate holiday premium for shift workers.
     * @return The holiday premium amount.
     */
    public double calculateHolidayPremium() {
        return isShiftWorker ? 100.0 : 0.0; // Example: Fixed premium of 100 for simplicity
    }
}

/**
 * SalesPerson class extending Employee.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    // Constructor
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
     * Calculate the salary of a salesperson.
     * @return The total salary including commission.
     */
    public double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage / 100);
    }

    /**
     * Calculate the total commission earned by the salesperson.
     * @return The total commission amount.
     */
    public double calculateCommission() {
        return amountOfSales * commissionPercentage / 100;
    }
}

/**
 * Manager class extending Employee.
 */
class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

    // Constructor
public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, String department, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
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

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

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
     * Get the number of direct subordinates.
     * @return The count of direct subordinates.
     */
    public int getNumberOfSubordinates() {
        return subordinates.size();
    }
}

/**
 * Department class representing a department in the company.
 */
class Department {
    private String name;
    private Manager manager;

    // Constructor
public Department() {
    }
    public Department(String name, Manager manager) {
        this.name = name;
        this.manager = manager;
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

    public void setManager(Manager manager) {
        this.manager = manager;
    }
}

/**
 * Company class to manage employees and departments.
 */
class Company {
    private List<Employee> employees;

    // Constructor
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
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalSalary += ((Worker) employee).calculateSalary();
            } else if (employee instanceof SalesPerson) {
                totalSalary += ((SalesPerson) employee).calculateSalary();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getFixedSalary(); // Assuming fixed salary for managers
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculate the average weekly working hours for workers in the delivery department.
     * @return The average hours rounded to two decimal places, or 0 if no workers exist.
     */
    public double calculateAverageWorkingHoursForDeliveryWorkers() {
        double totalHours = 0.0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && "Delivery".equals(employee.getDepartment())) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                workerCount++;
            }
        }
        return workerCount > 0 ? Math.round((totalHours / workerCount) * 100.0) / 100.0 : 0.0;
    }

    /**
     * Calculate the total commission for all salespeople in the company.
     * @return The total commission rounded to two decimal places.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                totalCommission += ((SalesPerson) employee).calculateCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers.
     * @return The total holiday premiums rounded to two decimal places.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                totalPremiums += ((Worker) employee).calculateHolidayPremium();
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:13:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:292: 错误: 找不到符号
                totalSalary += ((Manager) employee).getFixedSalary(); // Assuming fixed salary for managers
                                                   ^
  符号:   方法 getFixedSalary()
  位置: 类 Manager
1 个错误
=== END COMPILE LOG ===*/
