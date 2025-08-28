import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Abstract class representing an Employee in the company.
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
 * Class representing a Manager, inheriting from Employee.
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

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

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
 * Class representing a SalesPerson, inheriting from Employee.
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
     * Calculate total commission from sales.
     * @return Total commission amount.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }
}

/**
 * Abstract class representing a Worker, inheriting from Employee.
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
 * Class representing a Shift Worker, inheriting from Worker.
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
 * Class representing an Off-Shift Worker, inheriting from Worker.
 */
class OffShiftWorker extends Worker {
}

/**
 * Class representing the Company, containing employees and departments.
 */
class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    // Getters and Setters
    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return Total salary of all employees, formatted to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0;

        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                double salary = worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                if (worker instanceof ShiftWorker) {
                    salary += ((ShiftWorker) worker).getHolidayPremium();
                }
                totalSalary += salary;
            } else if (employee instanceof SalesPeople) {
                SalesPeople salesPerson = (SalesPeople) employee;
                totalSalary += salesPerson.getSalary() + salesPerson.getTotalCommission();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getSalary();
            }
        }

        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculate the average working hours per week for all workers in the delivery department.
     * @return Average working hours, formatted to two decimal places, or 0 if no workers.
     */
    public double calculateAverageWorkingHoursInDelivery() {
        int totalHours = 0;
        int workerCount = 0;

        for (Employee employee : employees) {
            if (employee instanceof Worker && employee.getDepartment().equals("DELIVERY")) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }

        return workerCount == 0 ? 0 : Math.round((totalHours / (double) workerCount) * 100.0) / 100.0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return Total commission amount, formatted to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0;

        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).getTotalCommission();
            }
        }

        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return Total holiday premiums, formatted to two decimal places, or 0 if no shift workers.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0;

        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalPremiums += ((ShiftWorker) employee).getHolidayPremium();
            }
        }

        return totalPremiums == 0 ? 0 : Math.round(totalPremiums * 100.0) / 100.0;
    }
}

/**
 * Enum representing different types of Departments.
 */
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

/**
 * Class representing a Department in the Company.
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculate average working hours for workers in this department.
     * @return Average working hours, formatted to two decimal places.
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
2025-06-30 16:24:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
