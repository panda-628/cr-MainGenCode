import java.util.*;

 class Employee {
    private final String name;
    private final Date dob;
    private final String si;
    private final Department department;
    private final Position position;
    private final double weeklyHours;
    private final double hourlyRate;
    private final boolean isShiftWorker;
    private final double holidayPremium;

public Employee() {
    }
    public Employee(String name, Date dob, String si, Department department, Position position, double weeklyHours, double hourlyRate, boolean isShiftWorker, double holidayPremium) {
        this.name = name;
        this.dob = dob;
        this.si = si;
        this.department = department;
        this.position = position;
        this.weeklyHours = weeklyHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        this.holidayPremium = holidayPremium;
    }

    public String getName() { return name; }
    public String dob() { return dob; }
    public String si() { return si; }
    public Department getDepartment() { return department; }
    public Position getPosition() { return position; }
    public void setName(String name) { this.name = name; }
    public void setDob(Date dob) { this.dob = dob; }
    public void setSi(String si) { this.si = si; }
    public void setDepartment(Department department) { this.department = department; }
    public void setPosition(Position position) { this.position = position; }
    public void setIsShiftWorker(boolean isShiftWorker) { this.isShiftWorker = isShiftWorker; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }
}

 class Position {
    private final String position;

    public Position(String position) { this.position = position; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
}

 class Subordinate extends Employee {
    private final Position position;
    private final Set<Employee> employees;

public Subordinate() {
    }
    public Subordinate(Position position, Set<Employee> employees) {
        this.position = position;
        this.employees = employees;
    }

    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
    public Set<Employee> getEmployees() { return employees; }
    public void setEmployees(Set<Employee> employees) { this.employees = employees; }
}

 class Department {
    private final Subordinate manager;
    private final Set<Employee> employees;

public Department() {
    }
    public Department(Subordinate manager, Set<Employee> employees) {
        this.manager = manager;
        this.employees = employees;
    }

    public Subordinate getManager() { return manager; }
    public void setManager(Subordinate manager) { this.manager = manager; }
    public Set<Employee> getEmployees() { return employees; }
    public void setEmployees(Set<Employee> employees) { this.employees = employees; }
}

 class Company {
    private final Map<String, Department> departments = new HashMap<>();
    private final Set<Subordinate> allManagers = new HashSet<>();

    public Company() {
        // Initialize departments
        departments.put("delivery", new Department(new Subordinate(Position.MANAGER, new HashSet<>()), new HashSet<>()));
        departments.put("production", new Department(new Subordinate(Position.MANAGER, new HashSet<>()), new HashSet<>()));
        departments.put("sales", new Department(new Subordinate(Position.MANAGER, new HashSet<>()), new HashSet<>()));
    }

    public Department getDeliveryDepartment() {
        return departments.get("delivery");
    }

    public Department getDepartment(String name) {
        return departments.computeIfAbsent(name, d -> new Department(new Subordinate(Position.MANAGER, new HashSet<>()), new HashSet<>()));
    }

    public Set<Subordinate> getAllManagers() {
        return new HashSet<>(allManagers);
    }

    public void removeManager(Subordinate manager) {
        allManagers.remove(manager);
        for (Employee e : manager.getEmployees()) {
            String managerId = manager.getManager().getPosition();
            String managerName = manager.getName();
            String managerPhones = "";
            for (String phone : e.getPhone()) {
                managerPhones += phone + " ";
            }
            managerPhones = managerPhones.trim();
            String managerEmail = manager.getEmail();
            manager.remove(e);
            e.setManager(null);
            employees.remove(e);
        }
    }

    public double totalSalary() {
        double total = 0;
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
            total += e.calculateSalary();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double averageWorkingHours() {
        List<Employee> workersInDelivery = new ArrayList<>();
        for (Employee e : departments.get("delivery").getEmployees()) {
            if (e.position == Position.WORKER && e.getDepartment() == getDeliveryDepartment()) {
                workersInDelivery.add(e);
            }
        }
        double sum = 0;
        for (Employee e : workersInDelivery) {
            sum += e.getWeeklyHours();
        }
        if (workersInDelivery.isEmpty()) {
            return 0.0;
        }
        return Math.round(sum * 100.0) / 100.0;
    }

    public double totalCommission() {
        double total = 0;
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
            if (e.position == Position.SALESPERSON) {
                total += e.calculateSalary();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double totalHolidayPremium() {
        double total = 0;
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
            if (e.position == Position.WORKER && e.getDepartment() == getDeliveryDepartment()) {
                total += e.getHolidayPremium();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public int numberOfSubordinates() {
        return getDeliveryDepartment().employees.size();
    }

    private double calculateSalary(Employee e) {
        if (e.position == Position.MANAGER) {
            return e.getFixedSalary();
        } else if (e.position == Position.WORKER) {
            return e.getWeeklyHours() * e.getHourlyRate() + e.getHolidayPremium();
        } else if (e.position == Position.SALESPERSON) {
            return e.getFixedSalary() + (e.getAmountOfSales() * e.getCommissionPercentage());
        }
        return 0.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:04:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:27: 错误: 不兼容的类型: Date无法转换为String
    public String dob() { return dob; }
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:31: 错误: 无法为 final 变量 name 分配值
    public void setName(String name) { this.name = name; }
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:32: 错误: 无法为 final 变量 dob 分配值
    public void setDob(Date dob) { this.dob = dob; }
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:33: 错误: 无法为 final 变量 si 分配值
    public void setSi(String si) { this.si = si; }
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:34: 错误: 无法为 final 变量 department 分配值
    public void setDepartment(Department department) { this.department = department; }
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:35: 错误: 无法为 final 变量 position 分配值
    public void setPosition(Position position) { this.position = position; }
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:36: 错误: 无法为 final 变量 isShiftWorker 分配值
    public void setIsShiftWorker(boolean isShiftWorker) { this.isShiftWorker = isShiftWorker; }
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:37: 错误: 无法为 final 变量 holidayPremium 分配值
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:73: 错误: 无法为 final 变量 manager 分配值
    public void setManager(Subordinate manager) { this.manager = manager; }
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:75: 错误: 无法为 final 变量 employees 分配值
    public void setEmployees(Set<Employee> employees) { this.employees = employees; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:45: 错误: 无法为 final 变量 position 分配值
    public void setPosition(String position) { this.position = position; }
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:52: 错误: 无法将类 Employee中的构造器 Employee应用到给定类型;
    public Subordinate(Position position, Set<Employee> employees) {
                                                                   ^
  需要: String,Date,String,Department,Position,double,double,boolean,double
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:58: 错误: 无法为 final 变量 position 分配值
    public void setPosition(Position position) { this.position = position; }
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:60: 错误: 无法为 final 变量 employees 分配值
    public void setEmployees(Set<Employee> employees) { this.employees = employees; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:84: 错误: 找不到符号
        departments.put("delivery", new Department(new Subordinate(Position.MANAGER, new HashSet<>()), new HashSet<>()));
                                                                           ^
  符号:   变量 MANAGER
  位置: 类 Position
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:85: 错误: 找不到符号
        departments.put("production", new Department(new Subordinate(Position.MANAGER, new HashSet<>()), new HashSet<>()));
                                                                             ^
  符号:   变量 MANAGER
  位置: 类 Position
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:86: 错误: 找不到符号
        departments.put("sales", new Department(new Subordinate(Position.MANAGER, new HashSet<>()), new HashSet<>()));
                                                                        ^
  符号:   变量 MANAGER
  位置: 类 Position
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:94: 错误: 找不到符号
        return departments.computeIfAbsent(name, d -> new Department(new Subordinate(Position.MANAGER, new HashSet<>()), new HashSet<>()));
                                                                                             ^
  符号:   变量 MANAGER
  位置: 类 Position
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:104: 错误: 找不到符号
            String managerId = manager.getManager().getPosition();
                                      ^
  符号:   方法 getManager()
  位置: 类型为Subordinate的变量 manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:107: 错误: 找不到符号
            for (String phone : e.getPhone()) {
                                 ^
  符号:   方法 getPhone()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:111: 错误: 找不到符号
            String managerEmail = manager.getEmail();
                                         ^
  符号:   方法 getEmail()
  位置: 类型为Subordinate的变量 manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:112: 错误: 找不到符号
            manager.remove(e);
                   ^
  符号:   方法 remove(Employee)
  位置: 类型为Subordinate的变量 manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:113: 错误: 找不到符号
            e.setManager(null);
             ^
  符号:   方法 setManager(<空值>)
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:114: 错误: 找不到符号
            employees.remove(e);
            ^
  符号:   变量 employees
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:120: 错误: employees 在 Department 中是 private 访问控制
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
                                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:120: 错误: 不兼容的类型: 无法推断类型变量 R
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
                                                               ^
    (参数不匹配; lambda 表达式中的返回类型错误
      Set<Employee>无法转换为Stream<? extends R>)
  其中, R,T是类型变量:
    R扩展已在方法 <R>flatMap(Function<? super T,? extends Stream<? extends R>>)中声明的Object
    T扩展已在接口 Stream中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:120: 错误: 找不到符号
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
                                                                                          ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:121: 错误: 找不到符号
            total += e.calculateSalary();
                      ^
  符号:   方法 calculateSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:129: 错误: position 在 Employee 中是 private 访问控制
            if (e.position == Position.WORKER && e.getDepartment() == getDeliveryDepartment()) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:129: 错误: 找不到符号
            if (e.position == Position.WORKER && e.getDepartment() == getDeliveryDepartment()) {
                                      ^
  符号:   变量 WORKER
  位置: 类 Position
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:135: 错误: 找不到符号
            sum += e.getWeeklyHours();
                    ^
  符号:   方法 getWeeklyHours()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:145: 错误: employees 在 Department 中是 private 访问控制
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
                                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:145: 错误: 不兼容的类型: 无法推断类型变量 R
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
                                                               ^
    (参数不匹配; lambda 表达式中的返回类型错误
      Set<Employee>无法转换为Stream<? extends R>)
  其中, R,T是类型变量:
    R扩展已在方法 <R>flatMap(Function<? super T,? extends Stream<? extends R>>)中声明的Object
    T扩展已在接口 Stream中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:145: 错误: 找不到符号
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
                                                                                          ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:146: 错误: position 在 Employee 中是 private 访问控制
            if (e.position == Position.SALESPERSON) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:146: 错误: 找不到符号
            if (e.position == Position.SALESPERSON) {
                                      ^
  符号:   变量 SALESPERSON
  位置: 类 Position
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:147: 错误: 找不到符号
                total += e.calculateSalary();
                          ^
  符号:   方法 calculateSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:155: 错误: employees 在 Department 中是 private 访问控制
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
                                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:155: 错误: 不兼容的类型: 无法推断类型变量 R
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
                                                               ^
    (参数不匹配; lambda 表达式中的返回类型错误
      Set<Employee>无法转换为Stream<? extends R>)
  其中, R,T是类型变量:
    R扩展已在方法 <R>flatMap(Function<? super T,? extends Stream<? extends R>>)中声明的Object
    T扩展已在接口 Stream中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:155: 错误: 找不到符号
        for (Employee e : departments.values().stream().flatMap(d -> d.employees).collect(Collectors.toList())) {
                                                                                          ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:156: 错误: position 在 Employee 中是 private 访问控制
            if (e.position == Position.WORKER && e.getDepartment() == getDeliveryDepartment()) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:156: 错误: 找不到符号
            if (e.position == Position.WORKER && e.getDepartment() == getDeliveryDepartment()) {
                                      ^
  符号:   变量 WORKER
  位置: 类 Position
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:157: 错误: 找不到符号
                total += e.getHolidayPremium();
                          ^
  符号:   方法 getHolidayPremium()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:164: 错误: employees 在 Department 中是 private 访问控制
        return getDeliveryDepartment().employees.size();
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:168: 错误: position 在 Employee 中是 private 访问控制
        if (e.position == Position.MANAGER) {
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:168: 错误: 找不到符号
        if (e.position == Position.MANAGER) {
                                  ^
  符号:   变量 MANAGER
  位置: 类 Position
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:169: 错误: 找不到符号
            return e.getFixedSalary();
                    ^
  符号:   方法 getFixedSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:170: 错误: position 在 Employee 中是 private 访问控制
        } else if (e.position == Position.WORKER) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:170: 错误: 找不到符号
        } else if (e.position == Position.WORKER) {
                                         ^
  符号:   变量 WORKER
  位置: 类 Position
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:171: 错误: 找不到符号
            return e.getWeeklyHours() * e.getHourlyRate() + e.getHolidayPremium();
                    ^
  符号:   方法 getWeeklyHours()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:171: 错误: 找不到符号
            return e.getWeeklyHours() * e.getHourlyRate() + e.getHolidayPremium();
                                         ^
  符号:   方法 getHourlyRate()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:171: 错误: 找不到符号
            return e.getWeeklyHours() * e.getHourlyRate() + e.getHolidayPremium();
                                                             ^
  符号:   方法 getHolidayPremium()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:172: 错误: position 在 Employee 中是 private 访问控制
        } else if (e.position == Position.SALESPERSON) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:172: 错误: 找不到符号
        } else if (e.position == Position.SALESPERSON) {
                                         ^
  符号:   变量 SALESPERSON
  位置: 类 Position
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:173: 错误: 找不到符号
            return e.getFixedSalary() + (e.getAmountOfSales() * e.getCommissionPercentage());
                    ^
  符号:   方法 getFixedSalary()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:173: 错误: 找不到符号
            return e.getFixedSalary() + (e.getAmountOfSales() * e.getCommissionPercentage());
                                          ^
  符号:   方法 getAmountOfSales()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample6\src\FJC.java:173: 错误: 找不到符号
            return e.getFixedSalary() + (e.getAmountOfSales() * e.getCommissionPercentage());
                                                                 ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为Employee的变量 e
57 个错误
=== END COMPILE LOG ===*/
