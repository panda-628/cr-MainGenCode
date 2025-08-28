package employeemanagementsystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Enum representing the departments in the company.
 */
enum Department {
    PRODUCTION, CONTROL, DELIVERY
}

/**
 * Abstract class representing an Employee with common attributes.
 */
abstract class Employee {
    private String name;
    private String dob;
    private String sin;
    private Department department;
    private Manager manager;

public Employee() {
        this.manager = null;
    }
    public Employee(String name, String dob, String sin, Department department) {
        this.name = name;
        this.dob = dob;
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

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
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

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public abstract double calculateSalary();
}

/**
 * Class representing a Worker, which can be a shift or non-shift worker.
 */
class Worker extends Employee {
    private double weeklyWorkingHour;
    private double hourlyRate;
    private boolean isShiftWorker;

    public Worker(String name, String dob, String sin, Department department,
                  double weeklyWorkingHour, double hourlyRate, boolean isShiftWorker) {
        super(name, dob, sin, department);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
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

    public boolean isShiftWorker() {
        return isShiftWorker;
    }

    public void setShiftWorker(boolean shiftWorker) {
        isShiftWorker = shiftWorker;
    }

    @Override
    public double calculateSalary() {
        double salary = weeklyWorkingHour * hourlyRate;
        if (isShiftWorker) {
            salary += calculateHolidayPremium();
        }
        return salary;
    }

    private double calculateHolidayPremium() {
        return (getWeeklyWorkingHour() * getHourlyRate()) * 0.1;
    }

    public double getHolidayPremium() {
        return calculateHolidayPremium();
    }
}

/**
 * Class representing a SalesPerson.
 */
class SalesPerson extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, String dob, String sin, Department department,
                      double salary, double amountOfSales, double commissionPercentage) {
        super(name, dob, sin, department);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

public SalesPerson() {
    }
    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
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
        return getSalary() + (getAmountOfSales() * getCommissionPercentage());
    }
}

/**
 * Class representing a Manager who can have subordinates.
 */
class Manager extends Employee {
    private double salary;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String dob, String sin, Department department, double salary) {
        super(name, dob, sin, department);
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
        e.setManager(this);
    }

    public void removeSubordinate(Employee e) {
        subordinates.remove(e);
        if (e.getManager() == this) {
            e.setManager(null);
        }
    }

    public int getSubordinateCount() {
        return subordinates.size();
    }

    @Override
    public double calculateSalary() {
        return getSalary();
    }
}

/**
 * Class representing the Company which contains all employees and provides methods to compute various metrics.
 */
 class Company {
    private List<Employee> employees;

    public Company() {
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee e) {
        employees.add(e);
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
    public double averageWorkingHoursDeliveryDept() {
        double totalHours = 0.0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                Worker worker = (Worker) emp;
                if (worker.getDepartment() == Department.DELIVERY) {
                    totalHours += worker.getWeeklyWorkingHour();
                    count++;
                }
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double average = totalHours / count;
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
     * Calculate the total holiday premiums paid to all shift workers.
     * @return The total premium, rounded to two decimal places.
     */
    public double totalHolidayPremiums() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                Worker worker = (Worker) emp;
                if (worker.isShiftWorker()) {
                    total += worker.getHolidayPremium();
                }
            }
        }
        return roundToTwoDecimals(total);
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A map where the key is the manager's name and the value is the count.
     */
    public Map<String, Integer> getManagerSubordinateCounts() {
        Map<String, Integer> counts = new HashMap<>();
        for (Employee emp : employees) {
            if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                counts.put(manager.getName(), manager.getSubordinateCount());
            }
        }
        return counts;
    }

    private double roundToTwoDecimals(double value) {
        return Math.round(value * 100) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:15:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
