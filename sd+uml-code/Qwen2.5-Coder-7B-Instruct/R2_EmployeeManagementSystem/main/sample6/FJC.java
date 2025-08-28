import java.util.Date;
import java.util.List;
import java.util.ArrayList;

/**
 * Represents an employee in the company.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    /**
     * Constructor for Employee.
     * @param department The department the employee belongs to.
     * @param name The name of the employee.
     * @param birthDate The birth date of the employee.
     * @param socialInsuranceNumber The social insurance number of the employee.
     */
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
}

/**
 * Represents a manager in the company.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    /**
     * Constructor for Manager.
     * @param department The department the manager belongs to.
     * @param name The name of the manager.
     * @param birthDate The birth date of the manager.
     * @param socialInsuranceNumber The social insurance number of the manager.
     * @param salary The salary of the manager.
     * @param position The position of the manager.
     */
    public Manager(String department, String name, Date birthDate, String socialInsuranceNumber, double salary, String position) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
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

    /**
     * Adds a subordinate to the manager.
     * @param employee The subordinate to add.
     */
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    /**
     * Removes a subordinate from the manager.
     * @param employee The subordinate to remove.
     */
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    /**
     * Gets the count of direct subordinate employees for the manager.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

/**
 * Represents a salesperson in the company.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    /**
     * Constructor for SalesPeople.
     * @param department The department the salesperson belongs to.
     * @param name The name of the salesperson.
     * @param birthDate The birth date of the salesperson.
     * @param socialInsuranceNumber The social insurance number of the salesperson.
     * @param salary The salary of the salesperson.
     * @param amountOfSales The amount of sales made by the salesperson.
     * @param commissionPercentage The commission percentage of the salesperson.
     */
    public SalesPeople(String department, String name, Date birthDate, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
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

    /**
     * Calculates the total commission for the salesperson.
     * @return The total commission.
     */
    public double GetTotalCommission() {
        return amountOfSales * commissionPercentage;
    }
}

/**
 * Represents a worker in the company.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    /**
     * Constructor for Worker.
     * @param department The department the worker belongs to.
     * @param name The name of the worker.
     * @param birthDate The birth date of the worker.
     * @param socialInsuranceNumber The social insurance number of the worker.
     * @param weeklyWorkingHour The weekly working hours of the worker.
     * @param hourlyRates The hourly rates of the worker.
     */
    public Worker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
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
}

/**
 * Represents a shift worker in the company.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    /**
     * Constructor for ShiftWorker.
     * @param department The department the shift worker belongs to.
     * @param name The name of the shift worker.
     * @param birthDate The birth date of the shift worker.
     * @param socialInsuranceNumber The social insurance number of the shift worker.
     * @param weeklyWorkingHour The weekly working hours of the shift worker.
     * @param hourlyRates The hourly rates of the shift worker.
     * @param holidayPremium The holiday premium of the shift worker.
     */
    public ShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    // Getters and Setters
    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

/**
 * Represents an off-shift worker in the company.
 */
class OffShiftWorker extends Worker {
    // No additional properties
}

/**
 * Represents a company in the company.
 */
class Company {
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the company.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary.
     */
    public double CalculateTotalEmployeeSalary() {
        return employees.stream()
                .mapToDouble(e -> e instanceof Manager ? ((Manager) e).getSalary() :
                        e instanceof SalesPeople ? ((SalesPeople) e).getSalary() :
                                0)
                .sum();
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The total commission.
     */
    public double CalculateTotalSalesPeopleCommission() {
        return employees.stream()
                .filter(e -> e instanceof SalesPeople)
                .mapToDouble(e -> ((SalesPeople) e).GetTotalCommission())
                .sum();
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums.
     */
    public double CalculateTotalShiftWorkerHolidayPremiums() {
        return employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .mapToDouble(e -> ((ShiftWorker) e).getHolidayPremium())
                .sum();
    }
}

/**
 * Represents a department type in the company.
 */
enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}

/**
 * Represents a department in the company.
 */
class Department {
    private DepartmentType type;
    private List<Employee> employees = new ArrayList<>();

    /**
     * Constructor for Department.
     * @param type The type of the department.
     * @param employees The employees in the department.
     */
    public Department(DepartmentType type, List<Employee> employees) {
        this.type = type;
        this.employees = employees;
    }

    // Getters and Setters
    public DepartmentType getType() {
        return type;
    }

    public void setType(DepartmentType type) {
        this.type = type;
    }

    /**
     * Calculates the average working hours per week for all workers in the department.
     * @return The average working hours.
     */
    public double GetAverageWorkerWorkingHours() {
        return employees.stream()
                .filter(e -> e instanceof Worker)
                .mapToDouble(e -> ((Worker) e).getWeeklyWorkingHour())
                .average()
                .orElse(0);
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:13:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample6\src\FJC.java:260: 错误: 无法将类 Worker中的构造器 Worker应用到给定类型;
class OffShiftWorker extends Worker {
^
  需要: String,String,Date,String,int,double
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
