import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Abstract class representing an employee in the company.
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
 * Class representing a manager employee.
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

    /**
     * Gets the count of direct subordinate employees for this manager.
     * @return The number of subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    /**
     * Adds a subordinate employee to this manager's list.
     * @param employee The employee to add as a subordinate.
     */
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    /**
     * Removes a subordinate employee from this manager's list.
     * @param employee The employee to remove from subordinates.
     */
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }
}

/**
 * Class representing a salesperson employee.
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
     * Calculates the total commission for this salesperson.
     * @return The total commission amount.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }
}

/**
 * Abstract class representing a worker employee.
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
 * Class representing a company that manages employees and departments.
 */
class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary calculated, retained to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalSalary += worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                if (worker instanceof ShiftWorker) {
                    totalSalary += ((ShiftWorker) worker).getHolidayPremium();
                }
            } else if (employee instanceof SalesPeople) {
                SalesPeople salesPerson = (SalesPeople) employee;
                totalSalary += salesPerson.getSalary() + salesPerson.getTotalCommission();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Calculates the average working hours per week for all workers in the delivery department.
     * @return The average weekly working hours, retained to two decimal places.
     */
    public double getAverageWorkingHoursInDelivery() {
        int totalHours = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && employee.getDepartment().equals("DELIVERY")) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                count++;
            }
        }
        return count > 0 ? Math.round((totalHours / (double) count) * 100.0) / 100.0 : 0.0; // Retain two decimal places
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The total commission calculated, retained to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).getTotalCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0; // Retain two decimal places
    }

    /**
     * Calculates total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premium calculated, retained to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremium = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalPremium += ((ShiftWorker) employee).getHolidayPremium();
            }
        }
        return Math.round(totalPremium * 100.0) / 100.0; // Retain two decimal places
    }

    // Getters and Setters for employees and departments
    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        if (employee instanceof Manager) {
            // Assign this manager to each subordinate as necessary
            // This can be managed in the manager class directly
        }
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }
}

/**
 * Enum representing the types of departments.
 */
enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY;
}

/**
 * Class representing a department in the company.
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

    /**
     * Calculates the average working hours for workers in this department.
     * @return The average working hours, retained to two decimal places.
     */
    public double getAverageWorkerWorkingHours() {
        int totalHours = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                count++;
            }
        }
        return count > 0 ? Math.round((totalHours / (double) count) * 100.0) / 100.0 : 0.0; // Retain two decimal places
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:26:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
