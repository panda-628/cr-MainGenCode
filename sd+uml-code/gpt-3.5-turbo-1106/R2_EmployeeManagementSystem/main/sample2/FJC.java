import java.util.ArrayList;
import java.util.Date;
import java.util.List;

abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    // Getter and setter methods for all private properties

    /**
     * Calculate the total salary of the employee.
     * @return The total salary of the employee.
     */
    public abstract double calculateSalary();
}

class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    // Getter and setter methods for all private properties

    /**
     * Get the number of direct subordinate employees for the manager.
     * @return The number of direct subordinate employees for the manager.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getter and setter methods for all private properties

    /**
     * Get the total commission amount for the salesperson.
     * @return The total commission amount for the salesperson.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }

    @Override
    public double calculateSalary() {
        return salary + (amountOfSales * commissionPercentage);
    }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    // Getter and setter methods for all private properties

    /**
     * Calculate the salary of the worker.
     * @return The salary of the worker.
     */
    public abstract double calculateSalary();
}

class ShiftWorker extends Worker {
    private double holidayPremium;

    // Getter and setter methods for all private properties

    /**
     * Get the holiday premium for the shift worker.
     * @return The holiday premium for the shift worker.
     */
    public double getHolidayPremium() {
        return holidayPremium;
    }

    @Override
    public double calculateSalary() {
        // Calculate salary for shift worker including holiday premium
        return (weeklyWorkingHour * hourlyRates) + holidayPremium;
    }
}

class OffShiftWorker extends Worker {
    @Override
    public double calculateSalary() {
        // Calculate salary for off-shift worker
        return weeklyWorkingHour * hourlyRates;
    }
}

class Company {
    private List<Employee> employees;
    private List<Department> departments;

    // Getter and setter methods for all private properties

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary of all employees in the company.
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
     * @return The total commission amount for all salespeople in the company.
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
     * @return The total holiday premiums paid to all shift workers in the company.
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

enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

class Department {
    private DepartmentType type;
    private List<Employee> employees;

    // Getter and setter methods for all private properties

    /**
     * Get the average worker working hours for the department.
     * @return The average worker working hours for the department.
     */
    public double getAverageWorkerWorkingHours() {
        if (employees.isEmpty()) {
            return 0.0;
        }
        double totalWorkingHours = 0.0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalWorkingHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }
        return totalWorkingHours / workerCount;
    }
}
/*=== COMPILE LOG ===
2025-06-29 05:12:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample2\src\FJC.java:91: 错误: weeklyWorkingHour 在 Worker 中是 private 访问控制
        return (weeklyWorkingHour * hourlyRates) + holidayPremium;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample2\src\FJC.java:91: 错误: hourlyRates 在 Worker 中是 private 访问控制
        return (weeklyWorkingHour * hourlyRates) + holidayPremium;
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample2\src\FJC.java:99: 错误: weeklyWorkingHour 在 Worker 中是 private 访问控制
        return weeklyWorkingHour * hourlyRates;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample2\src\FJC.java:99: 错误: hourlyRates 在 Worker 中是 private 访问控制
        return weeklyWorkingHour * hourlyRates;
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample2\src\FJC.java:174: 错误: 找不到符号
                totalWorkingHours += ((Worker) employee).getWeeklyWorkingHour();
                                                        ^
  符号:   方法 getWeeklyWorkingHour()
  位置: 类 Worker
5 个错误
=== END COMPILE LOG ===*/
