import java.util.Date;
import java.util.List;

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
    private List<Employee> subordinates;

    /**
     * Get the number of direct subordinate employees for the manager.
     * @return The number of direct subordinate employees.
     */
    public int getDirectSubordinateEmployeesCount() {
        return subordinates.size();
    }
}

class SalesPeople extends Employee {
    private double salary;
    private double amountOfSales;
    private double commissionPercentage;

    /**
     * Get the total commission amount for the salesperson.
     * @return The total commission amount.
     */
    public double getTotalCommission() {
        return amountOfSales * commissionPercentage;
    }
}

abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;
}

class ShiftWorker extends Worker {
    private double holidayPremium;

    /**
     * Get the holiday premium for the shift worker.
     * @return The holiday premium.
     */
    public double getHolidayPremium() {
        return holidayPremium;
    }
}

class OffShiftWorker extends Worker {
}

class Company {
    private List<Employee> employees;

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
                totalSalary += ((SalesPeople) employee).getTotalCommission();
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Calculate the total commission amount for all salespeople in the company.
     * @return The total commission amount for all salespeople.
     */
    public double calculateTotalSalesPeopleCommission() {
        double totalCommission = 0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPeople) {
                totalCommission += ((SalesPeople) employee).getTotalCommission();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums paid to all shift workers.
     */
    public double calculateTotalShiftWorkerHolidayPremiums() {
        double totalHolidayPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                totalHolidayPremiums += ((ShiftWorker) employee).getHolidayPremium();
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

    /**
     * Get the average working hours per week for all workers in the delivery department.
     * @return The average working hours per week.
     */
    public double getAverageWorkerWorkingHours() {
        if (type == DepartmentType.DELIVERY) {
            int totalWorkingHours = 0;
            int workerCount = 0;
            for (Employee employee : employees) {
                if (employee instanceof Worker) {
                    totalWorkingHours += ((Worker) employee).getWeeklyWorkingHour();
                    workerCount++;
                }
            }
            if (workerCount > 0) {
                return Math.round(((double) totalWorkingHours / workerCount) * 100.0) / 100.0;
            }
        }
        return 0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 05:12:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample9\src\FJC.java:103: 错误: 找不到符号
                totalSalary += worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                                     ^
  符号:   方法 getWeeklyWorkingHour()
  位置: 类型为Worker的变量 worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample9\src\FJC.java:103: 错误: 找不到符号
                totalSalary += worker.getWeeklyWorkingHour() * worker.getHourlyRates();
                                                                     ^
  符号:   方法 getHourlyRates()
  位置: 类型为Worker的变量 worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample9\src\FJC.java:110: 错误: 找不到符号
                totalSalary += ((Manager) employee).getSalary();
                                                   ^
  符号:   方法 getSalary()
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample9\src\FJC.java:165: 错误: 找不到符号
                    totalWorkingHours += ((Worker) employee).getWeeklyWorkingHour();
                                                            ^
  符号:   方法 getWeeklyWorkingHour()
  位置: 类 Worker
4 个错误
=== END COMPILE LOG ===*/
