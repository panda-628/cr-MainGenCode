import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents an employee with common attributes.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    /**
     * Gets the department of the employee.
     * @return The department of the employee.
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Sets the department of the employee.
     * @param department The department to set.
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Gets the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the date of birth of the employee.
     * @return The date of birth of the employee.
     */
    public Date getBirthDate() {
        return birthDate;
    }

    /**
     * Sets the date of birth of the employee.
     * @param birthDate The date of birth to set.
     */
    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    /**
     * Gets the social insurance number of the employee.
     * @return The social insurance number of the employee.
     */
    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    /**
     * Sets the social insurance number of the employee.
     * @param socialInsuranceNumber The social insurance number to set.
     */
    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }
}

/**
 * Represents a manager with additional attributes.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    /**
     * Constructs a manager with default values.
     */
    public Manager() {
        this.subordinates = new ArrayList<>();
    }

    /**
     * Gets the salary of the manager.
     * @return The salary of the manager.
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Sets the salary of the manager.
     * @param salary The salary to set.
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * Gets the position of the manager.
     * @return The position of the manager.
     */
    public String getPosition() {
        return position;
    }

    /**
     * Sets the position of the manager.
     * @param position The position to set.
     */
    public void setPosition(String position) {
        this.position = position;
    }

    /**
     * Gets the count of direct subordinate employees.
     * @return The count of direct subordinate employees.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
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
}

/**
 * Represents a sales person with additional attributes.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    /**
     * Constructs a sales person with default values.
     */
    public SalesPeople() {
    }

    /**
     * Gets the salary of the sales person.
     * @return The salary of the sales person.
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Sets the salary of the sales person.
     * @param salary The salary to set.
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * Gets the amount of sales made by the sales person.
     * @return The amount of sales made.
     */
    public double getAmountOfSales() {
        return amountOfSales;
    }

    /**
     * Sets the amount of sales made by the sales person.
     * @param amountOfSales The amount of sales to set.
     */
    public void setAmountOfSales(double amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    /**
     * Gets the commission percentage of the sales person.
     * @return The commission percentage.
     */
    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    /**
     * Sets the commission percentage of the sales person.
     * @param commissionPercentage The commission percentage to set.
     */
    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    /**
     * Calculates the total commission for the sales person.
     * @return The total commission.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }
}

/**
 * Represents a worker with additional attributes.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    /**
     * Constructs a worker with default values.
     */
    public Worker() {
    }

    /**
     * Gets the weekly working hours of the worker.
     * @return The weekly working hours.
     */
    public int getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    /**
     * Sets the weekly working hours of the worker.
     * @param weeklyWorkingHour The weekly working hours to set.
     */
    public void setWeeklyWorkingHour(int weeklyWorkingHour) {
        this.weeklyWorkingHour = weeklyWorkingHour;
    }

    /**
     * Gets the hourly rates of the worker.
     * @return The hourly rates.
     */
    public double getHourlyRates() {
        return hourlyRates;
    }

    /**
     * Sets the hourly rates of the worker.
     * @param hourlyRates The hourly rates to set.
     */
    public void setHourlyRates(double hourlyRates) {
        this.hourlyRates = hourlyRates;
    }

    /**
     * Calculates the salary of the worker.
     * @return The salary.
     */
    public double calculateSalary() {
        return weeklyWorkingHour * hourlyRates;
    }
}

/**
 * Represents a shift worker with additional attributes.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    /**
     * Constructs a shift worker with default values.
     */
    public ShiftWorker() {
    }

    /**
     * Gets the holiday premium of the shift worker.
     * @return The holiday premium.
     */
    public double getHolidayPremium() {
        return holidayPremium;
    }

    /**
     * Sets the holiday premium of the shift worker.
     * @param holidayPremium The holiday premium to set.
     */
    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    /**
     * Calculates the total salary of the shift worker.
     * @return The total salary.
     */
    @Override
    public double calculateSalary() {
        return super.calculateSalary() + holidayPremium;
    }
}

/**
 * Represents an off-shift worker.
 */
class OffShiftWorker extends Worker {
    // No additional properties or methods
}

/**
 * Represents a company with employees and departments.
 */
class Company {
    private List<Employee> employees;
    private List<Department> departments;

    /**
     * Constructs a company with default values.
     */
    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    /**
     * Gets the list of employees in the company.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees in the company.
     * @param employees The list of employees to set.
     */
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Gets the list of departments in the company.
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Sets the list of departments in the company.
     * @param departments The list of departments to set.
     */
    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return totalSalary;
    }

    /**
     * Calculates the total commission for all salespeople in the company.
     * @return The total commission.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).getTotalCommission();
            }
        }
        return totalCommission;
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalHolidayPremiums = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalHolidayPremiums += ((ShiftWorker) employee).getHolidayPremium();
            }
        }
        return totalHolidayPremiums;
    }
}

/**
 * Represents a department with employees and a manager.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees;

    /**
     * Constructs a department with default values.
     */
    public Department() {
        this.employees = new ArrayList<>();
    }

    /**
     * Gets the type of the department.
     * @return The type of the department.
     */
    public DepartmentType getType() {
        return type;
    }

    /**
     * Sets the type of the department.
     * @param type The type to set.
     */
    public void setType(DepartmentType type) {
        this.type = type;
    }

    /**
     * Gets the manager of the department.
     * @return The manager of the department.
     */
    public Manager getManager() {
        return manager;
    }

    /**
     * Sets the manager of the department.
     * @param manager The manager to set.
     */
    public void setManager(Manager manager) {
        this.manager = manager;
    }

    /**
     * Gets the list of employees in the department.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees in the department.
     * @param employees The list of employees to set.
     */
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Calculates the average working hours for workers in the department.
     * @return The average working hours.
     */
    public double getAverageWorkerWorkingHours() {
        int totalWorkingHours = 0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalWorkingHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }
        return workerCount > 0 ? (double) totalWorkingHours / workerCount : 0;
    }
}

/**
 * Enumerates the types of departments.
 */
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}
/*=== COMPILE LOG ===
2025-06-28 22:13:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample10\src\FJC.java:375: 错误: 找不到符号
            totalSalary += employee.calculateSalary();
                                   ^
  符号:   方法 calculateSalary()
  位置: 类型为Employee的变量 employee
1 个错误
=== END COMPILE LOG ===*/
