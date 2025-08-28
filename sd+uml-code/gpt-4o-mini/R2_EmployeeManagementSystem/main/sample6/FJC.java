import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Abstract class representing an employee.
 */
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    public Employee(String department, String name, Date birthDate, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }
}

/**
 * Class representing a manager, extending Employee.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    public Manager(String department, String name, Date birthDate, String socialInsuranceNumber, double salary, String position) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    /**
     * Get the count of direct subordinate employees for this manager.
     * @return The number of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

/**
 * Class representing a salesperson, extending Employee.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPeople(String department, String name, Date birthDate, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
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

    /**
     * Calculate the total commission of this salesperson.
     * @return The total commission earned by the salesperson.
     */
    public double getTotalCommission() {
        return Math.round((amountOfSales * commissionPercentage) * 100.0) / 100.0;
    }
}

/**
 * Abstract class representing a worker, extending Employee.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    public Worker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    public int getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    public void setWeeklyWorkingHour(int weeklyWorkingHour) {
        this.weeklyWorkingHour = weeklyWorkingHour;
    }

    public double getHourlyRates() {
        return hourlyRates;
    }

    public void setHourlyRates(double hourlyRates) {
        this.hourlyRates = hourlyRates;
    }
}

/**
 * Class representing a shift worker, extending Worker.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    /**
     * Get the total holiday premium for this shift worker.
     * @return The holiday premium amount.
     */
    public double calculateHolidayPremium() {
        return Math.round(holidayPremium * 100.0) / 100.0;
    }
}

/**
 * Class representing an off-shift worker, extending Worker.
 */
class OffShiftWorker extends Worker {
    public OffShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
    }
}

/**
 * Class representing a company, managing employees and departments.
 */
class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        if (employee instanceof Manager) {
            // Add manager to the corresponding department
            for (Department department : departments) {
                if (department.getType().toString().equals(employee.getDepartment())) {
                    department.setManager((Manager) employee);
                }
            }
        }
    }

    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalSalary += worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                if (worker instanceof ShiftWorker) {
                    totalSalary += ((ShiftWorker) worker).calculateHolidayPremium();
                }
            } else if (employee instanceof SalesPeople) {
                totalSalary += ((SalesPeople) employee).getSalary() + ((SalesPeople) employee).getTotalCommission();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).getTotalCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalHolidayPremiums = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalHolidayPremiums += ((ShiftWorker) employee).calculateHolidayPremium();
            }
        }
        return Math.round(totalHolidayPremiums * 100.0) / 100.0;
    }
}

/**
 * Enum representing department types.
 */
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

/**
 * Class representing a department.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees;

    public Department(DepartmentType type) {
        this.type = type;
        this.employees = new ArrayList<>();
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

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Calculate the average working hours for workers in this department.
     * @return The average working hours, or 0 if there are no workers.
     */
    public double getAverageWorkerWorkingHours() {
        int totalHours = 0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }
        return workerCount == 0 ? 0 : Math.round((totalHours / (double) workerCount) * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:28:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
