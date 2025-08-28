import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Abstract class representing a general Employee.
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
 * Class representing a Manager, who is an Employee.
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

    // Getters and Setters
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

    /**
     * Adds a subordinate employee to this manager.
     * @param employee The employee to be added as a subordinate.
     */
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    /**
     * Removes a subordinate employee from this manager.
     * @param employee The employee to be removed from subordinates.
     */
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    /**
     * Get the count of direct subordinate employees.
     * @return The number of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

/**
 * Class representing a Salesperson, who is an Employee.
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

    // Getters and Setters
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
     * Calculate total commission for this salesperson.
     * @return The total commission amount calculated.
     */
    public double getTotalCommission() {
        return Math.round((amountOfSales * commissionPercentage) * 100.0) / 100.0;
    }
}

/**
 * Abstract class representing a Worker, who is an Employee.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    public Worker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    // Getters and Setters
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
 * Class representing a Shift Worker, who is a type of Worker.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    // Getters and Setters
    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    /**
     * Get the holiday premium for this shift worker.
     * @return The holiday premium amount.
     */
    public double getHolidayPremiumAmount() {
        return Math.round(holidayPremium * 100.0) / 100.0;
    }
}

/**
 * Class representing an Off-Shift Worker, who is a type of Worker.
 */
class OffShiftWorker extends Worker {
    public OffShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
    }
}

/**
 * Class representing a Company managing employees and departments.
 */
class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        employees = new ArrayList<>();
        departments = new ArrayList<>();
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return Total salary of all employees rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof Manager) {
                totalSalary += ((Manager) emp).getSalary();
            } else if (emp instanceof SalesPeople) {
                totalSalary += ((SalesPeople) emp).getSalary() + ((SalesPeople) emp).getTotalCommission();
            } else if (emp instanceof Worker) {
                Worker worker = (Worker) emp;
                double workerSalary = worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                if (worker instanceof ShiftWorker) {
                    workerSalary += ((ShiftWorker) worker).getHolidayPremiumAmount();
                }
                totalSalary += workerSalary;
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return Average working hours rounded to two decimal places, or 0 if no workers.
     */
    public double getAverageWorkingHoursInDelivery() {
        int totalHours = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp instanceof Worker && emp.getDepartment().equals("DELIVERY")) {
                totalHours += ((Worker) emp).getWeeklyWorkingHour();
                count++;
            }
        }
        return count > 0 ? Math.round((totalHours / (double) count) * 100.0) / 100.0 : 0.0;
    }

    /**
     * Calculate total commission amount for all salespeople in the company.
     * @return Total commission rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPeople) {
                totalCommission += ((SalesPeople) emp).getTotalCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return Total holiday premiums rounded to two decimal places, or 0 if no shift workers.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof ShiftWorker) {
                totalPremiums += ((ShiftWorker) emp).getHolidayPremiumAmount();
            }
        }
        return totalPremiums > 0 ? Math.round(totalPremiums * 100.0) / 100.0 : 0.0;
    }

    // Methods to add and remove employees and departments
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
}

/**
 * Enum representing Department Types.
 */
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

/**
 * Class representing a Department.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees;

    public Department(DepartmentType type, Manager manager) {
        this.type = type;
        this.manager = manager;
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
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

    /**
     * Get the average working hours for employees in this department.
     * @return The average working hours rounded to two decimal places.
     */
    public double getAverageWorkerWorkingHours() {
        int totalHours = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                totalHours += ((Worker) emp).getWeeklyWorkingHour();
                count++;
            }
        }
        return count > 0 ? Math.round((totalHours / (double) count) * 100.0) / 100.0 : 0.0;
    }

    /**
     * Add an employee to this department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Remove an employee from this department.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:26:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
