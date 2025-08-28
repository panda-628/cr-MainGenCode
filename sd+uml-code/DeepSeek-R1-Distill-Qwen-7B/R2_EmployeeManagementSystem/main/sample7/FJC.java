import java.util.ArrayList;
import java.util.List;

 class Employee {
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;
    private double weeklyWorkingHour;
    private double hourlyRates;
    private String position; // Only for Managers
    private double salary; // Only for Managers
    private String department; // Only for Managers

    public Employee(String name, Date birthDate, String socialInsuranceNumber, double weeklyWorkingHour, double hourlyRates, String position, String department) {
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
        this.position = position;
        this.salary = 0.0;
        this.department = department;
    }

    public String getName() { return name; }
    public String getBirthDate() { return birthDate; }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public double getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public double getHourlyRates() { return hourlyRates; }
    public String getPosition() { return position; }
    public String getDepartment() { return department; }
}

 class Manager extends Employee {
    private List<Employee> subordinates;

    public Manager(Employee... subordinates) {
        this.subordinates = subordinates;
    }

    public int GetDirectSubordinateEmployeesCount() {
        return subordinates != null ? subordinates.size() : 0;
    }

    public void setSubordinates(Employee... subordinates) {
        this.subordinates = subordinates;
    }

    @Override
    public String getName() { return super.getName(); }
    @Override
    public Date getBirthDate() { return super.getBirthDate(); }
    @Override
    public String getSocialInsuranceNumber() { return super.getSocialInsuranceNumber(); }
    @Override
    public double getHourlyRates() { return super.getHourlyRates(); }
    @Override
    public String getPosition() { return super.getPosition(); }
    @Override
    public String getDepartment() { return super.getDepartment(); }
}

 class SalesPeople extends Employee {
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPeople(double amountOfSales, double commissionPercentage) {
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    public void setAmountOfSales(double amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    public double getAmountOfSales() { return amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
}

 class Worker extends Employee {
    private double holidayPremium;

    public Worker(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    public double getHolidayPremium() { return holidayPremium; }
}

 class ShiftWorker extends Worker {
    public ShiftWorker(String position, double salary, double holidayPremium) {
        super(salary, null, null, 0.0, 0.0, position, "DELIVERY");
        this.holidayPremium = holidayPremium;
    }
}

 class OffShiftWorker extends Worker {
    public OffShiftWorker(String position, double salary) {
        super(salary, null, null, 0.0, 0.0, position, "DELIVERY");
    }
}

 class Company {
    private List<Employee> employees;
    private List<Manager> managers;

    public Company() {
        this.employees = new ArrayList<>();
        this.managers = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void addManager(Manager manager) {
        managers.add(manager);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Manager> getManagers() {
        return managers;
    }

    public double CalculateTotalEmployeeSalary() {
        double total = 0;
        for (Employee e : employees) {
            if (e instanceof SalesPeople) {
                total += e.salary + (e.amountOfSales * e.commissionPercentage);
            } else if (e instanceof Manager) {
                total += e.salary;
            } else if (e instanceof Worker) {
                double weekly = e.weeklyWorkingHour * e.hourlyRates;
                if (e instanceof ShiftWorker) {
                    total += e.holidayPremium;
                }
                total += weekly;
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public double CalculateTotalSalesPeopleCommission() {
        double total = 0;
        for (Employee e : employees) {
            if (e instanceof SalesPeople) {
                total += e.amountOfSales * e.commissionPercentage;
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public double CalculateTotalShiftWorkerHolidayPremiums() {
        double total = 0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker && e.department.equals("DELIVERY")) {
                total += e.holidayPremium;
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public double CalculateTotalCommission() {
        double total = 0;
        for (Employee e : employees) {
            if (e instanceof SalesPeople) {
                total += e.salary + (e.amountOfSales * e.commissionPercentage);
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public Map<String, Integer> GetManagerSubordinateCounts() {
        Map<String, Integer> counts = new HashMap<>();
        for (Manager m : managers) {
            String name = m.getName();
            counts.put(name, m.GetDirectSubordinateEmployeesCount());
        }
        return counts;
    }
}

 class Department {
    private List<Employee> employees;
    private String type;
    private String name;

    public Department(String type, String name) {
        this.type = type;
        this.name = name;
        employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public String getType() { return type; }
    public String getName() { return name; }
    public List<Employee> getEmployees() { return employees; }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:6: 错误: 找不到符号
    private Date birthDate;
            ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:14: 错误: 找不到符号
    public Employee(String name, Date birthDate, String socialInsuranceNumber, double weeklyWorkingHour, double hourlyRates, String position, String department) {
                                 ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:52: 错误: 找不到符号
    public Date getBirthDate() { return super.getBirthDate(); }
           ^
  符号:   类 Date
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:184: 错误: 找不到符号
    public Map<String, Integer> GetManagerSubordinateCounts() {
           ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:37: 错误: 无法将类 Employee中的构造器 Employee应用到给定类型;
    public Manager(Employee... subordinates) {
                                             ^
  需要: String,Date,String,double,double,String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:38: 错误: 不兼容的类型: Employee[]无法转换为List<Employee>
        this.subordinates = subordinates;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:46: 错误: 不兼容的类型: Employee[]无法转换为List<Employee>
        this.subordinates = subordinates;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:67: 错误: 无法将类 Employee中的构造器 Employee应用到给定类型;
    public SalesPeople(double amountOfSales, double commissionPercentage) {
                                                                          ^
  需要: String,Date,String,double,double,String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:87: 错误: 无法将类 Employee中的构造器 Employee应用到给定类型;
    public Worker(double holidayPremium) {
                                         ^
  需要: String,Date,String,double,double,String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:100: 错误: 无法将类 Worker中的构造器 Worker应用到给定类型;
        super(salary, null, null, 0.0, 0.0, position, "DELIVERY");
        ^
  需要: double
  找到:    double,<空值>,<空值>,double,double,String,String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:101: 错误: holidayPremium 在 Worker 中是 private 访问控制
        this.holidayPremium = holidayPremium;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:107: 错误: 无法将类 Worker中的构造器 Worker应用到给定类型;
        super(salary, null, null, 0.0, 0.0, position, "DELIVERY");
        ^
  需要: double
  找到:    double,<空值>,<空值>,double,double,String,String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:140: 错误: salary 在 Employee 中是 private 访问控制
                total += e.salary + (e.amountOfSales * e.commissionPercentage);
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:140: 错误: 找不到符号
                total += e.salary + (e.amountOfSales * e.commissionPercentage);
                                      ^
  符号:   变量 amountOfSales
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:140: 错误: 找不到符号
                total += e.salary + (e.amountOfSales * e.commissionPercentage);
                                                        ^
  符号:   变量 commissionPercentage
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:142: 错误: salary 在 Employee 中是 private 访问控制
                total += e.salary;
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:144: 错误: weeklyWorkingHour 在 Employee 中是 private 访问控制
                double weekly = e.weeklyWorkingHour * e.hourlyRates;
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:144: 错误: hourlyRates 在 Employee 中是 private 访问控制
                double weekly = e.weeklyWorkingHour * e.hourlyRates;
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:146: 错误: 找不到符号
                    total += e.holidayPremium;
                              ^
  符号:   变量 holidayPremium
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:158: 错误: 找不到符号
                total += e.amountOfSales * e.commissionPercentage;
                          ^
  符号:   变量 amountOfSales
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:158: 错误: 找不到符号
                total += e.amountOfSales * e.commissionPercentage;
                                            ^
  符号:   变量 commissionPercentage
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:167: 错误: department 在 Employee 中是 private 访问控制
            if (e instanceof ShiftWorker && e.department.equals("DELIVERY")) {
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:168: 错误: 找不到符号
                total += e.holidayPremium;
                          ^
  符号:   变量 holidayPremium
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:178: 错误: salary 在 Employee 中是 private 访问控制
                total += e.salary + (e.amountOfSales * e.commissionPercentage);
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:178: 错误: 找不到符号
                total += e.salary + (e.amountOfSales * e.commissionPercentage);
                                      ^
  符号:   变量 amountOfSales
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:178: 错误: 找不到符号
                total += e.salary + (e.amountOfSales * e.commissionPercentage);
                                                        ^
  符号:   变量 commissionPercentage
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:185: 错误: 找不到符号
        Map<String, Integer> counts = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:185: 错误: 找不到符号
        Map<String, Integer> counts = new HashMap<>();
                                          ^
  符号:   类 HashMap
  位置: 类 Company
28 个错误
=== END COMPILE LOG ===*/
