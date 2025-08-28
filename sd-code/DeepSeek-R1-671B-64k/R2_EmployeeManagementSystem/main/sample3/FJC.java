import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents the departments in the company.
 */
 enum Department {
    PRODUCTION,
    CONTROL,
    DELIVERY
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

    /**
     * Sets the department for the employee.
     * Overridden in ShiftWorker to enforce department constraint.
     * @param department The new department
     */
    public void setDepartment(Department department) {
        this.department = department;
    }

    public Manager getManager() {
        return manager;
    }

    /**
     * Sets the manager for this employee and updates bidirectional relationship.
     * @param manager The new manager
     */
    public void setManager(Manager manager) {
        if (this.manager == manager) {
            return;
        }
        Manager oldManager = this.manager;
        this.manager = manager;
        if (oldManager != null) {
            oldManager.removeSubordinate(this);
        }
        if (manager != null) {
            manager.addSubordinate(this);
        }
    }

    /**
     * Abstract method to calculate employee salary.
     * @return Calculated salary
     */
    public abstract double calculateSalary();
}

/**
 * Abstract base class for worker employees.
 */
public abstract class Worker extends Employee {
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

/**
 * Represents shift workers who receive holiday premiums.
 */
 class ShiftWorker extends Worker {
    private double holidayPremiums;

    public ShiftWorker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                      double weeklyWorkingHours, double hourlyRate, double holidayPremiums) {
        super(name, dateOfBirth, socialInsuranceNumber, Department.DELIVERY, weeklyWorkingHours, hourlyRate);
        this.holidayPremiums = holidayPremiums;
    }

    /**
     * Overridden to enforce DELIVERY department constraint.
     * @param department Must be DELIVERY
     * @throws IllegalArgumentException if not DELIVERY
     */
    @Override
public ShiftWorker() {
    }
    public void setDepartment(Department department) {
        if (department != Department.DELIVERY) {
            throw new IllegalArgumentException("Shift workers must be in DELIVERY department");
        }
        super.setDepartment(department);
    }

    // Getters and Setters
    public double getHolidayPremiums() {
        return holidayPremiums;
    }

    public void setHolidayPremiums(double holidayPremiums) {
        this.holidayPremiums = holidayPremiums;
    }

    /**
     * Calculates salary: base rate + holiday premiums.
     * @return Total salary
     */
    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHours() * getHourlyRate() + holidayPremiums;
    }
}

/**
 * Represents non-shift workers.
 */
 class NonShiftWorker extends Worker {
    public NonShiftWorker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                         double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber, department, weeklyWorkingHours, hourlyRate);
    }

    /**
     * Calculates salary: base rate only.
     * @return Total salary
     */
    @Override
public NonShiftWorker() {
    }
    public double calculateSalary() {
        return getWeeklyWorkingHours() * getHourlyRate();
    }
}

/**
 * Represents sales employees with commission.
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

    /**
     * Calculates salary: fixed salary + sales commission.
     * @return Total salary
     */
    @Override
    public double calculateSalary() {
        return fixedSalary + amountOfSales * commissionPercentage;
    }
}

/**
 * Represents managers with fixed salary and subordinates.
 */
 class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    public Manager(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                  double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.position = position;
    }

    // Getters and Setters
public Manager() {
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
        return new ArrayList<>(subordinates);
    }

    /**
     * Adds a subordinate and updates bidirectional relationship.
     * @param employee Subordinate to add
     */
    public void addSubordinate(Employee employee) {
        if (!subordinates.contains(employee)) {
            subordinates.add(employee);
            if (employee.getManager() != this) {
                employee.setManager(this);
            }
        }
    }

    /**
     * Removes a subordinate and updates bidirectional relationship.
     * @param employee Subordinate to remove
     */
    public void removeSubordinate(Employee employee) {
        if (subordinates.remove(employee)) {
            if (employee.getManager() == this) {
                employee.setManager(null);
            }
        }
    }

    /**
     * Gets the number of direct subordinates.
     * @return Count of subordinates
     */
    public int getNumberOfSubordinates() {
        return subordinates.size();
    }

    /**
     * Calculates salary: fixed salary only.
     * @return Fixed salary
     */
    @Override
    public double calculateSalary() {
        return fixedSalary;
    }
}

/**
 * Represents the company and its employees.
 */
 class Company {
    private List<Employee> employees = new ArrayList<>();

    // Getters and Setters
public Company() {
    }
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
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
     * Calculates total salary of all employees.
     * @return Total salary rounded to two decimal places
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee emp : employees) {
            total += emp.calculateSalary();
        }
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Calculates average weekly working hours for workers in delivery department.
     * @return Average hours rounded to two decimal places, or 0 if no workers
     */
    public double calculateAvgWorkingHoursInDelivery() {
        double totalHours = 0.0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp.getDepartment() == Department.DELIVERY && emp instanceof Worker) {
                totalHours += ((Worker) emp).getWeeklyWorkingHours();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double avg = totalHours / count;
        return Math.round(avg * 100) / 100.0;
    }

    /**
     * Calculates total commission for all salespeople.
     * @return Total commission rounded to two decimal places
     */
    public double calculateTotalCommission() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) emp;
                total += sp.getAmountOfSales() * sp.getCommissionPercentage();
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Calculates total holiday premiums for all shift workers.
     * @return Total premiums rounded to two decimal places, or 0 if none
     */
    public double calculateTotalHolidayPremiums() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof ShiftWorker) {
                total += ((ShiftWorker) emp).getHolidayPremiums();
            }
        }
        return Math.round(total * 100) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:25:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample3\src\FJC.java:18: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample3\src\FJC.java:102: 错误: 类 Worker 是公共的, 应在名为 Worker.java 的文件中声明
public abstract class Worker extends Employee {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
public Worker() {
}
