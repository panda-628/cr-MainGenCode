import java.util.ArrayList;
import java.util.List;

abstract class Employee {
    private String department;
    private String name;
    private Date birthDate;
    private String socialInsuranceNumber;

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public String getDepartment() { return department; }
    public String getName() { return name; }
    public String getBirthDate() { return birthDate.toString(); }
    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
}

class ShiftWorker extends Employee {
    private double holidayPremium;

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    public double getHolidayPremium() { return holidayPremium; }
}

class SalesPerson extends Employee {
    private double amountOfSales;
    private double commissionPercentage;

    public void setAmountOfSales(double amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    public double getAmountOfSales() { return amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
}

class Worker extends Employee {
    private double weeklyWorkingHour;
    private double hourlyRates;

    public void setWeeklyWorkingHour(double weeklyWorkingHour) {
        this.weeklyWorkingHour = weeklyWorkingHour;
    }

    public void setHourlyRates(double hourlyRates) {
        this.hourlyRates = hourlyRates;
    }

    public double getWeeklyWorkingHour() { return weeklyWorkingHour; }
    public double getHourlyRates() { return hourlyRates; }
}

class Manager extends Employee {
    private List<Employee> subordinates;

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    public int getDirectSubordinateEmployeesCount() {
        return this.subordinates.size();
    }

    public void addSubordinate(Employee subordinate) {
        this.subordinates.add(subordinate);
    }
}

 class Company {
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public double CalculateTotalEmployeeSalary() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof SalesPerson) {
                double salary = e.getSalary();
                double commission = e.getAmountOfSales() * e.getCommissionPercentage();
                total += salary + commission;
            } else if (e instanceof Manager) {
                total += e.getSalary();
            } else if (e instanceof Worker) {
                double weekly = e.getWeeklyWorkingHour();
                double rate = e.getHourlyRates();
                double baseSalary = weekly * rate;
                if (e instanceof ShiftWorker) {
                    baseSalary += e.getHolidayPremium();
                }
                total += baseSalary;
            }
        }
        return total;
    }

    public double CalculateTotalSalesPeopleCommission() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof SalesPerson) {
                total += e.getAmountOfSales() * e.getCommissionPercentage();
            }
        }
        return total;
    }

    public double CalculateTotalShiftWorkerHolidayPremiums() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker) {
                if (e.getDepartment() == "DELIVERY") {
                    total += e.getHolidayPremium();
                }
            }
        }
        return total;
    }

    public double CalculateTotalManagerSalary() {
        double total = 0.0;
        for (Manager m : getManagers()) {
            total += m.getSalary();
        }
        return total;
    }

    public int GetDirectSubordinateEmployeesCount() {
        int total = 0;
        for (Manager m : getManagers()) {
            total += m.getDirectSubordinateEmployeesCount();
        }
        return total;
    }

    private List<Manager> getManagers() {
        List<Manager> managers = new ArrayList<>();
        for (Employee e : employees) {
            if (e instanceof Manager) {
                managers.add((Manager) e);
            }
        }
        return managers;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:7: 错误: 找不到符号
    private Date birthDate;
            ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:18: 错误: 找不到符号
    public void setBirthDate(Date birthDate) {
                             ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:101: 错误: 找不到符号
                double salary = e.getSalary();
                                 ^
  符号:   方法 getSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:102: 错误: 找不到符号
                double commission = e.getAmountOfSales() * e.getCommissionPercentage();
                                     ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:102: 错误: 找不到符号
                double commission = e.getAmountOfSales() * e.getCommissionPercentage();
                                                            ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:105: 错误: 找不到符号
                total += e.getSalary();
                          ^
  符号:   方法 getSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:107: 错误: 找不到符号
                double weekly = e.getWeeklyWorkingHour();
                                 ^
  符号:   方法 getWeeklyWorkingHour()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:108: 错误: 找不到符号
                double rate = e.getHourlyRates();
                               ^
  符号:   方法 getHourlyRates()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:111: 错误: 找不到符号
                    baseSalary += e.getHolidayPremium();
                                   ^
  符号:   方法 getHolidayPremium()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:123: 错误: 找不到符号
                total += e.getAmountOfSales() * e.getCommissionPercentage();
                          ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:123: 错误: 找不到符号
                total += e.getAmountOfSales() * e.getCommissionPercentage();
                                                 ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:134: 错误: 找不到符号
                    total += e.getHolidayPremium();
                              ^
  符号:   方法 getHolidayPremium()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample1\src\FJC.java:144: 错误: 找不到符号
            total += m.getSalary();
                      ^
  符号:   方法 getSalary()
  位置: 类型为Manager的变量 m
13 个错误
=== END COMPILE LOG ===*/
