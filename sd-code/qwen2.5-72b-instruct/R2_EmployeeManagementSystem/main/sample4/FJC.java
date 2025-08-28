import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing an employee.
 */
 class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;

public Employee() {
    }
    public Employee(String name, String dateOfBirth, String socialInsuranceNumber, Department department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Subclass representing a worker.
 */
 class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;

    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, Department department,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
    }

    // Getters and Setters
    public double getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(double weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public boolean isShiftWorker() {
        return isShiftWorker;
    }

    public void setShiftWorker(boolean shiftWorker) {
        isShiftWorker = shiftWorker;
    }
}

/**
 * Subclass representing a salesperson.
 */
 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, String dateOfBirth, String socialInsuranceNumber, Department department,
                       double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
public SalesPerson() {
    }
    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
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

/**
 * Subclass representing a manager.
 */
 class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, Department department, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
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

    /**
     * Adds a subordinate to the manager and sets the manager as the subordinate's manager.
     * @param subordinate The employee to add as a subordinate.
     */
    public void addSubordinate(Employee subordinate) {
        if (!subordinates.contains(subordinate)) {
            subordinates.add(subordinate);
        }
    }

    /**
     * Removes a subordinate from the manager.
     * @param subordinate The employee to remove as a subordinate.
     */
    public void removeSubordinate(Employee subordinate) {
        subordinates.remove(subordinate);
    }
}

/**
 * Class representing a department.
 */
 class Department {
    private String name;
    private Manager manager;

public Department() {
    }
    public Department(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Manager getManager() {
        return manager;
    }

    /**
     * Sets the manager for the department and updates the manager's department.
     * @param manager The manager to assign to the department.
     */
    public void setManager(Manager manager) {
        this.manager = manager;
        manager.setDepartment(this);
    }
}

/**
 * Utility class for computational requirements.
 */
 class Company {
    private List<Employee> employees;

    public Company() {
        this.employees = new ArrayList<>();
    }

    // Add employee to the company
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return Total salary rounded to two decimal places.
     */
    public BigDecimal calculateTotalSalary() {
        BigDecimal totalSalary = BigDecimal.ZERO;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                double salary = worker.getWeeklyWorkingHours() * worker.getHourlyRate();
                if (worker.isShiftWorker()) {
                    salary += 50; // Example holiday premium
                }
                totalSalary = totalSalary.add(BigDecimal.valueOf(salary));
            } else if (employee instanceof SalesPerson) {
                SalesPerson salesPerson = (SalesPerson) employee;
                double salary = salesPerson.getFixedSalary() +
                        (salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage() / 100);
                totalSalary = totalSalary.add(BigDecimal.valueOf(salary));
            } else if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                totalSalary = totalSalary.add(BigDecimal.valueOf(manager.getFixedSalary()));
            }
        }
        return totalSalary.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the average weekly working hours for workers in the delivery department.
     * @return Average weekly hours rounded to two decimal places, or 0 if no workers exist.
     */
    public BigDecimal calculateAverageWeeklyHoursForDeliveryWorkers() {
        double totalHours = 0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && "Delivery".equals(employee.getDepartment().getName())) {
                Worker worker = (Worker) employee;
                totalHours += worker.getWeeklyWorkingHours();
                workerCount++;
            }
        }
        return workerCount == 0 ? BigDecimal.ZERO : BigDecimal.valueOf(totalHours / workerCount).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return Total commission rounded to two decimal places.
     */
    public BigDecimal calculateTotalCommissionForSalespeople() {
        BigDecimal totalCommission = BigDecimal.ZERO;
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                SalesPerson salesPerson = (SalesPerson) employee;
                double commission = salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage() / 100;
                totalCommission = totalCommission.add(BigDecimal.valueOf(commission));
            }
        }
        return totalCommission.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the total holiday premiums paid to shift workers in the company.
     * @return Total holiday premiums rounded to two decimal places, or 0 if no shift workers exist.
     */
    public BigDecimal calculateTotalHolidayPremiumsForShiftWorkers() {
        BigDecimal totalPremiums = BigDecimal.ZERO;
        for (Employee employee : employees) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                totalPremiums = totalPremiums.add(BigDecimal.valueOf(50)); // Example premium
            }
        }
        return totalPremiums.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Get the number of direct subordinates for each manager.
     * @return A string representation of each manager and their subordinate count.
     */
    public String getNumberOfDirectSubordinatesForManagers() {
        StringBuilder result = new StringBuilder();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                result.append("Manager: ").append(manager.getName())
                      .append(", Subordinates: ").append(manager.getSubordinates().size()).append("\n");
            }
        }
        return result.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:13:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R2_EmployeeManagementSystem_sample4\src\FJC.java:255: 错误: 找不到符号
                totalSalary = totalSalary.add(BigDecimal.valueOf(manager.getFixedSalary()));
                                                                        ^
  符号:   方法 getFixedSalary()
  位置: 类型为Manager的变量 manager
1 个错误
=== END COMPILE LOG ===*/
