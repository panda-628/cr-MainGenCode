import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;
    private Manager manager;

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
    public Manager getManager() { return manager; }
    
    public void setManager(Manager manager) {
        if (this.manager == manager) return;
        Manager oldManager = this.manager;
        this.manager = manager;
        if (oldManager != null) oldManager.getSubordinates().remove(this);
        if (manager != null && !manager.getSubordinates().contains(this)) manager.getSubordinates().add(this);
    }

    public abstract double calculateSalary();
}

class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public List<Employee> getSubordinates() { return subordinates; }

    @Override
    public double calculateSalary() { return salary; }

    /**
     * Gets count of direct subordinate employees
     * @return Number of direct subordinates
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    @Override
    public double calculateSalary() {
        return salary + (amountOfSales * commissionPercentage);
    }

    /**
     * Calculates total commission for this salesperson
     * @return Commission amount (sales * commission rate)
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }
    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }
}

class ShiftWorker extends Worker {
    private double holidayPremium;

    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    @Override
    public double calculateSalary() {
        return (getWeeklyWorkingHour() * getHourlyRates()) + holidayPremium;
    }
}

class OffShiftWorker extends Worker {
    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHour() * getHourlyRates();
    }
}

class Department {
    private String type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { 
        this.manager = manager;
        manager.setDepartment(type);
    }
    public List<Employee> getEmployees() { return employees; }

    public void addEmployee(Employee employee) {
        if (employee instanceof ShiftWorker && !"DELIVERY".equals(type))
            throw new IllegalArgumentException("Shift workers must be in DELIVERY department");
        employees.add(employee);
        employee.setDepartment(type);
    }

    /**
     * Calculates average weekly working hours for workers in this department
     * @return Average hours rounded to 2 decimals
     */
    public double getAverageWorkerWorkingHours() {
        if (employees.isEmpty()) return 0.0;
        double total = employees.stream()
            .filter(e -> e instanceof Worker)
            .mapToInt(e -> ((Worker)e).getWeeklyWorkingHour())
            .sum();
        return round(total / employees.size());
    }

    private double round(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}

class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    public List<Employee> getEmployees() { return employees; }
    public List<Department> getDepartments() { return departments; }

    /**
     * Calculates total salary of all employees
     * @return Total salary rounded to 2 decimals
     */
    public double calculateTotalEmployeeSalary() {
        return employees.stream()
            .mapToDouble(Employee::calculateSalary)
            .reduce(0, Double::sum);
    }

    /**
     * Calculates average weekly hours for workers in delivery department
     * @return Average hours rounded to 2 decimals
     */
    public double calculateAverageDeliveryWorkerHours() {
        List<Worker> workers = employees.stream()
            .filter(e -> "DELIVERY".equals(e.getDepartment()) && e instanceof Worker)
            .map(e -> (Worker)e)
            .toList();
        if (workers.isEmpty()) return 0.0;
        double total = workers.stream().mapToInt(Worker::getWeeklyWorkingHour).sum();
        return round(total / workers.size());
    }

    /**
     * Calculates total commission for all salespeople
     * @return Total commission rounded to 2 decimals
     */
    public double calculateTotalSalesPeopleCommission() {
        return employees.stream()
            .filter(e -> e instanceof SalesPeople)
            .mapToDouble(e -> ((SalesPeople)e).getTotalCommission())
            .sum();
    }

    /**
     * Calculates total holiday premiums for shift workers
     * @return Total premiums rounded to 2 decimals
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        return employees.stream()
            .filter(e -> e instanceof ShiftWorker && "DELIVERY".equals(e.getDepartment()))
            .mapToDouble(e -> ((ShiftWorker)e).getHolidayPremium())
            .sum();
    }

    private double round(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:40:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample2\src\FJC.java:7: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
1 个错误
=== END COMPILE LOG ===*/
