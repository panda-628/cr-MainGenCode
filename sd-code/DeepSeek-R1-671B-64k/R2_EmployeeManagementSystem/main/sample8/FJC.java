import java.time.LocalDate;
import java.util.*;

/**
 * Represents a department in the company.
 */
 enum Department {
    PRODUCTION, CONTROL, DELIVERY
}

/**
 * Abstract base class for all employees in the company.
 */
public abstract class Employee {
    private String name;
    private LocalDate dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;
    private Manager manager;

public Employee() {
    }
    public Employee(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
    
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    
    public Manager getManager() { return manager; }
    protected void setManager(Manager manager) { this.manager = manager; }

    /**
     * Calculates the salary for this employee.
     * @return The calculated salary.
     */
    public abstract double calculateSalary();
}

/**
 * Represents a worker employee.
 */
 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;

    public Worker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department, 
                  double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
    }

    // Getters and Setters
public Worker() {
    }
    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public void setWeeklyWorkingHours(double weeklyWorkingHours) { this.weeklyWorkingHours = weeklyWorkingHours; }
    
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }

    @Override
    public double calculateSalary() {
        return weeklyWorkingHours * hourlyRate;
    }
}

/**
 * Represents a shift worker with holiday premiums.
 */
 class ShiftWorker extends Worker {
    private double holidayPremiums;

    public ShiftWorker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                      double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber, department, weeklyWorkingHours, hourlyRate);
public ShiftWorker() {
        }
        if (department != Department.DELIVERY) {
            throw new IllegalArgumentException("Shift workers can only work in the delivery department.");
        }
    }

    // Getters and Setters
    public double getHolidayPremiums() { return holidayPremiums; }
    public void setHolidayPremiums(double holidayPremiums) { this.holidayPremiums = holidayPremiums; }

    @Override
    public void setDepartment(Department department) {
        if (department != Department.DELIVERY) {
            throw new IllegalArgumentException("Shift workers can only work in the delivery department.");
        }
        super.setDepartment(department);
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + holidayPremiums;
    }
}

/**
 * Represents a non-shift worker.
 */
 class NonShiftWorker extends Worker {
    public NonShiftWorker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                          double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber, department, weeklyWorkingHours, hourlyRate);
public NonShiftWorker() {
        }
    }
}

/**
 * Represents a salesperson employee.
 */
 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                      double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
public SalesPerson() {
    }
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }
    
    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }
    
    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    @Override
    public double calculateSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage);
    }
}

/**
 * Represents a manager employee with subordinates.
 */
 class Manager extends Employee {
    private double fixedSalary;
    private List<Employee> subordinates = new ArrayList<>();
    private String position;

    public Manager(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                   double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.position = position;
    }

    // Getters and Setters
public Manager() {
    }
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }
    
    public List<Employee> getSubordinates() {
        return new ArrayList<>(subordinates);
    }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    /**
     * Adds a subordinate to this manager and updates back-reference.
     * @param emp Employee to add as subordinate.
     */
    public void addSubordinate(Employee emp) {
        if (emp == null || subordinates.contains(emp)) return;
        if (emp.getManager() != null) {
            emp.getManager().removeSubordinate(emp);
        }
        subordinates.add(emp);
        emp.setManager(this);
    }

    /**
     * Removes a subordinate from this manager and updates back-reference.
     * @param emp Employee to remove as subordinate.
     */
    public void removeSubordinate(Employee emp) {
        if (subordinates.remove(emp)) {
            emp.setManager(null);
        }
    }

    @Override
    public double calculateSalary() {
        return fixedSalary;
    }
}

/**
 * Represents the company containing all employees and departments.
 */
 class Company {
    private List<Employee> employees = new ArrayList<>();
    private Map<Department, Manager> departmentManagers = new EnumMap<>(Department.class);

    public Company() {
        for (Department dept : Department.values()) {
            departmentManagers.put(dept, null);
        }
    }

    // Getters and Setters
    public List<Employee> getEmployees() { return new ArrayList<>(employees); }
    public void addEmployee(Employee emp) { employees.add(emp); }
    public void removeEmployee(Employee emp) {
        if (employees.remove(emp)) {
            if (emp.getManager() != null) {
                emp.getManager().removeSubordinate(emp);
            }
            if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                departmentManagers.entrySet().removeIf(e -> e.getValue() == manager);
            }
        }
    }
    
    public Manager getDepartmentManager(Department dept) { return departmentManagers.get(dept); }
    
    /**
     * Assigns a manager to a department.
     * @param manager Manager to assign.
     * @param department Department to be managed.
     * @throws IllegalArgumentException if manager is not a company employee.
     */
    public void assignManagerToDepartment(Manager manager, Department department) {
        if (!employees.contains(manager)) {
            throw new IllegalArgumentException("Manager must be a company employee");
        }
        departmentManagers.put(department, manager);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return Total salary rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double total = employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds average working hours per week for workers in the delivery department.
     * @return Average hours rounded to two decimal places, or 0 if no delivery workers.
     */
    public double getAverageWorkingHoursInDelivery() {
        double totalHours = employees.stream()
                .filter(e -> e.getDepartment() == Department.DELIVERY && e instanceof Worker)
                .mapToDouble(e -> ((Worker) e).getWeeklyWorkingHours())
                .sum();
        
        long count = employees.stream()
                .filter(e -> e.getDepartment() == Department.DELIVERY && e instanceof Worker)
                .count();
        
        if (count == 0) return 0.0;
        double avg = totalHours / count;
        return Math.round(avg * 100.0) / 100.0;
    }

    /**
     * Calculates total commission amount for all salespeople.
     * @return Total commission rounded to two decimal places.
     */
    public double calculateTotalCommission() {
        return employees.stream()
                .filter(e -> e instanceof SalesPerson)
                .mapToDouble(e -> {
                    SalesPerson sp = (SalesPerson) e;
                    return sp.getAmountOfSales() * sp.getCommissionPercentage();
                })
                .reduce(0.0, (a, b) -> Math.round((a + b) * 100.0) / 100.0);
    }

    /**
     * Calculates total holiday premiums for shift workers.
     * @return Total premiums rounded to two decimal places, or 0 if no shift workers.
     */
    public double calculateTotalHolidayPremiums() {
        double total = employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .mapToDouble(e -> ((ShiftWorker) e).getHolidayPremiums())
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Gets the number of direct subordinates for each manager.
     * @return Map of managers to their subordinate counts.
     */
    public Map<Manager, Integer> getNumberOfSubordinatesPerManager() {
        Map<Manager, Integer> result = new HashMap<>();
        employees.stream()
                .filter(e -> e instanceof Manager)
                .forEach(e -> {
                    Manager m = (Manager) e;
                    result.put(m, m.getSubordinates().size());
                });
        return result;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:25:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample8\src\FJC.java:14: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
