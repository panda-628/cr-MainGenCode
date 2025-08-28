/**
 * Employee class represents an employee in the company.
 */
 class Employee {
    private String name;
    private String department;
    private String dateOfBirth;
    private String socialInsuranceNumber;

    // Getter and setter methods for all private properties

    /**
     * Get the name of the employee.
     * @return The name of the employee
     */
public Employee() {
    }
    public String getName() {
        return name;
    }

    /**
     * Set the name of the employee.
     * @param name The name of the employee
     */
    public void setName(String name) {
        this.name = name;
    }

    // Other getter and setter methods for department, dateOfBirth, and socialInsuranceNumber
}

/**
 * Worker class represents a worker in the company.
 */
 class Worker extends Employee {
    private int weeklyWorkingHours;
    private double hourlyRates;

    // Getter and setter methods for all private properties

    /**
     * Get the weekly working hours of the worker.
     * @return The weekly working hours of the worker
     */
public Worker() {
    }
    public int getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    /**
     * Set the weekly working hours of the worker.
     * @param weeklyWorkingHours The weekly working hours of the worker
     */
    public void setWeeklyWorkingHours(int weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    // Other getter and setter methods for hourlyRates
}

/**
 * SalesPerson class represents a sales person in the company.
 */
 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getter and setter methods for all private properties

    // Other getter and setter methods for fixedSalary, amountOfSales, and commissionPercentage
public SalesPerson() {
    }
}

/**
 * Manager class represents a manager in the company.
 */
 class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

    // Getter and setter methods for all private properties

    // Other getter and setter methods for position and subordinates
public Manager() {
    }
}

/**
 * Department class represents a department in the company.
 */
 class Department {
    // Implementation of Department class
public Department() {
    }
}

/**
 * Company class represents the company and contains a list of employees and departments.
 */
 class Company {
    private List<Employee> employees;
    private List<Department> departments;

    // Getter and setter methods for all private properties

    // Other getter and setter methods for employees and departments

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary of all employees in the company
     */
public Company() {
    }
    public double calculateTotalSalary() {
        // Method implementation
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return The average working hours per week for all workers in the delivery department
     */
    public double findAverageWorkingHoursInDeliveryDepartment() {
        // Method implementation
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return The total commission amount for all salespeople in the company
     */
    public double calculateTotalCommissionAmount() {
        // Method implementation
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums paid to all shift workers in the company
     */
    public double calculateTotalHolidayPremiums() {
        // Method implementation
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A map of managers and their number of direct subordinate employees
     */
    public Map<Manager, Integer> getNumberOfDirectSubordinates() {
        // Method implementation
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample8\src\FJC.java:77: 错误: 找不到符号
    private List<Employee> subordinates;
            ^
  符号:   类 List
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample8\src\FJC.java:95: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample8\src\FJC.java:96: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample8\src\FJC.java:138: 错误: 找不到符号
    public Map<Manager, Integer> getNumberOfDirectSubordinates() {
           ^
  符号:   类 Map
  位置: 类 Company
4 个错误
=== END COMPILE LOG ===*/
