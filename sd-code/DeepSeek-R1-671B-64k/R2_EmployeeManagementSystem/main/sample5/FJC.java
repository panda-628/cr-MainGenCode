import java.time.LocalDate;
import java.util.*;

/**
 * Represents departments in the company.
 */
 enum Department {
    PRODUCTION, CONTROL, DELIVERY
}

/**
 * Abstract base class for all employees.
 */
public abstract class Employee {
    private String name;
    private LocalDate dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;
    private Manager manager;

    /**
     * Constructs an Employee with basic information.
     * 
     * @param name The name of the employee
     * @param dateOfBirth The employee's birth date
     * @param socialInsuranceNumber Social insurance number
     * @param department Department assignment
     */
public Employee() {
    }
    public Employee(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
    }

    /**
     * Calculates the employee's salary.
     * 
     * @return The calculated salary
     */
    public abstract double calculateSalary();

    // Getters and setters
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
     * Sets the employee's department with validation.
     * 
     * @param department The new department
     */
    public void setDepartment(Department department) {
        this.department = department;
    }

    public Manager getManager() {
        return manager;
    }

    /**
     * Sets the employee's manager and maintains bidirectional relationships.
     * 
     * @param manager The new manager
     */
    public void setManager(Manager manager) {
        if (this.manager == manager) {
            return;
        }
        
        Manager oldManager = this.manager;
        this.manager = manager;
        
        if (oldManager != null) {
            oldManager.internalRemoveSubordinate(this);
        }
        
        if (manager != null) {
            manager.internalAddSubordinate(this);
        }
    }
}

/**
 * Represents a worker employee.
 */
 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private double holidayPremium;
    private boolean isShiftWorker;

    /**
     * Constructs a Worker employee.
     * 
     * @param name Name of worker
     * @param dateOfBirth Birth date
     * @param socialInsuranceNumber Social insurance number
     * @param department Department assignment
     * @param weeklyWorkingHours Weekly working hours
     * @param hourlyRate Hourly pay rate
     * @param isShiftWorker Shift worker status
     * @throws IllegalArgumentException If shift worker is assigned to non-delivery department
     */
    public Worker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        
        if (isShiftWorker && department != Department.DELIVERY) {
            throw new IllegalArgumentException("Shift workers must be in delivery department");
        }
    }

    @Override
    public double calculateSalary() {
        return weeklyWorkingHours * hourlyRate + holidayPremium;
    }

    // Getters and setters with validations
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

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        if (!isShiftWorker && holidayPremium != 0) {
            throw new IllegalStateException("Only shift workers can have holiday premium");
        }
        this.holidayPremium = holidayPremium;
    }

    public boolean isShiftWorker() {
        return isShiftWorker;
    }

    /**
     * Sets shift worker status and maintains department constraint.
     * 
     * @param isShiftWorker New shift worker status
     */
    public void setShiftWorker(boolean isShiftWorker) {
        if (isShiftWorker && super.getDepartment() != Department.DELIVERY) {
            super.setDepartment(Department.DELIVERY);
        }
        this.isShiftWorker = isShiftWorker;
        
        if (!isShiftWorker) {
            holidayPremium = 0;
        }
    }

    @Override
    public void setDepartment(Department department) {
        if (isShiftWorker && department != Department.DELIVERY) {
            throw new IllegalArgumentException("Shift workers must be in delivery department");
        }
        super.setDepartment(department);
    }
}

/**
 * Represents a salesperson employee.
 */
 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    /**
     * Constructs a SalesPerson employee.
     * 
     * @param name Name of salesperson
     * @param dateOfBirth Birth date
     * @param socialInsuranceNumber Social insurance number
     * @param department Department assignment
     * @param fixedSalary Base salary
     * @param commissionPercentage Sales commission rate
     */
    public SalesPerson(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                       double fixedSalary, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.commissionPercentage = commissionPercentage;
    }

    @Override
public SalesPerson() {
    }
    public double calculateSalary() {
        return fixedSalary + amountOfSales * commissionPercentage;
    }

    // Getters and setters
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

/**
 * Represents a manager employee.
 */
 class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates;

    /**
     * Constructs a Manager employee.
     * 
     * @param name Name of manager
     * @param dateOfBirth Birth date
     * @param socialInsuranceNumber Social insurance number
     * @param department Department assignment
     * @param fixedSalary Base salary
     * @param position Managerial position
     */
    public Manager(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                   double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    @Override
public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public double calculateSalary() {
        return fixedSalary;
    }

    /**
     * Gets an unmodifiable view of subordinates.
     * 
     * @return List of subordinate employees
     */
    public List<Employee> getSubordinates() {
        return Collections.unmodifiableList(subordinates);
    }

    /**
     * Internal method to add subordinate without recursion.
     * 
     * @param emp Employee to add
     */
    void internalAddSubordinate(Employee emp) {
        if (!subordinates.contains(emp)) {
            subordinates.add(emp);
        }
    }

    /**
     * Internal method to remove subordinate.
     * 
     * @param emp Employee to remove
     */
    void internalRemoveSubordinate(Employee emp) {
        subordinates.remove(emp);
    }

    // Getters and setters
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
}

/**
 * Represents the company and its employees.
 */
 class Company {
    private List<Employee> employees;

    /**
     * Constructs a company with employees.
     */
    public Company() {
        this.employees = new ArrayList<>();
    }

    /**
     * Adds an employee to the company.
     * 
     * @param employee The employee to add
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the company.
     * 
     * @param employee The employee to remove
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Rounds a value to two decimal places.
     * 
     * @param value The value to round
     * @return Rounded value
     */
    private double roundToTwoDecimalPlaces(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    /**
     * Calculates total salary of all employees.
     * 
     * @logic Sums salaries from workers, salespeople, and managers
     * @return Total salary rounded to two decimal places
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee emp : employees) {
            total += emp.calculateSalary();
        }
        return roundToTwoDecimalPlaces(total);
    }

    /**
     * Finds average working hours for workers in delivery department.
     * 
     * @logic Averages weekly working hours of workers in delivery department
     * @return Average hours rounded to two decimal places, or 0 if no workers
     */
    public double getAverageWorkingHoursInDelivery() {
        double sum = 0.0;
        int count = 0;
        
        for (Employee emp : employees) {
            if (emp instanceof Worker && emp.getDepartment() == Department.DELIVERY) {
                Worker worker = (Worker) emp;
                sum += worker.getWeeklyWorkingHours();
                count++;
            }
        }
        
        if (count == 0) {
            return 0.0;
        }
        
        return roundToTwoDecimalPlaces(sum / count);
    }

    /**
     * Calculates total commission for all salespeople.
     * 
     * @logic Sums (sales amount * commission rate) for all salespeople
     * @return Total commission rounded to two decimal places
     */
    public double getTotalCommission() {
        double total = 0.0;
        
        for (Employee emp : employees) {
            if (emp instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) emp;
                total += sp.getAmountOfSales() * sp.getCommissionPercentage();
            }
        }
        
        return roundToTwoDecimalPlaces(total);
    }

    /**
     * Calculates total holiday premiums for shift workers.
     * 
     * @logic Sums holiday premiums for all shift workers
     * @return Total premiums rounded to two decimal places, or 0 if none
     */
    public double getTotalHolidayPremiums() {
        double total = 0.0;
        
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                Worker worker = (Worker) emp;
                if (worker.isShiftWorker()) {
                    total += worker.getHolidayPremium();
                }
            }
        }
        
        return roundToTwoDecimalPlaces(total);
    }

    /**
     * Gets subordinate counts for each manager.
     * 
     * @return Map with managers as keys and their subordinate counts as values
     */
    public Map<Manager, Integer> getSubordinateCountPerManager() {
        Map<Manager, Integer> result = new HashMap<>();
        
        for (Employee emp : employees) {
            if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                result.put(manager, manager.getSubordinates().size());
            }
        }
        
        return result;
    }

    // Getters and setters
    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:28:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample5\src\FJC.java:14: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
