package employeeManagementSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
from com.example plantuml; // Assuming plantuml is a library used for modeling

// Base class for all Employees
abstract class Employee {
    // Common fields
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    // Common methods
    public abstract void addEmployee(Employee employee);
    public abstract void removeEmployee(Employee employee);
    public abstract void updateEmployee(Employee employee);

    // Getters and setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
}

// Managers extend Employee and have a list of subordinates
class Manager extends Employee {
    private List<Employee> subordinates;

    public Manager(String name, String department, double salary, String position) {
        super(name, department, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and setters
    public int getSubordinateCount() { return subordinates.size(); }
    public void addSubordinate(Employee subordinate) { subordinates.add(subordinate); }
    public void removeSubordinate(Employee subordinate) { subordinates.remove(subordinate); }
    public void setSubordinateCount(int count) { subordinates.clear(); subordinates.add(count); }

    // Method to get the count of direct subordinates
    public int getDirectSubordinateCount() {
        return subordinates.size();
    }
}

// Sales People extend Employee and have specific attributes
class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPeople(String name, String department, double salary, double amountOfSales, double commissionPercentage) {
        super(name, department, birthDate, socialInsuranceNumber);
        this.salary = salary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and setters
    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }
    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}

// Abstract base class for Workers with common attributes
abstract class Worker extends Employee {
    private double weeklyWorkingHour;
    private double hourlyRates;

    public abstract double getHourlyRate();

    // Getters and setters
    public double getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public void setWeeklyWorkingHour(double weeklyWorkingHour) { this.weeklyWorkingHour = weeklyWorkingHour; }
    public double getHourlyRate() { return hourlyRates; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRates = hourlyRate; }
}

// Shift Workers inherit from Worker and add holiday premium attributes
class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String name, String department, double weeklyWorkingHour, double hourlyRates, double holidayPremium) {
        super(name, department, birthDate, socialInsuranceNumber);
        this.weeklyWorkingHour = weeklyWorkingHour;
        this.hourlyRates = hourlyRates;
        this.holidayPremium = holidayPremium;
    }

    // Getters and setters
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }
}

// Department class represents a department in the company
class Department implements java.util.Serializable {
    private String type;
    private Manager manager;
    private List<Employee> employees;

    public Department(String type, Manager manager, List<Employee> employees) {
        this.type = type;
        this.manager = manager;
        this.employees = employees;
    }

    // Getters and setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Manager getManager() { return manager; }
    public void setManager(Manager manager) { this.manager = manager; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    // Method to get the average working hours for workers in the department
    public double getAverageWorkerWorkingHours() {
        double sum = 0.0;
        int count = 0;
        for (Employee e : getEmployees()) {
            if (e instanceof Worker) {
                sum += ((Worker) e).getWeeklyWorkingHour();
                count++;
            }
        }
        return (count == 0) ? 0.0 : sum / count;
    }
}

// Company class manages employees and departments
class Company implements java.util.Serializable {
    private List<Employee> employees;
    private List<Department> departments;

    public Company(List<Employee> employees, List<Department> departments) {
        this.employees = employees;
        this.departments = departments;
    }

    // Getters and setters
    public int getEmployeeCount() { return employees.size(); }
    public void setEmployeeCount(int count) { employees.clear(); employees.add(count); }
    public int getDepartmentCount() { return departments.size(); }
    public void setDepartmentCount(int count) { departments.clear(); departments.add(count); }

    // Method to calculate total employee salary
    public double calculateTotalEmployeeSalary() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof Manager) {
                total += ((Manager) e).getSalary();
            } else if (e instanceof SalesPeople) {
                total += ((SalesPeople) e).getSalary() + ((SalesPeople) e.getAmountOfSales() * ((SalesPeople) e.getCommissionPercentage()));
            } else if (e instanceof Worker) {
                Worker w = (Worker) e;
                if (w instanceof ShiftWorker) {
                    total += w.getHourlyRate() * w.getWeeklyWorkingHour() + w.getHolidayPremium();
                } else {
                    total += w.getHourlyRate() * w.getWeeklyWorkingHour();
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    // Method to calculate total commission for salespeople
    public double calculateTotalSalesPeopleCommission() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof SalesPeople) {
                total += ((SalesPeople) e).getSalary() + ((SalesPeople) e.getAmountOfSales() * ((SalesPeople) e.getCommissionPercentage()));
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    // Method to calculate total holiday premium for shift workers in delivery departments
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = 0.0;
        for (Department d : departments) {
            if (d.getType() == DepartmentType.DELIVERY) {
                for (Employee e : d.getEmployees()) {
                    if (e instanceof ShiftWorker) {
                        total += ((ShiftWorker) e).getHolidayPremium();
                    }
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    // Method to calculate average working hours for workers in delivery departments
    public double calculateAverageWorkerWorkingHoursInDeliveryDepartment() {
        double sum = 0.0;
        int count = 0;
        for (Department d : departments) {
            if (d.getType() == DepartmentType.DELIVERY) {
                for (Employee e : d.getEmployees()) {
                    if (e instanceof Worker) {
                        sum += ((Worker) e).getWeeklyWorkingHour();
                        count++;
                    }
                }
            }
        }
        return (count == 0) ? 0.0 : sum / count;
    }
}

// Example Javadoc comment for a method
/**
 * Calculates the total salary of all employees in the company, considering their roles.
 * Managers are treated as Employees, but their salary is added directly.
 * Salespeople include their base salary and commission.
 * Shift workers include their base salary plus holiday premium.
 * The result is rounded to two decimal places.
 */
 class Company {
    /**
     * Calculates the total salary of all employees in the company.
     * 
     * @param employees the list of employees
     * @param departments the list of departments
     * @return the total salary as a double, rounded to two decimal places
     */
    public double calculateTotalEmployeeSalary() {
        // Method implementation here
    }
}

// Example Javadoc comment for a method
/**
 * Calculates the total commission for all salespeople in the company.
 * The commission is the sum of each salesperson's salary plus their sales multiplied by their commission percentage.
 * The result is rounded to two decimal places.
 */
 class Company {
    /**
     * Calculates the total commission for all salespeople in the company.
     * 
     * @param employees the list of employees
     * @return the total commission as a double, rounded to two decimal places
     */
    public double calculateTotalSalesPeopleCommission() {
        // Method implementation here
    }
}

// Example Javadoc comment for a method
/**
 * Calculates the total holiday premium for all shift workers in the delivery department.
 * Only shift workers in delivery departments are considered.
 * The result is rounded to two decimal places.
 */
 class Company {
    /**
     * Calculates the total holiday premium for all shift workers in the delivery department.
     * 
     * @param departments the list of departments
     * @return the total holiday premium as a double, rounded to two decimal places
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        // Method implementation here
    }
}

// Example Javadoc comment for a method
/**
 * Calculates the average working hours per week for all workers in the delivery department.
 * Only workers in delivery departments are considered.
 * If there are no workers in delivery departments, returns 0.0.
 * The result is rounded to two decimal places.
 */
 class Company {
    /**
     * Calculates the average working hours per week for all workers in the delivery department.
     * 
     * @param departments the list of departments
     * @return the average working hours as a double, rounded to two decimal places
     */
    public double calculateAverageWorkerWorkingHoursInDeliveryDepartment() {
        // Method implementation here
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample5\src\FJC.java:6: 错误: 需要 class、interface、enum 或 record
from com.example plantuml; // Assuming plantuml is a library used for modeling
^
1 个错误
=== END COMPILE LOG ===*/
