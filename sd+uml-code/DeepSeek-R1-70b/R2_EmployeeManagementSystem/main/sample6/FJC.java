import java.util.ArrayList;
import java.util.List;
import java.util.Date;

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
    private Department currentDepartment;

    public Employee(String name, Date birthDate, String socialInsuranceNumber, String department) {
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
    }

    // Getters and Setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }

    public Department getCurrentDepartment() { return currentDepartment; }
    public void setCurrentDepartment(Department currentDepartment) { this.currentDepartment = currentDepartment; }
}

class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    public Manager(String name, Date birthDate, String socialInsuranceNumber, String department, double salary, String position) {
        super(name, birthDate, socialInsuranceNumber, department);
        this.salary = salary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public List<Employee> getSubordinates() { return subordinates; }
    public void addSubordinate(Employee subordinate) { this.subordinates.add(subordinate); }
    public void removeSubordinate(Employee subordinate) { this.subordinates.remove(subordinate); }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPeople(String name, Date birthDate, String socialInsuranceNumber, String department, double salary, double amountOfSales, double commissionPercentage) {
        super(name, birthDate, socialInsuranceNumber, department);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    /**
     * Calculate the total commission for this sales person.
     * @return The total commission amount
     */
    public double getTotalCommission() {
        return this.amountOfSales * this.commissionPercentage;
    }

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }
}

abstract class Worker extends Employee {
    protected int weeklyWorkingHour;
    protected double hourlyRates;

    public Worker(String name, Date birthDate, String socialInsuranceNumber, String department, int weeklyWorkingHour, double hourlyRates) {
        super(name, birthDate, socialInsuranceNumber, department);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    // Getters and Setters
    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }

    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }
}

class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String name, Date birthDate, String socialInsuranceNumber, String department, int weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(name, birthDate, socialInsuranceNumber, department, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    /**
     * Get the holiday premium for this shift worker.
     * @return The holiday premium amount
     */
    public double getHolidayPremium() {
        return this.holidayPremium;
    }

    // Getters and Setters
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }
}

class OffShiftWorker extends Worker {
    public OffShiftWorker(String name, Date birthDate, String socialInsuranceNumber, String department, int weeklyWorkingHour, double hourlyRates) {
        super(name, birthDate, socialInsuranceNumber, department, weeklyWorkingHour, hourlyRates);
    }
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees;

    public Department(DepartmentType type, Manager manager) {
        this.type = type;
        this.manager = manager;
        this.employees = new ArrayList<>();
    }

    /**
     * Calculate the average working hours per week for all workers in this department.
     * @return The average working hours, or 0 if there are no workers
     */
    public double getAverageWorkerWorkingHours() {
        if (this.employees.isEmpty()) {
            return 0;
        }
        
        double totalHours = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
            }
        }
        return Math.round(totalHours / this.employees.size() * 100.0) / 100.0;
    }

    // Getters and Setters
    public DepartmentType getType() { return type; }
    public void setType(DepartmentType type) { this.type = type; }

    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }

    public List<Employee> getEmployees() { return employees; }
    public void addEmployee(Employee employee) { this.employees.add(employee); }
    public void removeEmployee(Employee employee) { this.employees.remove(employee); }
}

class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary of all employees, rounded to two decimal places
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getSalary();
            } else if (employee instanceof SalesPeople) {
                SalesPeople sales = (SalesPeople) employee;
                totalSalary += sales.getSalary() + sales.getAmountOfSales() * sales.getCommissionPercentage();
            } else if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalSalary += worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                if (worker instanceof ShiftWorker) {
                    totalSalary += ((ShiftWorker) worker).getHolidayPremium();
                }
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return The total commission amount, rounded to two decimal places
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
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums, rounded to two decimal places
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalPremiums += ((ShiftWorker) employee).getHolidayPremium();
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    // Helper methods to manage employees and departments
    public void addEmployee(Employee employee) { this.employees.add(employee); }
    public void removeEmployee(Employee employee) { this.employees.remove(employee); }
    public void addDepartment(Department department) { this.departments.add(department); }
    public void removeDepartment(Department department) { this.departments.remove(department); }
}
/*=== COMPILE LOG ===
2025-06-28 17:52:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample6\src\FJC.java:136: 错误: 已在类 ShiftWorker中定义了方法 getHolidayPremium()
    public double getHolidayPremium() { return holidayPremium; }
                  ^
1 个错误
=== END COMPILE LOG ===*/
