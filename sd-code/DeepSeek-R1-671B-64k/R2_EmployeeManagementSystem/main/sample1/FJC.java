import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents the departments in the company.
 */
 enum Department {
    PRODUCTION, CONTROL, DELIVERY
}

/**
 * Abstract base class for all employee types.
 */
public abstract class Employee {
    private Department department;
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;

public Employee() {
    }
    public Employee(Department department, String name, String dateOfBirth, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and setters
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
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

    /**
     * Calculates the salary for this employee.
     * @return salary amount
     */
    public abstract double calculateSalary();
}

/**
 * Abstract base class for workers.
 */
public abstract class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;

    public Worker(Department department, String name, String dateOfBirth, String socialInsuranceNumber, 
                  double weeklyWorkingHours, double hourlyRate) {
        super(department, name, dateOfBirth, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
    }

    // Getters and setters
public Worker() {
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

    @Override
    public double calculateSalary() {
        return weeklyWorkingHours * hourlyRate;
    }
}

/**
 * Represents shift workers who can only work in delivery department.
 */
 class ShiftWorker extends Worker {
    private double holidayPremiums;

    public ShiftWorker(String name, String dateOfBirth, String socialInsuranceNumber, 
                       double weeklyWorkingHours, double hourlyRate, double holidayPremiums) {
        super(Department.DELIVERY, name, dateOfBirth, socialInsuranceNumber, weeklyWorkingHours, hourlyRate);
        this.holidayPremiums = holidayPremiums;
    }

    // Getters and setters
public ShiftWorker() {
    }
    public double getHolidayPremiums() {
        return holidayPremiums;
    }

    public void setHolidayPremiums(double holidayPremiums) {
        this.holidayPremiums = holidayPremiums;
    }

    @Override
    public void setDepartment(Department department) {
        if (department != Department.DELIVERY) {
            throw new IllegalArgumentException("Shift workers can only be in the delivery department.");
        }
        super.setDepartment(department);
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + holidayPremiums;
    }
}

/**
 * Represents non-shift workers.
 */
 class NonShiftWorker extends Worker {
    public NonShiftWorker(Department department, String name, String dateOfBirth, String socialInsuranceNumber, 
                          double weeklyWorkingHours, double hourlyRate) {
        super(department, name, dateOfBirth, socialInsuranceNumber, weeklyWorkingHours, hourlyRate);
public NonShiftWorker() {
        }
    }
}

/**
 * Represents sales persons.
 */
 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(Department department, String name, String dateOfBirth, String socialInsuranceNumber, 
                       double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(department, name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and setters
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
     * Calculates commission amount for this salesperson.
     * @return commission amount
     */
    public double getCommission() {
        return amountOfSales * commissionPercentage;
    }

    @Override
    public double calculateSalary() {
        return fixedSalary + getCommission();
    }
}

/**
 * Represents managers who have subordinates.
 */
 class Manager extends Employee {
    private double fixedSalary;
    private List<Employee> subordinates = new ArrayList<>();
    private String position;

    public Manager(Department department, String name, String dateOfBirth, String socialInsuranceNumber, 
                   double fixedSalary, String position) {
        super(department, name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.position = position;
    }

    // Getters and setters
public Manager() {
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
        return new ArrayList<>(subordinates);
    }

    /**
     * Adds a subordinate to this manager's list.
     * @param subordinate the employee to add
     */
    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
    }

    /**
     * Removes a subordinate from this manager's list.
     * @param subordinate the employee to remove
     */
    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }

    @Override
    public double calculateSalary() {
        return fixedSalary;
    }

    /**
     * Gets the number of direct subordinates for this manager.
     * @return count of direct subordinates
     */
    public int getNumberOfSubordinates() {
        return subordinates.size();
    }
}

/**
 * Represents the company with employees and departments.
 */
 class Company {
    private List<Employee> employees = new ArrayList<>();
    private Map<Department, Manager> departmentManagers = new EnumMap<>(Department.class);

    /**
     * Adds an employee to the company.
     * @param employee the employee to add
     */
public Company() {
    }
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the company.
     * @param employee the employee to remove
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Sets the manager for a department.
     * @param department the department to assign
     * @param manager the manager to assign
     */
    public void setDepartmentManager(Department department, Manager manager) {
        departmentManagers.put(department, manager);
    }

    /**
     * Gets the manager for a department.
     * @param department the department to query
     * @return the manager of the department
     */
    public Manager getDepartmentManager(Department department) {
        return departmentManagers.get(department);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * Includes workers (with holiday premiums for shift workers), sales people, and managers.
     * @return total salary rounded to two decimal places
     */
    public double calculateTotalSalary() {
        double total = employees.stream()
            .mapToDouble(Employee::calculateSalary)
            .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds average working hours per week for workers in the delivery department.
     * @return average hours rounded to two decimal places, or 0 if no workers
     */
    public double findAverageWorkingHoursInDelivery() {
        List<Worker> deliveryWorkers = employees.stream()
            .filter(e -> e instanceof Worker && e.getDepartment() == Department.DELIVERY)
            .map(e -> (Worker) e)
            .collect(Collectors.toList());
        
        if (deliveryWorkers.isEmpty()) {
            return 0.0;
        }
        
        double totalHours = deliveryWorkers.stream()
            .mapToDouble(Worker::getWeeklyWorkingHours)
            .sum();
        double average = totalHours / deliveryWorkers.size();
        return Math.round(average * 100.0) / 100.0;
    }

    /**
     * Calculates total commission amount for all salespeople.
     * @return total commission rounded to two decimal places
     */
    public double calculateTotalCommission() {
        double totalCommission = employees.stream()
            .filter(e -> e instanceof SalesPerson)
            .map(e -> (SalesPerson) e)
            .mapToDouble(SalesPerson::getCommission)
            .sum();
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculates total holiday premiums for all shift workers.
     * @return total premiums rounded to two decimal places, or 0 if no shift workers
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = employees.stream()
            .filter(e -> e instanceof ShiftWorker)
            .map(e -> (ShiftWorker) e)
            .mapToDouble(ShiftWorker::getHolidayPremiums)
            .sum();
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Gets number of direct subordinates for each manager.
     * @return map of managers to their subordinate counts
     */
    public Map<Manager, Integer> getNumberOfSubordinatesPerManager() {
        return employees.stream()
            .filter(e -> e instanceof Manager)
            .map(e -> (Manager) e)
            .collect(Collectors.toMap(
                manager -> manager,
                Manager::getNumberOfSubordinates
            ));
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:24:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample1\src\FJC.java:14: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample1\src\FJC.java:70: 错误: 类 Worker 是公共的, 应在名为 Worker.java 的文件中声明
public abstract class Worker extends Employee {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
public Worker() {
}
