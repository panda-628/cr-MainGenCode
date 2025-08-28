import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat;

 enum Role {
    WORKER,
    SALESPERSON,
    MANAGER
}

 class Employee {
    private String name;
    private String department;
    private Role role;
    private Date dob;
    private String insurance;

public Employee() {
    }
    public Employee(String name, String department, Role role, Date dob, String insurance) {
        this.name = name;
        this.department = department;
        this.role = role;
        this.dob = dob;
        this.insurance = insurance;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public Role getRole() { return role; }
    public Date getDOB() { return dob; }
    public String getInsurance() { return insurance; }
}

 class Worker extends Employee {
    private double weeklyHours;
    private boolean isShiftWorker;

    public Worker(String name, String department, Date dob, String insurance, double weeklyHours, boolean isShiftWorker) {
        super(name, department, Role.WORKER, dob, insurance);
        this.weeklyHours = weeklyHours;
        this.isShiftWorker = isShiftWorker;
    }

    public double getWeeklyHours() { return weeklyHours; }
    public boolean isShiftWorker() { return isShiftWorker; }
}

 class SalesPerson extends Employee {
    private double fixedSalary;
    private double salesAmount;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, String department, Date dob, String insurance, double fixedSalary, double salesAmount, double commissionPercentage) {
        super(name, department, Role.SALESPERSON, dob, insurance);
        this.fixedSalary = fixedSalary;
        this.salesAmount = salesAmount;
        this.commissionPercentage = commissionPercentage;
    }

    public double getFixedSalary() { return fixedSalary; }
    public double getSalesAmount() { return salesAmount; }
    public double getCommissionPercentage() { return commissionPercentage; }
}

 class Manager extends Employee {
    private List<Employee> subordinates;

public Manager() {
    }
    public Manager(String name, String department, Role role, Date dob, String insurance, List<Employee> subordinates) {
        super(name, department, Role.MANAGER, dob, insurance);
        this.subordinates = subordinates;
    }

    public List<Employee> getSubordinates() { return subordinates; }
    public int getSubordinateCount() { return subordinates.size(); }
}

 class EmployeeManager {
    private List<Employee> employees = new ArrayList<>();

public EmployeeManager() {
    }
    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Calculates the total salary for all employees in the company.
     * Total salary = sum(workers' salary + salespeople's salary + managers' salary).
     * Workers' salary = weekly working hours * hourly rates + [holiday premium for shift workers].
     * Salespeople's salary = salary + amount of sales * commission percentage.
     * Managers' salary = fixed salary.
     * @param: returns total salary with two decimal places.
     */
    public double getTotalSalary() {
        double total = 0.0;
        for (Employee e : getEmployees()) {
            if (e instanceof Worker) {
                Worker w = (Worker) e;
                total += w.getWeeklyHours() * w.getHourlyRate();
                if (w.isShiftWorker()) {
                    total += calculateHolidayPremium(w);
                }
            } else if (e instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) e;
                total += sp.getFixedSalary() + (sp.getSalesAmount() * sp.getCommissionPercentage());
            } else if (e instanceof Manager) {
                Manager m = (Manager) e;
                total += m.getFixedSalary();
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Calculates the average weekly hours for workers in the delivery department.
     * @param: returns average rounded to two decimal places.
     * @return: double
     * @throws IllegalArgumentException if no workers in delivery department.
     */
    public double getAverageWeeklyHoursInDelivery() {
        double sum = 0.0;
        int count = 0;
        for (Employee e : getEmployees()) {
            if (e instanceof Worker && ((Worker) e).getRole() == Role.WORKER && ((Worker) e).getDepartment() == "delivery") {
                sum += ((Worker) e).getWeeklyHours();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return Math.round(sum * 100) / 100.0;
    }

    /**
     * Calculates the total commission for all salespeople.
     * @param: returns total commission with two decimal places.
     * @return: double
     */
    public double getTotalCommission() {
        double total = 0.0;
        for (Employee e : getEmployees()) {
            if (e instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) e;
                total += sp.getFixedSalary() + (sp.getSalesAmount() * sp.getCommissionPercentage());
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Returns the number of direct subordinates for each manager.
     * @param: returns array of integers where each element is the count for each manager.
     * @return: int[]
     */
    public int[] getManagerSubordinateCounts() {
        int[] counts = new int[employees.size()];
        for (int i = 0; i < counts.length; i++) {
            Employee employee = employees.get(i);
            if (employee instanceof Manager) {
                counts[i] = ((Manager) employee).getSubordinateCount();
            } else {
                counts[i] = 0;
            }
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:04:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:15: 错误: 找不到符号
    private Date dob;
            ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:18: 错误: 找不到符号
    public Employee(String name, String department, Role role, Date dob, String insurance) {
                                                               ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:29: 错误: 找不到符号
    public Date getDOB() { return dob; }
           ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:37: 错误: 找不到符号
    public Worker(String name, String department, Date dob, String insurance, double weeklyHours, boolean isShiftWorker) {
                                                  ^
  符号:   类 Date
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:52: 错误: 找不到符号
    public SalesPerson(String name, String department, Date dob, String insurance, double fixedSalary, double salesAmount, double commissionPercentage) {
                                                       ^
  符号:   类 Date
  位置: 类 SalesPerson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:67: 错误: 找不到符号
    public Manager(String name, String department, Role role, Date dob, String insurance, List<Employee> subordinates) {
                                                              ^
  符号:   类 Date
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:100: 错误: 找不到符号
                total += w.getWeeklyHours() * w.getHourlyRate();
                                               ^
  符号:   方法 getHourlyRate()
  位置: 类型为Worker的变量 w
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:102: 错误: 找不到符号
                    total += calculateHolidayPremium(w);
                             ^
  符号:   方法 calculateHolidayPremium(Worker)
  位置: 类 EmployeeManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:109: 错误: 找不到符号
                total += m.getFixedSalary();
                          ^
  符号:   方法 getFixedSalary()
  位置: 类型为Manager的变量 m
9 个错误
=== END COMPILE LOG ===*/
