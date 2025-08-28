import java.util.*;

 class EmployeeManagementSystem {

    // Employee class
 class Employee {
        private String department;
        private String name;
        private String dob;
        private String socialInsuranceNumber;

        // Getters and Setters
public EmployeeManagementSystem() {
        }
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

        public String getDob() {
            return dob;
        }

        public void setDob(String dob) {
            this.dob = dob;
        }

        public String getSocialInsuranceNumber() {
            return socialInsuranceNumber;
        }

        public void setSocialInsuranceNumber(String socialInsuranceNumber) {
            this.socialInsuranceNumber = socialInsuranceNumber;
        }
    }

    // Worker class
 class Worker extends Employee {
        private int weeklyWorkingHours;
        private double hourlyRates;
        private boolean isShiftWorker;

        // Getters and Setters
        public int getWeeklyWorkingHours() {
            return weeklyWorkingHours;
        }

        public void setWeeklyWorkingHours(int weeklyWorkingHours) {
            this.weeklyWorkingHours = weeklyWorkingHours;
        }

        public double getHourlyRates() {
            return hourlyRates;
        }

        public void setHourlyRates(double hourlyRates) {
            this.hourlyRates = hourlyRates;
        }

        public boolean isShiftWorker() {
            return isShiftWorker;
        }

        public void setShiftWorker(boolean shiftWorker) {
            isShiftWorker = shiftWorker;
        }
    }

    // SalesPerson class
 class SalesPerson extends Employee {
        private double fixedSalary;
        private double amountOfSales;
        private double commissionPercentage;

        // Getters and Setters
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
    }

    // Manager class
 class Manager extends Employee {
        private String position;
        private List<Employee> subordinates = new ArrayList<>();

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

        public void setSubordinates(List<Employee> subordinates) {
            this.subordinates = subordinates;
        }
    }

    // Department class
 class Department {
        private String name;
        private Manager manager;

        // Getters and Setters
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

    // Methods to calculate total salary, average working hours, total commission, holiday premiums, and number of subordinates
    public double calculateTotalSalary(List<Employee> employees) {
        double totalSalary = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalSalary += worker.getWeeklyWorkingHours() * worker.getHourlyRates();
                if (worker.isShiftWorker()) {
                    // Assuming holiday premiums are calculated based on weeklyWorkingHours and hourlyRates
                    totalSalary += worker.getWeeklyWorkingHours() * worker.getHourlyRates() * 0.25;
                }
            } else if (employee instanceof SalesPerson) {
                SalesPerson salesPerson = (SalesPerson) employee;
                totalSalary += salesPerson.getFixedSalary() + salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage();
            } else if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                totalSalary += manager.getFixedSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    public double findAverageWorkingHours(List<Employee> workers, String departmentName) {
        double totalHours = 0.0;
        int count = 0;
        for (Employee employee : workers) {
            if (employee.getDepartment().equals(departmentName) && employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalHours += worker.getWeeklyWorkingHours();
                count++;
            }
        }
        return count > 0 ? Math.round((totalHours / count) * 100.0) / 100.0 : 0.0;
    }

    public double calculateTotalCommission(List<Employee> salesPeople) {
        double totalCommission = 0.0;
        for (Employee employee : salesPeople) {
            if (employee instanceof SalesPerson) {
                SalesPerson salesPerson = (SalesPerson) employee;
                totalCommission += salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage();
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    public double calculateTotalHolidayPremiums(List<Employee> shiftWorkers) {
        double totalPremiums = 0.0;
        for (Employee employee : shiftWorkers) {
            if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                Worker worker = (Worker) employee;
                totalPremiums += worker.getWeeklyWorkingHours() * worker.getHourlyRates() * 0.25;
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    public Map<Manager, Integer> getNumberOfSubordinates(List<Employee> employees) {
        Map<Manager, Integer> subordinateCount = new HashMap<>();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                subordinateCount.put(manager, 0);
            }
        }

        for (Employee employee : employees) {
            if (!(employee instanceof Manager)) {
                Manager manager = getManagerForEmployee(employee, employees);
                if (manager != null) {
                    subordinateCount.put(manager, subordinateCount.get(manager) + 1);
                }
            }
        }

        return subordinateCount;
    }

    private Manager getManagerForEmployee(Employee employee, List<Employee> employees) {
        for (Employee potentialManager : employees) {
            if (potentialManager instanceof Manager && ((Manager) potentialManager).getSubordinates().contains(employee)) {
                return (Manager) potentialManager;
            }
        }
        return null;
    }
}ontains(employee)) {
                return (Manager) potentialManager;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:07:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample4\src\FJC.java:172: 错误: 找不到符号
                totalSalary += manager.getFixedSalary();
                                      ^
  符号:   方法 getFixedSalary()
  位置: 类型为EmployeeManagementSystem.Manager的变量 manager
1 个错误
=== END COMPILE LOG ===*/
