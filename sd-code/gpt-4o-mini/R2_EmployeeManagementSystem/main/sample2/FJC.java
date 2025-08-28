import java.util.ArrayList;
import java.util.List;

/**
 * Represents a generic employee in the company.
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
     * Calculates the salary of the employee.
     * @return The salary of the employee.
     */
    public abstract double calculateSalary();
}

/**
 * Represents a worker, extending Employee.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;

    public Worker(String name, String department, String dateOfBirth, String socialInsuranceNumber,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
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

    @Override
    public double calculateSalary() {
        double salary = weeklyWorkingHours * hourlyRate;
        if (isShiftWorker) {
            // Assuming a fixed premium for holidays (simplified for this example)
            salary += 100; // Holiday premium
        }
        return salary;
    }
}

/**
 * Represents a salesperson, extending Employee.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, String department, String dateOfBirth, String socialInsuranceNumber,
                       double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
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

    @Override
    public double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage);
    }
}

/**
 * Represents a manager, extending Employee.
 */
class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates;

    public Manager(String name, String department, String dateOfBirth, String socialInsuranceNumber,
                   double fixedSalary, String position) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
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

    @Override
    public double calculateSalary() {
        return fixedSalary;
    }

    /**
     * Gets the number of direct subordinates.
     * @return The count of direct subordinates.
     */
    public int getNumberOfSubordinates() {
        return subordinates.size();
    }
}

/**
 * Represents a department which manages employees and a manager.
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
        manager.addSubordinate(manager); // Adding manager as subordinate to themselves for counting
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
            manager.addSubordinate(employee); // Maintain back-reference for managers
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (employee instanceof Manager) {
            manager.removeSubordinate(employee); // Maintain back-reference for managers
        }
    }

    /**
     * Calculates total salary of all employees in the department.
     * @return Total salary of all employees.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return Math.round(totalSalary * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Finds average working hours per week for all workers in the delivery department.
     * @return Average working hours or 0 if no workers present.
     */
    public double averageWorkingHoursForDelivery() {
        double totalHours = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && "Delivery".equals(this.name)) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                count++;
            }
        }
        return count > 0 ? Math.round((totalHours / count) * 100.0) / 100.0 : 0; // Retain two decimal places
    }

    /**
     * Determines total commission amount for all salespeople in the department.
     * @return Total commission amount.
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
     * Calculates total holiday premiums paid to all shift workers in the department.
     * @return Total holiday premiums or 0 if no shift workers.
     */
    public double totalHolidayPremiumsForShiftWorkers() {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                totalPremiums += 100; // Fixed holiday premium for shift workers
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0; // Retain two decimal places
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:44:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
