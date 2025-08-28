import java.util.*;

class Company {
    private Set<Department> departments;
    private Set<Office> offices;

    public Company() {
        this.departments = new HashSet<>();
        this.offices = new HashSet<>();
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(Set<Department> departments) {
        this.departments = departments;
    }

    public Set<Office> getOffices() {
        return offices;
    }

    public void setOffices(Set<Office> offices) {
        this.offices = offices;
    }

    public boolean assignHQ(Department department, Office office) {
        if (!getDepartments().contains(department)) {
            return false;
        }
        if (office != null && getDepartments().contains(department)) {
            if (office == getDepartments().iterator().next()) {
                return true;
            }
        }
        return false;
    }

    public boolean assignManager(Employee employee, Department department) {
        if (employee == null || department.getManager() != null) {
            return false;
        }
        if (getCompany().getEmployees().contains(employee)) {
            department.setManager(employee);
            return true;
        }
        return false;
    }

    public boolean deleteDepartment(Department department) {
        if (!getDepartments().contains(department)) {
            return false;
        }
        if (department.getHq() != null) {
            return false;
        }
        Office headquarters = department.getHq();
        if (headquarters != null) {
            getOffices().remove(headquarters);
            Set<Office> officesToRemove = new HashSet<>();
            for (Office office : getOffices()) {
                if (office.getHq() == department) {
                    officesToRemove.add(office);
                }
            }
            for (Office office : officesToRemove) {
                getOffices().remove(office);
                for (Department d : office.getDepartments()) {
                    if (d == department) {
                        getDepartments().remove(d);
                    }
                }
            }
        }
        if (department.getManager() != null) {
            getEmployees().remove(department.getManager());
        }
        getDepartments().remove(department);
        return true;
    }

    public Set<Department> listUnmanagedDepartments() {
        Set<Department> unmanaged = new HashSet<>();
        for (Department d : getDepartments()) {
            if (d.getManager() == null) {
                unmanaged.add(d);
            }
        }
        if (unmanaged.isEmpty()) {
            return null;
        } else {
            return unmanaged;
        }
    }

    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    public boolean managerAssigned(Department department) {
        return department.getManager() != null;
    }
}

class Department {
    private String name;
    private Office headquarters;
    private Set<Office> offices;
    private Employee manager;

public Department() {
        this.offices = new HashSet<>();
    }
    public Department(String name) {
        this.name = name;
        this.offices = new HashSet<>();
    }

    public Set<Office> getOffices() {
        return offices;
    }

    public void setOffices(Set<Office> offices) {
        this.offices = offices;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Office getHQ() {
        return headquarters;
    }

    public void setHQ(Office office) {
        this.headquarters = office;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee employee) {
        this.manager = employee;
    }

    public boolean hasManager() {
        return manager != null;
    }

    public boolean managerAssigned() {
        return manager != null;
    }
}

class Office {
    private String name;
    private Department headquarters;
    private Set<Department> departments;

public Office() {
        this.hq = null;
        this.departments = new HashSet<>();
    }
    public Office(String name) {
        this.name = name;
        this.hq = null;
        this.departments = new HashSet<>();
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(Set<Department> departments) {
        this.departments = departments;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Office getHQ() {
        return headquarters;
    }

    public void setHQ(Office office) {
        this.hq = office;
    }

    public boolean hasHQ() {
        return headquarters != null;
    }

    public boolean hasDepartments() {
        return departments.size() > 0;
    }
}

class Employee {
    private String name;
    private Set<Department> managedDepartments;

public Employee() {
        this.managedDepartments = new HashSet<>();
    }
    public Employee(String name) {
        this.name = name;
        this.managedDepartments = new HashSet<>();
    }

    public Set<Department> getManagedDepartments() {
        return managedDepartments;
    }

    public void setManagedDepartments(Set<Department> departments) {
        this.managedDepartments = departments;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:35:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:33: 错误: 不可比较的类型: Office和Department
            if (office == getDepartments().iterator().next()) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:44: 错误: 找不到符号
        if (getCompany().getEmployees().contains(employee)) {
            ^
  符号:   方法 getCompany()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:55: 错误: 找不到符号
        if (department.getHq() != null) {
                      ^
  符号:   方法 getHq()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:58: 错误: 找不到符号
        Office headquarters = department.getHq();
                                        ^
  符号:   方法 getHq()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:63: 错误: 找不到符号
                if (office.getHq() == department) {
                          ^
  符号:   方法 getHq()
  位置: 类型为Office的变量 office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:77: 错误: 找不到符号
            getEmployees().remove(department.getManager());
            ^
  符号:   方法 getEmployees()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:165: 错误: 找不到符号
        this.hq = null;
            ^
  符号: 变量 hq
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:186: 错误: 不兼容的类型: Department无法转换为Office
        return headquarters;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:190: 错误: 找不到符号
        this.hq = office;
            ^
  符号: 变量 hq
9 个错误
=== END COMPILE LOG ===*/
