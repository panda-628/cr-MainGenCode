import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee with basic information.
 */
abstract class Employee {
    private String department;
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;

    /**
     * Constructor for Employee.
     * @param department The department the employee works in.
     * @param name The name of the employee.
     * @param dateOfBirth The date of birth of the employee.
     * @param socialInsuranceNumber The social insurance number of the employee.
     */
public Employee() {
    }
    public Employee(String department, String name, String dateOfBirth, String socialInsuranceNumber) {
        this.department = department;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and Setters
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

    /**
     * Method to calculate the salary of the employee.
     * @return The calculated salary.
     */
    public abstract BigDecimal calculateSalary();
}

/**
 * Represents a worker with additional properties.
 */
class Worker extends Employee {
    private int weeklyWorkingHours;
    private BigDecimal hourlyRates;
    private boolean isShiftWorker;
    private List<String> holidayPermits;

    /**
     * Constructor for Worker.
     * @param department The department the worker works in.
     * @param name The name of the worker.
     * @param dateOfBirth The date of birth of the worker.
     * @param socialInsuranceNumber The social insurance number of the worker.
     * @param weeklyWorkingHours The weekly working hours of the worker.
     * @param hourlyRates The hourly rates of the worker.
     * @param isShiftWorker Whether the worker is a shift worker.
     * @param holidayPermits List of holiday permits the worker has.
     */
    public Worker(String department, String name, String dateOfBirth, String socialInsuranceNumber,
                 int weeklyWorkingHours, BigDecimal hourlyRates, boolean isShiftWorker, List<String> holidayPermits) {
        super(department, name, dateOfBirth, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRates = hourlyRates;
        this.isShiftWorker = isShiftWorker;
        this.holidayPermits = holidayPermits;
    }

    // Getters and Setters
    public int getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(int weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public BigDecimal getHourlyRates() {
        return hourlyRates;
    }

    public void setHourlyRates(BigDecimal hourlyRates) {
        this.hourlyRates = hourlyRates;
    }

    public boolean isShiftWorker() {
        return isShiftWorker;
    }

    public void setShiftWorker(boolean shiftWorker) {
        isShiftWorker = shiftWorker;
    }

    public List<String> getHolidayPermits() {
        return holidayPermits;
    }

    public void setHolidayPermits(List<String> holidayPermits) {
        this.holidayPermits = holidayPermits;
    }

    /**
     * Method to calculate the salary of the worker.
     * @return The calculated salary.
     */
    @Override
    public BigDecimal calculateSalary() {
        BigDecimal salary = hourlyRates.multiply(BigDecimal.valueOf(weeklyWorkingHours));
        if (isShiftWorker) {
            for (String permit : holidayPermits) {
                // Assuming holiday premium is a fixed amount for simplicity
                salary = salary.add(BigDecimal.valueOf(100.00));
            }
        }
        return salary.setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a sales person with additional properties.
 */
class SalesPerson extends Employee {
    private BigDecimal fixedSalary;
    private BigDecimal amountOfSales;
    private BigDecimal commissionPercentage;

    /**
     * Constructor for SalesPerson.
     * @param department The department the sales person works in.
     * @param name The name of the sales person.
     * @param dateOfBirth The date of birth of the sales person.
     * @param socialInsuranceNumber The social insurance number of the sales person.
     * @param fixedSalary The fixed salary of the sales person.
     * @param amountOfSales The amount of sales made by the sales person.
     * @param commissionPercentage The commission percentage of the sales person.
     */
    public SalesPerson(String department, String name, String dateOfBirth, String socialInsuranceNumber,
                       BigDecimal fixedSalary, BigDecimal amountOfSales, BigDecimal commissionPercentage) {
        super(department, name, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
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

    /**
     * Method to calculate the salary of the sales person.
     * @return The calculated salary.
     */
    @Override
    public BigDecimal calculateSalary() {
        return fixedSalary.add(amountOfSales.multiply(commissionPercentage).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP));
    }
}

/**
 * Represents a manager with additional properties.
 */
class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

    /**
     * Constructor for Manager.
     * @param department The department the manager works in.
     * @param name The name of the manager.
     * @param dateOfBirth The date of birth of the manager.
     * @param socialInsuranceNumber The social insurance number of the manager.
     * @param position The position of the manager.
     */
public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String department, String name, String dateOfBirth, String socialInsuranceNumber, String position) {
        super(department, name, dateOfBirth, socialInsuranceNumber);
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

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    /**
     * Method to calculate the salary of the manager.
     * @return The calculated salary.
     */
    @Override
    public BigDecimal calculateSalary() {
        return BigDecimal.valueOf(0.00); // Managers have a fixed salary which is set elsewhere
    }
}

/**
 * Represents a department with a manager.
 */
class Department {
    private String name;
    private Manager manager;

    /**
     * Constructor for Department.
     * @param name The name of the department.
     * @param manager The manager of the department.
     */
public Department() {
    }
    public Department(String name, Manager manager) {
        this.name = name;
        this.manager = manager;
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

    public void setManager(Manager manager) {
        this.manager = manager;
    }
}

/**
 * Represents the company with methods to manage and calculate various metrics.
 */
 class Company {
    private List<Employee> employees;
    private List<Department> departments;

    /**
     * Constructor for Company.
     */
    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    // Getters and Setters
    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    /**
     * Method to calculate the total salary of all employees in the company.
     * @return The total salary.
     */
    public BigDecimal calculateTotalSalary() {
        BigDecimal totalSalary = BigDecimal.valueOf(0.00);
        for (Employee employee : employees) {
            totalSalary = totalSalary.add(employee.calculateSalary());
        }
        return totalSalary.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Method to find the average working hours per week for all workers in the delivery department.
     * @return The average working hours.
     */
    public BigDecimal calculateAverageWorkingHoursForDelivery() {
        BigDecimal totalHours = BigDecimal.valueOf(0.00);
        int count = 0;
        for (Department department : departments) {
            if ("Delivery".equals(department.getName())) {
                for (Employee employee : department.getManager().getSubordinates()) {
                    if (employee instanceof Worker) {
                        totalHours = totalHours.add(BigDecimal.valueOf(((Worker) employee).getWeeklyWorkingHours()));
                        count++;
                    }
                }
            }
        }
        if (count == 0) {
            return BigDecimal.valueOf(0.00);
        }
        return totalHours.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);
    }

    /**
     * Method to determine the total commission amount for all salespeople in the company.
     * @return The total commission.
     */
    public BigDecimal calculateTotalCommission() {
        BigDecimal totalCommission = BigDecimal.valueOf(0.00);
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                totalCommission = totalCommission.add(((SalesPerson) employee).getFixedSalary());
                totalCommission = totalCommission.add(((SalesPerson) employee).getAmountOfSales().multiply(((SalesPerson) employee).getCommissionPercentage()).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP));
            }
        }
        return totalCommission.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Method to calculate total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums.
     */
    public BigDecimal calculateTotalHolidayPremiums() {
        BigDecimal totalPremiums = BigDecimal.valueOf(0.00);
        for (Employee employee : employees) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                for (String permit : ((Worker) employee).getHolidayPermits()) {
                    if ("Delivery".equals(((Worker) employee).getDepartment())) {
                        totalPremiums = totalPremiums.add(BigDecimal.valueOf(100.00));
                    }
                }
            }
        }
        return totalPremiums.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Method to get the number of direct subordinate employees for each manager.
     * @return A list of manager and their subordinates count.
     */
    public List<String> getManagerSubordinatesCount() {
        List<String> result = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                result.add(((Manager) employee).getName() + ": " + ((Manager) employee).getSubordinates().size());
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:29:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
