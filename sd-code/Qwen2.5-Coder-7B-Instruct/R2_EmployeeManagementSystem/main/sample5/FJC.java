import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Base class for all employees
abstract class Employee {
    private String name;
    private LocalDate dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;

public Employee() {
    }
    public Employee(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public abstract BigDecimal calculateSalary();
}

// Worker class extending Employee
abstract class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRates;

public Worker() {
    }
    public Worker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department, double weeklyWorkingHours, double hourlyRates) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRates = hourlyRates;
    }

    public double getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(double weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public double getHourlyRates() {
        return hourlyRates;
    }

    public void setHourlyRates(double hourlyRates) {
        this.hourlyRates = hourlyRates;
    }

    @Override
    public BigDecimal calculateSalary() {
        // Implement specific salary calculation logic for workers
        return BigDecimal.valueOf(weeklyWorkingHours * hourlyRates).setScale(2, RoundingMode.HALF_UP);
    }
}

// ShiftWorker class extending Worker
class ShiftWorker extends Worker {
    private boolean isOffShift;
    private double holidayPremium;

public ShiftWorker() {
    }
    public ShiftWorker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department, double weeklyWorkingHours, double hourlyRates, boolean isOffShift, double holidayPremium) {
        super(name, dateOfBirth, socialInsuranceNumber, department, weeklyWorkingHours, hourlyRates);
        this.isOffShift = isOffShift;
        this.holidayPremium = holidayPremium;
    }

    public boolean isOffShift() {
        return isOffShift;
    }

    public void setOffShift(boolean offShift) {
        isOffShift = offShift;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    @Override
    public BigDecimal calculateSalary() {
        // Implement specific salary calculation logic for shift workers
        BigDecimal baseSalary = super.calculateSalary();
        if (isOffShift) {
            baseSalary = baseSalary.add(BigDecimal.valueOf(holidayPremium)).setScale(2, RoundingMode.HALF_UP);
        }
        return baseSalary;
    }
}

// NonShiftWorker class extending Worker
class NonShiftWorker extends Worker {
public NonShiftWorker() {
    }
    public NonShiftWorker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department, double weeklyWorkingHours, double hourlyRates) {
        super(name, dateOfBirth, socialInsuranceNumber, department, weeklyWorkingHours, hourlyRates);
    }
}

// SalesPerson class extending Employee
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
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

    @Override
    public BigDecimal calculateSalary() {
        // Implement specific salary calculation logic for sales people
        return BigDecimal.valueOf(fixedSalary + amountOfSales * commissionPercentage).setScale(2, RoundingMode.HALF_UP);
    }
}

// Manager class extending Employee
class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.position = position;
        this.subordinates = new ArrayList<>();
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

    public void addSubordinate(Employee subordinate) {
        subordinates.add(subordinate);
        subordinate.setDepartment(this.getDepartment());
    }

    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
        subordinate.setDepartment(null);
    }

    @Override
    public BigDecimal calculateSalary() {
        // Implement specific salary calculation logic for managers
        return BigDecimal.valueOf(getFixedSalary()).setScale(2, RoundingMode.HALF_UP);
    }

    public int getNumberOfSubordinates() {
        return subordinates.size();
    }

    @Override
    public String toString() {
        return "Manager{" +
                "name='" + getName() + '\'' +
                ", dateOfBirth=" + getDateOfBirth() +
                ", socialInsuranceNumber='" + getSocialInsuranceNumber() + '\'' +
                ", department=" + getDepartment() +
                ", position='" + position + '\'' +
                ", subordinates=" + subordinates +
                '}';
    }
}

// Department class
class Department {
    private String name;
    private Manager manager;

public Department() {
    }
    public Department(String name, Manager manager) {
        this.name = name;
        this.manager = manager;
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
        List<Employee> employees = new ArrayList<>();
        if (manager != null) {
            employees.addAll(manager.getSubordinates());
        }
        return employees;
    }
}

// Company class
class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public BigDecimal calculateTotalSalary() {
        return departments.stream()
                .flatMap(department -> department.getEmployees().stream())
                .map(Employee::calculateSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calculateAverageWorkingHoursInDeliveryDepartment() {
        List<Worker> deliveryWorkers = departments.stream()
                .filter(department -> "Delivery".equals(department.getName()))
                .flatMap(department -> department.getEmployees().stream())
                .filter(worker -> worker instanceof Worker)
                .map(worker -> (Worker) worker)
                .collect(Collectors.toList());

        double totalHours = deliveryWorkers.stream()
                .mapToDouble(Worker::getWeeklyWorkingHours)
                .sum();

        return deliveryWorkers.isEmpty() ? BigDecimal.ZERO : BigDecimal.valueOf(totalHours / deliveryWorkers.size()).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateTotalCommissionAmount() {
        return departments.stream()
                .flatMap(department -> department.getEmployees().stream())
                .filter(employee -> employee instanceof SalesPerson)
                .map(employee -> (SalesPerson) employee)
                .map(SalesPerson::calculateSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calculateTotalHolidayPremiums() {
        List<ShiftWorker> deliveryShiftWorkers = departments.stream()
                .filter(department -> "Delivery".equals(department.getName()))
                .flatMap(department -> department.getEmployees().stream())
                .filter(employee -> employee instanceof ShiftWorker)
                .map(employee -> (ShiftWorker) employee)
                .filter(worker -> worker.isOffShift())
                .collect(Collectors.toList());

        return deliveryShiftWorkers.stream()
                .map(ShiftWorker::getHolidayPremium)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:07:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample5\src\FJC.java:220: 错误: 找不到符号
        return BigDecimal.valueOf(getFixedSalary()).setScale(2, RoundingMode.HALF_UP);
                                  ^
  符号:   方法 getFixedSalary()
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample5\src\FJC.java:333: 错误: 对于reduce(BigDecimal,BigDecimal::add), 找不到合适的方法
                .reduce(BigDecimal.ZERO, BigDecimal::add);
                ^
    方法 Stream.reduce(Double,BinaryOperator<Double>)不适用
      (参数不匹配; BigDecimal无法转换为Double)
    方法 Stream.<U>reduce(U,BiFunction<U,? super Double,U>,BinaryOperator<U>)不适用
      (无法推断类型变量 U
        (实际参数列表和形式参数列表长度不同))
  其中, U,T是类型变量:
    U扩展已在方法 <U>reduce(U,BiFunction<U,? super T,U>,BinaryOperator<U>)中声明的Object
    T扩展已在接口 Stream中声明的Object
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误
=== END COMPILE LOG ===*/
