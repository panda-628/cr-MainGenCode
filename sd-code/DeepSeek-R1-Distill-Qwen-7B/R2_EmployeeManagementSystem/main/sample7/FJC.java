import java.util.ArrayList;
import java.util.List;

 class Employee {
    private String id;
    private String name;
    private String department;
    private String position;
    private double weeklyWorkingHours;
    private double hourlyRate;
    private String socialInsuranceNumber;
    private double salary;
    private double commissionPercentage;
    private double amountOfSales;
    private List<Employee> subordinates;

public Employee() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(double weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    public double getAmountOfSales() {
        return amountOfSales;
    }

    public void setAmountOfSales(double amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    public boolean isShiftWorker() {
        return position.equals("shift worker") && department.equals("delivery");
    }

    public boolean isSalesperson() {
        return position.equals("sales person");
    }

    public double computeSalary() {
        if (position.equals("manager")) {
            return salary;
        } else if (position.equals("sales person")) {
            return salary + (amountOfSales * commissionPercentage);
        } else if (position.equals("shift worker")) {
            return salary + (weeklyWorkingHours * hourlyRate) + (weeklyWorkingHours * hourlyRate * 0.15); // 15% holiday premium
        }
        return 0;
    }
}

 class Department {
    private String name;
    private Employee manager;

public Department() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public List<Employee> findManagers() {
        List<Employee> managers = new ArrayList<>();
        for (Employee employee : employeesList) {
            if (employee.getPosition().equals("manager")) {
                managers.add(employee);
            }
        }
        return managers;
    }
}

 class Manager extends Employee {
    public int getSubordinateCount() {
        return getSubordinates().size();
    }

    public void addSubordinate(Employee subordinate) {
        if (!isManager()) {
            setSubordinates(new ArrayList<>());
        }
        if (!subordinates.contains(subordinate)) {
            subordinates.add(subordinate);
        }
    }

    public boolean isManager() {
        return position.equals("manager");
    }
}

 class EmployeeManagementSystem {
    private List<Employee> employeesList;
    private List<Department> departmentsList;

    public EmployeeManagementSystem() {
        employeesList = new ArrayList<>();
        departmentsList = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employeesList.add(employee);
        String department = employee.getDepartment();
        Department departmentObj = new Department();
        departmentObj.setName(department);
        departmentObj.setManager(null);
        departmentsList.add(departmentObj);
    }

    public void addDepartment(Department department) {
        departmentsList.add(department);
    }

    public double totalSalary() {
        double total = 0.0;
        for (Employee employee : employeesList) {
            total += employee.computeSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double averageWorkingHours() {
        double total = 0.0;
        int count = 0;
        for (Employee employee : employeesList) {
            if (employee.isShiftWorker() && employee.getDepartment().equals("delivery")) {
                total += employee.getWeeklyWorkingHours();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return Math.round((total / count) * 100.0) / 100.0;
    }

    public double totalCommission() {
        double total = 0.0;
        for (Employee employee : employeesList) {
            if (employee.isSalesperson()) {
                total += employee.getAmountOfSales() * employee.getCommissionPercentage();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double totalHolidayPremium() {
        double total = 0.0;
        for (Employee employee : employeesList) {
            if (employee.isShiftWorker() && employee.getDepartment().equals("delivery")) {
                total += employee.getHolidayPremium();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public int[][] getSubordinateMatrix() {
        int[][] matrix = new int[departmentsList.size()][];
        for (int i = 0; i < departmentsList.size(); i++) {
            Department department = departmentsList.get(i);
            int count = department.getSubordinateCount();
            matrix[i] = new int[]{i, department.getName(), count};
        }
        return matrix;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:03:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:147: 错误: 找不到符号
        for (Employee employee : employeesList) {
                                 ^
  符号:   变量 employeesList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:165: 错误: subordinates 在 Employee 中是 private 访问控制
        if (!subordinates.contains(subordinate)) {
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:166: 错误: subordinates 在 Employee 中是 private 访问控制
            subordinates.add(subordinate);
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:171: 错误: position 在 Employee 中是 private 访问控制
        return position.equals("manager");
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:234: 错误: 找不到符号
                total += employee.getHolidayPremium();
                                 ^
  符号:   方法 getHolidayPremium()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:244: 错误: 找不到符号
            int count = department.getSubordinateCount();
                                  ^
  符号:   方法 getSubordinateCount()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample7\src\FJC.java:245: 错误: 不兼容的类型: String无法转换为int
            matrix[i] = new int[]{i, department.getName(), count};
                                                       ^
7 个错误
=== END COMPILE LOG ===*/
