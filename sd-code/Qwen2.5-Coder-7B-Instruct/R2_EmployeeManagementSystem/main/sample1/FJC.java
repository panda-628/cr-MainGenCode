import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all employees.
 */
class Employee {
    private String name;
    private String department;
    private String dateOfBirth;
    private String socialInsuranceNumber;

public Employee() {
    }
    public Employee(String name, String department, String dateOfBirth, String socialInsuranceNumber) {
        this.name = name;
        this.department = department;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }
}

/**
 * Class for workers.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRates;

public Worker() {
    }
    public Worker(String name, String department, String dateOfBirth, String socialInsuranceNumber, double weeklyWorkingHours, double hourlyRates) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRates = hourlyRates;
    }

    // Getters and Setters
    public double getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(double weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public double getHourlyRates() {
        return hourlyRates;
    }

    public void setHourlyRates(double hourlyRates) {
        this.hourlyRates = hourlyRates;
    }

    public double calculateSalary() {
        return weeklyWorkingHours * hourlyRates;
    }
}

/**
 * Class for salespeople.
 */
class SalesPerson extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, String department, String dateOfBirth, String socialInsuranceNumber, double salary, double amountOfSales, double commissionPercentage) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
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

    public double calculateSalary() {
        return salary + amountOfSales * commissionPercentage;
    }
}

/**
 * Class for managers.
 */
class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String department, String dateOfBirth, String socialInsuranceNumber, String position) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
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
}

/**
 * Class for shift workers.
 */
class ShiftWorker extends Worker {
    private List<String> holidayPermits;

public ShiftWorker() {
        this.holidayPermits = new ArrayList<>();
    }
    public ShiftWorker(String name, String department, String dateOfBirth, String socialInsuranceNumber, double weeklyWorkingHours, double hourlyRates) {
        super(name, department, dateOfBirth, socialInsuranceNumber, weeklyWorkingHours, hourlyRates);
        this.holidayPermits = new ArrayList<>();
    }

    // Getters and Setters
    public List<String> getHolidayPermits() {
        return holidayPermits;
    }

    public void addHolidayPermit(String holiday) {
        holidayPermits.add(holiday);
    }

    public void removeHolidayPermit(String holiday) {
        holidayPermits.remove(holiday);
    }

    @Override
    public double calculateSalary() {
        double baseSalary = super.calculateSalary();
        // Assuming holiday premium is fixed and known
        double holidayPremium = 100; // Example value
        return baseSalary + holidayPremium;
    }
}

/**
 * Class for departments.
 */
class Department {
    private Manager manager;
    private List<Employee> employees;

public Department() {
        this.employees = new ArrayList<>();
    }
    public Department(Manager manager) {
        this.manager = manager;
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }
}

/**
 * Class for the company.
 */
class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    // Getters and Setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return Total salary.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                totalSalary += employee.calculateSalary();
            }
        }
        return totalSalary;
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return Average working hours.
     */
    public double calculateAverageWorkingHours() {
        double totalWorkingHours = 0;
        int count = 0;
        for (Department department : departments) {
            if ("delivery".equals(department.getManager().getDepartment())) {
                for (Employee employee : department.getEmployees()) {
                    if (employee instanceof Worker) {
                        totalWorkingHours += ((Worker) employee).getWeeklyWorkingHours();
                        count++;
                    }
                }
            }
        }
        return count > 0 ? totalWorkingHours / count : 0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return Total commission amount.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof SalesPerson) {
                    totalCommission += ((SalesPerson) employee).getSalary() + ((SalesPerson) employee).getAmountOfSales() * ((SalesPerson) employee).getCommissionPercentage();
                }
            }
        }
        return totalCommission;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return Total holiday premiums.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof ShiftWorker) {
                    totalPremiums += ((ShiftWorker) employee).calculateSalary() - ((ShiftWorker) employee).getHourlyRates() * ((ShiftWorker) employee).getWeeklyWorkingHours();
                }
            }
        }
        return totalPremiums;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return List of number of subordinates for each manager.
     */
    public List<Integer> getNumberOfSubordinates() {
        List<Integer> subordinatesCount = new ArrayList<>();
        for (Department department : departments) {
            subordinatesCount.add(department.getManager().getSubordinates().size());
        }
        return subordinatesCount;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:07:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample1\src\FJC.java:268: 错误: 找不到符号
                totalSalary += employee.calculateSalary();
                                       ^
  符号:   方法 calculateSalary()
  位置: 类型为Employee的变量 employee
1 个错误
=== END COMPILE LOG ===*/
