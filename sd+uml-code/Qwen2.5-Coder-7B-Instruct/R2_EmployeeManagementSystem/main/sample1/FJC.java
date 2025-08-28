import java.util.*;
import java.text.DecimalFormat;

abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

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

    // Abstract methods to be implemented by subclasses
    public abstract double getSalary();
    public abstract double getWorkingHours();
}

class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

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

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    // Method to get the count of direct subordinate employees
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public double getWorkingHours() {
        return 0; // Managers do not have working hours
    }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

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

    @Override
    public double getSalary() {
        return salary + (amountOfSales * commissionPercentage);
    }

    @Override
    public double getWorkingHours() {
        return 0; // Sales people do not have working hours
    }

    // Method to calculate total commission
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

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

    // Abstract methods to be implemented by subclasses
    public abstract double getSalary();
    public abstract double getWorkingHours();
}

class ShiftWorker extends Worker {
    private double holidayPremium;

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

    @Override
    public double getSalary() {
        return (weeklyWorkingHour * hourlyRates) + holidayPremium;
    }

    @Override
    public double getWorkingHours() {
        return weeklyWorkingHour;
    }
}

class OffShiftWorker extends Worker {
    @Override
    public double getSalary() {
        return weeklyWorkingHour * hourlyRates;
    }

    @Override
    public double getWorkingHours() {
        return weeklyWorkingHour;
    }
}

enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    public Department(DepartmentType type) {
        this.type = type;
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    // Method to calculate the average working hours per week for all workers in the department
    public double getAverageWorkerWorkingHours() {
        double totalHours = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += employee.getWorkingHours();
            }
        }
        if (employees.isEmpty()) {
            return 0;
        }
        return totalHours / employees.size();
    }
}

class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    public Company() {
    }

    // Getters and Setters
    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    // Method to calculate the total salary of all employees in the company
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            totalSalary += employee.getSalary();
        }
        DecimalFormat df = new DecimalFormat("#.00");
        return Double.parseDouble(df.format(totalSalary));
    }

    // Method to calculate the total commission amount for all salespeople in the company
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).getTotalCommission();
            }
        }
        DecimalFormat df = new DecimalFormat("#.00");
        return Double.parseDouble(df.format(totalCommission));
    }

    // Method to calculate the total holiday premiums paid to all shift workers in the company
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalHolidayPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalHolidayPremiums += ((ShiftWorker) employee).getHolidayPremium();
            }
        }
        DecimalFormat df = new DecimalFormat("#.00");
        return Double.parseDouble(df.format(totalHolidayPremiums));
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:13:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:97: 错误: 已在类 Manager中定义了方法 getSalary()
    public double getSalary() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:145: 错误: 已在类 SalesPeople中定义了方法 getSalary()
    public double getSalary() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:211: 错误: weeklyWorkingHour 在 Worker 中是 private 访问控制
        return (weeklyWorkingHour * hourlyRates) + holidayPremium;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:211: 错误: hourlyRates 在 Worker 中是 private 访问控制
        return (weeklyWorkingHour * hourlyRates) + holidayPremium;
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:216: 错误: weeklyWorkingHour 在 Worker 中是 private 访问控制
        return weeklyWorkingHour;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:220: 错误: 无法将类 Worker中的构造器 Worker应用到给定类型;
class OffShiftWorker extends Worker {
^
  需要: String,String,Date,String,int,double
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:223: 错误: weeklyWorkingHour 在 Worker 中是 private 访问控制
        return weeklyWorkingHour * hourlyRates;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:223: 错误: hourlyRates 在 Worker 中是 private 访问控制
        return weeklyWorkingHour * hourlyRates;
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:228: 错误: weeklyWorkingHour 在 Worker 中是 private 访问控制
        return weeklyWorkingHour;
               ^
9 个错误
=== END COMPILE LOG ===*/
