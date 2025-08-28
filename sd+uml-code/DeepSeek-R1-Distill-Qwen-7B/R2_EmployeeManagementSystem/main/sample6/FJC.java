import java.util.ArrayList;
import java.util.List;
import java.util.Date;

enum DepartmentType {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

abstract class Employee {
    String department;
    String name;
    Date birthDate;
    String socialInsuranceNumber;

    public abstract double getSalary();

    public void setDepartment(String d) { this.department = d; }
    public void setName(String n) { this.name = n; }
    public void setBirthDate(Date d) { this.birthDate = d; }
    public void setSocialInsuranceNumber(String n) { this.socialInsuranceNumber = n; }
}

class Manager extends Employee {
    List<Employee> subordinates;

    public int getSubordinateCount() {
        return subordinates.size();
    }

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }
}

class SalesPerson extends Employee {
    double salary;
    double commissionPercentage;
    double amountOfSales;

    public double getSalary() {
        return salary + (amountOfSales * commissionPercentage);
    }

    public void setSalary(double s) { this.salary = s; }
    public void setCommissionPercentage(double pc) { this.commissionPercentage = pc; }
    public void setAmountOfSales(double aos) { this.amountOfSales = aos; }
}

class Worker extends Employee {
    // Abstract class
}

class ShiftWorker extends Worker {
    double holidayPremium;

    public double getSalary() {
        return (weekly * rate) + holidayPremium;
    }

    public void setWeeklyWorkingHour(int wh) { this.weekly = wh; }
    public void setRate(double r) { this.rate = r; }
    public void setHolidayPremium(double hp) { this.holidayPremium = hp; }
}

class OffShiftWorker extends Worker {
    public void setWeeklyWorkingHour(int wh) { this.weekly = wh; }
    public void setRate(double r) { this.rate = r; }
}

class Company {
    private List<Employee> employees = new ArrayList<>();
    private List<Employee> managers = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
        if (e instanceof Manager) {
            managers.add(e);
        }
    }

    public double CalculateTotalEmployeeSalary() {
        double total = 0;
        for (Employee e : employees) {
            total += e.getSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double CalculateTotalSalesPeopleCommission() {
        double total = 0;
        for (Employee e : employees) {
            if (e instanceof SalesPerson) {
                total += ((SalesPerson) e).getSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double CalculateTotalShiftWorkerHolidayPremiums() {
        double total = 0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker) {
                total += ((ShiftWorker) e).getSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double GetAverageWorkingHoursForWorkersInDelivery() {
        double sum = 0;
        int count = 0;
        for (Employee e : employees) {
            if (e instanceof Worker) {
                Worker w = (Worker) e;
                if (w.department == DepartmentType.Delivery) {
                    sum += w.weekly;
                    count++;
                }
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double average = sum / count;
        return Math.round(average * 100.0) / 100.0;
    }

    public double GetTotalCommission() {
        double total = 0;
        for (Employee e : employees) {
            if (e instanceof SalesPerson) {
                total += ((SalesPerson) e).getSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public List<Integer> GetAllManagerSubordinateCounts() {
        List<Integer> counts = new ArrayList<>();
        for (Manager m : managers) {
            counts.add(m.getSubordinateCount());
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:25: 错误: Manager不是抽象的, 并且未覆盖Employee中的抽象方法getSalary()
class Manager extends Employee {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:51: 错误: Worker不是抽象的, 并且未覆盖Employee中的抽象方法getSalary()
class Worker extends Employee {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:59: 错误: 找不到符号
        return (weekly * rate) + holidayPremium;
                ^
  符号:   变量 weekly
  位置: 类 ShiftWorker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:59: 错误: 找不到符号
        return (weekly * rate) + holidayPremium;
                         ^
  符号:   变量 rate
  位置: 类 ShiftWorker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:62: 错误: 找不到符号
    public void setWeeklyWorkingHour(int wh) { this.weekly = wh; }
                                                   ^
  符号: 变量 weekly
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:63: 错误: 找不到符号
    public void setRate(double r) { this.rate = r; }
                                        ^
  符号: 变量 rate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:68: 错误: 找不到符号
    public void setWeeklyWorkingHour(int wh) { this.weekly = wh; }
                                                   ^
  符号: 变量 weekly
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:69: 错误: 找不到符号
    public void setRate(double r) { this.rate = r; }
                                        ^
  符号: 变量 rate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:117: 错误: 找不到符号
                if (w.department == DepartmentType.Delivery) {
                                                  ^
  符号:   变量 Delivery
  位置: 类 DepartmentType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:118: 错误: 找不到符号
                    sum += w.weekly;
                            ^
  符号:   变量 weekly
  位置: 类型为Worker的变量 w
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:142: 错误: 不兼容的类型: Employee无法转换为Manager
        for (Manager m : managers) {
                         ^
11 个错误
=== END COMPILE LOG ===*/
