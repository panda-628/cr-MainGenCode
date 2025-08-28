import java.util.HashSet;
import java.util.Set;

 class Company {
    private final Set<Department> departments;
    private final Set<Office> offices;
    private final Set<Employee> employees;

    public Company() {
        this.departments = new HashSet<>();
        this.offices = new HashSet<>();
        this.employees = new HashSet<>();
    }

    public void assignHQ(Office office, Department department) {
        if (department.getHQ() != null) {
            return false;
        }
        for (Office off : department.getOffices()) {
            if (off.getId() == office.getId()) {
                department.setHQ(office);
                return true;
            }
        }
        return false;
    }

    public void assignManager(Employee employee, Department department) {
        if (employee.getCompanyId() == null || !employees.contains(employee)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        for (Employee emp : department.getEmployees()) {
            if (emp.getId() == employee.getId()) {
                department.setManager(employee);
                return true;
            }
        }
        return false;
    }

    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        for (Office office : department.getOffices()) {
            if (offices.contains(office)) {
                offices.remove(office);
            }
        }
        for (Employee employee : department.getEmployees()) {
            if (employees.contains(employee)) {
                employees.remove(employee);
            }
        }
        departments.remove(department);
        return true;
    }

    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = new ArrayList<>();
        for (Department d : departments) {
            if (d.getManager() == null) {
                departmentsWithoutManager.add(d);
            }
        }
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }

    // Getters and setters for departments, offices, employees
}

 class Department {
    private final Office headquarters;
    private final Set<Office> offices;
    private final Employee manager;
    private final Set<Employee> employees;

public Department() {
    }
    public Office getHQ() {
        return headquarters;
    }

    public void setHQ(Office office) {
        this.hq = office;
    }

    public final Set<Office> getOffices() {
        return offices;
    }

    public void addOffice(Office office) {
        if (offices.contains(office)) {
            return;
        }
        offices.add(office);
    }

    public final Set<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        if (employees.contains(employee)) {
            return;
        }
        employees.add(employee);
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee employee) {
        this.manager = employee;
    }
}

 class Office {
    private final String id;
    private final Company company;
    private final Department department;

public Office() {
    }
    public Office(String id, Company company, Department department) {
        this.id = id;
        this.company = company;
        this.department = department;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

 class Employee {
    private final String id;
    private final String name;

public Employee() {
    }
    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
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
}
/*=== COMPILE LOG ===
2025-06-29 17:34:47
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:66: 错误: 找不到符号
    public List<Department> listDepartmentsWithoutManager() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:17: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:22: 错误: 不兼容的类型: 意外的返回值
                return true;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:25: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:29: 错误: 找不到符号
        if (employee.getCompanyId() == null || !employees.contains(employee)) {
                    ^
  符号:   方法 getCompanyId()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:30: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:33: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:38: 错误: 不兼容的类型: 意外的返回值
                return true;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:41: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:67: 错误: 找不到符号
        List<Department> departmentsWithoutManager = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:67: 错误: 找不到符号
        List<Department> departmentsWithoutManager = new ArrayList<>();
                                                         ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:90: 错误: 找不到符号
        this.hq = office;
            ^
  符号: 变量 hq
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:120: 错误: 无法为 final 变量 manager 分配值
        this.manager = employee;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:140: 错误: 无法为 final 变量 id 分配值
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:148: 错误: 无法为 final 变量 company 分配值
        this.company = company;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:156: 错误: 无法为 final 变量 department 分配值
        this.department = department;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:174: 错误: 无法为 final 变量 id 分配值
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:182: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
18 个错误
=== END COMPILE LOG ===*/
