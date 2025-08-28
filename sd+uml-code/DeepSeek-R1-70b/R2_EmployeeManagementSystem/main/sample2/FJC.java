import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Enum for Department Types
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

// Abstract Employee class
abstract class Employee {
    private String department;
    private String name;
    private java.util.Date birthDate;
    private String socialInsuranceNumber;
    private Department currentDepartment;
    private Manager manager;

    public Employee(String department, String name, java.util.Date birthDate, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.birthDate = birthDate;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and Setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public java.util.Date getBirthDate() { return birthDate; }
    public void setBirthDate(java.util.Date birthDate) { this.birthDate = birthDate; }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
    public Department getCurrentDepartment() { return currentDepartment; }
    public void setCurrentDepartment(Department currentDepartment) { this.currentDepartment = currentDepartment; }
    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }

    public void addToDepartment(Department department) {
        this.currentDepartment = department;
        department.addEmployee(this);
    }
}

// Manager class extending Employee
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    public Manager(String department, String name, java.util.Date birthDate, String socialInsuranceNumber, double salary, String position) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public List<Employee> getSubordinates() { return subordinates; }

    /**
     * Gets the number of direct subordinate employees for this manager.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }

    public void addSubordinate(Employee employee) {
        this.subordinates.add(employee);
        employee.setManager(this);
    }

    public void removeSubordinate(Employee employee) {
        this.subordinates.remove(employee);
        employee.setManager(null);
    }
}

// SalesPeople class extending Employee
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPeople(String department, String name, java.util.Date birthDate, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    /**
     * Calculates the total commission for this sales person.
     * @return The total commission amount.
     */
    public double getTotalCommission() {
        return this.amountOfSales * this.commissionPercentage;
    }
}

// Abstract Worker class extending Employee
abstract class Worker extends Employee {
    protected int weeklyWorkingHour;
    protected double hourlyRates;

    public Worker(String department, String name, java.util.Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
    }

    // Getters and Setters
    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }
    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }
}

// ShiftWorker class extending Worker
class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String department, String name, java.util.Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
        this.holidayPremium = holidayPremium;
    }

    // Getters and Setters
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    /**
     * Gets the holiday premium for this shift worker.
     * @return The holiday premium amount.
     */
    public double getHolidayPremiumAmount() {
        return this.holidayPremium;
    }
}

// OffShiftWorker class extending Worker
class OffShiftWorker extends Worker {
    public OffShiftWorker(String department, String name, java.util.Date birthDate, String socialInsuranceNumber, int weeklyWorkingHour, double hourlyRates) {
        super(department, name, birthDate, socialInsuranceNumber, weeklyWorkingHour, hourlyRates);
    }
}

// Department class
class Department {
    private DepartmentType type;
    private List<Employee> employees;
    private Manager manager;

    public Department(DepartmentType type, Manager manager) {
        this.type = type;
        this.manager = manager;
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
    public DepartmentType getType() { return type; }
    public void setType(DepartmentType type) { this.type = type; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
        employee.setCurrentDepartment(this);
    }

    public void removeEmployee(Employee employee) {
        this.employees.remove(employee);
        employee.setCurrentDepartment(null);
    }

    /**
     * Calculates the average weekly working hours for workers in the delivery department.
     * @return The average working hours, or 0 if there are no workers.
     */
    public double getAverageWorkerWorkingHours() {
        if (this.type != DepartmentType.DELIVERY) {
            return 0;
        }
        List<Worker> workers = this.employees.stream()
                .filter emp -> emp instanceof Worker
                .map(Worker.class::cast)
                .collect(Collectors.toList());
        
        if (workers.isEmpty()) {
            return 0;
        }
        
        double totalHours = workers.stream()
                .mapToInt(Worker::getWeeklyWorkingHour)
                .sum();
        
        return Math.round(totalHours / workers.size() * 100.0) / 100.0;
    }
}

// Company class
class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    // Getters and Setters
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        this.employees.remove(employee);
    }

    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    public void removeDepartment(Department department) {
        this.departments.remove(department);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double total = 0;
        for (Employee employee : this.employees) {
            if (employee instanceof Manager) {
                total += ((Manager) employee).getSalary();
            } else if (employee instanceof SalesPeople) {
                SalesPeople sales = (SalesPeople) employee;
                total += sales.getSalary() + sales.getTotalCommission();
            } else if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                total += (worker.getWeeklyWorkingHour() * worker.getHourlyRates());
                if (worker instanceof ShiftWorker) {
                    total += ((ShiftWorker) worker).getHolidayPremiumAmount();
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The total commission rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0;
        for (Employee employee : this.employees) {
            if (employee instanceof SalesPeople) {
                SalesPeople sales = (SalesPeople) employee;
                totalCommission += sales.getTotalCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums rounded to two decimal places.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0;
        for (Employee employee : this.employees) {
            if (employee instanceof ShiftWorker) {
                ShiftWorker shiftWorker = (ShiftWorker) employee;
                totalPremiums += shiftWorker.getHolidayPremiumAmount();
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:53:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample2\src\FJC.java:203: 错误: 需要';'
                .filter emp -> emp instanceof Worker
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample2\src\FJC.java:204: 错误: 需要<标识符>
                .map(Worker.class::cast)
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample2\src\FJC.java:203: 错误: 不是语句
                .filter emp -> emp instanceof Worker
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample2\src\FJC.java:204: 错误: 需要<标识符>
                .map(Worker.class::cast)
                                 ^
4 个错误
=== END COMPILE LOG ===*/
