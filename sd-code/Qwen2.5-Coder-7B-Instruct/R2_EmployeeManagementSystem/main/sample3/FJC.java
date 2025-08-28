import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;

 class EmployeeManagementSystem {

public EmployeeManagementSystem() {
    }
    public static void main(String[] args) {
        // Example usage
        Department production = new Department("Production");
        Department control = new Department("Control");
        Department delivery = new Department("Delivery");

        Manager manager1 = new Manager("Manager 1", new SimpleDateFormat("dd/MM/yyyy").parse("01/01/2000"), "M12345");
        manager1.setPosition("Manager Position");
        manager1.addSubordinate(new Worker("Worker 1", 30, 20.0, true, delivery));
        manager1.addSubordinate(new SalesPerson("SalesPerson 1", 5000, 100000, 5.0, control));

        production.setManager(manager1);
        control.setManager(manager1);
        delivery.setManager(manager1);

        production.addEmployee(new Worker("Worker 2", 35, 25.0, false, production));
        production.addEmployee(new SalesPerson("SalesPerson 2", 4500, 80000, 4.0, production));
        control.addEmployee(new Manager("Manager 2", new SimpleDateFormat("dd/MM/yyyy").parse("01/02/2000"), "M23456"));
        control.addEmployee(new Worker("Worker 3", 40, 30.0, true, control));
        delivery.addEmployee(new SalesPerson("SalesPerson 3", 6000, 150000, 6.0, delivery));

        System.out.println("Total Salary: " + calculateTotalSalary(production, control, delivery));
        System.out.println("Average Working Hours: " + calculateAverageWorkingHours(delivery));
        System.out.println("Total Commission: " + calculateTotalCommission(control, delivery));
        System.out.println("Total Holiday Premiums: " + calculateTotalHolidayPremiums(delivery));
        System.out.println("Subordinate Count for Manager 1: " + manager1.getSubordinates().size());
    }

    public static BigDecimal calculateTotalSalary(Department... departments) {
        BigDecimal totalSalary = BigDecimal.ZERO;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                totalSalary = totalSalary.add(employee.calculateSalary());
            }
        }
        return totalSalary.setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateAverageWorkingHours(Department department) {
        List<Employee> workers = department.getEmployees().stream()
                .filter(e -> e instanceof Worker && ((Worker) e).isShiftWorker())
                .toList();
        if (workers.isEmpty()) return BigDecimal.ZERO;
        int totalHours = workers.stream()
                .mapToInt(e -> ((Worker) e).getWeeklyWorkingHours())
                .sum();
        return BigDecimal.valueOf(totalHours).divide(BigDecimal.valueOf(workers.size()), 2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateTotalCommission(Department... departments) {
        BigDecimal totalCommission = BigDecimal.ZERO;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof SalesPerson) {
                    totalCommission = totalCommission.add(((SalesPerson) employee).calculateSalary());
                }
            }
        }
        return totalCommission.setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateTotalHolidayPremiums(Department department) {
        List<Employee> shiftWorkers = department.getEmployees().stream()
                .filter(e -> e instanceof Worker && ((Worker) e).isShiftWorker())
                .toList();
        if (shiftWorkers.isEmpty()) return BigDecimal.ZERO;
        int totalPremiums = shiftWorkers.stream()
                .mapToInt(e -> ((Worker) e).getWeeklyWorkingHours() * 20) // Assuming holiday premium is 20% of weekly working hours
                .sum();
        return BigDecimal.valueOf(totalPremiums).setScale(2, RoundingMode.HALF_UP);
    }

    // Other classes and methods
    public static class Employee {
        private String name;
        private Date dateOfBirth;
        private String socialInsuranceNumber;
        private Department department;

        public Employee(String name, Date dateOfBirth, String socialInsuranceNumber, Department department) {
            this.name = name;
            this.dateOfBirth = dateOfBirth;
            this.socialInsuranceNumber = socialInsuranceNumber;
            this.department = department;
        }

        public BigDecimal calculateSalary() {
            return BigDecimal.ZERO;
        }

        // Getters and Setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Date getDateOfBirth() {
            return dateOfBirth;
        }

        public void setDateOfBirth(Date dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
        }

        public String getSocialInsuranceNumber() {
            return socialInsuranceNumber;
        }

        public void setSocialInsuranceNumber(String socialInsuranceNumber) {
            this.socialInsuranceNumber = socialInsuranceNumber;
        }

        public Department getDepartment() {
            return department;
        }

        public void setDepartment(Department department) {
            this.department = department;
        }
    }

    public static class Worker extends Employee {
        private int weeklyWorkingHours;
        private double hourlyRates;
        private boolean shiftWorker;

        public Worker(String name, int weeklyWorkingHours, double hourlyRates, boolean shiftWorker, Department department) {
            super(name, new Date(), "W" + System.currentTimeMillis(), department);
            this.weeklyWorkingHours = weeklyWorkingHours;
            this.hourlyRates = hourlyRates;
            this.shiftWorker = shiftWorker;
        }

        @Override
        public BigDecimal calculateSalary() {
            BigDecimal salary = BigDecimal.valueOf(weeklyWorkingHours * hourlyRates);
            if (shiftWorker) {
                salary = salary.add(BigDecimal.valueOf(weeklyWorkingHours * 0.2)); // Assuming 20% holiday premium
            }
            return salary.setScale(2, RoundingMode.HALF_UP);
        }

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
            return shiftWorker;
        }

        public void setShiftWorker(boolean shiftWorker) {
            this.shiftWorker = shiftWorker;
        }
    }

    public static class SalesPerson extends Employee {
        private double fixedSalary;
        private double amountOfSales;
        private double commissionPercentage;

        public SalesPerson(String name, double fixedSalary, double amountOfSales, double commissionPercentage, Department department) {
            super(name, new Date(), "S" + System.currentTimeMillis(), department);
            this.fixedSalary = fixedSalary;
            this.amountOfSales = amountOfSales;
            this.commissionPercentage = commissionPercentage;
        }

        @Override
        public BigDecimal calculateSalary() {
            BigDecimal salary = BigDecimal.valueOf(fixedSalary + amountOfSales * (commissionPercentage / 100));
            return salary.setScale(2, RoundingMode.HALF_UP);
        }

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

    public static class Manager extends Employee {
        private String position;
        private List<Employee> subordinates;

        public Manager(String name, Date dateOfBirth, String socialInsuranceNumber) {
            super(name, dateOfBirth, socialInsuranceNumber, null);
            this.position = "";
            this.subordinates = new ArrayList<>();
        }

        @Override
        public BigDecimal calculateSalary() {
            return BigDecimal.valueOf(this.getFixedSalary());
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

        public void addSubordinate(Employee subordinate) {
            this.subordinates.add(subordinate);
        }

        public void removeSubordinate(Employee subordinate) {
            this.subordinates.remove(subordinate);
        }
    }

    public static class Department {
        private String name;
        private Manager manager;
        private List<Employee> employees;

        public Department(String name) {
            this.name = name;
            this.manager = null;
            this.employees = new ArrayList<>();
        }

        public Manager getManager() {
            return manager;
        }

        public void setManager(Manager manager) {
            this.manager = manager;
        }

        public List<Employee> getEmployees() {
            return employees;
        }

        public void setEmployees(List<Employee> employees) {
            this.employees = employees;
        }

        public void addEmployee(Employee employee) {
            this.employees.add(employee);
            employee.setDepartment(this);
        }

        public void removeEmployee(Employee employee) {
            this.employees.remove(employee);
            employee.setDepartment(null);
        }
    }
}addEmployee(Employee employee) {
            this.employees.add(employee);
            employee.setDepartment(this);
        }

        public void removeEmployee(Employee employee) {
            this.employees.remove(employee);
            employee.setDepartment(null);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:08:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample3\src\FJC.java:235: 错误: 找不到符号
            return BigDecimal.valueOf(this.getFixedSalary());
                                          ^
  符号: 方法 getFixedSalary()
1 个错误
=== END COMPILE LOG ===*/
