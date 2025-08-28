import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing an Employee.
 */
class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private String department;

    // Getters and Setters
public Employee() {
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
}

/**
 * Represents a Worker, extending Employee.
 */
class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;

    // Getters and Setters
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

    public boolean isShiftWorker() {
        return isShiftWorker;
    }

    public void setShiftWorker(boolean shiftWorker) {
        isShiftWorker = shiftWorker;
    }

    /**
     * Calculate the worker's salary.
     * @return The total salary including holiday premiums for shift workers.
     */
    public double calculateSalary() {
        double baseSalary = weeklyWorkingHours * hourlyRate;
        if (isShiftWorker) {
            return Math.round((baseSalary + 100) * 100.0) / 100.0; // Assuming $100 premium
        }
        return Math.round(baseSalary * 100.0) / 100.0;
    }
}

/**
 * Represents a SalesPerson, extending Employee.
 */
class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and Setters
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

    /**
     * Calculate the salesperson's salary.
     * @return The total salary including commission.
     */
    public double calculateSalary() {
        double commission = amountOfSales * (commissionPercentage / 100);
        return Math.round((fixedSalary + commission) * 100.0) / 100.0;
    }
}

/**
 * Represents a Manager, extending Employee.
 */
class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

    public Manager() {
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

    /**
     * Add a subordinate to the manager.
     * @param employee The employee to add as a subordinate.
     */
    public void addSubordinate(Employee employee) {
        if (!subordinates.contains(employee)) {
            subordinates.add(employee);
        }
    }

    /**
     * Remove a subordinate from the manager.
     * @param employee The employee to remove as a subordinate.
     */
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    /**
     * Calculate the manager's salary.
     * @return The fixed salary of the manager.
     */
    public double calculateSalary() {
        return Math.round(100.0); // Assuming fixed salary logic
    }
}

/**
 * Represents a Department in the company.
 */
class Department {
    private String name;
    private Manager manager;

    // Getters and Setters
public Department() {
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
    }
}

/**
 * Main class to handle computational requirements.
 */
 class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return Total salary rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                totalSalary += ((Worker) employee).calculateSalary();
            } else if (employee instanceof SalesPerson) {
                totalSalary += ((SalesPerson) employee).calculateSalary();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).calculateSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Find the average working hours per week for all workers in the delivery department.
     * @return Average working hours rounded to two decimal places, or 0 if no workers exist.
     */
    public double findAverageWorkingHoursInDelivery() {
        double totalHours = 0.0;
        int workerCount = 0;
        for (Department department : departments) {
            if ("delivery".equalsIgnoreCase(department.getName())) {
                for (Employee employee : employees) {
                    if (employee instanceof Worker && "delivery".equalsIgnoreCase(employee.getDepartment())) {
                        totalHours += ((Worker) employee).getWeeklyWorkingHours();
                        workerCount++;
                    }
                }
            }
        }
        return workerCount > 0 ? Math.round((totalHours / workerCount) * 100.0) / 100.0 : 0.0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return Total commission rounded to two decimal places.
     */
    public double calculateTotalCommission() {
        double totalCommission = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                SalesPerson salesPerson = (SalesPerson) employee;
                totalCommission += salesPerson.getAmountOfSales() * (salesPerson.getCommissionPercentage() / 100);
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return Total holiday premiums rounded to two decimal places, or 0 if no shift workers exist.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                totalPremiums += 100; // Assuming $100 premium per shift worker
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A string representation of managers and their subordinate counts.
     */
    public String getSubordinateCounts() {
        StringBuilder result = new StringBuilder();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                result.append(manager.getName()).append(": ").append(manager.getSubordinates().size()).append("\n");
            }
        }
        return result.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:33:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
