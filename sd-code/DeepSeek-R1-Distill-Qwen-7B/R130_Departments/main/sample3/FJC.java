import java.util.*;

 class Office {
    private final String name;
    private final boolean isHQ;
    private final Department department;
    private final Employee employee;

public Office() {
    }
    public Office(String name, boolean isHQ, Department department, Employee employee) {
        this.name = name;
        this.isHQ = isHQ;
        this.department = department;
        this.employee = employee;
    }

    public String getName() { return name; }
    public boolean isHQ() { return isHQ; }
    public Department getDepartment() { return department; }
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
}

 class Employee {
    private final String name;

public Employee() {
    }
    public Employee(String name) { this.name = name; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

 class Department {
    private final String name;
    private Employee manager;
    private Set<Office> offices;

public Department() {
        this.offices = new HashSet<>();
    }
    public Department(String name) {
        this.name = name;
        this.offices = new HashSet<>();
    }

    public String getName() { return name; }
    public Employee getManager() { return manager; }
    public void setManager(Employee manager) { this.manager = manager; }
    public Set<Office> getOffices() { return offices; }
    public void addOffice(Office office) { this.offices.add(office); }
    public void removeOffice(Office office) { this.offices.remove(office); }
    public boolean hasManager() { return manager != null; }
}

 class Company {
    private final Map<String, Department> departments;
    private final Map<String, Office> offices;
    private final Set<Employee> employees;
    private boolean hasHQ;

    public Company() {
        this.departments = new HashMap<>();
        this.offices = new HashMap<>();
        this.employees = new HashSet<>();
        this.hasHQ = false;
    }

    public void assignHQ(String departmentName, String officeName) {
        if (!hasHQ) {
            if (!departments.containsKey(departmentName)) {
                return false;
            }
            if (offices.containsKey(officeName)) {
                Office office = getOfficeByName(officeName);
                if (office.getDepartment().getName() != departmentName) {
                    return false;
                }
                // Set as HQ
                office.setHQ(true);
                return true;
            } else {
                return false;
            }
        } else {
            if (departments.containsKey(departmentName) && offices.containsKey(officeName)) {
                Office office = getOfficeByName(officeName);
                if (office.getDepartment().getName() != departmentName) {
                    return false;
                }
                // Remove from current HQ
                if (getOfficeByName(officeName).getDepartment().getHQ() == true) {
                    return false;
                }
                // Set as new HQ
                office.setHQ(true);
                return true;
            } else {
                return false;
            }
        }
    }

    public boolean isHQ(String departmentName) {
        return departments.containsKey(departmentName) && getOfficeByName(departments.get(departmentName).getHQOfficeName()).getHQ();
    }

    public void assignManager(String departmentName, String employeeName) {
        if (!departments.containsKey(departmentName)) {
            return false;
        }
        Employee employee = new Employee();
        employee.setName(employeeName);
        if (employees.contains(employee)) {
            if (departments.get(departmentName).getManager() == null) {
                // Already assigned manager, do nothing
                return false;
            } else {
                return false;
            }
        }
        if (departments.get(departmentName).getManager() != null) {
            return false;
        }
        // Assign manager
        departments.get(departmentName).setManager(employee);
        employees.add(employee);
        return true;
    }

    public boolean hasManager(String departmentName) {
        return departments.containsKey(departmentName) && departments.get(departmentName).getManager() != null;
    }

    public void deleteDepartment(String departmentName) {
        if (!departments.containsKey(departmentName)) {
            return false;
        }
        // Remove from departments
        Department department = departments.get(departmentName);
        if (!department.hasManager()) {
            return false;
        }
        // Remove HQ office
        if (getOfficeByName(department.getHQOfficeName()) != null) {
            Office office = getOfficeByName(department.getHQOfficeName());
            // Remove from offices
            if (offices.containsKey(office.getName())) {
                offices.remove(office.getName());
            }
            // Remove from employees
            if (employees.contains(office.getEmployee())) {
                employees.remove(office.getEmployee());
            }
        }
        // Remove from departments
        if (departments.remove(departmentName) != null) {
            return true;
        }
        return false;
    }

    public List<String> getUnmanagedDepartments() {
        List<String> unmanaged = new ArrayList<>();
        for (String departmentName : departments.keySet()) {
            if (!departments.get(departmentName).hasManager()) {
                unmanaged.add(departmentName);
            }
        }
        if (unmanaged.isEmpty()) {
            return null;
        }
        return unmanaged;
    }

    private String getOfficeByName(String name) {
        return this.offices.containsKey(name) ? this.offices.get(name) : null;
    }

    private String getDepartmentByName(String name) {
        return this.departments.containsKey(name) ? this.departments.get(name) : null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:34:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:20: 错误: 无法为 final 变量 employee 分配值
    public void setEmployee(Employee employee) { this.employee = employee; }
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:28: 错误: 无法为 final 变量 name 分配值
    public void setName(String name) { this.name = name; }
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:66: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:69: 错误: 不兼容的类型: String无法转换为Office
                Office office = getOfficeByName(officeName);
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:71: 错误: 不兼容的类型: 意外的返回值
                    return false;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:74: 错误: 找不到符号
                office.setHQ(true);
                      ^
  符号:   方法 setHQ(boolean)
  位置: 类型为Office的变量 office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:75: 错误: 不兼容的类型: 意外的返回值
                return true;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:77: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:81: 错误: 不兼容的类型: String无法转换为Office
                Office office = getOfficeByName(officeName);
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:83: 错误: 不兼容的类型: 意外的返回值
                    return false;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:86: 错误: 找不到符号
                if (getOfficeByName(officeName).getDepartment().getHQ() == true) {
                                               ^
  符号:   方法 getDepartment()
  位置: 类 String
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:87: 错误: 不兼容的类型: 意外的返回值
                    return false;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:90: 错误: 找不到符号
                office.setHQ(true);
                      ^
  符号:   方法 setHQ(boolean)
  位置: 类型为Office的变量 office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:91: 错误: 不兼容的类型: 意外的返回值
                return true;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:93: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:99: 错误: 找不到符号
        return departments.containsKey(departmentName) && getOfficeByName(departments.get(departmentName).getHQOfficeName()).getHQ();
                                                                                                         ^
  符号:   方法 getHQOfficeName()
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:104: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:106: 错误: 无法将类 Employee中的构造器 Employee应用到给定类型;
        Employee employee = new Employee();
                            ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:111: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:113: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:117: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:122: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:131: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:136: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:139: 错误: 找不到符号
        if (getOfficeByName(department.getHQOfficeName()) != null) {
                                      ^
  符号:   方法 getHQOfficeName()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:140: 错误: 找不到符号
            Office office = getOfficeByName(department.getHQOfficeName());
                                                      ^
  符号:   方法 getHQOfficeName()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:152: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:154: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:171: 错误: 不兼容的类型: 条件表达式中的类型错误
        return this.offices.containsKey(name) ? this.offices.get(name) : null;
                                                                ^
    Office无法转换为String
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample3\src\FJC.java:175: 错误: 不兼容的类型: 条件表达式中的类型错误
        return this.departments.containsKey(name) ? this.departments.get(name) : null;
                                                                        ^
    Department无法转换为String
30 个错误
=== END COMPILE LOG ===*/
