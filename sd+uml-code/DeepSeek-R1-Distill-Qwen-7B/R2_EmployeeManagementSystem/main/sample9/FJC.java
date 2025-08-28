import java.util.ArrayList;
import java.util.List;

enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

class Employee {
    private final String name;
    private final Date birthDate;
    private final String department;
    private final String socialInsuranceNumber;

    public String getName() {
        return name;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getDepartment() {
        return department;
    }

    public String getBirthDate() {
        return birthDate.toString();
    }

    public String getBirthDate() {
        return birthDate.toString();
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }
}

class Manager extends Employee {
    private final List<Employee> directSubordinates;

    public void setDirectSubordinateList(List<Employee> subordinates) {
        this.directSubordinates = subordinates;
    }

    public int getDirectSubordinateCount() {
        return directSubordinates.size();
    }

    public void setDirectSubordinateList(List<Employee> subordinates) {
        this.directSubordinates = subordinates;
    }
}

class SalesPeople extends Employee {
    private final double amountOfSales;
    private final double commissionPercentage;

    public void setAmountOfSales(double amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    public double getAmountOfSales() {
        return amountOfSales;
    }

    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    public double getTotalCommission() {
        double total = 0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPeople) {
                total += (emp.amountOfSales * emp.commissionPercentage);
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }
}

class OffShiftWorker extends Employee {
    // No additional fields
}

class ShiftWorker extends Worker {
    private final double holidayPremium;

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }
}

class Worker extends Employee {
    private final double weeklyWorkingHour;
    private final double hourlyRate;

    public void setWeeklyWorkingHour(double hour) {
        this.weeklyWorkingHour = hour;
    }

    public void setHourlyRate(double rate) {
        this.hourlyRate = rate;
    }

    public double getWeeklyWorkingHour() {
        return weeklyWorkingHour;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHolidayPremium() {
        return 0;
    }
}

class Department {
    private final int type;
    private final List<Employee> employees;

    public Department(int type) {
        this.type = type;
        this.employees = new ArrayList<>();
    }

    public int getType() {
        return type;
    }

    public List<Employee> getEmployees() {
        return employees;
    }
}

class Company {
    private final List<Department> departments;

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public double CalculateTotalEmployeeSalary() {
        double total = 0;
        for (Employee emp : employees) {
            if (emp instanceof Manager) {
                total += ((Manager) emp).salary;
            } else if (emp instanceof SalesPeople) {
                total += (emp.amountOfSales * emp.commissionPercentage);
            } else if (emp instanceof Worker) {
                if (emp instanceof ShiftWorker) {
                    total += (emp.weeklyWorkingHour * emp.hourlyRate) + emp.holidayPremium;
                } else {
                    total += emp.weeklyWorkingHour * emp.hourlyRate;
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double CalculateTotalSalesPeopleCommission() {
        double total = 0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPeople) {
                total += (emp.amountOfSales * emp.commissionPercentage);
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double CalculateTotalShiftWorkerHolidayPremiums() {
        double total = 0;
        for (Employee emp : employees) {
            if (emp instanceof ShiftWorker) {
                total += emp.holidayPremium;
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double CalculateTotalManagerSalary() {
        double total = 0;
        for (Employee emp : employees) {
            if (emp instanceof Manager) {
                total += ((Manager) emp).salary;
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double GetAverageWorkerWorkingHours() {
        double sum = 0;
        int count = 0;
        for (Department dep : departments) {
            if (dep.getType() == DepartmentType.Delivery) {
                for (Employee emp : dep.getEmployees()) {
                    if (emp instanceof Worker) {
                        sum += ((Worker) emp).weeklyWorkingHour;
                        count++;
                    }
                }
            }
        }
        if (count == 0) {
            return 0;
        } else {
            return Math.round((sum / count) * 100.0) / 100.0;
        }
    }

    public double GetTotalCommission() {
        double total = 0;
        for (Employee emp : employees) {
            if (emp instanceof SalesPeople) {
                total += ((SalesPeople) emp).getTotalCommission();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:19:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:12: 错误: 找不到符号
    private final Date birthDate;
                  ^
  符号:   类 Date
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:20: 错误: 已在类 Employee中定义了方法 getName()
    public String getName() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:28: 错误: 已在类 Employee中定义了方法 getDepartment()
    public String getDepartment() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:36: 错误: 已在类 Employee中定义了方法 getBirthDate()
    public String getBirthDate() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:44: 错误: 已在类 Employee中定义了方法 getSocialInsuranceNumber()
    public String getSocialInsuranceNumber() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:60: 错误: 已在类 Manager中定义了方法 setDirectSubordinateList(List<Employee>)
    public void setDirectSubordinateList(List<Employee> subordinates) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:53: 错误: 无法为 final 变量 directSubordinates 分配值
        this.directSubordinates = subordinates;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:61: 错误: 无法为 final 变量 directSubordinates 分配值
        this.directSubordinates = subordinates;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:70: 错误: 无法为 final 变量 amountOfSales 分配值
        this.amountOfSales = amountOfSales;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:74: 错误: 无法为 final 变量 commissionPercentage 分配值
        this.commissionPercentage = commissionPercentage;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:87: 错误: 找不到符号
        for (Employee emp : employees) {
                            ^
  符号:   变量 employees
  位置: 类 SalesPeople
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:89: 错误: 找不到符号
                total += (emp.amountOfSales * emp.commissionPercentage);
                             ^
  符号:   变量 amountOfSales
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:89: 错误: 找不到符号
                total += (emp.amountOfSales * emp.commissionPercentage);
                                                 ^
  符号:   变量 commissionPercentage
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:117: 错误: 无法为 final 变量 weeklyWorkingHour 分配值
        this.weeklyWorkingHour = hour;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:121: 错误: 无法为 final 变量 hourlyRate 分配值
        this.hourlyRate = rate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:104: 错误: 无法为 final 变量 holidayPremium 分配值
        this.holidayPremium = holidayPremium;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:159: 错误: 无法为 final 变量 departments 分配值
        this.departments = departments;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:168: 错误: 找不到符号
        for (Employee emp : employees) {
                            ^
  符号:   变量 employees
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:170: 错误: 找不到符号
                total += ((Manager) emp).salary;
                                        ^
  符号:   变量 salary
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:172: 错误: 找不到符号
                total += (emp.amountOfSales * emp.commissionPercentage);
                             ^
  符号:   变量 amountOfSales
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:172: 错误: 找不到符号
                total += (emp.amountOfSales * emp.commissionPercentage);
                                                 ^
  符号:   变量 commissionPercentage
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:175: 错误: 找不到符号
                    total += (emp.weeklyWorkingHour * emp.hourlyRate) + emp.holidayPremium;
                                 ^
  符号:   变量 weeklyWorkingHour
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:175: 错误: 找不到符号
                    total += (emp.weeklyWorkingHour * emp.hourlyRate) + emp.holidayPremium;
                                                         ^
  符号:   变量 hourlyRate
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:175: 错误: 找不到符号
                    total += (emp.weeklyWorkingHour * emp.hourlyRate) + emp.holidayPremium;
                                                                           ^
  符号:   变量 holidayPremium
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:177: 错误: 找不到符号
                    total += emp.weeklyWorkingHour * emp.hourlyRate;
                                ^
  符号:   变量 weeklyWorkingHour
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:177: 错误: 找不到符号
                    total += emp.weeklyWorkingHour * emp.hourlyRate;
                                                        ^
  符号:   变量 hourlyRate
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:186: 错误: 找不到符号
        for (Employee emp : employees) {
                            ^
  符号:   变量 employees
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:188: 错误: 找不到符号
                total += (emp.amountOfSales * emp.commissionPercentage);
                             ^
  符号:   变量 amountOfSales
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:188: 错误: 找不到符号
                total += (emp.amountOfSales * emp.commissionPercentage);
                                                 ^
  符号:   变量 commissionPercentage
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:196: 错误: 找不到符号
        for (Employee emp : employees) {
                            ^
  符号:   变量 employees
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:198: 错误: 找不到符号
                total += emp.holidayPremium;
                            ^
  符号:   变量 holidayPremium
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:206: 错误: 找不到符号
        for (Employee emp : employees) {
                            ^
  符号:   变量 employees
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:208: 错误: 找不到符号
                total += ((Manager) emp).salary;
                                        ^
  符号:   变量 salary
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:218: 错误: 找不到符号
            if (dep.getType() == DepartmentType.Delivery) {
                                               ^
  符号:   变量 Delivery
  位置: 类 DepartmentType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:221: 错误: weeklyWorkingHour 在 Worker 中是 private 访问控制
                        sum += ((Worker) emp).weeklyWorkingHour;
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample9\src\FJC.java:236: 错误: 找不到符号
        for (Employee emp : employees) {
                            ^
  符号:   变量 employees
  位置: 类 Company
36 个错误
=== END COMPILE LOG ===*/
