import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}

abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    public abstract double calculateSalary();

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

class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    @Override
    public double calculateSalary() {
        return salary;
    }

    /**
     * Adds a subordinate to the manager and sets their department.
     * @param subordinate Employee to add as subordinate
     * @throws IllegalArgumentException if subordinate is a ShiftWorker and manager's department is not DELIVERY
     */
    public void addSubordinate(Employee subordinate) {
        if (subordinate instanceof ShiftWorker && !getDepartment().equals(DepartmentType.DELIVERY.name())) {
            throw new IllegalArgumentException("Shift workers can only be in the delivery department.");
        }
        subordinate.setDepartment(getDepartment());
        subordinates.add(subordinate);
    }

    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }

    /**
     * Get the count of direct subordinates.
     * @return Number of direct subordinates
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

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
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    @Override
    public double calculateSalary() {
        return salary + getTotalCommission();
    }

    /**
     * Calculate total commission for this salesperson.
     * @return Commission amount (amountOfSales * commissionPercentage)
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }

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

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    @Override
    public double calculateSalary() {
        return weeklyWorkingHour * hourlyRates;
    }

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

class ShiftWorker extends Worker {
    private double holidayPremium;

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + holidayPremium;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

class OffShiftWorker extends Worker {
    // Inherits all from Worker
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    /**
     * Calculate average weekly working hours for workers in this department.
     * @return Average hours rounded to two decimals, 0 if no workers
     */
    public double getAverageWorkerWorkingHours() {
        List<Worker> workers = employees.stream()
                .filter(e -> e instanceof Worker)
                .map(e -> (Worker) e)
                .collect(Collectors.toList());
        if (workers.isEmpty()) return 0.0;
        int total = workers.stream().mapToInt(Worker::getWeeklyWorkingHour).sum();
        double avg = (double) total / workers.size();
        return Math.round(avg * 100.0) / 100.0;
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

    public DepartmentType getType() {
        return type;
    }

    public void setType(DepartmentType type) {
        this.type = type;
    }

    public Manager getManager() {
        return manager;
    }

    public List<Employee> getEmployees() {
        return employees;
    }
}

class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    /**
     * Calculate total salary for all employees.
     * @return Total salary rounded to two decimal places
     */
    public double calculateTotalEmployeeSalary() {
        double total = employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate total commission for all salespeople.
     * @return Total commission rounded to two decimals
     */
    public double calculateTotalSalesPeopleCommission() {
        double total = employees.stream()
                .filter(e -> e instanceof SalesPeople)
                .mapToDouble(e -> ((SalesPeople) e).getTotalCommission())
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums for shift workers in delivery department.
     * @return Total premiums rounded to two decimals, 0 if none
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .filter(e -> e.getDepartment().equals(DepartmentType.DELIVERY.name()))
                .mapToDouble(e -> ((ShiftWorker) e).getHolidayPremium())
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Get average working hours for workers in the delivery department.
     * @return Average hours rounded to two decimals, 0 if no workers
     */
    public double calculateDeliveryDepartmentAverageHours() {
        Optional<Department> deliveryDept = departments.stream()
                .filter(d -> d.getType() == DepartmentType.DELIVERY)
                .findFirst();
        return deliveryDept.map(Department::getAverageWorkerWorkingHours).orElse(0.0);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Department> getDepartments() {
        return departments;
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:41:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
