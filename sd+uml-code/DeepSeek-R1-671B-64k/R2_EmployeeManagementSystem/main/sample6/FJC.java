import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}

abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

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

    public abstract double calculateSalary();
}

class Manager extends Employee {
    private double salary;
    private String position;
    private final List<Employee> subordinates = new ArrayList<>();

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
        if (!subordinates.contains(employee)) {
            subordinates.add(employee);
        }
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    /**
     * Returns the number of direct subordinates managed by this manager.
     * @return The count of subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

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
     * Computes the total commission earned by this salesperson.
     * @return The commission amount.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }

    @Override
    public double calculateSalary() {
        return salary + getTotalCommission();
    }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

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

    @Override
    public double calculateSalary() {
        return weeklyWorkingHour * hourlyRates;
    }
}

class ShiftWorker extends Worker {
    private double holidayPremium;

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + holidayPremium;
    }
}

class OffShiftWorker extends Worker {
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private final List<Employee> employees = new ArrayList<>();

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
        if (this.manager != null) {
            this.manager.setDepartment(null);
        }
        this.manager = manager;
        if (manager != null) {
            manager.setDepartment(type.name());
        }
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(type.name());
            if (manager != null) {
                manager.addSubordinate(employee);
            }
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculates the average weekly working hours for workers in this department.
     * @return Average hours, or 0 if there are no workers.
     */
    public double getAverageWorkerWorkingHours() {
        int total = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                total += ((Worker) emp).getWeeklyWorkingHour();
                count++;
            }
        }
        if (count == 0) return 0.0;
        return BigDecimal.valueOf(total)
                .divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP)
                .doubleValue();
    }
}

class Company {
    private final List<Employee> employees = new ArrayList<>();
    private final List<Department> departments = new ArrayList<>();

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Calculates the total salary of all employees in the company.
     * The total includes salaries for workers, salespeople, and managers.
     * @return Total salary rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        BigDecimal total = BigDecimal.ZERO;
        for (Employee employee : employees) {
            total = total.add(BigDecimal.valueOf(employee.calculateSalary()));
        }
        return total.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * Calculates the average weekly working hours for all workers in the delivery department.
     * @return Average hours rounded to two decimal places, or 0 if there are no workers in delivery.
     */
    public double calculateAverageDeliveryWorkerHours() {
        int totalHours = 0;
        int count = 0;
        for (Employee employee : employees) {
            if ("DELIVERY".equals(employee.getDepartment()) && employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                count++;
            }
        }
        if (count == 0) return 0.0;
        return BigDecimal.valueOf(totalHours)
                .divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    /**
     * Computes the total commission for all salespeople in the company.
     * @return Total commission rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        BigDecimal total = BigDecimal.ZERO;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                SalesPeople sp = (SalesPeople) employee;
                total = total.add(BigDecimal.valueOf(sp.getTotalCommission()));
            }
        }
        return total.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the delivery department.
     * @return Total premiums rounded to two decimal places, or 0 if no shift workers in delivery.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        BigDecimal total = BigDecimal.ZERO;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker && "DELIVERY".equals(employee.getDepartment())) {
                total = total.add(BigDecimal.valueOf(((ShiftWorker) employee).getHolidayPremium()));
            }
        }
        return total.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:42:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
