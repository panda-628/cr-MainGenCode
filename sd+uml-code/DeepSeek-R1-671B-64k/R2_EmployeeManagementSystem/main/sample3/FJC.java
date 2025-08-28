import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 enum DepartmentType {
    PRODUCTION, CONTROL, DELIVERY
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
}

class Manager extends Employee {
    private double salary;
    private String position;
    private final List<Employee> subordinates = new ArrayList<>();
    private final List<Department> managedDepartments = new ArrayList<>();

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

    public void addSubordinate(Employee employee) {
        if (!subordinates.contains(employee)) {
            subordinates.add(employee);
        }
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    public List<Department> getManagedDepartments() {
        return managedDepartments;
    }

    public void addManagedDepartment(Department department) {
        if (!managedDepartments.contains(department)) {
            managedDepartments.add(department);
        }
    }

    public void removeManagedDepartment(Department department) {
        managedDepartments.remove(department);
    }

    /**
     * Retrieves the number of direct subordinate employees managed by this manager.
     * @return Number of direct subordinates
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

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
     * Calculates the total commission earned by this salesperson.
     * @return Total commission amount
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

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

class ShiftWorker extends Worker {
    private double holidayPremium;

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }
}

class OffShiftWorker extends Worker {
    // No additional fields beyond Worker
}

class Department {
    private DepartmentType type;
    private Manager manager;
    private final List<Employee> employees = new ArrayList<>();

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
        if (this.manager != null) {
            this.manager.removeManagedDepartment(this);
        }
        this.manager = manager;
        if (manager != null) {
            manager.addManagedDepartment(this);
            manager.setDepartment(this.type.name());
        }
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        if (employees.contains(employee)) return;
        if (employee instanceof ShiftWorker && type != DepartmentType.DELIVERY) {
            throw new IllegalArgumentException("Shift workers can only be assigned to Delivery department");
        }
        employees.add(employee);
        employee.setDepartment(type.name());
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setDepartment(null);
    }

    /**
     * Calculates the average weekly working hours for workers in this department.
     * @return Average working hours rounded to two decimal places. Returns 0 if no workers.
     */
    public double getAverageWorkerWorkingHours() {
        if (employees.isEmpty()) return 0.0;
        int totalHours = 0;
        int workerCount = 0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                totalHours += ((Worker) emp).getWeeklyWorkingHour();
                workerCount++;
            }
        }
        if (workerCount == 0) return 0.0;
        double avg = (double) totalHours / workerCount;
        return Math.round(avg * 100) / 100.0;
    }
}

class Company {
    private final List<Department> departments = new ArrayList<>();
    private final List<Employee> employees = new ArrayList<>();

    public List<Department> getDepartments() {
        return departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
        }
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    /**
     * Calculates the total salary expenditure for all employees in the company.
     * @return Total salary amount rounded to two decimal places
     */
    public double calculateTotalEmployeeSalary() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof Worker) {
                Worker worker = (Worker) emp;
                double salary = worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                if (worker instanceof ShiftWorker) {
                    salary += ((ShiftWorker) worker).getHolidayPremium();
                }
                total += salary;
            } else if (emp instanceof SalesPeople) {
                SalesPeople sp = (SalesPeople) emp;
                total += sp.getSalary() + (sp.getAmountOfSales() * sp.getCommissionPercentage());
            } else if (emp instanceof Manager) {
                total += ((Manager) emp).getSalary();
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Calculates the average weekly working hours for workers in the Delivery department.
     * @return Average hours rounded to two decimal places. Returns 0 if no workers.
     */
    public double calculateAverageWorkingHoursDelivery() {
        return departments.stream()
            .filter(d -> d.getType() == DepartmentType.DELIVERY)
            .findFirst()
            .map(Department::getAverageWorkerWorkingHours)
            .orElse(0.0);
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return Total commission rounded to two decimal places
     */
    public double calculateTotalSalesPeopleCommission() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPeople) {
                total += ((SalesPeople) emp).getAmountOfSales() * ((SalesPeople) emp).getCommissionPercentage();
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Calculates total holiday premiums paid to shift workers in the Delivery department.
     * @return Total premiums rounded to two decimal places. Returns 0 if none.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp instanceof ShiftWorker && emp.getDepartment().equals(DepartmentType.DELIVERY.name())) {
                total += ((ShiftWorker) emp).getHolidayPremium();
            }
        }
        return Math.round(total * 100) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:42:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
