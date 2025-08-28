/**
 * Base class representing an employee.
 */
 class Employee {
    private String name;
    private LocalDate dateOfBirth;
    private String socialInsuranceNumber;

    /**
     * Get the name of the employee.
     * @return The name of the employee.
     */
public Employee() {
    }
    public String getName() {
        return name;
    }

    /**
     * Set the name of the employee.
     * @param name The name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the date of birth of the employee.
     * @return The date of birth of the employee.
     */
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    /**
     * Set the date of birth of the employee.
     * @param dateOfBirth The date of birth of the employee.
     */
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    /**
     * Get the social insurance number of the employee.
     * @return The social insurance number of the employee.
     */
    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    /**
     * Set the social insurance number of the employee.
     * @param socialInsuranceNumber The social insurance number of the employee.
     */
    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }
}

/**
 * Class representing a worker.
 */
 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRates;

    /**
     * Get the weekly working hours of the worker.
     * @return The weekly working hours of the worker.
     */
public Worker() {
    }
    public double getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    /**
     * Set the weekly working hours of the worker.
     * @param weeklyWorkingHours The weekly working hours of the worker.
     */
    public void setWeeklyWorkingHours(double weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    /**
     * Get the hourly rates of the worker.
     * @return The hourly rates of the worker.
     */
    public double getHourlyRates() {
        return hourlyRates;
    }

    /**
     * Set the hourly rates of the worker.
     * @param hourlyRates The hourly rates of the worker.
     */
    public void setHourlyRates(double hourlyRates) {
        this.hourlyRates = hourlyRates;
    }

    /**
     * Calculate the salary of the worker.
     * @return The calculated salary of the worker.
     */
    public double calculateSalary() {
        return weeklyWorkingHours * hourlyRates;
    }
}

/**
 * Class representing a sales person.
 */
 class SalesPerson extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    /**
     * Get the salary of the sales person.
     * @return The salary of the sales person.
     */
public SalesPerson() {
    }
    public double getSalary() {
        return salary;
    }

    /**
     * Set the salary of the sales person.
     * @param salary The salary of the sales person.
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * Get the amount of sales made by the sales person.
     * @return The amount of sales made by the sales person.
     */
    public double getAmountOfSales() {
        return amountOfSales;
    }

    /**
     * Set the amount of sales made by the sales person.
     * @param amountOfSales The amount of sales made by the sales person.
     */
    public void setAmountOfSales(double amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    /**
     * Get the commission percentage of the sales person.
     * @return The commission percentage of the sales person.
     */
    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    /**
     * Set the commission percentage of the sales person.
     * @param commissionPercentage The commission percentage of the sales person.
     */
    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    /**
     * Calculate the salary of the sales person.
     * @return The calculated salary of the sales person.
     */
    public double calculateSalary() {
        return salary + amountOfSales * commissionPercentage;
    }
}

/**
 * Class representing a manager.
 */
 class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, LocalDate dateOfBirth, String socialInsuranceNumber, String position) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    /**
     * Get the position of the manager.
     * @return The position of the manager.
     */
    public String getPosition() {
        return position;
    }

    /**
     * Set the position of the manager.
     * @param position The position of the manager.
     */
    public void setPosition(String position) {
        this.position = position;
    }

    /**
     * Get the list of subordinates of the manager.
     * @return The list of subordinates of the manager.
     */
    public List<Employee> getSubordinates() {
        return subordinates;
    }

    /**
     * Add a subordinate to the manager.
     * @param subordinate The subordinate to add.
     */
    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
    }

    /**
     * Remove a subordinate from the manager.
     * @param subordinate The subordinate to remove.
     */
    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }

    /**
     * Calculate the salary of the manager.
     * @return The calculated salary of the manager.
     */
    public double calculateSalary() {
        return salary;
    }

    /**
     * Get the number of direct subordinate employees for the manager.
     * @return The number of direct subordinate employees.
     */
    public int getNumberOfSubordinates() {
        return subordinates.size();
    }
}

/**
 * Class representing a department.
 */
 class Department {
    private String name;
    private Manager manager;
    private List<Employee> employees;

public Department() {
        this.employees = new ArrayList<>();
    }
    public Department(String name, Manager manager) {
        this.name = name;
        this.manager = manager;
        this.employees = new ArrayList<>();
    }

    /**
     * Get the name of the department.
     * @return The name of the department.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the department.
     * @param name The name of the department.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the manager of the department.
     * @return The manager of the department.
     */
    public Manager getManager() {
        return manager;
    }

    /**
     * Set the manager of the department.
     * @param manager The manager of the department.
     */
    public void setManager(Manager manager) {
        this.manager = manager;
    }

    /**
     * Get the list of employees in the department.
     * @return The list of employees in the department.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Add an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Remove an employee from the department.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }
}

/**
 * Class representing the company.
 */
 class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    /**
     * Add a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Remove a department from the company.
     * @param department The department to remove.
     */
    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary of all employees.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0.0;
        for (Department department : departments) {
            totalSalary += department.getManager().calculateSalary();
            for (Employee employee : department.getEmployees()) {
                totalSalary += employee.calculateSalary();
            }
        }
        return totalSalary;
    }

    /**
     * Calculate the average working hours per week for all workers in the delivery department.
     * @return The average working hours per week.
     */
    public double calculateAverageWorkingHoursDelivery() {
        double totalWorkingHours = 0.0;
        int numberOfWorkers = 0;
        for (Department department : departments) {
            if ("Delivery".equals(department.getName())) {
                for (Employee employee : department.getEmployees()) {
                    if (employee instanceof Worker) {
                        totalWorkingHours += ((Worker) employee).getWeeklyWorkingHours();
                        numberOfWorkers++;
                    }
                }
            }
        }
        return numberOfWorkers > 0 ? totalWorkingHours / numberOfWorkers : 0.0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return The total commission amount.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0.0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof SalesPerson) {
                    totalCommission += ((SalesPerson) employee).getAmountOfSales() * ((SalesPerson) employee).getCommissionPercentage();
                }
            }
        }
        return totalCommission;
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the delivery department.
     * @return The total holiday premiums.
     */
    public double calculateTotalHolidayPremiumsDelivery() {
        double totalPremiums = 0.0;
        for (Department department : departments) {
            if ("Delivery".equals(department.getName())) {
                for (Employee employee : department.getEmployees()) {
                    if (employee instanceof Worker && employee.calculateSalary() > 0) {
                        totalPremiums += employee.calculateSalary() * 0.1; // Example premium calculation
                    }
                }
            }
        }
        return totalPremiums;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:07:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:6: 错误: 找不到符号
    private LocalDate dateOfBirth;
            ^
  符号:   类 LocalDate
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:29: 错误: 找不到符号
    public LocalDate getDateOfBirth() {
           ^
  符号:   类 LocalDate
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:37: 错误: 找不到符号
    public void setDateOfBirth(LocalDate dateOfBirth) {
                               ^
  符号:   类 LocalDate
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:176: 错误: 找不到符号
    private List<Employee> subordinates;
            ^
  符号:   类 List
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:178: 错误: 找不到符号
    public Manager(String name, LocalDate dateOfBirth, String socialInsuranceNumber, String position) {
                                ^
  符号:   类 LocalDate
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:204: 错误: 找不到符号
    public List<Employee> getSubordinates() {
           ^
  符号:   类 List
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:247: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:291: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:316: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:181: 错误: 找不到符号
        this.subordinates = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:229: 错误: 找不到符号
        return salary;
               ^
  符号:   变量 salary
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:252: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:319: 错误: 找不到符号
        this.departments = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:347: 错误: 找不到符号
                totalSalary += employee.calculateSalary();
                                       ^
  符号:   方法 calculateSalary()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:398: 错误: 找不到符号
                    if (employee instanceof Worker && employee.calculateSalary() > 0) {
                                                              ^
  符号:   方法 calculateSalary()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample8\src\FJC.java:399: 错误: 找不到符号
                        totalPremiums += employee.calculateSalary() * 0.1; // Example premium calculation
                                                 ^
  符号:   方法 calculateSalary()
  位置: 类型为Employee的变量 employee
16 个错误
=== END COMPILE LOG ===*/
