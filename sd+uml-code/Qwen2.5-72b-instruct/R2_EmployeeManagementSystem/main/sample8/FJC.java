import java.util.*;
import java.text.DecimalFormat;

// Employee abstract class
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    // Getters and Setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }

    // Abstract method for calculating salary
    public abstract double calculateSalary();
}

// Manager class
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public List<Employee> getSubordinates() { return subordinates; }

    // Add subordinate
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    // Remove subordinate
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    @Override
    public double calculateSalary() {
        return salary;
    }

    /**
     * Get the number of direct subordinate employees for the manager.
     * @return The count of direct subordinates.
     */
    public int GetDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

// SalesPeople class
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    @Override
    public double calculateSalary() {
        return salary + (amountOfSales * commissionPercentage / 100);
    }

    /**
     * Calculate the total commission for the salesperson.
     * @return The total commission amount.
     */
    public double GetTotalCommission() {
        return amountOfSales * commissionPercentage / 100;
    }
}

// Worker abstract class
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    // Getters and Setters
    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }

    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }

    @Override
    public double calculateSalary() {
        return weeklyWorkingHour * hourlyRates;
    }
}

// ShiftWorker class
class ShiftWorker extends Worker {
    private double holidayPremium;

    // Getters and Setters
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + holidayPremium;
    }

    /**
     * Get the holiday premium for the shift worker.
     * @return The holiday premium amount.
     */
    public double GetHolidayPremium() {
        return holidayPremium;
    }
}

// OffShiftWorker class
class OffShiftWorker extends Worker {
    // No additional fields or methods
}

// Department class
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    // Getters and Setters
    public DepartmentType getType() { return type; }
    public void setType(DepartmentType type) { this.type = type; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) {
        this.manager = manager;
        if (manager != null) {
            manager.addSubordinate(this); // Maintain bidirectional relationship
        }
    }

    public List<Employee> getEmployees() { return employees; }

    // Add employee to department
    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setDepartment(type.toString()); // Set department name
    }

    // Remove employee from department
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculate the average weekly working hours for workers in the delivery department.
     * @return The average working hours, rounded to two decimal places.
     */
    public double GetAverageWorkerWorkingHours() {
        if (type != DepartmentType.DELIVERY) {
            return 0.0;
        }
        double totalHours = 0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }
        return workerCount == 0 ? 0.0 : roundToTwoDecimalPlaces(totalHours / workerCount);
    }

    private double roundToTwoDecimalPlaces(double value) {
        DecimalFormat df = new DecimalFormat("#.##");
        return Double.parseDouble(df.format(value));
    }
}

// Company class
class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    // Getters and Setters
    public List<Department> getDepartments() { return departments; }
    public List<Employee> getEmployees() { return employees; }

    // Add department
    public void addDepartment(Department department) {
        departments.add(department);
    }

    // Add employee
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
    public double CalculateTotalEmployeeSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return roundToTwoDecimalPlaces(totalSalary);
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return The total commission amount, rounded to two decimal places.
     */
    public double CalculateTotalSalesPeopleCommission() {
        double totalCommission = 0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).GetTotalCommission();
            }
        }
        return roundToTwoDecimalPlaces(totalCommission);
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums, rounded to two decimal places.
     */
    public double CalculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalPremiums += ((ShiftWorker) employee).GetHolidayPremium();
            }
        }
        return roundToTwoDecimalPlaces(totalPremiums);
    }

    private double roundToTwoDecimalPlaces(double value) {
        DecimalFormat df = new DecimalFormat("#.##");
        return Double.parseDouble(df.format(value));
    }
}

// Enum for DepartmentType
enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}
/*=== COMPILE LOG ===
2025-07-02 15:43:39
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R2_EmployeeManagementSystem_sample13\src\FJC.java:156: 错误: 不兼容的类型: Department无法转换为Employee
            manager.addSubordinate(this); // Maintain bidirectional relationship
                                   ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
1 个错误
=== END COMPILE LOG ===*/
