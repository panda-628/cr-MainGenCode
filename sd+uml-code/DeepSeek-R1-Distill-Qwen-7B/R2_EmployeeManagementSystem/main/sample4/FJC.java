import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

 enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY,
    unknown
}

public abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public double getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    public void setWeeklyWorkingHour(int weeklyWorkingHour) {
        this.weeklyWorkingHour = weeklyWorkingHour;
    }

    public double getHourlyRate() {
        return hourlyRates;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRates = hourlyRate;
    }

    public double getSalary() {
        // Implemented in subclasses
    }

    public void setSalary(double salary) {
        // Implemented in subclasses
    }
}

 class Manager extends Employee {
    private List<Employee> subordinates;

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public int getSubordinateCount() {
        return subordinates == null ? 0 : subordinates.size();
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

 class SalesPerson extends Employee {
    private double commissionPercentage;

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    public double getCommission() {
        return amountOfSales * commissionPercentage;
    }

    public double getTotalCommission() {
        // Implemented as a static method in the model
        return getCommission();
    }

    public void setAmountOfSales(double amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    public double getAmountOfSales() {
        return amountOfSales;
    }
}

public abstract class Worker extends Employee {
    private int weeklyWorkingHour;
    private double hourlyRates;

    public void setWeeklyWorkingHour(int weeklyWorkingHour) {
        this.weeklyWorkingHour = weeklyWorkingHour;
    }

    public int getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRates = hourlyRate;
    }

    public double getHourlyRate() {
        return hourlyRates;
    }

    public abstract double getSalary();
}

 class ShiftWorker extends Worker {
    private double holidayPremium;

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public double getSalary() {
        double total = getHourlyRate() * getWeeklyWorkingHour();
        return total + getHolidayPremium();
    }

    public double getSalary() {
        return getHourlyRate() * getWeeklyWorkingHour() + getHolidayPremium();
    }
}

 class OffShiftWorker extends Worker {
    // No additional fields
}

 class Company {
    private List<Employee> employees;
    private Map<DepartmentType, List<Employee>> departments = new HashMap<>();

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployeeToDepartment(String departmentType, Employee employee) {
        departments.put(departmentType, departments.getOrDefault(departmentType, new ArrayList<>()).add(employee));
    }

    public DepartmentType getDepartmentType(List<Employee> employeesList) {
        // Implement logic based on department type
        return DepartmentType.PRODUCTION;
    }

    public double calculateTotalEmployeeSalary() {
        double total = 0;
        for (Employee emp : employees) {
            total += emp.getSalary();
        }
        return Math.round(total * 100) / 100.0;
    }

    public double calculateTotalSalesPeopleCommission() {
        double total = 0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPerson) {
                SalesPerson sp = (SalesPerson) emp;
                total += sp.amountOfSales * sp.commissionPercentage;
            }
        }
        return total;
    }

    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = 0;
        for (Employee emp : employees) {
            if (emp instanceof ShiftWorker) {
                total += ((ShiftWorker) emp).holidayPremium;
            }
        }
        return total;
    }

    public double calculateTotalShiftWorkerHolidayPremiums() {
        double total = 0;
        for (Employee emp : employees) {
            if (emp instanceof ShiftWorker) {
                total += ((ShiftWorker) emp).holidayPremium;
            }
        }
        return total;
    }

    public Map<Manager, Integer> getNumber ofDirectSubordinateEmployeesForEachManager() {
        Map<Manager, Integer> managerSubordinateCount = new HashMap<>();
        for (Employee emp : employees) {
            if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                int count = manager.getSubordinateCount();
                managerSubordinateCount.put(manager, count);
            }
        }
        return managerSubordinateCount;
    }

    public double getAverageWorkingHoursPerWeekForDeliveryDepartment() {
        List<Employee> deliveryWorkers = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp instanceof Worker && ((Department) ((Employee) emp).department).getType() == DepartmentType.Delivery) {
                deliveryWorkers.add(emp);
            }
        }
        if (deliveryWorkers.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Employee emp : deliveryWorkers) {
            sum += emp.getWeeklyWorkingHour();
        }
        return Math.round(sum * 100) / 100.0;
    }

    public double getAverageWorkingHoursPerWeekForDeliveryDepartment() {
        List<Employee> deliveryWorkers = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp instanceof Worker && ((Department) ((Employee) emp).department).getType() == DepartmentType.Delivery) {
                deliveryWorkers.add(emp);
            }
        }
        if (deliveryWorkers.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Employee emp : deliveryWorkers) {
            sum += emp.getWeeklyWorkingHour();
        }
        return Math.round(sum * 100) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:237: 错误: 需要';'
    public Map<Manager, Integer> getNumber ofDirectSubordinateEmployeesForEachManager() {
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample4\src\FJC.java:237: 错误: 方法声明无效; 需要返回类型
    public Map<Manager, Integer> getNumber ofDirectSubordinateEmployeesForEachManager() {
                                           ^
2 个错误
=== END COMPILE LOG ===*/
