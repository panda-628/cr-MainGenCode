/**
 * Employee class represents a basic employee with common attributes such as department, name, date of birth, and social insurance number.
 */
 class Employee {
    private String department;
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;

    // Getters and Setters
public Employee() {
    }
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
}

/**
 * Worker class represents an employee who is a worker with specific attributes such as weekly working hours and hourly rates.
 */
 class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    // Getters and Setters
public Worker() {
    }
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
     * Calculate the total salary of the worker.
     * @return Total salary of the worker.
     */
    public double calculateTotalSalary() {
        // Logic to calculate total salary
    }
}

/**
 * SalesPerson class represents an employee who is a sales person with specific attributes such as fixed salary, amount of sales made, and commission percentage.
 */
 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and Setters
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
     * Calculate the total salary of the sales person.
     * @return Total salary of the sales person.
     */
    public double calculateTotalSalary() {
        // Logic to calculate total salary
    }

    /**
     * Calculate the total commission amount for the sales person.
     * @return Total commission amount for the sales person.
     */
    public double calculateTotalCommission() {
        // Logic to calculate total commission
    }
}

/**
 * Manager class represents an employee who is a manager with specific attributes such as position and subordinates.
 */
 class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

    // Getters and Setters
public Manager() {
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

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    /**
     * Get the number of direct subordinate employees for the manager.
     * @return Number of direct subordinate employees for the manager.
     */
    public int getNumberOfSubordinates() {
        // Logic to get the number of direct subordinate employees
    }
}

/**
 * Department class represents a department in the company.
 */
 class Department {
    private String name;
    private List<Employee> employees;

    // Getters and Setters
public Department() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Find average working hours per week for all workers in the department.
     * @return Average working hours per week for all workers in the department.
     */
    public double findAverageWorkingHours() {
        // Logic to find average working hours
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample4\src\FJC.java:132: 错误: 找不到符号
    private List<Employee> subordinates;
            ^
  符号:   类 List
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample4\src\FJC.java:143: 错误: 找不到符号
    public List<Employee> getSubordinates() {
           ^
  符号:   类 List
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample4\src\FJC.java:147: 错误: 找不到符号
    public void setSubordinates(List<Employee> subordinates) {
                                ^
  符号:   类 List
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample4\src\FJC.java:165: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample4\src\FJC.java:176: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample4\src\FJC.java:180: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Department
6 个错误
=== END COMPILE LOG ===*/
