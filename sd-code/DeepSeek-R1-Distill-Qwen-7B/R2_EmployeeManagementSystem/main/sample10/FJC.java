import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Represents a department within the company.
 */
 class Department {
    private String name;
    private Manager manager;
    private List<Employee> employees;

public Department() {
        this.manager = null;
        this.employees = new ArrayList<>();
    }
    public Department(String name) {
        this.name = name;
        this.manager = null;
        this.employees = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public void addEmployee<Employee>(Employee employee) {
        employees.add(employee);
    }
}

/**
 * Represents an employee with personal information and specific details based on their role.
 */
 class Employee {
    private String name;
    private Date dob;
    private String socialNumber;
    private Department department;
    private String role;
    private double weeklyWorkingHours;
    private double hourlyRate;
    private String holidayPremium;
    private String fixedSalary;
    private double salesAmount;
    private double commissionPercentage;

public Employee() {
        this.weeklyWorkingHours = 0;
        this.hourlyRate = 0;
        this.holidayPremium = 0;
    }
    public Employee(String name, Date dob, String socialNumber, Department department, String role) {
        this.name = name;
        this.dob = dob;
        this.socialNumber = socialNumber;
        this.department = department;
        this.role = role;
        this.weeklyWorkingHours = 0;
        this.hourlyRate = 0;
        this.holidayPremium = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

    public String getSocialNumber() {
        return socialNumber;
    }

    public void setSocialNumber(String socialNumber) {
        this.socialNumber = socialNumber;
    }

    public String getDepartment() {
        return department.getName();
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(double weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
    }

    public double getSalesAmount() {
        return salesAmount;
    }

    public void setSalesAmount(double salesAmount) {
        this.salesAmount = salesAmount;
    }

    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }
}

/**
 * Manages a department and has specific responsibilities such as managing subordinates and salary calculations.
 */
 class Manager extends Employee {
    private String position;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String position) {
        super(name, null, null, null, "manager", position);
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
    }
}

 /**
  * Computes the total salary for all employees.
  * @param employees all employees in the company
  * @return total salary rounded to two decimal places
  */
public static double computeTotalSalary(List<Employee> employees) {
    double total = 0.0;
    for (Employee e : employees) {
        if (e instanceof Manager) {
            total += e.getSalary();
        } else if (e.getRole().equals("worker")) {
            total += e.getWeeklyWorkingHours() * e.getHourlyRate() + e.getHolidayPremium();
        } else if (e.getRole().equals("salesperson")) {
            total += e.getFixedSalary() + (e.getSalesAmount() * e.getCommissionPercentage());
        }
    }
    return Math.round(total * 100.0) / 100.0;
}

 /**
  * Computes the average working hours per week for all workers in the delivery department.
  * @param employees all employees in the company
  * @return average working hours rounded to two decimal places
  */
public static double computeAverageWorkingHoursForDeliveryDepartment(List<Employee> employees) {
    double sum = 0.0;
    int count = 0;
    for (Employee e : employees) {
        if (e instanceof Employee && e.getRole().equals("worker") && e.getDepartment().getName().equals("delivery")) {
            sum += e.getWeeklyWorkingHours();
            count++;
        }
    }
    if (count == 0) {
        return 0.0;
    }
    return Math.round(sum * 100.0) / 100.0;
}

 /**
  * Computes the total commission for all salespeople.
  * @param employees all employees in the company
  * @return total commission rounded to two decimal places
  */
public static double computeTotalCommission(List<Employee> employees) {
    double total = 0.0;
    for (Employee e : employees) {
        if (e instanceof Employee && e.getRole().equals("salesperson")) {
            total += e.getSalesAmount() * e.getCommissionPercentage();
        }
    }
    return Math.round(total * 100.0) / 100.0;
}

 /**
  * Computes the total holiday premium for all shift workers in the delivery department.
  * @param employees all employees in the company
  * @return total holiday premium rounded to two decimal places
  */
public static double computeTotalHolidayPremium(List<Employee> employees) {
    double total = 0.0;
    for (Employee e : employees) {
        if (e instanceof Employee && e.getRole().equals("worker") && e.getDepartment().getName().equals("delivery")) {
            total += e.getHolidayPremium();
        }
    }
    return Math.round(total * 100.0) / 100.0;
}

 /**
  * Computes the number of direct subordinates for each manager.
  * @param managers all managers in the company
  * @return map from manager names to their subordinate count
  */
public static Map<String, Integer> computeManagerSubordinateCount(List<Employee> employees) {
    Map<String, Integer> countMap = new HashMap<>();
    for (Employee e : employees) {
        if (e instanceof Manager) {
            String name = e.getName();
            int count = e.getSubordinates().size();
            countMap.put(name, count);
        }
    }
    return countMap;
}
/*=== COMPILE LOG ===
2025-06-29 18:04:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:39: 错误: 需要'('
    public void addEmployee<Employee>(Employee employee) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:39: 错误: 非法的类型开始
    public void addEmployee<Employee>(Employee employee) {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:202: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public static double computeTotalSalary(List<Employee> employees) {
              ^
  （请使用 --enable-preview 以启用 隐式声明的类）
3 个错误
=== END COMPILE LOG ===*/
