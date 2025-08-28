import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class Employee {
    private String name;
    private Date dateOfBirth;
    private String sin;
    private Department department;

public Employee() {
    }
    public Employee(String name, Date dateOfBirth, String sin) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.sin = sin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getSin() {
        return sin;
    }

    public void setSin(String sin) {
        this.sin = sin;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Manager getManager() {
        if (department != null) {
            return department.getManager();
        }
        return null;
    }
}

class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShift;
    private double holidayPremium;

public Worker() {
    }
    public Worker(String name, Date dateOfBirth, String sin, double weeklyWorkingHours, double hourlyRate, boolean isShift, double holidayPremium) {
        super(name, dateOfBirth, sin);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShift = isShift;
        this.holidayPremium = holidayPremium;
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

    public boolean isShift() {
        return isShift;
    }

    public void setShift(boolean shift) {
        isShift = shift;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    public double getSalary() {
        double salary = weeklyWorkingHours * hourlyRate;
        if (isShift) {
            salary += holidayPremium;
        }
        return salary;
    }
}

class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, Date dateOfBirth, String sin, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, sin);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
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

    public double getSalary() {
        return fixedSalary + (amountOfSales * commissionPercentage / 100.0);
    }
}

class Manager extends Employee {
    private double fixedSalary;
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, Date dateOfBirth, String sin, double fixedSalary, String position) {
        super(name, dateOfBirth, sin);
        this.fixedSalary = fixedSalary;
        this.position = position;
        this.subordinates = new ArrayList<>();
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

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    public void addSubordinate(Employee emp) {
        this.subordinates.add(emp);
        if (this.getDepartment() != null) {
            emp.setDepartment(this.getDepartment());
        }
    }

    public double getSalary() {
        return fixedSalary;
    }
}

class Department {
    private String name;
    private Manager manager;

public Department() {
    }
    public Department(String name) {
        this.name = name;
    }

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
        if (manager != null) {
            manager.setDepartment(this);
        }
    }
}

class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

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

    public void addEmployee(Employee emp) {
        this.employees.add(emp);
    }

    public void addDepartment(Department dept) {
        this.departments.add(dept);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                Worker w = (Worker) emp;
                double salary = w.getWeeklyWorkingHours() * w.getHourlyRate();
                if (w.isShift()) {
                    salary += w.getHolidayPremium();
                }
                total += salary;
            } else if (emp instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) emp;
                total += sp.getFixedSalary() + (sp.getAmountOfSales() * sp.getCommissionPercentage() / 100.0);
            } else if (emp instanceof Manager) {
                Manager m = (Manager) emp;
                total += m.getFixedSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return The average, rounded to two decimal places. Returns 0.0 if no workers.
     */
    public double averageWorkingHoursDelivery() {
        double totalHours = 0.0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                Worker w = (Worker) emp;
                Department dept = w.getDepartment();
                if (dept != null && dept.getName().equals("delivery")) {
                    totalHours += w.getWeeklyWorkingHours();
                    count++;
                }
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double average = totalHours / count;
        return Math.round(average * 100.0) / 100.0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return The total commission, rounded to two decimal places.
     */
    public double totalCommission() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) emp;
                total += sp.getAmountOfSales() * sp.getCommissionPercentage() / 100.0;
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the delivery department.
     * @return The total premium, rounded to two decimal places. Returns 0.0 if none.
     */
    public double totalHolidayPremiums() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                Worker w = (Worker) emp;
                if (w.isShift() && w.getDepartment() != null && w.getDepartment().getName().equals("delivery")) {
                    total += w.getHolidayPremium();
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A map where the key is the Manager and the value is the count of subordinates.
     */
    public Map<Manager, Integer> getSubordinateCountForManagers() {
        Map<Manager, Integer> counts = new HashMap<>();
        for (Employee emp : employees) {
            if (emp instanceof Manager) {
                Manager m = (Manager) emp;
                counts.put(m, m.getSubordinates().size());
            }
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:00:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample9\src\FJC.java:7: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
