import java.util.*;
import java.text.DecimalFormat;

/**
 * Base class for all employees.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;
    private Manager manager; // Reference to the manager

    public Employee(String department, String name, Date birthDate, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    /**
     * Abstract method to calculate the salary of an employee.
     * @return The salary of the employee.
     */
    public abstract double calculateSalary();
}

/**
 * Represents a worker in the company.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    public Worker(String department, String name, Date birthDate, String socialInsuranceNumber,
                  int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    // Getters and Setters
    public int getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    public void setWeeklyWorkingHour(int weeklyWorkingHour) {
        this.weeklyWorkingHour = weeklyWorkingHour;
    }

    public double getHourlyRates() {
        return hourlyRates;
    }

    public void setHourlyRates(double hourlyRates) {
        this.hourlyRates = hourlyRates;
    }

    /**
     * Calculates the base salary for a worker.
     * @return The base salary (weeklyWorkingHour * hourlyRates).
     */
    public double calculateBaseSalary() {
        return weeklyWorkingHour * hourlyRates;
    }
}

/**
 * Represents a shift worker who receives holiday premiums.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber,
                       int weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    // Getter and Setter
    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    @Override
    public double calculateSalary() {
        return calculateBaseSalary() + holidayPremium;
    }
}

/**
 * Represents an off-shift worker.
 */
class OffShiftWorker extends Worker {
    public OffShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber,
                          int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
    }

    @Override
    public double calculateSalary() {
        return calculateBaseSalary();
    }
}

/**
 * Represents a salesperson in the company.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPeople(String department, String name, Date birthDate, String socialInsuranceNumber,
                       double salary, double amountOfSales, double commissionPercentage) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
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

    @Override
    public double calculateSalary() {
        return salary + (amountOfSales * commissionPercentage / 100);
    }

    /**
     * Calculates the total commission for the salesperson.
     * @return The total commission (amountOfSales * commissionPercentage).
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage / 100;
    }
}

/**
 * Represents a manager in the company.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    public Manager(String department, String name, Date birthDate, String socialInsuranceNumber,
                   double salary, String position) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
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

    /**
     * Adds a subordinate to the manager and sets the manager reference for the subordinate.
     * @param subordinate The subordinate to add.
     */
    public void addSubordinate(Employee subordinate) {
        if (!subordinates.contains(subordinate)) {
            subordinates.add(subordinate);
            subordinate.setManager(this);
        }
    }

    /**
     * Removes a subordinate from the manager and clears the manager reference for the subordinate.
     * @param subordinate The subordinate to remove.
     */
    public void removeSubordinate(Employee subordinate) {
        if (subordinates.contains(subordinate)) {
            subordinates.remove(subordinate);
            subordinate.setManager(null);
        }
    }

    @Override
    public double calculateSalary() {
        return salary;
    }

    /**
     * Gets the number of direct subordinate employees for the manager.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

/**
 * Represents a department in the company.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees;

    public Department(DepartmentType type, Manager manager) {
        this.type = type;
        this.manager = manager;
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
    public DepartmentType getType() {
        return type;
    }

    public void setType(DepartmentType type) {
        this.type = type;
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

    /**
     * Adds an employee to the department and sets the department reference for the employee.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(type.toString());
        }
    }

    /**
     * Removes an employee from the department and clears the department reference for the employee.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        if (employees.contains(employee)) {
            employees.remove(employee);
            employee.setDepartment(null);
        }
    }

    /**
     * Calculates the average weekly working hours for workers in the delivery department.
     * @return The average weekly working hours, or 0 if there are no workers.
     */
    public double getAverageWorkerWorkingHours() {
        List<Worker> workers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee instanceof Worker && "DELIVERY".equals(employee.getDepartment())) {
                workers.add((Worker) employee);
            }
        }

        if (workers.isEmpty()) {
            return 0.0;
        }

        double totalHours = 0;
        for (Worker worker : workers) {
            totalHours += worker.getWeeklyWorkingHour();
        }

        return roundToTwoDecimals(totalHours / workers.size());
    }
}

/**
 * Represents the company.
 */
class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
    public List<Department> getDepartments() {
        return departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
        }
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return roundToTwoDecimals(totalSalary);
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The total commission, rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).getTotalCommission();
            }
        }
        return roundToTwoDecimals(totalCommission);
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums, rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalPremiums += ((ShiftWorker) employee).getHolidayPremium();
            }
        }
        return roundToTwoDecimals(totalPremiums);
    }

    /**
     * Utility method to round a number to two decimal places.
     * @param value The value to round.
     * @return The rounded value.
     */
    private static double roundToTwoDecimals(double value) {
        DecimalFormat df = new DecimalFormat("#.##");
        return Double.parseDouble(df.format(value));
    }
}

/**
 * Enum representing department types.
 */
enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}
/*=== COMPILE LOG ===
2025-07-02 15:43:47
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R2_EmployeeManagementSystem_sample15\src\FJC.java:357: 错误: 找不到符号
        return roundToTwoDecimals(totalHours / workers.size());
               ^
  符号:   方法 roundToTwoDecimals(double)
  位置: 类 Department
1 个错误
=== END COMPILE LOG ===*/
