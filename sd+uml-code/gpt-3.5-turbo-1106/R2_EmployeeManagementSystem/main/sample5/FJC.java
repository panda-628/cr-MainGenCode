import java.util.Date;
import java.util.List;

/**
 * Employee class to represent basic information about an employee.
 */
public abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    // Getters and Setters for all private fields

    /**
     * Calculate the total salary of the employee.
     * @return the total salary of the employee
     */
    public abstract double calculateSalary();
}

/**
 * Manager class represents a manager in the company.
 */
 class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    // Getters and Setters for all private fields

    /**
     * Get the number of direct subordinate employees for the manager.
     * @return the number of direct subordinate employees
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}

/**
 * SalesPeople class represents a salesperson in the company.
 */
 class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and Setters for all private fields

    /**
     * Get the total commission amount for the salesperson.
     * @return the total commission amount
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }

    @Override
    public double calculateSalary() {
        return salary + (amountOfSales * commissionPercentage);
    }
}

/**
 * Worker class represents a worker in the company.
 */
public abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    // Getters and Setters for all private fields

    @Override
    public double calculateSalary() {
        return weeklyWorkingHour * hourlyRates;
    }
}

/**
 * ShiftWorker class represents a shift worker in the company.
 */
 class ShiftWorker extends Worker {
    private double holidayPremium;

    // Getters and Setters for all private fields

    /**
     * Get the total holiday premium for the shift worker.
     * @return the total holiday premium
     */
    public double getHolidayPremium() {
        return holidayPremium;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + holidayPremium;
    }
}

/**
 * OffShiftWorker class represents an off-shift worker in the company.
 */
 class OffShiftWorker extends Worker {
    // No additional fields or methods needed
}

/**
 * Company class represents the company and its employees.
 */
 class Company {
    private List<Employee> employees;
    private List<Department> departments;

    // Getters and Setters for all private fields

    /**
     * Calculate the total salary of all employees in the company.
     * @return the total salary of all employees
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return totalSalary;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return the total commission amount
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
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return the total holiday premiums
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
 * Department class represents a department in the company.
 */
 class Department {
    private DepartmentType type;
    private List<Employee> employees;
    private Manager manager;

    // Getters and Setters for all private fields

    /**
     * Get the average worker working hours for the department.
     * @return the average worker working hours
     */
    public double getAverageWorkerWorkingHours() {
        if (employees.size() == 0) {
            return 0.0;
        }

        int totalWorkingHours = 0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalWorkingHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }
        return (double) totalWorkingHours / workerCount;
    }
}

/**
 * Enumeration representing the types of departments in the company.
 */
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}
/*=== COMPILE LOG ===
2025-06-29 05:12:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample5\src\FJC.java:7: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample5\src\FJC.java:73: 错误: 类 Worker 是公共的, 应在名为 Worker.java 的文件中声明
public abstract class Worker extends Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample5\src\FJC.java:187: 错误: 找不到符号
                totalWorkingHours += ((Worker) employee).getWeeklyWorkingHour();
                                                        ^
  符号:   方法 getWeeklyWorkingHour()
  位置: 类 Worker
3 个错误
=== END COMPILE LOG ===*/
