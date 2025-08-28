import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Enum for department types
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

// Abstract Employee class
abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;
    private Manager manager;

    public Employee() {}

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

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }
}

// Manager class extending Employee
class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates;

    public Manager() {
        this.subordinates = new ArrayList<>();
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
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

    /**
     * Returns the number of direct subordinate employees for this manager.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return this.subordinates.size();
    }

    public void addSubordinate(Employee emp) {
        this.subordinates.add(emp);
        emp.setManager(this);
    }
}

// SalesPeople class extending Employee
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPeople() {}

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

    /**
     * Calculates the total commission for this sales person.
     * @return The total commission amount.
     */
    public double getSalesCommission() {
        return this.amountOfSales * this.commissionPercentage;
    }
}

// Worker class extending Employee
abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    public Worker() {}

    public int getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    public void setWeeklyWorkingHour(int weeklyWorkingHour) {
        this.weeklyWorkingHour = weeklyWorkingHour;
    }

    public double getHourlyRates() {
        return hourlyRates;
    }

    public void setHourlyRates(double hourlyRates) {
        this.hourlyRates = hourlyRates;
    }
}

// ShiftWorker class extending Worker
class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker() {}

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    public double calculateSalary() {
        return super.getWeeklyWorkingHour() * super.getHourlyRates() + this.holidayPremium;
    }
}

// OffShiftWorker class extending Worker
class OffShiftWorker extends Worker {
    public OffShiftWorker() {}
}

// Department class
class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees;

    public Department() {
        this.employees = new ArrayList<>();
    }

    public DepartmentType getType() {
        return type;
    }

    public void setType(DepartmentType type) {
        this.type = type;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void addEmployee(Employee emp) {
        this.employees.add(emp);
        emp.setDepartment(this.type.name());
    }

    /**
     * Calculates the average working hours per week for all workers in this department.
     * @return The average number of working hours, retaining two decimal places.
     */
    public double getAverageWorkerWorkingHours() {
        List<Worker> workers = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                workers.add((Worker) emp);
            }
        }
        if (workers.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Worker worker : workers) {
            total += worker.getWeeklyWorkingHour();
        }
        double average = total / workers.size();
        return Math.round(average * 100.0) / 100.0;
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
     * Calculates the total salary of all employees in the company.
     * The total salary is the sum of workers', sales people's, and managers' salaries.
     * Workers' salary includes weekly working hours multiplied by hourly rates plus any holiday premiums for shift workers.
     * Sales people's salary includes fixed salary plus commission from sales.
     * Managers' salary is their fixed salary.
     * The result is rounded to two decimal places.
     * @return The total salary of all employees.
     */
    public double calculateTotalEmployeeSalary() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                Worker worker = (Worker) emp;
                if (emp instanceof ShiftWorker) {
                    ShiftWorker shiftWorker = (ShiftWorker) emp;
                    total += (worker.getWeeklyWorkingHour() * worker.getHourlyRates()) + shiftWorker.getHolidayPremium();
                } else {
                    total += worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                }
            } else if (emp instanceof SalesPeople) {
                SalesPeople sales = (SalesPeople) emp;
                total += sales.getSalary() + (sales.getAmountOfSales() * sales.getCommissionPercentage());
            } else if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                total += manager.getSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculates the total commission amount for all sales people in the company.
     * The commission is calculated as amount of sales multiplied by commission percentage for each sales person.
     * The result is rounded to two decimal places.
     * @return The total commission amount.
     */
    public double calculateTotalSalesPeopleCommission() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPeople) {
                SalesPeople sales = (SalesPeople) emp;
                total += sales.getAmountOfSales() * sales.getCommissionPercentage();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the delivery department.
     * The result is rounded to two decimal places.
     * @return The total holiday premiums, or 0 if there are no shift workers in the delivery department.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof ShiftWorker) {
                ShiftWorker shift = (ShiftWorker) emp;
                if (emp.getDepartment() != null && emp.getDepartment().equals("DELIVERY")) {
                    total += shift.getHolidayPremium();
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Retrieves the average working hours per week for all workers in the delivery department.
     * @return The average number of working hours, retaining two decimal places. Returns 0.0 if there are no workers.
     */
    public double getAverageWorkerWorkingHoursInDeliveryDepartment() {
        Department deliveryDept = null;
        for (Department dept : departments) {
            if (dept.getType() == DepartmentType.DELIVERY) {
                deliveryDept = dept;
                break;
            }
        }
        if (deliveryDept == null) {
            return 0.0;
        }
        return deliveryDept.getAverageWorkerWorkingHours();
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:11:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
