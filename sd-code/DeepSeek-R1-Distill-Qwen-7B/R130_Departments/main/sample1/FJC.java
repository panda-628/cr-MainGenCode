import java.util.*;

 class Office {
    private final String address;
    private final Department department;

public Office() {
    }
    public Office(String address, Department department) {
        this.address = address;
        this.department = department;
    }

    public String getAddress() {
        return address;
    }

    public Department getDepartment() {
        return department;
    }

    public void setHQ(Department newHQ) {
        this.department.setHQ(newHQ);
        this.department = newHQ.getDepartment();
        this.address = newHQ.getAddress();
    }

    public boolean isHQ() {
        return this.department.getHQ() == this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(address, department);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Office)) return false;
        Office other = (Office) obj;
        return Objects.equals(address, other.address) &&
                department == null ? other.department == null :
                department.equals(other.department);
    }
}

 class Employee {
    private final String name;
    private final Company company;

public Employee() {
    }
    public Employee(String name, Company company) {
        this.name = name;
        this.company = company;
    }

    public String getName() {
        return name;
    }

    public Company getCompany() {
        return company;
    }

    public void setManager(Employee newManager) {
        if (newManager != null && newManager.company == this.company) {
            this.manager = newManager;
        }
    }

    public boolean isManager() {
        return manager != null;
    }

    public void setManager(Employee manager) {
        if (manager == null) return;
        if (!isManager() && manager.company == this.company) {
            manager = null;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, company);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee)) return false;
        Employee other = (Employee) obj;
        return Objects.equals(name, other.name) && company.equals(other.company);
    }
}

 class Department {
    private final String name;
    private final Set<Office> offices;
    private final Employee manager;

public Department() {
        this.offices = new HashSet<>();
        this.manager = null;
    }
    public Department(String name) {
        this.name = name;
        this.offices = new HashSet<>();
        this.manager = null;
    }

    public String getName() {
        return name;
    }

    public Set<Office> getOffices() {
        return new HashSet<>(offices);
    }

    public Office getHQ() {
        return this.getHQ();
    }

    public void setHQ(Office office) {
        if (!office.isHQ()) {
            throw new IllegalStateException("Office is not a HQ.");
        }
        if (getHQ() != null) {
            throw new IllegalStateException("Department already has a HQ.");
        }
        this.hq = office;
    }

    public void setManager(Employee employee) {
        if (manager != null) {
            throw new IllegalStateException("Department already has a manager.");
        }
        if (!employee.company.equals(getCompany())) {
            throw new IllegalStateException("Manager must belong to the department.");
        }
        manager = employee;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, manager == null ? null : manager.hashCode(), offices.size());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Department)) return false;
        Department other = (Department) obj;
        return Objects.equals(name, other.name) &&
                Objects.equals(manager, other.manager) &&
                new HashSet<>(offices).equals(new HashSet<>(other.offices));
    }
}

 class Company {
    private final Set<Department> departments;
    private final Set<Employee> employees;

    public Company() {
        this.departments = new HashSet<>();
        this.employees = new HashSet<>();
    }

    public void assignHQ(Department department, Office office) {
        if (department.getHQ() != null) {
            throw new IllegalStateException("Department already has a HQ.");
        }
        if (!office.isHQ() || !office.getDepartment().equals(department)) {
            throw new IllegalStateException("Invalid office for HQ.");
        }
        department.setHQ(office);
        return true;
    }

    public boolean assignManager(Department department, Employee employee) {
        if (department.getManager() != null) {
            throw new IllegalStateException("Department already has a manager.");
        }
        if (!employee.company.equals(getCompany())) {
            throw new IllegalStateException("Manager must belong to this company.");
        }
        department.setManager(employee);
        return true;
    }

    public boolean deleteDepartment(Department department) {
        if (!department.getManager() != null) {
            throw new IllegalStateException("Cannot delete a department with a manager.");
        }
        if (!department.isAssignedHQ()) {
            throw new IllegalStateException("Cannot delete a department without a HQ.");
        }
        if (employees.containsAll(department.getEmployees())) {
            employees.removeAll(department.getEmployees());
        }
        for (Office office : department.getOffices()) {
            if (office.getDepartment() == department) {
                employees.remove(office.getManager());
            }
        }
        departments.remove(department);
        return true;
    }

    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    public List<Department> listUnmanagedDepartments() {
        List<Department> unmanaged = new ArrayList<>();
        for (Department d : departments) {
            if (d.hasManager()) {
                continue;
            }
            unmanaged.add(d);
        }
        if (unmanaged.isEmpty()) {
            return null;
        }
        return unmanaged;
    }

    @Override
    public int hashCode() {
        return Objects.hash(departments, employees);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Company)) return false;
        Company other = (Company) obj;
        return departments.equals(other.departments) &&
                employees.equals(other.employees);
    }
}

 class Util {
public Util() {
    }
    public static void main(String[] args) {
        // Example usage
        Company company = new Company();
        company.addDepartment(new Department("Marketing"));
        company.addDepartment(new Department("Sales"));
        company.addDepartment(new Department("HR"));
        // Add more departments and offices as needed
        // Assign HQ and managers as needed
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:34:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:73: 错误: 已在类 Employee中定义了方法 setManager(Employee)
    public void setManager(Employee manager) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:21: 错误: 不兼容的类型: Department无法转换为Office
        this.department.setHQ(newHQ);
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:22: 错误: 无法为 final 变量 department 分配值
        this.department = newHQ.getDepartment();
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:22: 错误: 找不到符号
        this.department = newHQ.getDepartment();
                               ^
  符号:   方法 getDepartment()
  位置: 类型为Department的变量 newHQ
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:23: 错误: 无法为 final 变量 address 分配值
        this.address = newHQ.getAddress();
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:23: 错误: 找不到符号
        this.address = newHQ.getAddress();
                            ^
  符号:   方法 getAddress()
  位置: 类型为Department的变量 newHQ
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:124: 错误: 找不到符号
        this.hq = office;
            ^
  符号: 变量 hq
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:131: 错误: company 在 Employee 中是 private 访问控制
        if (!employee.company.equals(getCompany())) {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:131: 错误: 找不到符号
        if (!employee.company.equals(getCompany())) {
                                     ^
  符号:   方法 getCompany()
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:134: 错误: 无法为 final 变量 manager 分配值
        manager = employee;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:65: 错误: 找不到符号
            this.manager = newManager;
                ^
  符号: 变量 manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:70: 错误: 找不到符号
        return manager != null;
               ^
  符号:   变量 manager
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:170: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:174: 错误: 找不到符号
        if (department.getManager() != null) {
                      ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:177: 错误: company 在 Employee 中是 private 访问控制
        if (!employee.company.equals(getCompany())) {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:177: 错误: 找不到符号
        if (!employee.company.equals(getCompany())) {
                                     ^
  符号:   方法 getCompany()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:185: 错误: 找不到符号
        if (!department.getManager() != null) {
                       ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:188: 错误: 找不到符号
        if (!department.isAssignedHQ()) {
                       ^
  符号:   方法 isAssignedHQ()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:191: 错误: 找不到符号
        if (employees.containsAll(department.getEmployees())) {
                                            ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:192: 错误: 找不到符号
            employees.removeAll(department.getEmployees());
                                          ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:196: 错误: 找不到符号
                employees.remove(office.getManager());
                                       ^
  符号:   方法 getManager()
  位置: 类型为Office的变量 office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:204: 错误: 找不到符号
        return department.getManager() != null;
                         ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:210: 错误: 找不到符号
            if (d.hasManager()) {
                 ^
  符号:   方法 hasManager()
  位置: 类型为Department的变量 d
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:240: 错误: 找不到符号
        company.addDepartment(new Department("Marketing"));
               ^
  符号:   方法 addDepartment(Department)
  位置: 类型为Company的变量 company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:241: 错误: 找不到符号
        company.addDepartment(new Department("Sales"));
               ^
  符号:   方法 addDepartment(Department)
  位置: 类型为Company的变量 company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:242: 错误: 找不到符号
        company.addDepartment(new Department("HR"));
               ^
  符号:   方法 addDepartment(Department)
  位置: 类型为Company的变量 company
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
26 个错误
=== END COMPILE LOG ===*/
