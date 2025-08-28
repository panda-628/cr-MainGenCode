import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

class Department {
    private DepartmentType type;
    private Manager manager;

public Department() {
    }
    public Department(DepartmentType type) {
        this.type = type;
    }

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
        if (manager != null) {
            manager.setDepartment(this);
        }
    }
}

abstract class Employee {
    private String name;
    private Date dob;
    private String sin;
    private Department department;

public Employee() {
    }
    public Employee(String name, Date dob, String sin) {
        this.name = name;
        this.dob = dob;
        this.sin = sin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

    public String getSin() {
        return sin;
    }

    public void setSin(String sin) {
        this.sin = sin;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public abstract double calculateSalary();
}

abstract class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;

public Worker() {
    }
    public Worker(String name, Date dob, String sin, double weeklyWorkingHours, double hourlyRate) {
        super(name, dob, sin);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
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
}

class ShiftWorker extends Worker {
    private double holidayPremium;

public ShiftWorker() {
    }
    public ShiftWorker(String name, Date dob, String sin, double weeklyWorkingHours, double hourlyRate, double holidayPremium) {
        super(name, dob, sin, weeklyWorkingHours, hourlyRate);
        this.holidayPremium = holidayPremium;
    }

    @Override
    public void setDepartment(Department department) {
        if (department.getType() != DepartmentType.DELIVERY) {
            throw new IllegalArgumentException("ShiftWorker must be in Delivery department");
        }
        super.setDepartment(department);
    }

    @Override
    double calculateSalary() {
        return super.getWeeklyWorkingHours() * super.getHourlyRate() + holidayPremium;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

class NonShiftWorker extends Worker {

public NonShiftWorker() {
    }
    public NonShiftWorker(String name, Date dob, String sin, double weeklyWorkingHours, double hourlyRate) {
        super(name, dob, sin, weeklyWorkingHours, hourlyRate);
    }

    @Override
    double calculateSalary() {
        return super.getWeeklyWorkingHours() * super.getHourlyRate();
    }
}

class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, Date dob, String sin, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dob, sin);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    @Override
    double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage);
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
}

class Manager extends Employee {
    private double salary;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, Date dob, String sin, double salary) {
        super(name, dob, sin);
        this.salary = salary;
        this.subordinates = new ArrayList<>();
    }

    @Override
    double calculateSalary() {
        return salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }
}

class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee e : employees) {
            total += e.calculateSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return The average working hours rounded to two decimal places. Returns 0 if no workers in delivery.
     */
    public double averageWorkingHoursDeliveryDepartment() {
        List<Worker> deliveryWorkers = new ArrayList<>();
        for (Employee e : employees) {
            if (e instanceof Worker && e.getDepartment() != null && e.getDepartment().getType() == DepartmentType.DELIVERY) {
                deliveryWorkers.add((Worker) e);
            }
        }
        if (deliveryWorkers.isEmpty()) {
            return 0.0;
        }
        double totalHours = 0.0;
        for (Worker w : deliveryWorkers) {
            totalHours += w.getWeeklyWorkingHours();
        }
        double average = totalHours / deliveryWorkers.size();
        return Math.round(average * 100.0) / 100.0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return The total commission rounded to two decimal places.
     */
    public double totalCommission() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) e;
                total += sp.getAmountOfSales() * sp.getCommissionPercentage();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums rounded to two decimal places. Returns 0 if no shift workers in delivery.
     */
    public double totalHolidayPremiums() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker) {
                ShiftWorker sw = (ShiftWorker) e;
                if (sw.getDepartment() != null && sw.getDepartment().getType() == DepartmentType.DELIVERY) {
                    total += sw.getHolidayPremium();
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A map where each key is a Manager and the value is the number of subordinates.
     */
    public Map<Manager, Integer> getSubordinateCountForManagers() {
        Map<Manager, Integer> result = new HashMap<>();
        for (Employee e : employees) {
            if (e instanceof Manager) {
                Manager m = (Manager) e;
                result.put(m, m.getSubordinates().size());
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:56:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample1\src\FJC.java:210: 错误: Manager中的calculateSalary()无法覆盖Employee中的calculateSalary()
    double calculateSalary() {
           ^
  正在尝试分配更低的访问权限; 以前为public
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample1\src\FJC.java:132: 错误: ShiftWorker中的calculateSalary()无法覆盖Employee中的calculateSalary()
    double calculateSalary() {
           ^
  正在尝试分配更低的访问权限; 以前为public
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample1\src\FJC.java:152: 错误: NonShiftWorker中的calculateSalary()无法覆盖Employee中的calculateSalary()
    double calculateSalary() {
           ^
  正在尝试分配更低的访问权限; 以前为public
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample1\src\FJC.java:170: 错误: SalesPerson中的calculateSalary()无法覆盖Employee中的calculateSalary()
    double calculateSalary() {
           ^
  正在尝试分配更低的访问权限; 以前为public
4 个错误
=== END COMPILE LOG ===*/
