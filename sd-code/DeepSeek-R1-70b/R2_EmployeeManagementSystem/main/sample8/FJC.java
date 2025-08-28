import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 enum Department {
    PRODUCTION, CONTROL, DELIVERY
}

abstract class Employee {
    private String name;
    private Date dateOfBirth;
    private String sin;
    private Department department;
    private Manager manager;

public Employee() {
        this.manager = null;
    }
    public Employee(String name, Date dateOfBirth, String sin, Department department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.sin = sin;
        this.department = department;
        this.manager = null;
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

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public abstract double calculateSalary();
}

abstract class Worker extends Employee {
    protected double weeklyWorkingHour;
    protected double hourlyRate;

public Worker() {
    }
    public Worker(String name, Date dateOfBirth, String sin, Department department, double weeklyWorkingHour, double hourlyRate) {
        super(name, dateOfBirth, sin, department);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRate = hourlyRate;
    }

    public double getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    public void setWeeklyWorkingHour(double weeklyWorkingHour) {
        this.weeklyWorkingHour = weeklyWorkingHour;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public abstract double calculateSalary();
}

class ShiftWorker extends Worker {
    private double holidayPremium;

public ShiftWorker() {
    }
    public ShiftWorker(String name, Date dateOfBirth, String sin, Department department, double weeklyWorkingHour, double hourlyRate, double holidayPremium) {
        super(name, dateOfBirth, sin, department, weeklyWorkingHour, hourlyRate);
        this.holidayPremium = holidayPremium;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    @Override
    public double calculateSalary() {
        return super.weeklyWorkingHour * super.hourlyRate + this.holidayPremium;
    }
}

class NonShiftWorker extends Worker {
public NonShiftWorker() {
    }
    public NonShiftWorker(String name, Date dateOfBirth, String sin, Department department, double weeklyWorkingHour, double hourlyRate) {
        super(name, dateOfBirth, sin, department, weeklyWorkingHour, hourlyRate);
    }

    @Override
    public double calculateSalary() {
        return this.weeklyWorkingHour * this.hourlyRate;
    }
}

class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, Date dateOfBirth, String sin, Department department, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, sin, department);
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
        return this.fixedSalary + (this.amountOfSales * this.commissionPercentage);
    }
}

class Manager extends Employee {
    private double fixedSalary;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, Date dateOfBirth, String sin, Department department, double fixedSalary) {
        super(name, dateOfBirth, sin, department);
        this.fixedSalary = fixedSalary;
        this.subordinates = new ArrayList<>();
    }

    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    public void addSubordinate(Employee emp) {
        this.subordinates.add(emp);
        emp.setManager(this);
    }

    public void removeSubordinate(Employee emp) {
        this.subordinates.remove(emp);
        if (emp.getManager() == this) {
            emp.setManager(null);
        }
    }

    @Override
    public double calculateSalary() {
        return this.fixedSalary;
    }
}

class Company {
    private List<Employee> employees;
    private Map<Department, Manager> departmentManagers;

    public Company() {
        this.employees = new ArrayList<>();
        this.departmentManagers = new HashMap<>();
    }

    public void addEmployee(Employee emp) {
        this.employees.add(emp);
    }

    public void assignManagerToDepartment(Department dept, Manager manager) {
        if (!dept.equals(manager.getDepartment())) {
            manager.setDepartment(dept);
        }
        this.departmentManagers.put(dept, manager);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee emp : employees) {
            total += emp.calculateSalary();
        }
        return roundToTwoDecimals(total);
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return The average, rounded to two decimal places. Returns 0 if no workers.
     */
    public double averageWorkingHoursDelivery() {
        List<Worker> deliveryWorkers = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp instanceof Worker && emp.getDepartment() == Department.DELIVERY) {
                deliveryWorkers.add((Worker) emp);
            }
        }
        if (deliveryWorkers.isEmpty()) {
            return 0.0;
        }
        double totalHours = 0.0;
        for (Worker worker : deliveryWorkers) {
            totalHours += worker.getWeeklyWorkingHour();
        }
        double average = totalHours / deliveryWorkers.size();
        return roundToTwoDecimals(average);
    }

    /**
     * Determine the total commission amount for all salespeople.
     * @return The total commission, rounded to two decimal places.
     */
    public double totalCommission() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) emp;
                total += sp.getAmountOfSales() * sp.getCommissionPercentage();
            }
        }
        return roundToTwoDecimals(total);
    }

    /**
     * Calculate total holiday premiums paid to shift workers in delivery.
     * @return The total premium, rounded to two decimal places. 0 if none.
     */
    public double totalHolidayPremiums() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof ShiftWorker && emp.getDepartment() == Department.DELIVERY) {
                ShiftWorker sw = (ShiftWorker) emp;
                total += sw.getHolidayPremium();
            }
        }
        return roundToTwoDecimals(total);
    }

    /**
     * Get the number of direct subordinates for a manager.
     * @param manager The manager to check.
     * @return The number of direct subordinates.
     */
    public int getSubordinateCount(Manager manager) {
        return manager.getSubordinates().size();
    }

    private double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:11:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
