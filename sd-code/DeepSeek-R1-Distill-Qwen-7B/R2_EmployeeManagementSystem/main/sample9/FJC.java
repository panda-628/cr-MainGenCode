import java.util.ArrayList;
import java.util.List;

 enum Position {
    SALESMAN,
    DEPARTMENT_MANAGER,
    // Add other positions as needed
}

 class Company {
    private final List<Employee> allEmployees;

public Company() {
    }
    public Company(List<Employee> allEmployees) {
        this.allEmployees = allEmployees;
    }

    public List<Employee> getAllEmployees() {
        return allEmployees;
    }

    /**
     * Calculate the total salary of all employees.
     * @return the total salary with two decimal places.
     */
    public double getTotalSalary() {
        double total = 0.0;
        for (Employee e : allEmployees) {
            total += calculateSalary(e);
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate the average working hours per worker in the delivery department.
     * @return the average, or 0 if no workers.
     */
    public double getAverageWorkingHoursInDelivery() {
        List<Employee> deliveryWorkers = new ArrayList<>();
        for (Employee e : allEmployees) {
            if (e.getDepartment() != null && e.getDepartment().getName().equals("Delivery") && e instanceof Worker) {
                deliveryWorkers.add(e);
            }
        }
        if (deliveryWorkers.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Employee e : deliveryWorkers) {
            sum += ((Worker) e).getWeeklyWorkingHours();
        }
        return sum / deliveryWorkers.size();
    }

    /**
     * Calculate the total commission for all salespeople.
     * @return the total commission with two decimal places.
     */
    public double getTotalCommission() {
        double total = 0.0;
        for (Employee e : allEmployees) {
            if (e instanceof Salesperson) {
                total += ((Salesperson) e).calculateSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate the total holiday premium for shift workers in the delivery department.
     * @return the total with two decimal places.
     */
    public double getTotalHolidayPremium() {
        double total = 0.0;
        for (Employee e : allEmployees) {
            if (e instanceof Worker && ((Worker) e).isShiftWorker() && e.getDepartment() != null && e.getDepartment().getName().equals("Delivery")) {
                total += ((Worker) e).getHolidayPremium();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinates for each manager in the delivery department.
     * @return a map from manager to the number of subordinates in the delivery department.
     */
    public Map<Manager, Integer> getManagerSubordinateCountsInDelivery() {
        Map<Manager, Integer> counts = new HashMap<>();
        List<Manager> managers = getManagers();
        for (Manager manager : managers) {
            int count = 0;
            for (Employee e : manager.getSubordinates()) {
                if (e.getDepartment() != null && e.getDepartment().getName().equals("Delivery")) {
                    count++;
                }
            }
            counts.put(manager, count);
        }
        return counts;
    }

    private List<Manager> getManagers() {
        List<Manager> managers = new ArrayList<>();
        for (Employee e : allEmployees) {
            if (e instanceof Manager) {
                managers.add(e);
            }
        }
        return managers;
    }
}

 class Department {
    private final String name;
    private final Manager manager;
    private List<Employee> employees;

public Department() {
        this.employees = new ArrayList<>();
    }
    public Department(String name, Manager manager) {
        this.name = name;
        this.manager = manager;
        this.employees = new ArrayList<>();
    }

    public String getName() { return name; }
    public Manager getManager() { return manager; }
    public List<Employee> getEmployees() { return employees; }
}

 class Manager {
    private final Position position;
    private double salary;
    private List<Employee> subordinates;

public Manager() {
        this.salary = salary;
    }
    public Manager(String id, String name, Position position, Department department, List<Employee> subordinates) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.subordinates = subordinates;
    }

    public Position getPosition() { return position; }
    public double getSalary() { return salary; }
    public List<Employee> getSubordinates() { return subordinates; }
}

 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double holidayPremium;

    public Worker(String id, Date dateOfBirth, Department department, String socialInsuranceNumber, double weeklyWorkingHours, double holidayPremium) {
        super(id, dateOfBirth, department, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.holidayPremium = holidayPremium;
    }

    @Override
    public double calculateSalary() {
        return weeklyWorkingHours * getHourlyRate();
    }

    @Override
    public boolean isShiftWorker() { return true; }
    @Override
    public double getHolidayPremium() { return holidayPremium; }
}

 class Salesperson extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

public Salesperson() {
    }
    public Salesperson(String id, Date dateOfBirth, Department department, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
        super(id, dateOfBirth, department, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    public double calculateSalary() {
        return salary + (amountOfSales * commissionPercentage);
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:04:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:11: 错误: 找不到符号
    private final List<Employee> allEmployees;
                       ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:13: 错误: 找不到符号
    public Company(List<Employee> allEmployees) {
                        ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:17: 错误: 找不到符号
    public List<Employee> getAllEmployees() {
                ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:86: 错误: 找不到符号
    public Map<Manager, Integer> getManagerSubordinateCountsInDelivery() {
           ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:131: 错误: 找不到符号
    private List<Employee> subordinates;
                 ^
  符号:   类 Employee
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:133: 错误: 找不到符号
    public Manager(String id, String name, Position position, Department department, List<Employee> subordinates) {
                                                                                          ^
  符号:   类 Employee
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:143: 错误: 找不到符号
    public List<Employee> getSubordinates() { return subordinates; }
                ^
  符号:   类 Employee
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:115: 错误: 找不到符号
    private List<Employee> employees;
                 ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:125: 错误: 找不到符号
    public List<Employee> getEmployees() { return employees; }
                ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:146: 错误: 找不到符号
 class Worker extends Employee {
                      ^
  符号: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:150: 错误: 找不到符号
public Worker() {
        this.name = name;
    }
    public Worker(String id, Date dateOfBirth, Department department, String socialInsuranceNumber, double weeklyWorkingHours, double holidayPremium) {
                             ^
  符号:   类 Date
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:167: 错误: 找不到符号
 class Salesperson extends Employee {
                           ^
  符号: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:172: 错误: 找不到符号
    public Salesperson(String id, Date dateOfBirth, Department department, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
                                  ^
  符号:   类 Date
  位置: 类 Salesperson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:27: 错误: 找不到符号
        for (Employee e : allEmployees) {
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:38: 错误: 找不到符号
        List<Employee> deliveryWorkers = new ArrayList<>();
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:39: 错误: 找不到符号
        for (Employee e : allEmployees) {
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:48: 错误: 找不到符号
        for (Employee e : deliveryWorkers) {
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:49: 错误: 找不到符号
            sum += ((Worker) e).getWeeklyWorkingHours();
                               ^
  符号:   方法 getWeeklyWorkingHours()
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:60: 错误: 找不到符号
        for (Employee e : allEmployees) {
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:74: 错误: 找不到符号
        for (Employee e : allEmployees) {
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:87: 错误: 找不到符号
        Map<Manager, Integer> counts = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:87: 错误: 找不到符号
        Map<Manager, Integer> counts = new HashMap<>();
                                           ^
  符号:   类 HashMap
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:91: 错误: 找不到符号
            for (Employee e : manager.getSubordinates()) {
                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:103: 错误: 找不到符号
        for (Employee e : allEmployees) {
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:134: 错误: 找不到符号
        this.id = id;
            ^
  符号: 变量 id
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:135: 错误: 找不到符号
        this.name = name;
            ^
  符号: 变量 name
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:156: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:158: 错误: 找不到符号
        return weeklyWorkingHours * getHourlyRate();
                                    ^
  符号:   方法 getHourlyRate()
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:161: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:163: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
30 个错误
=== END COMPILE LOG ===*/
法
    @Override
    ^
30 个错误
=== END COMPILE LOG ===*/
