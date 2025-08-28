package com.company.employees;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents an employee in the company.
 */
abstract class Employee {
    private String name;
    private String department;
    private String dateOfBirth;
    private String socialInsuranceNumber;

public Employee() {
    }
    public Employee(String name, String department, String dateOfBirth, String socialInsuranceNumber) {
        this.name = name;
        this.department = department;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }

    public abstract BigDecimal getSalary();
}

/**
 * Represents a worker who may be shift or non-shift.
 */
abstract class Worker extends Employee {
    protected double weeklyWorkingHours;
    protected double hourlyRate;

    public Worker(String name, String department, String dateOfBirth, String socialInsuranceNumber, 
                  double weeklyWorkingHours, double hourlyRate) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
    }

    // Getters and Setters
public Worker() {
    }
    public double getWeeklyWorkingHours() { return weeklyWorkingHours; }
    public void setWeeklyWorkingHours(double weeklyWorkingHours) { this.weeklyWorkingHours = weeklyWorkingHours; }

    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
}

/**
 * Represents a shift worker who may receive holiday premiums.
 */
class ShiftWorker extends Worker {
    private double holidayPremium;

    public ShiftWorker(String name, String department, String dateOfBirth, String socialInsuranceNumber, 
                       double weeklyWorkingHours, double hourlyRate, double holidayPremium) {
        super(name, department, dateOfBirth, socialInsuranceNumber, weeklyWorkingHours, hourlyRate);
        this.holidayPremium = holidayPremium;
    }

    // Getters and Setters
public ShiftWorker() {
    }
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }

    @Override
    public BigDecimal getSalary() {
        return BigDecimal.valueOf(weeklyWorkingHours * hourlyRate + holidayPremium).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a non-shift worker.
 */
class NonShiftWorker extends Worker {

    public NonShiftWorker(String name, String department, String dateOfBirth, String socialInsuranceNumber, 
                          double weeklyWorkingHours, double hourlyRate) {
        super(name, department, dateOfBirth, socialInsuranceNumber, weeklyWorkingHours, hourlyRate);
    }

    @Override
public NonShiftWorker() {
    }
    public BigDecimal getSalary() {
        return BigDecimal.valueOf(weeklyWorkingHours * hourlyRate).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a sales person.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPerson(String name, String department, String dateOfBirth, String socialInsuranceNumber, 
                       double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
public SalesPerson() {
    }
    public double getFixedSalary() { return fixedSalary; }
    public void setFixedSalary(double fixedSalary) { this.fixedSalary = fixedSalary; }

    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }

    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }

    @Override
    public BigDecimal getSalary() {
        BigDecimal commission = BigDecimal.valueOf(amountOfSales * commissionPercentage);
        return BigDecimal.valueOf(fixedSalary).add(commission).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a manager who has subordinates.
 */
class Manager extends Employee {
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String department, String dateOfBirth, String socialInsuranceNumber, double salary) {
        super(name, department, dateOfBirth, socialInsuranceNumber);
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
    public List<Employee> getSubordinates() { return subordinates; }
    public void setSubordinates(List<Employee> subordinates) { this.subordinates = subordinates; }

    public void addSubordinate(Employee employee) {
        this.subordinates.add(employee);
    }

    public void removeSubordinate(Employee employee) {
        this.subordinates.remove(employee);
    }

    @Override
    public BigDecimal getSalary() {
        return BigDecimal.valueOf(0).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents the company that manages employees and provides required calculations.
 */
class Company {
    private List<Employee> employees;
    private List<Worker> deliveryWorkers;
    private List<SalesPerson> salesPeople;

    public Company() {
        this.employees = new ArrayList<>();
        this.deliveryWorkers = new ArrayList<>();
        this.salesPeople = new ArrayList<>();
    }

    // Getters and Setters
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public List<Worker> getDeliveryWorkers() { return deliveryWorkers; }
    public void setDeliveryWorkers(List<Worker> deliveryWorkers) { this.deliveryWorkers = deliveryWorkers; }

    public List<SalesPerson> getSalesPeople() { return salesPeople; }
    public void setSalesPeople(List<SalesPerson> salesPeople) { this.salesPeople = salesPeople; }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
        if (employee instanceof SalesPerson) {
            this.salesPeople.add((SalesPerson) employee);
        }
        if (employee instanceof Worker && ((Worker) employee).getDepartment().equals("delivery")) {
            this.deliveryWorkers.add((Worker) employee);
        }
    }

    public void removeEmployee(Employee employee) {
        this.employees.remove(employee);
        if (employee instanceof SalesPerson) {
            this.salesPeople.remove((SalesPerson) employee);
        }
        if (employee instanceof Worker && ((Worker) employee).getDepartment().equals("delivery")) {
            this.deliveryWorkers.remove((Worker) employee);
        }
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary of all employees, rounded to two decimal places.
     */
    public BigDecimal calculateTotalSalary() {
        BigDecimal total = BigDecimal.ZERO;
        for (Employee employee : employees) {
            total = total.add(employee.getSalary());
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     * @return The average working hours, rounded to two decimal places.
     */
    public BigDecimal averageWorkingHoursDelivery() {
        if (deliveryWorkers.isEmpty()) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        double totalHours = deliveryWorkers.stream()
                .mapToDouble(Worker::getWeeklyWorkingHours)
                .sum();
        return BigDecimal.valueOf(totalHours / deliveryWorkers.size())
                .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return The total commission amount, rounded to two decimal places.
     */
    public BigDecimal totalCommission() {
        BigDecimal totalCommission = BigDecimal.ZERO;
        for (SalesPerson salesPerson : salesPeople) {
            BigDecimal commission = BigDecimal.valueOf(salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage());
            totalCommission = totalCommission.add(commission);
        }
        return totalCommission.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums, rounded to two decimal places.
     */
    public BigDecimal totalHolidayPremiums() {
        BigDecimal totalPremiums = BigDecimal.ZERO;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                ShiftWorker shiftWorker = (ShiftWorker) employee;
                totalPremiums = totalPremiums.add(BigDecimal.valueOf(shiftWorker.getHolidayPremium()));
            }
        }
        return totalPremiums.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A map containing each manager and their number of subordinates.
     */
    public BigDecimal getNumberOfSubordinates(Manager manager) {
        return BigDecimal.valueOf(manager.getSubordinates().size());
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:08:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
