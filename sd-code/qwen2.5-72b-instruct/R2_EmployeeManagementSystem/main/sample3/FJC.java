import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all employees.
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
 * Worker class extending Employee.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;
    private double holidayPremium;

    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, Department department,
                  double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker, double holidayPremium) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        this.holidayPremium = holidayPremium;
    }

    public double calculateSalary() {
        double salary = weeklyWorkingHours * hourlyRate;
        if (isShiftWorker) {
            salary += holidayPremium;
        }
        return roundToTwoDecimals(salary);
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

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

/**
 * SalesPerson class extending Employee.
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

public SalesPerson() {
    }
    public double calculateSalary() {
        double commission = amountOfSales * (commissionPercentage / 100);
        return roundToTwoDecimals(fixedSalary + commission);
    }

    public double calculateCommission() {
        return roundToTwoDecimals(amountOfSales * (commissionPercentage / 100));
    }

    // Getters and Setters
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
 * Manager class extending Employee.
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

    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    public int getNumberOfSubordinates() {
        return subordinates.size();
    }

    public double calculateSalary() {
        return roundToTwoDecimals(0); // Managers only have a fixed salary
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

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }
}

/**
 * Department class.
 */
class Department {
    private String name;
    private Manager manager;

public Department() {
    }
    public Department(String name) {
        this.name = name;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public Manager getManager() {
        return manager;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    /**
     * Calculate the total salary of all employees in the company.
     * @return Total salary rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalSalary += ((Worker) employee).calculateSalary();
            } else if (employee instanceof SalesPerson) {
                totalSalary += ((SalesPerson) employee).calculateSalary();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).calculateSalary();
            }
        }
        return roundToTwoDecimals(totalSalary);
    }

    /**
     * Find the average working hours per week for all workers in the delivery department.
     * @return Average working hours rounded to two decimal places, or 0 if no workers exist.
     */
    public double calculateAverageWorkingHoursInDelivery() {
        double totalHours = 0;
        int workerCount = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && "delivery".equalsIgnoreCase(employee.getDepartment().getName())) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                workerCount++;
            }
        }
        return workerCount > 0 ? roundToTwoDecimals(totalHours / workerCount) : 0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return Total commission rounded to two decimal places.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                totalCommission += ((SalesPerson) employee).calculateCommission();
            }
        }
        return roundToTwoDecimals(totalCommission);
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return Total holiday premiums rounded to two decimal places, or 0 if no shift workers exist.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                totalPremiums += ((Worker) employee).getHolidayPremium();
            }
        }
        return roundToTwoDecimals(totalPremiums);
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A string representation of each manager and their subordinate count.
     */
    public String getSubordinateCounts() {
        StringBuilder result = new StringBuilder();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                result.append(manager.getName()).append(": ").append(manager.getNumberOfSubordinates()).append(" subordinates\n");
            }
        }
        return result.toString();
    }

    // Helper method to round to two decimal places
    private static double roundToTwoDecimals(double value) {
        BigDecimal bd = new BigDecimal(value).setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

    // Add employee to the company
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:13:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R2_EmployeeManagementSystem_sample3\src\FJC.java:193: 错误: 找不到符号
        return roundToTwoDecimals(0); // Managers only have a fixed salary
               ^
  符号:   方法 roundToTwoDecimals(int)
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R2_EmployeeManagementSystem_sample3\src\FJC.java:79: 错误: 找不到符号
        return roundToTwoDecimals(salary);
               ^
  符号:   方法 roundToTwoDecimals(double)
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R2_EmployeeManagementSystem_sample3\src\FJC.java:134: 错误: 找不到符号
        return roundToTwoDecimals(fixedSalary + commission);
               ^
  符号:   方法 roundToTwoDecimals(double)
  位置: 类 SalesPerson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R2_EmployeeManagementSystem_sample3\src\FJC.java:138: 错误: 找不到符号
        return roundToTwoDecimals(amountOfSales * (commissionPercentage / 100));
               ^
  符号:   方法 roundToTwoDecimals(double)
  位置: 类 SalesPerson
4 个错误
=== END COMPILE LOG ===*/
