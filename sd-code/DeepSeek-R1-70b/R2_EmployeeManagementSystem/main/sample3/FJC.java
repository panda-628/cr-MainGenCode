import java.util.*;
import java.text.SimpleDateFormat;

/**
 * Represents a department within the company.
 */
class Department {
    private String name;
    private Manager manager;

public Department() {
    }
    public Department(String name) {
        this.name = name;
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
        if (manager != null) {
            manager.setDepartment(this);
        }
    }
}

/**
 * Abstract class representing an employee with common attributes.
 */
abstract class Employee {
    private String name;
    private Date dateOfBirth;
    private String sin;
    private Department department;

public Employee() {
    }
    public Employee(String name, Date dateOfBirth, String sin) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.sin = sin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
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

    public abstract double getSalary();
}

/**
 * Represents a manager who has subordinates.
 */
class Manager extends Employee {
    private double salary;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, Date dateOfBirth, String sin, double salary) {
        super(name, dateOfBirth, sin);
        this.salary = salary;
        this.subordinates = new ArrayList<>();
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

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    public void addSubordinate(Employee e) {
        subordinates.add(e);
        e.setDepartment(getDepartment());
    }

    public void removeSubordinate(Employee e) {
        subordinates.remove(e);
    }

    public int getSubordinateCount() {
        return subordinates.size();
    }

    @Override
    public void setDepartment(Department department) {
        super.setDepartment(department);
        if (department != null) {
            department.setManager(this);
        }
    }
}

/**
 * Represents a sales person with fixed salary and commission.
 */
class SalesPerson extends Employee {
    private double salary;
    private double salesAmount;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, Date dateOfBirth, String sin, double salary, double salesAmount, double commissionPercentage) {
        super(name, dateOfBirth, sin);
        this.salary = salary;
        this.salesAmount = salesAmount;
        this.commissionPercentage = commissionPercentage;
    }

    @Override
    public double getSalary() {
        return salary + (salesAmount * commissionPercentage);
    }

    public double getSalesAmount() {
        return salesAmount;
    }

    public void setSalesAmount(double salesAmount) {
        this.salesAmount = salesAmount;
    }

    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }
}

/**
 * Abstract class representing a worker with specific attributes.
 */
abstract class Worker extends Employee {
    protected double weeklyWorkingHours;
    protected double hourlyRate;

public Worker() {
    }
    public Worker(String name, Date dateOfBirth, String sin, double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, sin);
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

    @Override
    public abstract double getSalary();
}

/**
 * Represents a shift worker with holiday premium.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

public ShiftWorker() {
    }
    public ShiftWorker(String name, Date dateOfBirth, String sin, double weeklyWorkingHours, double hourlyRate, double holidayPremium) {
        super(name, dateOfBirth, sin, weeklyWorkingHours, hourlyRate);
        this.holidayPremium = holidayPremium;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    @Override
    public double getSalary() {
        return super.getWeeklyWorkingHours() * super.getHourlyRate() + holidayPremium;
    }
}

/**
 * Represents a non-shift worker with permits.
 */
class NonShiftWorker extends Worker {
    private boolean hasPermits;

public NonShiftWorker() {
    }
    public NonShiftWorker(String name, Date dateOfBirth, String sin, double weeklyWorkingHours, double hourlyRate, boolean hasPermits) {
        super(name, dateOfBirth, sin, weeklyWorkingHours, hourlyRate);
        this.hasPermits = hasPermits;
    }

    public boolean isHasPermits() {
        return hasPermits;
    }

    public void setHasPermits(boolean hasPermits) {
        this.hasPermits = hasPermits;
    }

    @Override
    public double getSalary() {
        return super.getWeeklyWorkingHours() * super.getHourlyRate();
    }
}

/**
 * Represents the company managing employees and departments.
 */
class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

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

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public void removeEmployee(Employee e) {
        employees.remove(e);
    }

    public void addDepartment(Department d) {
        departments.add(d);
    }

    public void removeDepartment(Department d) {
        departments.remove(d);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee e : employees) {
            total += e.getSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds the average working hours per week for all workers in the delivery department.
     * @return The average working hours, rounded to two decimal places. Returns 0 if no workers.
     */
    public double averageWorkingHoursDelivery() {
        double totalHours = 0.0;
        int count = 0;
        for (Employee e : employees) {
            if (e.getDepartment() != null && e.getDepartment().getName().equals("delivery")) {
                if (e instanceof Worker) {
                    Worker w = (Worker) e;
                    totalHours += w.getWeeklyWorkingHours();
                    count++;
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
     * Determines the total commission amount for all salespeople in the company.
     * @return The total commission, rounded to two decimal places.
     */
    public double totalCommission() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) e;
                total += sp.getSalesAmount() * sp.getCommissionPercentage();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums, rounded to two decimal places. Returns 0 if no shift workers.
     */
    public double totalHolidayPremiums() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker) {
                ShiftWorker sw = (ShiftWorker) e;
                total += sw.getHolidayPremium();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Gets the number of direct subordinate employees for each manager.
     * @return A map where the key is the manager and the value is the number of subordinates.
     */
    public Map<Manager, Integer> getSubordinateCounts() {
        Map<Manager, Integer> counts = new HashMap<>();
        for (Employee e : employees) {
            if (e instanceof Manager) {
                Manager m = (Manager) e;
                counts.put(m, m.getSubordinateCount());
            }
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:15:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
