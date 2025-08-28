import java.util.ArrayList;
import java.util.List;

 enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

 class Employee {
    protected String department;
    protected String name;
    protected Date birthDate;
    protected String socialInsuranceNumber;

    public Employee(String department, String name, Date birthDate, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public String getDepartment() {
        return department;
    }
}

 class Manager extends Employee {
    protected double salary;
    protected String position;

    public Manager(String name, Date birthDate, String socialInsuranceNumber, double salary, String position) {
        super(name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }
}

 class SalesPeople extends Employee {
    protected double amountOfSales;
    protected double commissionPercentage;

    public SalesPeople(String name, Date birthDate, String socialInsuranceNumber, double amountOfSales, double commissionPercentage) {
        super(name, birthDate, socialInsuranceNumber);
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    public double getAmountOfSales() {
        return amountOfSales;
    }

    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    public double getTotalCommission() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof SalesPeople) {
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
            }
        }
        return Math.round(total * 100) / 100.0;
    }
}

public abstract class Worker {
    protected double weeklyWorkingHour;
    protected double hourlyRates;

    public Worker(String name, Date birthDate, String socialInsuranceNumber, double weeklyWorkingHour, double hourlyRates) {
        super(wirth, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
    }

    public double getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    public double getHourlyRates() {
        return hourlyRates;
    }
}

 class ShiftWorker extends Worker {
    protected double holidayPremium;

    public ShiftWorker(String name, Date birthDate, String socialInsuranceNumber, double weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }
}

 class Department {
    protected final DepartmentType type;
    protected final Employee manager;
    protected final List<Employee> employees;

    public Department(DepartmentType type, Employee manager, List<Employee> employees) {
        this.type = type;
        this.manager = manager;
        this.employees = employees;
    }

    public DepartmentType getType() {
        return type;
    }

    public Employee getManager() {
        return manager;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public int getDirectSubordinateEmployeeCount() {
        return getEmployees().size() - 1;
    }
}

 class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public void addDepartment(Department d) {
        departments.add(d);
    }

    public double calculateTotalEmployeeSalary() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof Manager) {
                total += ((Manager)e).getSalary();
            } else if (e instanceof SalesPeople) {
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
            } else if (e instanceof Worker) {
                if (e instanceof ShiftWorker) {
                    total += (e.getWeeklyWorkingHour() * e.getHourlyRates()) + e.getHolidayPremium();
                } else {
                    total += e.getWeeklyWorkingHour() * e.getHourlyRates();
                }
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public double calculateTotalSalesPeopleCommission() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof SalesPeople) {
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker) {
                total += ((ShiftWorker)e).getHolidayPremium();
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public double calculateTotalCommissionForShiftWorkersInDelivery() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker && ((Employee)e).department.equals(DepartmentType.DELIVERY)) {
                total += ((ShiftWorker)e).getHolidayPremium();
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    public List<Integer> getNumberOfWorkersInDeliverySubordinateManager() {
        List<Integer> result = new ArrayList<>();
        for (Department d : departments) {
            if (d.getType() == DepartmentType.DELIVERY) {
                result.add(d.getManager().getDirectSubordinateEmployeeCount());
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:19:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:72: 错误: 类 Worker 是公共的, 应在名为 Worker.java 的文件中声明
public abstract class Worker {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:13: 错误: 找不到符号
    protected Date birthDate;
              ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:16: 错误: 找不到符号
    public Employee(String department, String name, Date birthDate, String socialInsuranceNumber) {
                                                    ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:32: 错误: 找不到符号
    public Manager(String name, Date birthDate, String socialInsuranceNumber, double salary, String position) {
                                ^
  符号:   类 Date
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:47: 错误: 找不到符号
    public SalesPeople(String name, Date birthDate, String socialInsuranceNumber, double amountOfSales, double commissionPercentage) {
                                    ^
  符号:   类 Date
  位置: 类 SalesPeople
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:76: 错误: 找不到符号
    public Worker(String name, Date birthDate, String socialInsuranceNumber, double weeklyWorkingHour, double hourlyRates) {
                               ^
  符号:   类 Date
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:92: 错误: 找不到符号
    public ShiftWorker(String name, Date birthDate, String socialInsuranceNumber, double weeklyWorkingHour, double hourlyRates, double holidayPremium) {
                                    ^
  符号:   类 Date
  位置: 类 ShiftWorker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:63: 错误: 找不到符号
        for (Employee e : employees) {
                          ^
  符号:   变量 employees
  位置: 类 SalesPeople
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:65: 错误: 找不到符号
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                         ^
  符号:   方法 getSalary()
  位置: 类 SalesPeople
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:65: 错误: 找不到符号
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                                                       ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:65: 错误: 找不到符号
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                                                                                            ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:65: 错误: 二元运算符 '*' 的操作数类型错误
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                                                                           ^
  第一个类型:  SalesPeople
  第二个类型: SalesPeople
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:77: 错误: 找不到符号
        super(wirth, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
              ^
  符号:   变量 wirth
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:148: 错误: 找不到符号
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                         ^
  符号:   方法 getSalary()
  位置: 类 SalesPeople
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:148: 错误: 找不到符号
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                                                       ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:148: 错误: 找不到符号
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                                                                                            ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:148: 错误: 二元运算符 '*' 的操作数类型错误
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                                                                           ^
  第一个类型:  SalesPeople
  第二个类型: SalesPeople
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:149: 错误: 不兼容的类型: Employee无法转换为Worker
            } else if (e instanceof Worker) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:150: 错误: 不兼容的类型: Employee无法转换为ShiftWorker
                if (e instanceof ShiftWorker) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:151: 错误: 找不到符号
                    total += (e.getWeeklyWorkingHour() * e.getHourlyRates()) + e.getHolidayPremium();
                               ^
  符号:   方法 getWeeklyWorkingHour()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:151: 错误: 找不到符号
                    total += (e.getWeeklyWorkingHour() * e.getHourlyRates()) + e.getHolidayPremium();
                                                          ^
  符号:   方法 getHourlyRates()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:151: 错误: 找不到符号
                    total += (e.getWeeklyWorkingHour() * e.getHourlyRates()) + e.getHolidayPremium();
                                                                                ^
  符号:   方法 getHolidayPremium()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:153: 错误: 找不到符号
                    total += e.getWeeklyWorkingHour() * e.getHourlyRates();
                              ^
  符号:   方法 getWeeklyWorkingHour()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:153: 错误: 找不到符号
                    total += e.getWeeklyWorkingHour() * e.getHourlyRates();
                                                         ^
  符号:   方法 getHourlyRates()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:164: 错误: 找不到符号
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                         ^
  符号:   方法 getSalary()
  位置: 类 SalesPeople
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:164: 错误: 找不到符号
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                                                       ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:164: 错误: 找不到符号
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                                                                                            ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:164: 错误: 二元运算符 '*' 的操作数类型错误
                total += ((SalesPeople)e).getSalary() + ((SalesPeople)e.getAmountOfSales() * ((SalesPeople)e.getCommissionPercentage()));
                                                                                           ^
  第一个类型:  SalesPeople
  第二个类型: SalesPeople
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:173: 错误: 不兼容的类型: Employee无法转换为ShiftWorker
            if (e instanceof ShiftWorker) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:174: 错误: 不兼容的类型: Employee无法转换为ShiftWorker
                total += ((ShiftWorker)e).getHolidayPremium();
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:183: 错误: 不兼容的类型: Employee无法转换为ShiftWorker
            if (e instanceof ShiftWorker && ((Employee)e).department.equals(DepartmentType.DELIVERY)) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:184: 错误: 不兼容的类型: Employee无法转换为ShiftWorker
                total += ((ShiftWorker)e).getHolidayPremium();
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample10\src\FJC.java:194: 错误: 找不到符号
                result.add(d.getManager().getDirectSubordinateEmployeeCount());
                                         ^
  符号:   方法 getDirectSubordinateEmployeeCount()
  位置: 类 Employee
33 个错误
=== END COMPILE LOG ===*/
