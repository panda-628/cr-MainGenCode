import java.time.LocalDate;
import java.util.*;

 enum Department {
    PRODUCTION, CONTROL, DELIVERY
}

public abstract class Employee {
    private String name;
    private LocalDate dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;
    private Manager manager;

public Employee() {
    }
    public Employee(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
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

    public Manager getManager() {
        return manager;
    }

    protected void setManager(Manager manager) {
        this.manager = manager;
    }

    public abstract double computeSalary();
}

public abstract class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;

    public Worker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                  double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
    }

    // Getters and setters
public Worker() {
    }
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
}

 class ShiftWorker extends Worker {
    private double holidayPremiums;

    public ShiftWorker(String name, LocalDate dateOfBirth, String socialInsuranceNumber,
                      double weeklyWorkingHours, double hourlyRate, double holidayPremiums) {
        super(name, dateOfBirth, socialInsuranceNumber, Department.DELIVERY, weeklyWorkingHours, hourlyRate);
        this.holidayPremiums = holidayPremiums;
    }

    // Getters and setters
public ShiftWorker() {
    }
    public double getHolidayPremiums() {
        return holidayPremiums;
    }

    public void setHolidayPremiums(double holidayPremiums) {
        this.holidayPremiums = holidayPremiums;
    }

    @Override
    public double computeSalary() {
        return getWeeklyWorkingHours() * getHourlyRate() + holidayPremiums;
    }
}

 class NonShiftWorker extends Worker {
    public NonShiftWorker(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                          double weeklyWorkingHours, double hourlyRate) {
        super(name, dateOfBirth, socialInsuranceNumber, department, weeklyWorkingHours, hourlyRate);
    }

    @Override
public NonShiftWorker() {
    }
    public double computeSalary() {
        return getWeeklyWorkingHours() * getHourlyRate();
    }
}

 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                       double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and setters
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

    @Override
    public double computeSalary() {
        return fixedSalary + amountOfSales * commissionPercentage;
    }
}

 class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private final List<Employee> subordinates = new ArrayList<>();

    public Manager(String name, LocalDate dateOfBirth, String socialInsuranceNumber, Department department,
                   double fixedSalary, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department);
        this.fixedSalary = fixedSalary;
        this.position = position;
    }

    // Getters and setters
public Manager() {
    }
    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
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

    // Bidirectional relationship management
    public void addSubordinate(Employee employee) {
        if (!subordinates.contains(employee)) {
            if (employee.getManager() != null) {
                employee.getManager().removeSubordinate(employee);
            }
            subordinates.add(employee);
            employee.setManager(this);
        }
    }

    public void removeSubordinate(Employee employee) {
        if (subordinates.remove(employee)) {
            if (employee.getManager() == this) {
                employee.setManager(null);
            }
        }
    }

    public int getNumberOfSubordinates() {
        return subordinates.size();
    }

    @Override
    public double computeSalary() {
        return fixedSalary;
    }
}

 class Company {
    private final List<Employee> employees;

public Company() {
    }
    public Company(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Calculate the total salary of all employees in the company.
     * Total salary = sum of:
     *   - For workers: weeklyWorkingHours * hourlyRate + holiday premiums (if shift worker)
     *   - For sales people: fixedSalary + amountOfSales * commissionPercentage
     *   - For managers: fixedSalary
     * @return total salary of all employees, rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee e : employees) {
            total += e.computeSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find the average working hours per week for all workers in the delivery department.
     * Only workers in the delivery department are considered.
     * @return average working hours per week, rounded to two decimal places. 
     *         Returns 0 if there are no workers in the delivery department.
     */
    public double calculateAverageWorkingHoursInDelivery() {
        double totalHours = 0.0;
        int count = 0;
        for (Employee e : employees) {
            if (e.getDepartment() == Department.DELIVERY && e instanceof Worker) {
                totalHours += ((Worker) e).getWeeklyWorkingHours();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double avg = totalHours / count;
        return Math.round(avg * 100.0) / 100.0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * Commission amount = amountOfSales * commissionPercentage for each salesperson.
     * @return total commission amount, rounded to two decimal places.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0.0;
        for (Employee e : employees) {
            if (e instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) e;
                totalCommission += sp.getAmountOfSales() * sp.getCommissionPercentage();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * Since shift workers can only work in the delivery department, we consider only shift workers in the delivery department.
     * @return total holiday premiums, rounded to two decimal places. 
     *         Returns 0 if there are no shift workers in the delivery department.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0.0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker && e.getDepartment() == Department.DELIVERY) {
                totalPremiums += ((ShiftWorker) e).getHolidayPremiums();
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return a map where the key is a manager and the value is the number of direct subordinates of that manager.
     */
    public Map<Manager, Integer> getNumberOfSubordinatesPerManager() {
        Map<Manager, Integer> result = new HashMap<>();
        for (Employee e : employees) {
            if (e instanceof Manager) {
                Manager m = (Manager) e;
                result.put(m, m.getNumberOfSubordinates());
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:26:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample2\src\FJC.java:8: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample2\src\FJC.java:66: 错误: 类 Worker 是公共的, 应在名为 Worker.java 的文件中声明
public abstract class Worker extends Employee {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
public Worker() {
}
