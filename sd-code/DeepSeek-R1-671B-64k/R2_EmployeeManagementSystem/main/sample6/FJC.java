import java.time.LocalDate;
import java.util.*;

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
    public Department(DepartmentType type, Manager manager) {
        this.type = type;
        this.manager = manager;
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
    }
}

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

    public abstract double computeSalary();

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

    public void setDepartment(Department department) {
        this.department = department;
    }
}

class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;
    private double holidayPremium;

    public Worker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker, double holidayPremium) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        this.holidayPremium = holidayPremium;
        validateShiftWorkerDepartment();
    }

    private void validateShiftWorkerDepartment() {
        if (isShiftWorker && getDepartment() != null && 
            getDepartment().getType() != DepartmentType.DELIVERY) {
            throw new IllegalArgumentException("Shift workers must be in DELIVERY department");
        }
    }

    @Override
    public double computeSalary() {
        return weeklyWorkingHours * hourlyRate + getHolidayPremium();
    }

    public double getHolidayPremium() {
        return isShiftWorker ? holidayPremium : 0;
    }

    // Getters and Setters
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

    public boolean isShiftWorker() {
        return isShiftWorker;
    }

    public void setShiftWorker(boolean shiftWorker) {
        isShiftWorker = shiftWorker;
        validateShiftWorkerDepartment();
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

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

    @Override
public SalesPerson() {
    }
    public double computeSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage);
    }

    // Getters and Setters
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
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    public Manager(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                   double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.position = position;
    }

    @Override
public Manager() {
    }
    public double computeSalary() {
        return fixedSalary;
    }

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    public int getSubordinateCount() {
        return subordinates.size();
    }

    // Getters and Setters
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
        return subordinates;
    }

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }
}

class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

public Company() {
    }
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * Total salary = sum(workers' salary + sales people's salary + managers' salary)
     * Workers' salary = weeklyWorkingHours * hourlyRate + holiday premiums (for shift workers)
     * Sales people's salary = fixedSalary + amountOfSales * commissionPercentage
     * Managers' salary = fixedSalary
     * 
     * @return total salary rounded to two decimal places
     */
    public double calculateTotalSalary() {
        double total = employees.stream()
                .mapToDouble(Employee::computeSalary)
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * 
     * @return average working hours rounded to two decimal places. 
     *         Returns 0 if no workers in delivery department
     */
    public double findAverageWorkingHoursInDelivery() {
        double totalHours = 0;
        int count = 0;
        
        for (Employee emp : employees) {
            if (emp instanceof Worker && 
                emp.getDepartment() != null && 
                emp.getDepartment().getType() == DepartmentType.DELIVERY) {
                totalHours += ((Worker) emp).getWeeklyWorkingHours();
                count++;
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
     * Commission for a salesperson = amountOfSales * commissionPercentage
     * 
     * @return total commission rounded to two decimal places
     */
    public double calculateTotalCommission() {
        double totalCommission = employees.stream()
                .filter(SalesPerson.class::isInstance)
                .mapToDouble(emp -> {
                    SalesPerson sp = (SalesPerson) emp;
                    return sp.getAmountOfSales() * sp.getCommissionPercentage();
                })
                .sum();
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * 
     * @return total holiday premiums rounded to two decimal places. 
     *         Returns 0 if no shift workers in delivery department
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = employees.stream()
                .filter(Worker.class::isInstance)
                .map(Worker.class::cast)
                .filter(Worker::isShiftWorker)
                .mapToDouble(Worker::getHolidayPremium)
                .sum();
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * 
     * @return map with managers as keys and their subordinate counts as values
     */
    public Map<Manager, Integer> getSubordinateCountPerManager() {
        Map<Manager, Integer> result = new HashMap<>();
        for (Employee emp : employees) {
            if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                result.put(manager, manager.getSubordinateCount());
            }
        }
        return result;
    }

    // Getters and Setters
    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:02:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
