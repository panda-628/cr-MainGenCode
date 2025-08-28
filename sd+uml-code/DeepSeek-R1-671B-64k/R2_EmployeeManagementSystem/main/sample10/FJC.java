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
    private Manager manager;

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

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        if (this.manager == manager) {
            return;
        }
        Manager oldManager = this.manager;
        this.manager = manager;
        if (oldManager != null) {
            oldManager.removeSubordinate(this);
        }
        if (manager != null) {
            manager.addSubordinate(this);
        }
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
            if (employee.getManager() != this) {
                employee.setManager(this);
            }
        }
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
        if (employee.getManager() == this) {
            employee.setManager(null);
        }
    }

    /**
     * Get the count of direct subordinate employees.
     * @return The number of subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}

class SalesPerson extends Employee {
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
     * Calculate the total commission for this salesperson.
     * @return The commission amount (sales * commission percentage).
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
    private int weeklyWorkingHours;
    private double hourlyRate;

    public int getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(int weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return weeklyWorkingHours * hourlyRate;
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

    @Override
    public void setDepartment(String department) {
        if (!department.equals(DepartmentType.DELIVERY.name())) {
            throw new IllegalArgumentException("Shift workers must be in the delivery department.");
        }
        super.setDepartment(department);
    }
}

class OffShiftWorker extends Worker {
    // Inherits calculateSalary from Worker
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
            employees.remove(this.manager);
            this.manager.setDepartment(null);
        }
        this.manager = manager;
        if (manager != null) {
            manager.setDepartment(type.name());
            if (!employees.contains(manager)) {
                employees.add(manager);
            }
        }
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(type.name());
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (employee.getDepartment() != null && employee.getDepartment().equals(type.name())) {
            employee.setDepartment(null);
        }
    }

    /**
     * Calculate the average weekly working hours for workers in this department.
     * @return Average hours rounded to two decimal places.
     */
    public double getAverageWorkerWorkingHours() {
        if (employees.isEmpty()) return 0.0;
        int total = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                total += ((Worker) emp).getWeeklyWorkingHours();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((total * 100.0 / count)) / 100.0;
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
     * Calculate the total salary for all employees.
     * @return Total salary rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double total = 0.0;
        for (Employee emp : employees) {
            total += emp.calculateSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate average weekly hours for delivery department workers.
     * @return Average hours rounded to two decimal places.
     */
    public double calculateAverageWorkingHoursForDeliveryWorkers() {
        double total = 0.0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp instanceof Worker && DepartmentType.DELIVERY.name().equals(emp.getDepartment())) {
                total += ((Worker) emp).getWeeklyWorkingHours();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((total / count) * 100.0) / 100.0;
    }

    /**
     * Calculate total commission for all salespeople.
     * @return Total commission rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPerson) {
                total += ((SalesPerson) emp).getTotalCommission();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums for shift workers in delivery.
     * @return Total premiums rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof ShiftWorker && DepartmentType.DELIVERY.name().equals(emp.getDepartment())) {
                total += ((ShiftWorker) emp).getHolidayPremium();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:41:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
