import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

abstract class Employee {
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;
    private Department department;
    private Manager manager;

    public Employee(String name, Date birthDate, String socialInsuranceNumber) {
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) {
        if (this.department != null) {
            this.department.removeEmployee(this);
        }
        this.department = department;
        if (department != null) {
            department.addEmployee(this);
        }
    }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) {
        if (this.manager != null) {
            this.manager.removeSubordinate(this);
        }
        this.manager = manager;
        if (manager != null) {
            manager.addSubordinate(this);
        }
    }
}

class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    public Manager(String name, Date birthDate, String socialInsuranceNumber, double salary, String position) {
        super(name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public List<Employee> getSubordinates() { return subordinates; }

    public void addSubordinate(Employee e) {
        this.subordinates.add(e);
        e.setManager(this);
    }

    public void removeSubordinate(Employee e) {
        this.subordinates.remove(e);
        e.setManager(null);
    }

    public int getDirectSubordinateEmployeesCount() {
        return this.subordinates.size();
    }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPeople(String name, Date birthDate, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
        super(name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    public double calculateCommission() {
        return this.amountOfSales * this.commissionPercentage;
    }
}

abstract class Worker extends Employee {
    protected int weeklyWorkingHour;
    protected double hourlyRates;

    public Worker(String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(name, birthDate, socialInsuranceNumber);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }

    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }
}

class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }
}

class OffShiftWorker extends Worker {
    public OffShiftWorker(String name, Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
    }
}

class Department {
    private DepartmentType type;
    private List<Employee> employees;

    public Department(DepartmentType type) {
        this.type = type;
        this.employees = new ArrayList<>();
    }

    public DepartmentType getType() { return type; }

    public List<Employee> getEmployees() { return employees; }

    public void addEmployee(Employee e) {
        this.employees.add(e);
        e.setDepartment(this);
    }

    public void removeEmployee(Employee e) {
        this.employees.remove(e);
        e.setDepartment(null);
    }

    public double getAverageWorkerWorkingHours() {
        double totalHours = 0.0;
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
        double average = totalHours / workerCount;
        return Math.round(average * 100.0) / 100.0;
    }
}

class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    public void addEmployee(Employee e) {
        this.employees.add(e);
    }

    public void removeEmployee(Employee e) {
        this.employees.remove(e);
    }

    public void addDepartment(Department dept) {
        this.departments.add(dept);
    }

    public void removeDepartment(Department dept) {
        this.departments.remove(dept);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double total = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                total += ((Manager) employee).getSalary();
            } else if (employee instanceof SalesPeople) {
                SalesPeople sp = (SalesPeople) employee;
                total += sp.getSalary() + (sp.getAmountOfSales() * sp.getCommissionPercentage());
            } else if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                double salary = worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                if (worker instanceof ShiftWorker) {
                    salary += ((ShiftWorker) worker).getHolidayPremium();
                }
                total += salary;
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return The total commission, rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double total = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                SalesPeople sp = (SalesPeople) employee;
                total += sp.getAmountOfSales() * sp.getCommissionPercentage();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums, rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                total += ((ShiftWorker) employee).getHolidayPremium();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return The average working hours, rounded to two decimal places. Returns 0 if no workers.
     */
    public double getAverageWorkingHoursForDeliveryDepartment() {
        for (Department dept : departments) {
            if (dept.getType() == DepartmentType.DELIVERY) {
                return dept.getAverageWorkerWorkingHours();
            }
        }
        return 0.0;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:13:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
