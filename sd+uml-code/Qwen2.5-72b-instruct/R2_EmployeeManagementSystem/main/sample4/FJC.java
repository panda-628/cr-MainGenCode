import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Abstract base class representing an employee.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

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
 * Subclass representing a manager.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    /**
     * Adds a subordinate to the manager.
     * @param subordinate The employee to be added as a subordinate.
     */
    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
    }

    /**
     * Removes a subordinate from the manager.
     * @param subordinate The employee to be removed as a subordinate.
     */
    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }

    /**
     * Gets the number of direct subordinate employees for this manager.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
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
}

/**
 * Subclass representing salespeople.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    /**
     * Calculates the total commission for this salesperson.
     * @return The total commission amount.
     */
    public double getTotalCommission() {
        return roundToTwoDecimals(amountOfSales * (commissionPercentage / 100));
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
}

/**
 * Abstract class representing a worker.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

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
 * Subclass representing a shift worker.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    /**
     * Gets the holiday premium for this shift worker.
     * @return The holiday premium amount.
     */
    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

/**
 * Subclass representing an off-shift worker.
 */
class OffShiftWorker extends Worker {
}

/**
 * Class representing a department in the company.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the department.
     * @param employee The employee to be removed.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculates the average working hours per week for workers in the delivery department.
     * @return The average working hours rounded to two decimal places.
     */
    public double getAverageWorkerWorkingHours() {
        if (!type.equals(DepartmentType.DELIVERY)) {
            return 0.0;
        }

        double totalHours = 0;
        int workerCount = 0;

        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalHours += worker.getWeeklyWorkingHour();
                workerCount++;
            }
        }

        return workerCount == 0 ? 0.0 : roundToTwoDecimals(totalHours / workerCount);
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
}

/**
 * Enum representing department types.
 */
enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}

/**
 * Class representing the company.
 */
class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Removes a department from the company.
     * @param department The department to be removed.
     */
    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the company.
     * @param employee The employee to be removed.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0;

        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalSalary += worker.getWeeklyWorkingHour() * worker.getHourlyRates();

                if (worker instanceof ShiftWorker) {
                    ShiftWorker shiftWorker = (ShiftWorker) worker;
                    totalSalary += shiftWorker.getHolidayPremium();
                }
            } else if (employee instanceof SalesPeople) {
                SalesPeople salesPerson = (SalesPeople) employee;
                totalSalary += salesPerson.getSalary() + salesPerson.getTotalCommission();
            } else if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                totalSalary += manager.getSalary();
            }
        }

        return roundToTwoDecimals(totalSalary);
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The total commission amount rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0;

        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                SalesPeople salesPerson = (SalesPeople) employee;
                totalCommission += salesPerson.getTotalCommission();
            }
        }

        return roundToTwoDecimals(totalCommission);
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0;

        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                ShiftWorker shiftWorker = (ShiftWorker) employee;
                totalPremiums += shiftWorker.getHolidayPremium();
            }
        }

        return roundToTwoDecimals(totalPremiums);
    }

    /**
     * Rounds a value to two decimal places.
     * @param value The value to be rounded.
     * @return The rounded value.
     */
    private double roundToTwoDecimals(double value) {
        BigDecimal bd = new BigDecimal(value).setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:44:11
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R2_EmployeeManagementSystem_sample9\src\FJC.java:113: 错误: 找不到符号
        return roundToTwoDecimals(amountOfSales * (commissionPercentage / 100));
               ^
  符号:   方法 roundToTwoDecimals(double)
  位置: 类 SalesPeople
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R2_EmployeeManagementSystem_sample9\src\FJC.java:236: 错误: 找不到符号
        return workerCount == 0 ? 0.0 : roundToTwoDecimals(totalHours / workerCount);
                                        ^
  符号:   方法 roundToTwoDecimals(double)
  位置: 类 Department
2 个错误
=== END COMPILE LOG ===*/
