import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}

abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;
    private Manager manager;

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }
    public abstract double calculateSalary();
}

class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public List<Employee> getSubordinates() { return subordinates; }

    public void addSubordinate(Employee employee) {
        if (!subordinates.contains(employee)) {
            subordinates.add(employee);
            employee.setManager(this);
        }
    }

    public void removeSubordinate(Employee employee) {
        if (subordinates.remove(employee)) {
            employee.setManager(null);
        }
    }

    @Override
    public double calculateSalary() { return salary; }

    /**
     * Get the count of direct subordinate employees
     * @return Number of direct subordinates
     */
    public int getDirectSubordinateEmployeesCount() { return subordinates.size(); }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    @Override
    public double calculateSalary() {
        return salary + (amountOfSales * commissionPercentage);
    }

    /**
     * Calculate total commission for this salesperson
     * @return Commission amount
     */
    public double getTotalCommission() { return amountOfSales * commissionPercentage; }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }
    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }
}

class ShiftWorker extends Worker {
    private double holidayPremium;

    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    @Override
    public double calculateSalary() {
        return (getWeeklyWorkingHour() * getHourlyRates()) + holidayPremium;
    }
}

class OffShiftWorker extends Worker {
    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHour() * getHourlyRates();
    }
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    public Department(DepartmentType type, Manager manager) {
        this.type = type;
        setManager(manager);
        addEmployee(manager);
    }

    public DepartmentType getType() { return type; }
    public Manager getManager() { return manager; }
    public List<Employee> getEmployees() { return employees; }

    public void setManager(Manager manager) {
        this.manager = manager;
        manager.setDepartment(type.name());
    }

    /**
     * Add an employee to the department with validation
     * @param employee Employee to add
     * @throws IllegalArgumentException If adding shift worker to non-delivery department
     */
    public void addEmployee(Employee employee) {
        if (employee instanceof ShiftWorker && type != DepartmentType.DELIVERY) {
            throw new IllegalArgumentException("Shift workers can only be added to Delivery department");
        }
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(type.name());
        }
    }

    /**
     * Calculate average working hours for workers in this department
     * @return Average hours, rounded to two decimal places
     */
    public double getAverageWorkerWorkingHours() {
        List<Worker> workers = employees.stream()
            .filter(e -> e instanceof Worker)
            .map(e -> (Worker) e)
            .collect(Collectors.toList());
        if (workers.isEmpty()) return 0.0;
        double total = workers.stream().mapToInt(Worker::getWeeklyWorkingHour).sum();
        return Math.round((total / workers.size()) * 100) / 100.0;
    }
}

class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    public void addDepartment(Department department) {
        departments.add(department);
        for (Employee e : department.getEmployees()) {
            if (!employees.contains(e)) employees.add(e);
        }
    }

    /**
     * Calculate total salary for all employees
     * @return Total salary rounded to two decimals
     */
    public double calculateTotalEmployeeSalary() {
        double total = employees.stream().mapToDouble(Employee::calculateSalary).sum();
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Find average working hours in delivery department
     * @return Average hours or 0 if no workers
     */
    public double findAverageWorkingHoursDelivery() {
        return departments.stream()
            .filter(d -> d.getType() == DepartmentType.DELIVERY)
            .findFirst()
            .map(Department::getAverageWorkerWorkingHours)
            .orElse(0.0);
    }

    /**
     * Calculate total commission for all salespeople
     * @return Total commission rounded to two decimals
     */
    public double calculateTotalSalesPeopleCommission() {
        double total = employees.stream()
            .filter(e -> e instanceof SalesPeople)
            .mapToDouble(e -> ((SalesPeople) e).getTotalCommission())
            .sum();
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Calculate total holiday premiums for all shift workers
     * @return Total premiums rounded to two decimals
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = employees.stream()
            .filter(e -> e instanceof ShiftWorker)
            .mapToDouble(e -> ((ShiftWorker) e).getHolidayPremium())
            .sum();
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Get subordinate counts for all managers
     * @return List of subordinate counts
     */
    public List<Integer> getManagerSubordinateCounts() {
        return employees.stream()
            .filter(e -> e instanceof Manager)
            .map(e -> ((Manager) e).getDirectSubordinateEmployeesCount())
            .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:42:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
