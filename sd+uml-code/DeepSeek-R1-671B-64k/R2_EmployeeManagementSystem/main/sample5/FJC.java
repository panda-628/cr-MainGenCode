import java.util.ArrayList;
import java.util.Date;
import java.util.List;

enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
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

    public abstract double getSalary();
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

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public double getSalary() {
        return salary + (amountOfSales * commissionPercentage);
    }

    public double getSalaryBase() {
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
     * Calculate the total commission earned from sales.
     * @return Commission amount (sales * commission percentage).
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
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

    public double getSalary() {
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
    public double getSalary() {
        return super.getSalary() + holidayPremium;
    }
}

class OffShiftWorker extends Worker {
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    public Department(DepartmentType type) {
        this.type = type;
    }

    public DepartmentType getType() {
        return type;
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
        if (employee instanceof ShiftWorker && type != DepartmentType.DELIVERY) {
            throw new IllegalArgumentException("Shift workers can only be added to the Delivery department.");
        }
        employees.add(employee);
        employee.setDepartment(type.name());
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Calculate average weekly working hours for workers in this department.
     * @return Average hours rounded to two decimal places, or 0 if no workers.
     */
    public double getAverageWorkerWorkingHours() {
        List<Worker> workers = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                workers.add((Worker) emp);
            }
        }
        if (workers.isEmpty()) {
            return 0.0;
        }
        int total = workers.stream().mapToInt(Worker::getWeeklyWorkingHour).sum();
        double average = (double) total / workers.size();
        return Math.round(average * 100.0) / 100.0;
    }
}

class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Calculate total salary for all employees.
     * @return Sum of all employee salaries rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double total = employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate total commission for all salespeople.
     * @return Sum of (sales * commission) rounded to two decimal places.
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
     * @return Total premiums rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = employees.stream()
                .filter(e -> e instanceof ShiftWorker)
                .filter(e -> DepartmentType.DELIVERY.name().equals(e.getDepartment()))
                .mapToDouble(e -> ((ShiftWorker) e).getHolidayPremium())
                .sum();
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find average weekly hours for workers in delivery department.
     * @return Average hours rounded to two decimal places, 0 if no workers.
     */
    public double findAverageWorkingHoursDelivery() {
        List<Worker> workers = new ArrayList<>();
        for (Department dept : departments) {
            if (dept.getType() == DepartmentType.DELIVERY) {
                dept.getEmployees().stream()
                        .filter(e -> e instanceof Worker)
                        .forEach(e -> workers.add((Worker) e));
            }
        }
        if (workers.isEmpty()) {
            return 0.0;
        }
        int total = workers.stream().mapToInt(Worker::getWeeklyWorkingHour).sum();
        double average = (double) total / workers.size();
        return Math.round(average * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:42:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
