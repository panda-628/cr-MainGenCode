import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;

public Employee() {
    }
    public Employee(String name, String dateOfBirth, String socialInsuranceNumber) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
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

    void setDepartment(Department department) {
        this.department = department;
    }

    public abstract double calculateSalary();
}

 class Department {
 enum DepartmentType {
        PRODUCTION, CONTROL, DELIVERY
    }

    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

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
        if (manager != null && !employees.contains(manager)) {
            addEmployee(manager);
        }
        this.manager = manager;
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public void addEmployee(Employee employee) {
        if (employee instanceof ShiftWorker && this.type != DepartmentType.DELIVERY) {
            throw new IllegalArgumentException("Shift workers can only work in the delivery department");
        }

        if (employee.getDepartment() != null) {
            employee.getDepartment().removeEmployee(employee);
        }

        employee.setDepartment(this);
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.setDepartment(null);
            if (employee == this.manager) {
                this.manager = null;
            }
        }
    }
}

public abstract class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;

public Worker() {
    }
    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber);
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
    public ShiftWorker(String name, String dateOfBirth, String socialInsuranceNumber, double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber, weeklyWorkingHours, hourlyRate);
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    @Override
    public double calculateSalary() {
        return (getWeeklyWorkingHours() * getHourlyRate()) + holidayPremium;
    }
}

 class NonShiftWorker extends Worker {
public NonShiftWorker() {
    }
    public NonShiftWorker(String name, String dateOfBirth, String socialInsuranceNumber, double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber, weeklyWorkingHours, hourlyRate);
    }

    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHours() * getHourlyRate();
    }
}

 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, String dateOfBirth, String socialInsuranceNumber, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber);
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
    public double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage);
    }
}

 class Manager extends Employee {
    private double fixedSalary;
    private List<Employee> subordinates = new ArrayList<>();
    private String position;

public Manager() {
    }
    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.position = position;
    }

    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public List<Employee> getSubordinates() {
        return Collections.unmodifiableList(subordinates);
    }

    public void addSubordinate(Employee employee) {
        if (!subordinates.contains(employee)) {
            subordinates.add(employee);
        }
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    @Override
    public double calculateSalary() {
        return fixedSalary;
    }
}

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

public Company() {
    }
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public void addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
        }
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * Total salary = sum(workers' salary + sales people's salary + managers' salary).
     * Workers' salary = weeklyWorkingHour * hourlyRates + [holiday premiums for shift workers].
     * Sales people's salary = salary + amountOfSales * commissionPercentage.
     * Managers' salary = salary.
     * 
     * @return total salary of all employees, rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee employee : employees) {
            total += employee.calculateSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * 
     * @return average working hours per week, rounded to two decimal places. 
     *         If there are no workers in the delivery department, return 0.
     */
    public double findAverageWorkingHoursInDelivery() {
        double totalHours = 0.0;
        int count = 0;
        for (Department dept : departments) {
            if (dept.getType() == Department.DepartmentType.DELIVERY) {
                for (Employee emp : dept.getEmployees()) {
                    if (emp instanceof Worker) {
                        Worker worker = (Worker) emp;
                        totalHours += worker.getWeeklyWorkingHours();
                        count++;
                    }
                }
            }
        }

        if (count == 0) {
            return 0.0;
        }

        double average = totalHours / count;
        return Math.round(average * 100.0) / 100.0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * 
     * @return total commission = sum(amountOfSales * commissionPercentage) for all salespeople, rounded to two decimal places.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) emp;
                totalCommission += sp.getAmountOfSales() * sp.getCommissionPercentage();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the delivery department.
     * 
     * @return total holiday premiums, rounded to two decimal places. 
     *         If there are no shift workers in the delivery department, return 0.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0.0;
        for (Department dept : departments) {
            if (dept.getType() == Department.DepartmentType.DELIVERY) {
                for (Employee emp : dept.getEmployees()) {
                    if (emp instanceof ShiftWorker) {
                        totalPremiums += ((ShiftWorker) emp).getHolidayPremium();
                    }
                }
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * 
     * @return a map of each manager to the number of their direct subordinates.
     */
    public Map<Manager, Integer> getNumberOfSubordinatesPerManager() {
        Map<Manager, Integer> result = new HashMap<>();
        for (Employee emp : employees) {
            if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                result.put(manager, manager.getSubordinates().size());
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:27:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample10\src\FJC.java:113: 错误: 类 Worker 是公共的, 应在名为 Worker.java 的文件中声明
public abstract class Worker extends Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample10\src\FJC.java:7: 错误: Employee不是抽象的, 并且未覆盖Employee中的抽象方法calculateSalary()
 class Employee {
 ^
2 个错误
=== END COMPILE LOG ===*/
public Worker() {
}
public Employee() {
}
