import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
    private List<Employee> subordinates = new ArrayList<>();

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

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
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
     * Get the number of direct subordinate employees.
     * 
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
     * Calculate the total commission for the salesperson.
     * 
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
    private int weeklyWorkingHours;
    private double hourlyRates;

    public int getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(int weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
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

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    @Override
    public void setDepartment(String department) {
        if (!DepartmentType.DELIVERY.name().equals(department)) {
            throw new IllegalArgumentException("Shift workers can only work in the delivery department.");
        }
        super.setDepartment(department);
    }

    @Override
    public double calculateSalary() {
        return (getWeeklyWorkingHours() * getHourlyRates()) + holidayPremium;
    }
}

class OffShiftWorker extends Worker {
    @Override
    public double calculateSalary() {
        return getWeeklyWorkingHours() * getHourlyRates();
    }
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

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
            this.manager.getSubordinates().removeAll(employees);
        }
        this.manager = manager;
        if (manager != null) {
            manager.getSubordinates().addAll(employees);
        }
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this.type.name());
        }
    }

    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.setDepartment(null);
        }
    }

    /**
     * Calculate the average working hours per week for workers in the delivery department.
     * 
     * @return Average hours rounded to two decimal places. Returns 0 if no workers.
     */
    public double getAverageWorkerWorkingHours() {
        List<Worker> workers = employees.stream()
                .filter(e -> e instanceof Worker)
                .map(e -> (Worker) e)
                .collect(Collectors.toList());

        if (workers.isEmpty()) {
            return 0.0;
        }

        int totalHours = workers.stream()
                .mapToInt(Worker::getWeeklyWorkingHours)
                .sum();

        double average = (double) totalHours / workers.size();
        return Math.round(average * 100.0) / 100.0;
    }
}

enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
}

class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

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

    /**
     * Calculate the total salary of all employees.
     * 
     * @return Total salary rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double total = employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate the average working hours per week for workers in the delivery department.
     * 
     * @return Average hours rounded to two decimal places. Returns 0 if no workers.
     */
    public double calculateAverageWorkingHoursDelivery() {
        return departments.stream()
                .filter(d -> d.getType() == DepartmentType.DELIVERY)
                .findFirst()
                .map(Department::getAverageWorkerWorkingHours)
                .orElse(0.0);
    }

    /**
     * Calculate the total commission for all salespeople.
     * 
     * @return Total commission rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double total = employees.stream()
                .filter(e -> e instanceof SalesPeople)
                .mapToDouble(e -> ((SalesPeople) e).getTotalCommission())
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums for all shift workers.
     * 
     * @return Total premiums rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .mapToDouble(e -> ((ShiftWorker) e).getHolidayPremium())
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:43:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
