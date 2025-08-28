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

    public Employee(String department, String name, Date birthDate, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public abstract double calculateSalary();

    // Getters and setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
}

class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    public Manager(String department, String name, Date birthDate, String socialInsuranceNumber, double salary, String position) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
    }

    @Override
    public double calculateSalary() { return salary; }

    /**
     * Get count of direct subordinate employees
     * @return Number of direct subordinates
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    // Subordinate management
    public void addSubordinate(Employee employee) { subordinates.add(employee); }
    public void removeSubordinate(Employee employee) { subordinates.remove(employee); }

    // Getters and setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public List<Employee> getSubordinates() { return subordinates; }
}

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

    @Override
    public double calculateSalary() {
        return salary + (amountOfSales * commissionPercentage);
    }

    /**
     * Calculate commission amount for this salesperson
     * @return Commission amount (sales * commission percentage)
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }

    // Getters and setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    public Worker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    @Override
    public double calculateSalary() { return weeklyWorkingHour * hourlyRates; }

    // Getters and setters
    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }
    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }
}

class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + holidayPremium;
    }

    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }
}

class OffShiftWorker extends Worker {
    public OffShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
    }
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    public Department(DepartmentType type, Manager manager) {
        this.type = type;
        this.manager = manager;
        employees.add(manager);
        manager.setDepartment(type.name());
    }

    public void addEmployee(Employee employee) {
        if (employee instanceof ShiftWorker && type != DepartmentType.DELIVERY) {
            throw new IllegalArgumentException("Shift workers can only be added to DELIVERY department");
        }
        employees.add(employee);
        employee.setDepartment(type.name());
    }

    public DepartmentType getType() { return type; }
    public Manager getManager() { return manager; }
    public List<Employee> getEmployees() { return employees; }

    /**
     * Calculate average weekly working hours for workers in this department
     * @return Average hours rounded to two decimal places
     */
    public double getAverageWorkerWorkingHours() {
        double total = employees.stream()
                .filter(e -> e instanceof Worker)
                .mapToInt(e -> ((Worker) e).getWeeklyWorkingHour())
                .sum();
        long count = employees.stream().filter(e -> e instanceof Worker).count();
        return count == 0 ? 0 : Math.round((total / count) * 100) / 100.0;
    }
}

class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Calculate total salary for all employees
     * @return Total salary rounded to two decimal places
     */
    public double calculateTotalEmployeeSalary() {
        double total = employees.stream().mapToDouble(Employee::calculateSalary).sum();
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Calculate average weekly hours for delivery department workers
     * @return Average hours or 0 if no workers, rounded to two decimals
     */
    public double calculateAverageWorkingHoursDelivery() {
        long total = employees.stream()
                .filter(e -> e.getDepartment().equals(DepartmentType.DELIVERY.name()) && e instanceof Worker)
                .mapToInt(e -> ((Worker) e).getWeeklyWorkingHour())
                .sum();
        long count = employees.stream()
                .filter(e -> e.getDepartment().equals(DepartmentType.DELIVERY.name()) && e instanceof Worker)
                .count();
        return count == 0 ? 0 : Math.round((total / (double) count) * 100) / 100.0;
    }

    /**
     * Calculate total sales commissions for all salespeople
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
     * Calculate total holiday premiums for shift workers
     * @return Total premiums rounded to two decimals
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .mapToDouble(e -> ((ShiftWorker) e).getHolidayPremium())
                .sum();
        return Math.round(total * 100) / 100.0;
    }

    // Helper methods for data management
    public void addDepartment(Department department) {
        departments.add(department);
        department.getEmployees().forEach(e -> {
            if (!employees.contains(e)) employees.add(e);
        });
    }
    public List<Employee> getEmployees() { return employees; }
}
/*=== COMPILE LOG ===
2025-06-27 14:43:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
