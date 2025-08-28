import java.util.Date;
import java.util.List;

public abstract class Employee {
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
    private List<Employee> subordinates;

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
     * Get the number of direct subordinate employees for the manager.
     * @return The number of direct subordinate employees.
     */
    public int getDirectSubordinateEmployeesCount() {
        if (subordinates != null) {
            return subordinates.size();
        } else {
            return 0;
        }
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
     * Get the total commission amount for the salesperson.
     * @return The total commission amount.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }
}

public abstract class Worker extends Employee {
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

    /**
     * Get the total holiday premiums paid to the shift worker.
     * @return The total holiday premiums paid.
     */
    public double getTotalHolidayPremium() {
        return holidayPremium;
    }
}

 class OffShiftWorker extends Worker {
}

 class Company {
    private List<Employee> employees;
    private List<Department> departments;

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

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary of all employees.
     */
    public double calculateTotalEmployeeSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalSalary += worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                if (worker instanceof ShiftWorker) {
                    totalSalary += ((ShiftWorker) worker).getHolidayPremium();
                }
            } else if (employee instanceof SalesPeople) {
                SalesPeople salesPeople = (SalesPeople) employee;
                totalSalary += salesPeople.getSalary() + salesPeople.getAmountOfSales() * salesPeople.getCommissionPercentage();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return The total commission amount.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                SalesPeople salesPeople = (SalesPeople) employee;
                totalCommission += salesPeople.getTotalCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums paid.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalHolidayPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                ShiftWorker shiftWorker = (ShiftWorker) employee;
                totalHolidayPremiums += shiftWorker.getHolidayPremium();
            }
        }
        return Math.round(totalHolidayPremiums * 100.0) / 100.0;
    }
}

 enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

 class Department {
    private DepartmentType type;
    private List<Employee> employees;

    public DepartmentType getType() {
        return type;
    }

    public void setType(DepartmentType type) {
        this.type = type;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Get the average working hours per week for all workers in the delivery department.
     * @return The average working hours per week.
     */
    public double getAverageWorkerWorkingHours() {
        int totalWorkingHours = 0;
        int workerCount = 0;
        if (type == DepartmentType.DELIVERY) {
            for (Employee employee : employees) {
                if (employee instanceof Worker) {
                    Worker worker = (Worker) employee;
                    totalWorkingHours += worker.getWeeklyWorkingHour();
                    workerCount++;
                }
            }
            if (workerCount > 0) {
                return Math.round((totalWorkingHours / (double) workerCount) * 100.0) / 100.0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 05:12:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample7\src\FJC.java:4: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample7\src\FJC.java:123: 错误: 类 Worker 是公共的, 应在名为 Worker.java 的文件中声明
public abstract class Worker extends Employee {
                ^
2 个错误
=== END COMPILE LOG ===*/
