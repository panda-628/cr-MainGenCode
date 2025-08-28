import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Abstract class representing an employee.
 */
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
}

/**
 * Class representing a manager, extending Employee.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public List<Employee> getSubordinates() { return subordinates; }
    
    /**
     * Get the number of direct subordinate employees for this manager.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }
}

/**
 * Class representing a salesperson, extending Employee.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    /**
     * Calculate the total commission for this salesperson.
     * @return The total commission amount.
     */
    public double getTotalCommission() {
        return Math.round(amountOfSales * commissionPercentage * 100.0) / 100.0;
    }
}

/**
 * Abstract class representing a worker, extending Employee.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }

    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }
}

/**
 * Class representing a shift worker, extending Worker.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    /**
     * Calculate the total holiday premium for this shift worker.
     * @return The holiday premium amount.
     */
    public double getHolidayPremiumAmount() {
        return Math.round(holidayPremium * 100.0) / 100.0;
    }
}

/**
 * Class representing an off-shift worker, extending Worker.
 */
class OffShiftWorker extends Worker {
    // Additional properties and methods specific to OffShiftWorker can be added here.
}

/**
 * Class representing the company which manages employees and departments.
 */
class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary amount rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalSalary += worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                if (worker instanceof ShiftWorker) {
                    totalSalary += ((ShiftWorker) worker).getHolidayPremiumAmount();
                }
            } else if (employee instanceof SalesPeople) {
                SalesPeople salesPerson = (SalesPeople) employee;
                totalSalary += salesPerson.getSalary() + salesPerson.getTotalCommission();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return The total commission amount rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).getTotalCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premium amount rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalPremiums += ((ShiftWorker) employee).getHolidayPremiumAmount();
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }
}

/**
 * Enumeration representing department types.
 */
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

/**
 * Class representing a department in the company.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    public DepartmentType getType() { return type; }
    public void setType(DepartmentType type) { this.type = type; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { 
        this.manager = manager; 
        if (manager != null) {
            manager.addSubordinate(this); // Ensure the manager knows about the department
        }
    }

    public List<Employee> getEmployees() { return employees; }
    
    /**
     * Get the average working hours per week for all workers in this department.
     * @return The average working hours rounded to two decimal places, or 0 if there are no workers.
     */
    public double getAverageWorkerWorkingHours() {
        int totalHours = 0;
        int workerCount = 0;

        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }
        return workerCount > 0 ? Math.round((totalHours / (double) workerCount) * 100.0) / 100.0 : 0.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:10:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R2_EmployeeManagementSystem_sample1\src\FJC.java:215: 错误: 不兼容的类型: Department无法转换为Employee
            manager.addSubordinate(this); // Ensure the manager knows about the department
                                   ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
1 个错误
=== END COMPILE LOG ===*/
