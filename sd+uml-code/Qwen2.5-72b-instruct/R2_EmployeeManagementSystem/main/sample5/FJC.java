import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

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

    public abstract BigDecimal calculateSalary();
}

class Manager extends Employee {
    private BigDecimal salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    public Manager(String department, String name, Date birthDate, String socialInsuranceNumber, BigDecimal salary, String position) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
    }

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    /**
     * Calculate the manager's salary.
     * @return The fixed salary of the manager.
     */
    @Override
    public BigDecimal calculateSalary() {
        return salary;
    }

    /**
     * Get the number of direct subordinate employees for the manager.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

class SalesPeople extends Employee {
    private BigDecimal salary;
    private BigDecimal amountOfSales;
    private BigDecimal commissionPercentage;

    public SalesPeople(String department, String name, Date birthDate, String socialInsuranceNumber, BigDecimal salary, BigDecimal amountOfSales, BigDecimal commissionPercentage) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    /**
     * Calculate the total commission for the salesperson.
     * @return The total commission amount.
     */
    public BigDecimal getTotalCommission() {
        return amountOfSales.multiply(commissionPercentage).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the salesperson's salary.
     * @return The sum of fixed salary and commission.
     */
    @Override
    public BigDecimal calculateSalary() {
        return salary.add(getTotalCommission()).setScale(2, RoundingMode.HALF_UP);
    }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private BigDecimal hourlyRates;

    public Worker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, BigDecimal hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    public int getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    public void setWeeklyWorkingHour(int weeklyWorkingHour) {
        this.weeklyWorkingHour = weeklyWorkingHour;
    }

    public BigDecimal getHourlyRates() {
        return hourlyRates;
    }

    public void setHourlyRates(BigDecimal hourlyRates) {
        this.hourlyRates = hourlyRates;
    }
}

class ShiftWorker extends Worker {
    private BigDecimal holidayPremium;

    public ShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, BigDecimal hourlyRates, BigDecimal holidayPremium) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    /**
     * Calculate the holiday premium for the shift worker.
     * @return The holiday premium amount.
     */
    public BigDecimal getHolidayPremium() {
        return holidayPremium;
    }

    /**
     * Calculate the shift worker's salary.
     * @return The sum of weekly salary and holiday premium.
     */
    @Override
    public BigDecimal calculateSalary() {
        BigDecimal weeklySalary = new BigDecimal(getWeeklyWorkingHour()).multiply(getHourlyRates());
        return weeklySalary.add(holidayPremium).setScale(2, RoundingMode.HALF_UP);
    }
}

class OffShiftWorker extends Worker {
    public OffShiftWorker(String department, String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, BigDecimal hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
    }

    /**
     * Calculate the off-shift worker's salary.
     * @return The weekly salary.
     */
    @Override
    public BigDecimal calculateSalary() {
        return new BigDecimal(getWeeklyWorkingHour()).multiply(getHourlyRates()).setScale(2, RoundingMode.HALF_UP);
    }
}

enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    public Department(DepartmentType type, Manager manager) {
        this.type = type;
        this.manager = manager;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculate the average weekly working hours for workers in the delivery department.
     * @return The average working hours, or 0 if no workers exist.
     */
    public double getAverageWorkerWorkingHours() {
        if (type != DepartmentType.DELIVERY) {
            return 0;
        }

        List<Worker> workers = employees.stream()
                .filter(e -> e instanceof Worker)
                .map(e -> (Worker) e)
                .toList();

        if (workers.isEmpty()) {
            return 0;
        }

        double totalHours = workers.stream().mapToInt(Worker::getWeeklyWorkingHour).sum();
        return BigDecimal.valueOf(totalHours / workers.size()).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}

class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public BigDecimal calculateTotalEmployeeSalary() {
        BigDecimal totalSalary = employees.stream()
                .map(Employee::calculateSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalSalary.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return The total commission rounded to two decimal places.
     */
    public BigDecimal calculateTotalSalesPeopleCommission() {
        BigDecimal totalCommission = employees.stream()
                .filter(e -> e instanceof SalesPeople)
                .map(e -> ((SalesPeople) e).getTotalCommission())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalCommission.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums rounded to two decimal places.
     */
    public BigDecimal calculateTotalShiftWorkerHolidayPremiums() {
        BigDecimal totalPremiums = employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .map(e -> ((ShiftWorker) e).getHolidayPremium())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalPremiums.setScale(2, RoundingMode.HALF_UP);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:43:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
