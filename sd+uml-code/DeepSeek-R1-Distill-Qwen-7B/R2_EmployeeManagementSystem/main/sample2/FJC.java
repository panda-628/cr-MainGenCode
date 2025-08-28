import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

 class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;
    
    public Employee(String department, String name, String birthDate, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public String getDepartment() { return department; }
    public String getName() { return name; }
    public String getBirthDate() { return birthDate; }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
}

 class Manager extends Employee {
    private List<Employee> subordinates;

    public Manager() {
        subordinates = new ArrayList<>();
    }

    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
    }

    public int getDirectSubordinateCounts() {
        return subordinates.size();
    }

    public void setDepartment(Department department) {
        super.setDepartment(department);
    }
}

 class SalesPerson extends Employee {
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(double amountOfSales, double commissionPercentage) {
        super(amountOfSales, null, null, commissionPercentage);
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    public double getAmountOfSales() { return amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
}

 class Worker extends Employee {
    private double weeklyWorkingHour;
    private double hourlyRates;

    public Worker(double weeklyWorkingHour, double hourlyRates) {
        super(weeklyWorkingHour, hourlyRates);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    public double getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public double getHourlyRates() { return hourlyRates; }
}

 class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(double holidayPremium) {
        super(0, 0);
        this.holidayPremium = holidayPremium;
    }

    public double getHolidayPremium() { return holidayPremium; }
}

 class OffShiftWorker extends Worker {
    // No additional properties
}

 class Company {
    private List<Employee> employees;

    public Company(List<Employee> employees) {
        this.employees = employees;
    }

    public double calculateTotalEmployeeSalary() {
        double total = 0;
        for (Employee e : employees) {
            if (e instanceof Manager) {
                total += e.getSalary();
            } else if (e instanceof SalesPerson) {
                total += e.getSalary() + e.getAmountOfSales() * e.getCommissionPercentage();
            } else if (e instanceof Worker) {
                total += e.getWeeklyWorkingHour() * e.getHourlyRates();
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public double calculateTotalSalesPeopleCommission() {
        double total = 0;
        for (Employee e : employees) {
            if (e instanceof SalesPerson) {
                total += e.getAmountOfSales() * e.getCommissionPercentage();
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = 0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker) {
                total += e.getHolidayPremium();
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public int getDirectSubordinateCounts() {
        return getSubordinates().size();
    }

    private List<Employee> getSubordinates() {
        return employees;
    }
}

 class Department {
    private String type;
    private Manager manager;
    private List<Employee> employees;

    public Department(String type, Manager manager, List<Employee> employees) {
        this.type = type;
        this.manager = manager;
        this.employees = employees;
    }

    public String getType() { return type; }
    public void setManager(Manager manager) { this.manager = manager; }
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
}

 class DepartmentWithAverageWorkerWorkingHours implements java.util.Collection<Employee> {
    private double averageWorkerWorkingHours;

    public double getAverageWorkerWorkingHours() {
        List<Employee> employees = getEmployees();
        List<Employee> workersInDelivery = employees.stream()
            .filter(e -> e.isInstance(Worker) && e.getDepartment().getType() == DepartmentType.Delivery)
            .collect(Collectors.toList());
        if (workersInDelivery.isEmpty()) {
            return 0;
        }
        double sum = workersInDelivery.stream()
            .mapToDouble(e -> e.getWeeklyWorkingHour())
            .sum();
        averageWorkerWorkingHours = sum / workersInDelivery.size();
        return averageWorkerWorkingHours;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:9: 错误: 找不到符号
    private Date birthDate;
            ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:28: 错误: 无法将类 Employee中的构造器 Employee应用到给定类型;
    public Manager() {
                     ^
  需要: String,String,String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:41: 错误: 找不到符号
        super.setDepartment(department);
             ^
  符号: 方法 setDepartment(Department)
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:50: 错误: 不兼容的类型: double无法转换为String
        super(amountOfSales, null, null, commissionPercentage);
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:64: 错误: 无法将类 Employee中的构造器 Employee应用到给定类型;
        super(weeklyWorkingHour, hourlyRates);
        ^
  需要: String,String,String,String
  找到:    double,double
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:84: 错误: 无法将类 Worker中的构造器 Worker应用到给定类型;
 class OffShiftWorker extends Worker {
 ^
  需要: double,double
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:99: 错误: 找不到符号
                total += e.getSalary();
                          ^
  符号:   方法 getSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:101: 错误: 找不到符号
                total += e.getSalary() + e.getAmountOfSales() * e.getCommissionPercentage();
                          ^
  符号:   方法 getSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:101: 错误: 找不到符号
                total += e.getSalary() + e.getAmountOfSales() * e.getCommissionPercentage();
                                          ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:101: 错误: 找不到符号
                total += e.getSalary() + e.getAmountOfSales() * e.getCommissionPercentage();
                                                                 ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:103: 错误: 找不到符号
                total += e.getWeeklyWorkingHour() * e.getHourlyRates();
                          ^
  符号:   方法 getWeeklyWorkingHour()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:103: 错误: 找不到符号
                total += e.getWeeklyWorkingHour() * e.getHourlyRates();
                                                     ^
  符号:   方法 getHourlyRates()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:113: 错误: 找不到符号
                total += e.getAmountOfSales() * e.getCommissionPercentage();
                          ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:113: 错误: 找不到符号
                total += e.getAmountOfSales() * e.getCommissionPercentage();
                                                 ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:123: 错误: 找不到符号
                total += e.getHolidayPremium();
                          ^
  符号:   方法 getHolidayPremium()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:156: 错误: DepartmentWithAverageWorkerWorkingHours不是抽象的, 并且未覆盖Collection中的抽象方法clear()
 class DepartmentWithAverageWorkerWorkingHours implements java.util.Collection<Employee> {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:160: 错误: 找不到符号
        List<Employee> employees = getEmployees();
                                   ^
  符号:   方法 getEmployees()
  位置: 类 DepartmentWithAverageWorkerWorkingHours
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:162: 错误: 找不到符号
            .filter(e -> e.isInstance(Worker) && e.getDepartment().getType() == DepartmentType.Delivery)
                                      ^
  符号:   变量 Worker
  位置: 类 DepartmentWithAverageWorkerWorkingHours
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:162: 错误: 找不到符号
            .filter(e -> e.isInstance(Worker) && e.getDepartment().getType() == DepartmentType.Delivery)
                                                                  ^
  符号:   方法 getType()
  位置: 类 String
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:162: 错误: 找不到符号
            .filter(e -> e.isInstance(Worker) && e.getDepartment().getType() == DepartmentType.Delivery)
                                                                                ^
  符号:   变量 DepartmentType
  位置: 类 DepartmentWithAverageWorkerWorkingHours
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample2\src\FJC.java:168: 错误: 找不到符号
            .mapToDouble(e -> e.getWeeklyWorkingHour())
                               ^
  符号:   方法 getWeeklyWorkingHour()
  位置: 类型为Employee的变量 e
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
21 个错误
=== END COMPILE LOG ===*/
