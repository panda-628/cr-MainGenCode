import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an Employee in the company.
 */
abstract class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private String department;

public Employee() {
    }
    public Employee(String name, String dateOfBirth, String socialInsuranceNumber, String department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
    }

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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public abstract BigDecimal calculateSalary();
}

/**
 * Represents a Worker in the company.
 */
class Worker extends Employee {
    private int weeklyWorkingHours;
    private BigDecimal hourlyRate;

    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, String department,
                  int weeklyWorkingHours, BigDecimal hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
    }

public Worker() {
    }
    public int getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(int weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public BigDecimal calculateSalary() {
        // Assume no holiday premiums for simplicity
        return hourlyRate.multiply(BigDecimal.valueOf(weeklyWorkingHours)).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a SalesPerson in the company.
 */
class SalesPerson extends Employee {
    private BigDecimal fixedSalary;
    private BigDecimal amountOfSales;
    private BigDecimal commissionPercentage;

    public SalesPerson(String name, String dateOfBirth, String socialInsuranceNumber, String department,
                       BigDecimal fixedSalary, BigDecimal amountOfSales, BigDecimal commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

public SalesPerson() {
    }
    public BigDecimal getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(BigDecimal fixedSalary) {
        this.fixedSalary = fixedSalary;
    }

    public BigDecimal getAmountOfSales() {
        return amountOfSales;
    }

    public void setAmountOfSales(BigDecimal amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    public BigDecimal getCommissionPercentage() {
        return commissionPercentage;
    }

    public void setCommissionPercentage(BigDecimal commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    @Override
    public BigDecimal calculateSalary() {
        BigDecimal commission = amountOfSales.multiply(commissionPercentage).setScale(2, RoundingMode.HALF_UP);
        return fixedSalary.add(commission).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a Manager in the company.
 */
class Manager extends Employee {
    private BigDecimal fixedSalary;
    private List<Employee> subordinates;

    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, String department,
                   BigDecimal fixedSalary) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.subordinates = new ArrayList<>();
    }

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public BigDecimal getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(BigDecimal fixedSalary) {
        this.fixedSalary = fixedSalary;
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

    @Override
    public BigDecimal calculateSalary() {
        return fixedSalary.setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents the Employee Management System managing the employees.
 */
class EmployeeManagementSystem {
    private List<Employee> employees;

    public EmployeeManagementSystem() {
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public BigDecimal calculateTotalSalary() {
        BigDecimal totalSalary = BigDecimal.ZERO;
        for (Employee employee : employees) {
            totalSalary = totalSalary.add(employee.calculateSalary());
        }
        return totalSalary.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateAverageWorkingHoursInDelivery() {
        int totalHours = 0;
        int workerCount = 0;
        
        for (Employee employee : employees) {
            if (employee instanceof Worker && "Delivery".equals(employee.getDepartment())) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                workerCount++;
            }
        }
        return workerCount > 0 ? BigDecimal.valueOf((double) totalHours / workerCount).setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
    }

    public BigDecimal calculateTotalCommissionForSalesPeople() {
        BigDecimal totalCommission = BigDecimal.ZERO;
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                totalCommission = totalCommission.add(((SalesPerson) employee).getAmountOfSales().multiply(((SalesPerson) employee).getCommissionPercentage()));
            }
        }
        return totalCommission.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateTotalHolidayPremiumsForShiftWorkers() {
        BigDecimal totalPremiums = BigDecimal.ZERO;
        // Assuming a fixed value for holiday premiums as an example, e.g., $50 per holiday worked
        BigDecimal holidayPremiumPerShiftWorker = BigDecimal.valueOf(50);
        
        for (Employee employee : employees) {
            if (employee instanceof Worker && "Delivery".equals(employee.getDepartment())) {
                totalPremiums = totalPremiums.add(holidayPremiumPerShiftWorker);
            }
        }
        return totalPremiums.setScale(2, RoundingMode.HALF_UP);
    }

    public int getNumberOfDirectSubordinatesForManager(Manager manager) {
        return manager.getSubordinates().size();
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:29:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
