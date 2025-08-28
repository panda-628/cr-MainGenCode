 enum Department {
    PRODUCTION,
    CONTROL,
    DELIVERY
}

public abstract class Employee {
    private String name;
    private String dateOfBirth;
    private String sin;
    private Department department;

public Employee() {
    }
    public Employee(String name, String dateOfBirth, String sin, Department department) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.sin = sin;
        this.department = department;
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

    public String getSin() {
        return sin;
    }

    public void setSin(String sin) {
        this.sin = sin;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public abstract double calculateSalary();
}

 class Manager extends Employee {
    private double salary;
    private String position;
    private java.util.List<Employee> subordinates;

public Manager() {
        this.subordinates = new java.util.ArrayList<>();
    }
    public Manager(String name, String dateOfBirth, String sin, Department department, double salary, String position) {
        super(name, dateOfBirth, sin, department);
        this.salary = salary;
        this.position = position;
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

    public void addSubordinate(Employee employee) {
        this.subordinates.add(employee);
    }

    public void removeSubordinate(Employee employee) {
        this.subordinates.remove(employee);
    }

    @Override
    public double calculateSalary() {
        return this.salary;
    }
}

 class Salesperson extends Employee {
    private double fixedSalary;
    private double salesAmount;
    private double commissionPercentage;

public Salesperson() {
    }
    public Salesperson(String name, String dateOfBirth, String sin, Department department, double fixedSalary, double salesAmount, double commissionPercentage) {
        super(name, dateOfBirth, sin, department);
        this.fixedSalary = fixedSalary;
        this.salesAmount = salesAmount;
        this.commissionPercentage = commissionPercentage;
    }

    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
    }

    public double getSalesAmount() {
        return salesAmount;
    }

    public void setSalesAmount(double salesAmount) {
        this.salesAmount = salesAmount;
    }

    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    @Override
    public double calculateSalary() {
        return this.fixedSalary + (this.salesAmount * this.commissionPercentage);
    }
}

 class Worker extends Employee {
    private double weeklyHours;
    private double hourlyRate;
    private boolean isShiftWorker;
    private double holidayPremium;

    public Worker(String name, String dateOfBirth, String sin, Department department, double weeklyHours, double hourlyRate, boolean isShiftWorker, double holidayPremium) {
        super(name, dateOfBirth, sin, department);
        this.weeklyHours = weeklyHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        this.holidayPremium = holidayPremium;
    }

    public double getWeeklyHours() {
        return weeklyHours;
    }

    public void setWeeklyHours(double weeklyHours) {
        this.weeklyHours = weeklyHours;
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
        this.isShiftWorker = shiftWorker;
    }

    public double getHolidayPremium() {
        return holidayPremium;
    }

    public void setHolidayPremium(double holidayPremium) {
        this.holidayPremium = holidayPremium;
    }

    @Override
    public double calculateSalary() {
        double salary = this.weeklyHours * this.hourlyRate;
        if (this.isShiftWorker) {
            salary += this.holidayPremium;
        }
        return salary;
    }
}

 class Company {
    private java.util.List<Employee> employees;

    public Company() {
        this.employees = new java.util.ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        this.employees.remove(employee);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary, rounded to two decimal places.
     */
    public double calculateTotalSalary() {
        double total = 0.0;
        for (Employee employee : employees) {
            total += employee.calculateSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find the average working hours per week for all workers in the delivery department.
     * @return The average, rounded to two decimal places. Returns 0 if no workers.
     */
    public double averageWorkingHoursDelivery() {
        double totalHours = 0.0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getDepartment() == Department.DELIVERY && employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalHours += worker.getWeeklyHours();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double average = totalHours / count;
        return Math.round(average * 100.0) / 100.0;
    }

    /**
     * Determine the total commission amount for all salespeople.
     * @return The total commission, rounded to two decimal places.
     */
    public double totalCommission() {
        double total = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Salesperson) {
                Salesperson salesperson = (Salesperson) employee;
                total += salesperson.getSalesAmount() * salesperson.getCommissionPercentage();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers.
     * @return The total, rounded to two decimal places. Returns 0 if no shift workers.
     */
    public double totalHolidayPremiums() {
        double total = 0.0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                if (worker.isShiftWorker()) {
                    total += worker.getHolidayPremium();
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A map where the key is the Manager and the value is the count.
     */
    public java.util.Map<Manager, Integer> getSubordinateCounts() {
        java.util.Map<Manager, Integer> counts = new java.util.HashMap<>();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                counts.put(manager, manager.getSubordinates().size());
            }
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:57:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R2_EmployeeManagementSystem_sample4\src\FJC.java:7: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
