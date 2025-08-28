import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Abstract base class representing an Employee.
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
 * Manager class extends Employee and includes position and salary.
 */
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    // Add a subordinate and maintain bidirectional relationship
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    // Remove a subordinate and maintain bidirectional relationship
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
}

/**
 * SalesPeople class extends Employee and includes fixed salary, sales amount, and commission percentage.
 */
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    /**
     * Calculate the total commission for this salesperson.
     * @return Total commission as a double.
     */
    public double getTotalCommission() {
        BigDecimal commission = BigDecimal.valueOf(amountOfSales)
                                          .multiply(BigDecimal.valueOf(commissionPercentage))
                                          .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return commission.doubleValue();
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
}

/**
 * Abstract class Worker extends Employee and includes weekly working hours and hourly rates.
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
 * ShiftWorker class extends Worker and includes holiday premium.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    /**
     * Get the holiday premium for this shift worker.
     * @return Holiday premium as a double.
     */
    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

/**
 * OffShiftWorker class extends Worker.
 */
class OffShiftWorker extends Worker {
}

/**
 * Department class represents a department with a type and employees.
 */
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    /**
     * Get the average weekly working hours for workers in the delivery department.
     * @return Average working hours as a double. Returns 0 if no workers exist.
     */
    public double getAverageWorkerWorkingHours() {
        if (type != DepartmentType.DELIVERY || employees.isEmpty()) {
            return 0.0;
        }

        int totalHours = 0;
        int workerCount = 0;

        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalHours += worker.getWeeklyWorkingHour();
                workerCount++;
            }
        }

        if (workerCount == 0) {
            return 0.0;
        }

        BigDecimal average = BigDecimal.valueOf(totalHours)
                                       .divide(BigDecimal.valueOf(workerCount), 2, RoundingMode.HALF_UP);
        return average.doubleValue();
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Enum representing department types.
 */
enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}

/**
 * Company class manages employees and departments.
 */
class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Calculate the total salary of all employees in the company.
     * @return Total salary as a double.
     */
    public double calculateTotalEmployeeSalary() {
        BigDecimal totalSalary = BigDecimal.ZERO;

        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                BigDecimal salary = BigDecimal.valueOf(worker.getWeeklyWorkingHour())
                                             .multiply(BigDecimal.valueOf(worker.getHourlyRates()));
                if (worker instanceof ShiftWorker) {
                    salary = salary.add(BigDecimal.valueOf(((ShiftWorker) worker).getHolidayPremium()));
                }
                totalSalary = totalSalary.add(salary);
            } else if (employee instanceof SalesPeople) {
                SalesPeople salesPerson = (SalesPeople) employee;
                BigDecimal salary = BigDecimal.valueOf(salesPerson.getSalary())
                                             .add(BigDecimal.valueOf(salesPerson.getTotalCommission()));
                totalSalary = totalSalary.add(salary);
            } else if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                totalSalary = totalSalary.add(BigDecimal.valueOf(manager.getSalary()));
            }
        }

        return totalSalary.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return Total commission as a double.
     */
    public double calculateTotalSalesPeopleCommission() {
        BigDecimal totalCommission = BigDecimal.ZERO;

        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                SalesPeople salesPerson = (SalesPeople) employee;
                totalCommission = totalCommission.add(BigDecimal.valueOf(salesPerson.getTotalCommission()));
            }
        }

        return totalCommission.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return Total holiday premiums as a double.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        BigDecimal totalPremiums = BigDecimal.ZERO;

        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                ShiftWorker shiftWorker = (ShiftWorker) employee;
                totalPremiums = totalPremiums.add(BigDecimal.valueOf(shiftWorker.getHolidayPremium()));
            }
        }

        return totalPremiums.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    // Getters and Setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:44:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
