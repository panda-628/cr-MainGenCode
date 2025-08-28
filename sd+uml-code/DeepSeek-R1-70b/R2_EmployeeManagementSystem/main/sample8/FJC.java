// Define the DepartmentType enumeration
enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

// Abstract Employee class
abstract class Employee {
    private Department department;
    private String name;
    private java.util.Date birthDate;
    private String socialInsuranceNumber;

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public java.util.Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(java.util.Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }
}

// Manager class extending Employee
class Manager extends Employee {
    private double salary;
    private String position;
    private java.util.List<Employee> subordinates;

    public Manager() {
        this.subordinates = new java.util.ArrayList<>();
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

    public java.util.List<Employee> getSubordinates() {
        return subordinates;
    }

    /**
     * Adds an employee as a subordinate to this manager.
     * @param employee The employee to add as subordinate.
     */
    public void addSubordinate(Employee employee) {
        this.subordinates.add(employee);
    }

    /**
     * Removes an employee from the list of subordinates.
     * @param employee The employee to remove.
     */
    public void removeSubordinate(Employee employee) {
        this.subordinates.remove(employee);
    }

    /**
     * Gets the number of direct subordinate employees.
     * @return The count of direct subordinates.
     */
    public int getDirectSubordinateEmployeesCount() {
        return this.subordinates.size();
    }
}

// SalesPeople class extending Employee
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
     * Calculates the total commission for this sales person.
     * @return The total commission amount.
     */
    public double getTotalCommission() {
        return this.amountOfSales * this.commissionPercentage;
    }
}

// Abstract Worker class extending Employee
abstract class Worker extends Employee {
    protected int weeklyWorkingHour;
    protected double hourlyRates;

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

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    /**
     * Gets the holiday premium for this shift worker.
     * @return The holiday premium amount.
     */
    public double getHolidayPremium() {
        return this.holidayPremium;
    }
}

// OffShiftWorker class extending Worker
class OffShiftWorker extends Worker {
    // No additional fields or methods needed
}

// Department class
class Department {
    private DepartmentType type;
    private Manager manager;
    private java.util.List<Employee> employees;

    public Department(DepartmentType type) {
        this.type = type;
        this.employees = new java.util.ArrayList<>();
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

    public java.util.List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Adds an employee to this department and updates the employee's department.
     * If the department has a manager, the employee is added to the manager's subordinates.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
        employee.setDepartment(this);
        if (this.manager != null) {
            this.manager.addSubordinate(employee);
        }
    }

    /**
     * Calculates the average weekly working hours of workers in this department.
     * @return The average working hours, or 0 if there are no workers.
     */
    public double getAverageWorkerWorkingHours() {
        double totalHours = 0.0;
        int workerCount = 0;
        for (Employee employee : this.employees) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }
        if (workerCount == 0) {
            return 0.0;
        }
        return Math.round(totalHours / workerCount * 100.0) / 100.0;
    }
}

// Company class
class Company {
    private java.util.List<Employee> employees;
    private java.util.List<Department> departments;

    public Company() {
        this.employees = new java.util.ArrayList<>();
        this.departments = new java.util.ArrayList<>();
    }

    public java.util.List<Employee> getEmployees() {
        return employees;
    }

    public java.util.List<Department> getDepartments() {
        return departments;
    }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    /**
     * Calculates the total salary of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0.0;
        for (Employee employee : this.employees) {
            if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getSalary();
            } else if (employee instanceof SalesPeople) {
                SalesPeople sales = (SalesPeople) employee;
                totalSalary += sales.getSalary() + sales.getAmountOfSales() * sales.getCommissionPercentage();
            } else if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                double workerSalary = worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                if (worker instanceof ShiftWorker) {
                    workerSalary += ((ShiftWorker) worker).getHolidayPremium();
                }
                totalSalary += workerSalary;
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculates the average working hours per week for workers in the delivery department.
     * @return The average hours, or 0 if there are no workers.
     */
    public double calculateAverageWorkingHoursDeliveryDepartment() {
        Department deliveryDept = null;
        for (Department dept : this.departments) {
            if (dept.getType() == DepartmentType.DELIVERY) {
                deliveryDept = dept;
                break;
            }
        }
        if (deliveryDept == null) {
            return 0.0;
        }
        double totalHours = 0.0;
        int workerCount = 0;
        for (Employee employee : deliveryDept.getEmployees()) {
            if (employee instanceof Worker) {
                totalHours += ((Worker) employee).getWeeklyWorkingHour();
                workerCount++;
            }
        }
        if (workerCount == 0) {
            return 0.0;
        }
        return Math.round(totalHours / workerCount * 100.0) / 100.0;
    }

    /**
     * Calculates the total commission amount for all salespeople in the company.
     * @return The total commission, rounded to two decimal places.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0.0;
        for (Employee employee : this.employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).getTotalCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculates the total holiday premiums paid to all shift workers in the company.
     * @return The total premiums, rounded to two decimal places. Returns 0 if there are no shift workers in the delivery department.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalPremiums = 0.0;
        boolean hasShiftWorkers = false;
        for (Department dept : this.departments) {
            if (dept.getType() == DepartmentType.DELIVERY) {
                for (Employee employee : dept.getEmployees()) {
                    if (employee instanceof ShiftWorker) {
                        totalPremiums += ((ShiftWorker) employee).getHolidayPremium();
                        hasShiftWorkers = true;
                    }
                }
            }
        }
        if (!hasShiftWorkers) {
            return 0.00;
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:55:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample8\src\FJC.java:180: 错误: 已在类 ShiftWorker中定义了方法 getHolidayPremium()
    public double getHolidayPremium() {
                  ^
1 个错误
=== END COMPILE LOG ===*/
