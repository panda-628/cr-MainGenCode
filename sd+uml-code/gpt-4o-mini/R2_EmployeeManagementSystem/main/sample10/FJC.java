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
 * Class representing a manager.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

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

    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }
}

/**
 * Class representing a salesperson.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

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
     * Calculate the total commission for the salesperson.
     * @return Total commission amount.
     */
    public double getTotalCommission() {
        return Math.round(amountOfSales * commissionPercentage * 100.0) / 100.0;
    }
}

/**
 * Abstract class representing a worker.
 */
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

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
 * Class representing a shift worker.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    // Getters and Setters
    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

/**
 * Class representing an off-shift worker.
 */
class OffShiftWorker extends Worker {
}

/**
 * Class representing the company.
 */
class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    /**
     * Calculate the total salary of all employees in the company.
     * @return Total salary as a double rounded to two decimal places.
     */
    public double CalculateTotalEmployeeSalary() {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalSalary += worker.getWeeklyWorkingHour() * worker.getHourlyRates();
            } else if (employee instanceof SalesPeople) {
                SalesPeople salesPeople = (SalesPeople) employee;
                totalSalary += salesPeople.getSalary() + salesPeople.getTotalCommission();
            } else if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                totalSalary += manager.getSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return Total commission as a double rounded to two decimal places.
     */
    public double CalculateTotalSalesPeopleCommission() {
        double totalCommission = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                SalesPeople salesPeople = (SalesPeople) employee;
                totalCommission += salesPeople.getTotalCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return Total holiday premiums as a double rounded to two decimal places.
     */
    public double CalculateTotalShiftWorkerHolidayPremiums() {
        double totalHolidayPremiums = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                ShiftWorker shiftWorker = (ShiftWorker) employee;
                totalHolidayPremiums += shiftWorker.getHolidayPremium();
            }
        }
        return totalHolidayPremiums > 0 ? Math.round(totalHolidayPremiums * 100.0) / 100.0 : 0.0;
    }

    // Getters and Setters for employees and departments
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }
}

/**
 * Class representing a department.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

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

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Calculate the average working hours per week for all workers in the delivery department.
     * @return Average working hours as a double rounded to two decimal places.
     */
    public double GetAverageWorkerWorkingHours() {
        if (employees.isEmpty()) return 0.0;

        double totalHours = 0.0;
        int workerCount = 0;

        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalHours += worker.getWeeklyWorkingHour();
                workerCount++;
            }
        }

        return workerCount > 0 ? Math.round((totalHours / workerCount) * 100.0) / 100.0 : 0.0;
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
/*=== COMPILE LOG ===
2025-06-30 16:27:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
