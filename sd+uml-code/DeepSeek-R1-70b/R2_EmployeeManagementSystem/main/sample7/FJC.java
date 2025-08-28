import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

abstract class Employee {
    private Department department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
}

class Manager extends Employee {
    private double salary;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public List<Employee> getSubordinates() { return subordinates; }
    public void setSubordinates(List<Employee> subordinates) { this.subordinates = subordinates; }

    public void addSubordinate(Employee e) {
        this.subordinates.add(e);
        e.getDepartment().addEmployee(e);
    }

    public int getDirectSubordinateEmployeesCount() {
        return this.subordinates.size();
    }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    public double getTotalCommission() {
        return this.getAmountOfSales() * this.getCommissionPercentage();
    }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    public int getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(int weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }
    public double getHourlyRates() { return hourlyRates; }
    public void setHourlyRates(double hourlyRates) { this.hourlyRates = hourlyRates; }
}

class ShiftWorker extends Worker {
    private double holidayPremium;

    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }
}

class OffShiftWorker extends Worker {
}

class Department {
    private DepartmentType type;
    private List<Employee> employees = new ArrayList<>();
    private Manager manager;

    public Department(DepartmentType type, Manager manager) {
        this.type = type;
        this.manager = manager;
        this.manager.setDepartment(this);
    }

    public DepartmentType getType() { return type; }
    public void setType(DepartmentType type) { this.type = type; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }

    public void addEmployee(Employee e) {
        this.employees.add(e);
        e.setDepartment(this);
    }

    public double getAverageWorkerWorkingHours() {
        if (this.type != DepartmentType.DELIVERY) {
            return 0.0;
        }
        double totalHours = 0.0;
        int workerCount = 0;
        for (Employee e : employees) {
            if (e instanceof Worker) {
                Worker w = (Worker) e;
                totalHours += w.getWeeklyWorkingHour();
                workerCount++;
            }
        }
        if (workerCount == 0) {
            return 0.0;
        }
        double average = totalHours / workerCount;
        return Math.round(average * 100.0) / 100.0;
    }
}

class Company {
    private List<Department> departments = new ArrayList<>();

    public void addDepartment(Department dept) {
        this.departments.add(dept);
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0.0;
        for (Department dept : departments) {
            for (Employee e : dept.getEmployees()) {
                if (e instanceof Worker) {
                    Worker w = (Worker) e;
                    double salary = w.getWeeklyWorkingHour() * w.getHourlyRates();
                    if (w instanceof ShiftWorker) {
                        salary += ((ShiftWorker) w).getHolidayPremium();
                    }
                    totalSalary += salary;
                } else if (e instanceof SalesPeople) {
                    SalesPeople s = (SalesPeople) e;
                    totalSalary += s.getSalary() + (s.getAmountOfSales() * s.getCommissionPercentage());
                } else if (e instanceof Manager) {
                    Manager m = (Manager) e;
                    totalSalary += m.getSalary();
                }
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0.0;
        for (Department dept : departments) {
            for (Employee e : dept.getEmployees()) {
                if (e instanceof SalesPeople) {
                    SalesPeople s = (SalesPeople) e;
                    totalCommission += s.getAmountOfSales() * s.getCommissionPercentage();
                }
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0.0;
        boolean hasDeliveryShiftWorkers = false;
        for (Department dept : departments) {
            if (dept.getType() == DepartmentType.DELIVERY) {
                hasDeliveryShiftWorkers = true;
                for (Employee e : dept.getEmployees()) {
                    if (e instanceof ShiftWorker) {
                        totalPremiums += ((ShiftWorker) e).getHolidayPremium();
                    }
                }
            }
        }
        if (!hasDeliveryShiftWorkers) {
            return 0.0;
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:20:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
