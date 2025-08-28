import java.util.*;
import java.text.DecimalFormat;

// Enum for Department Types
enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}

// Abstract Base Class: Employee
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    // Getters and Setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
}

// Manager Class
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    public Manager() {
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public List<Employee> getSubordinates() { return subordinates; }

    /**
     * Adds a subordinate to the manager and sets the manager for the subordinate.
     * @param employee The employee to be added as a subordinate.
     */
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
        if (employee instanceof Worker || employee instanceof SalesPeople) {
            employee.setDepartment(this.getDepartment());
        }
    }

    /**
     * Removes a subordinate from the manager.
     * @param employee The employee to be removed.
     */
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    /**
     * Gets the number of direct subordinate employees.
     * @return The count of direct subordinates.
     */
    public int GetDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

// SalesPeople Class
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    /**
     * Calculates the total commission for the salesperson.
     * @return The total commission amount.
     */
    public double GetTotalCommission() {
        return amountOfSales * (commissionPercentage / 100);
    }
}

// Abstract Worker Class
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    // Getters and Setters
    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }

    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }

    /**
     * Calculates the base salary for the worker.
     * @return The base salary.
     */
    public double calculateBaseSalary() {
        return weeklyWorkingHour * hourlyRates;
    }
}

// ShiftWorker Class
class ShiftWorker extends Worker {
    private double holidayPremium;

    // Getters and Setters
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    /**
     * Calculates the holiday premium for the shift worker.
     * @return The holiday premium amount.
     */
    public double GetHolidayPremium() {
        return holidayPremium;
    }
}

// OffShiftWorker Class
class OffShiftWorker extends Worker {}

// Department Class
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees;

    public Department(DepartmentType type) {
        this.type = type;
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
    public DepartmentType getType() { return type; }
    public void setType(DepartmentType type) { this.type = type; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }

    public List<Employee> getEmployees() { return employees; }

    /**
     * Adds an employee to the department and sets the department for the employee.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setDepartment(type.toString());
    }

    /**
     * Calculates the average working hours for workers in the delivery department.
     * @return The average working hours, or 0 if no workers exist.
     */
    public double GetAverageWorkerWorkingHours() {
        if (type != DepartmentType.DELIVERY) {
            return 0;
        }

        double totalHours = 0;
        int workerCount = 0;

        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }

        return workerCount > 0 ? roundToTwoDecimals(totalHours / workerCount) : 0;
    }

    private double roundToTwoDecimals(double value) {
        DecimalFormat df = new DecimalFormat("#.##");
        return Double.parseDouble(df.format(value));
    }
}

// Company Class
class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
    public double CalculateTotalEmployeeSalary() {
        double totalSalary = 0;

        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalSalary += ((Worker) employee).calculateBaseSalary();
                if (employee instanceof ShiftWorker) {
                    totalSalary += ((ShiftWorker) employee).GetHolidayPremium();
                }
            } else if (employee instanceof SalesPeople) {
                totalSalary += ((SalesPeople) employee).getSalary() + ((SalesPeople) employee).GetTotalCommission();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getSalary();
            }
        }

        return roundToTwoDecimals(totalSalary);
    }

    /**
     * Calculates the total commission for all salespeople in the company.
     * @return The total commission, rounded to two decimal places.
     */
    public double CalculateTotalSalesPeopleCommission() {
        double totalCommission = 0;

        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).GetTotalCommission();
            }
        }

        return roundToTwoDecimals(totalCommission);
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers.
     * @return The total holiday premiums, rounded to two decimal places.
     */
    public double CalculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0;

        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalPremiums += ((ShiftWorker) employee).GetHolidayPremium();
            }
        }

        return roundToTwoDecimals(totalPremiums);
    }

    private double roundToTwoDecimals(double value) {
        DecimalFormat df = new DecimalFormat("#.##");
        return Double.parseDouble(df.format(value));
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:43:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
