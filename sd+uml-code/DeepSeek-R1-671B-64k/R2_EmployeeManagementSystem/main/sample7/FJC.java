import java.util.Date;
import java.util.List;
import java.util.ArrayList;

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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (!department.equals(DepartmentType.PRODUCTION.name()) &&
            !department.equals(DepartmentType.CONTROL.name()) &&
            !department.equals(DepartmentType.DELIVERY.name())) {
            throw new IllegalArgumentException("Invalid department: " + department);
        }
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

    public abstract double getSalary();
}

class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    @Override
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

    public void addSubordinate(Employee employee) {
        if (!subordinates.contains(employee)) {
            subordinates.add(employee);
        }
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    @Override
    public double getSalary() {
        return salary + (amountOfSales * commissionPercentage);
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
     * Calculates the total commission earned by this salesperson.
     * @return The total commission (amountOfSales * commissionPercentage).
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHours;
    private double hourlyRate;

    public int getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(int weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double getSalary() {
        return weeklyWorkingHours * hourlyRate;
    }
}

class ShiftWorker extends Worker {
    private double holidayPremium;

    @Override
    public double getSalary() {
        return super.getSalary() + holidayPremium;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

class OffShiftWorker extends Worker {
    // Inherits all fields and methods from Worker
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private List<Employee> employees = new ArrayList<>();

    public Department(DepartmentType type, Manager manager) {
        this.type = type;
        setManager(manager);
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
        if (manager == null) {
            throw new IllegalArgumentException("Manager cannot be null");
        }
        if (this.manager != null) {
            employees.remove(this.manager);
        }
        this.manager = manager;
        if (!employees.contains(manager)) {
            employees.add(manager);
        }
        manager.setDepartment(type.name());
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void addEmployee(Employee employee) {
        if (employee == null) return;
        if (employee instanceof ShiftWorker && type != DepartmentType.DELIVERY) {
            throw new IllegalArgumentException("Shift workers can only be added to the delivery department");
        }
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(type.name());
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (employee == manager) {
            throw new IllegalStateException("Cannot remove the manager from the department");
        }
    }

    /**
     * Calculates the average weekly working hours of all workers in this department.
     * @return The average working hours per week, rounded to two decimal places. Returns 0 if there are no workers.
     */
    public double getAverageWorkerWorkingHours() {
        int totalHours = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHours();
                count++;
            }
        }
        if (count == 0) return 0.0;
        double average = (double) totalHours / count;
        return Math.round(average * 100.0) / 100.0;
    }
}

class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double total = 0.0;
        for (Employee employee : employees) {
            total += employee.getSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds the average weekly working hours for all workers in the delivery department.
     * @return The average hours, rounded to two decimal places. Returns 0 if no workers in delivery.
     */
    public double calculateAverageDeliveryWorkerHours() {
        int totalHours = 0;
        int count = 0;
        for (Department department : departments) {
            if (department.getType() == DepartmentType.DELIVERY) {
                for (Employee employee : department.getEmployees()) {
                    if (employee instanceof Worker) {
                        totalHours += ((Worker) employee).getWeeklyWorkingHours();
                        count++;
                    }
                }
            }
        }
        if (count == 0) return 0.0;
        double average = (double) totalHours / count;
        return Math.round(average * 100.0) / 100.0;
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The sum of all commissions, rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double total = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                total += ((SalesPeople) employee).getTotalCommission();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the delivery department.
     * @return The total premiums, rounded to two decimal places. Returns 0 if no shift workers.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = 0.0;
        for (Department department : departments) {
            if (department.getType() == DepartmentType.DELIVERY) {
                for (Employee employee : department.getEmployees()) {
                    if (employee instanceof ShiftWorker) {
                        total += ((ShiftWorker) employee).getHolidayPremium();
                    }
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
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

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:43:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
