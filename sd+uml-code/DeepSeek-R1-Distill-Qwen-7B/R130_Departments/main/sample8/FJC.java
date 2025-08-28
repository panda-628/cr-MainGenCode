import java.util.ArrayList;
import java.util.List;

public abstract class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public boolean addDepartment(Department d) {
        if (!departments.add(d)) {
            return false;
        }
        return true;
    }

    public boolean deleteDepartment(Department d) {
        return departments.remove(d);
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Office> getDepartmentsWithoutManager() {
        List<Department> list = new ArrayList<>();
        for (Department d : departments) {
            if (!d.hasManager()) {
                list.add(d);
            }
        }
        return list;
    }

    public List<Department> listDepartmentsWithoutManager() {
        List<Department> list = getDepartmentsWithoutManager();
        if (list.isEmpty()) {
            return null;
        }
        return list;
    }

    public boolean assignManager(Employee e, Department d) {
        if (d.hasManager()) {
            return false;
        }
        if (!employees.contains(e)) {
            return false;
        }
        d.setManager(e);
        employees.add(e);
        return true;
    }

    public boolean hasManager() {
        return departments.stream().anyMatch(d -> d.hasManager());
    }
}

class Department implements java.io.Serializable {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    public Department(Office headq, Employee manager, List<Office> offices) {
        this.headquarter = headq;
        this.manager = manager;
        this.offices = offices;
    }

    public void assignOfficeAsHeadquarters(Office o) {
        if (o != null && headquarter != null) {
            headquarter = o;
        }
    }

    public boolean hasManager() {
        return manager != null;
    }

    public boolean deleteEmployee(Employee e) {
        if (e == null || !employees.contains(e)) {
            return false;
        }
        employees.remove(e);
        return true;
    }

    public boolean deleteOffice(Office o) {
        if (o == null || !offices.contains(o)) {
            return false;
        }
        offices.remove(o);
        if (headquarter != null) {
            headquarter.setHeadquarter(null);
        }
        return true;
    }

    public java.util.List<Office> getDepartmentsWithoutManager() {
        List<Department> list = new ArrayList<>();
        for (Department d : departments) {
            if (!d.hasManager()) {
                list.add(d);
            }
        }
        return list;
    }

    public java.util.List<Office> listDepartmentsWithoutManager() {
        List<Department> list = getDepartmentsWithoutManager();
        if (list.isEmpty()) {
            return null;
        }
        return list;
    }

    public boolean assignOfficeAsHeadquarters(Office o) {
        if (o != null && headquarter != null) {
            headquarter = o;
        }
    }

    public void setHeadquarter(Office o) {
        if (headquarter != null) {
            headquarter.setHeadquarter(o);
        }
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public java.util.List<Office> getDepartmentsWithoutManager() {
        List<Department> list = new ArrayList<>();
        for (Department d : departments) {
            if (!d.hasManager()) {
                list.add(d);
            }
        }
        return list;
    }

    public java.util.List<Office> listDepartmentsWithoutManager() {
        List<Department> list = getDepartmentsWithoutManager();
        if (list.isEmpty()) {
            return null;
        }
        return list;
    }

    public boolean deleteOffice(Office o) {
        if (o == null || !offices.contains(o)) {
            return false;
        }
        offices.remove(o);
        if (headquarter != null) {
            headquarter.setHeadquarter(null);
        }
        return true;
    }

    public boolean hasManager() {
        return manager != null;
    }

    public java.util.List<Office> getDepartmentsWithoutManager() {
        List<Department> list = new ArrayList<>();
        for (Department d : departments) {
            if (!d.hasManager()) {
                list.add(d);
            }
        }
        return list;
    }

    public java.util.List<Office> listDepartmentsWithoutManager() {
        List<Department> list = getDepartmentsWithoutManager();
        if (list.isEmpty()) {
            return null;
        }
        return list;
    }

    public boolean assignManager(Employee e, Department d) {
        if (d.hasManager()) {
            return false;
        }
        if (!employees.contains(e)) {
            return false;
        }
        d.setManager(e);
        employees.add(e);
        return true;
    }

    public boolean hasManager() {
        return departments.stream().anyMatch(d -> d.hasManager());
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:08:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:4: 错误: 类 Company 是公共的, 应在名为 Company.java 的文件中声明
public abstract class Company {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees;
                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:28: 错误: 找不到符号
    public List<Employee> getEmployees() {
                ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:32: 错误: 找不到符号
    public List<Office> getDepartmentsWithoutManager() {
                ^
  符号:   类 Office
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:50: 错误: 找不到符号
    public boolean assignManager(Employee e, Department d) {
                                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:68: 错误: 找不到符号
    private List<Office> offices;
                 ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:69: 错误: 找不到符号
    private Office headquarter;
            ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:70: 错误: 找不到符号
    private Employee manager;
            ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:72: 错误: 找不到符号
    public Department(Office headq, Employee manager, List<Office> offices) {
                      ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:72: 错误: 找不到符号
    public Department(Office headq, Employee manager, List<Office> offices) {
                                    ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:72: 错误: 找不到符号
    public Department(Office headq, Employee manager, List<Office> offices) {
                                                           ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:78: 错误: 找不到符号
    public void assignOfficeAsHeadquarters(Office o) {
                                           ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:88: 错误: 找不到符号
    public boolean deleteEmployee(Employee e) {
                                  ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:96: 错误: 找不到符号
    public boolean deleteOffice(Office o) {
                                ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:107: 错误: 找不到符号
    public java.util.List<Office> getDepartmentsWithoutManager() {
                          ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:117: 错误: 找不到符号
    public java.util.List<Office> listDepartmentsWithoutManager() {
                          ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:125: 错误: 找不到符号
    public boolean assignOfficeAsHeadquarters(Office o) {
                                              ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:131: 错误: 找不到符号
    public void setHeadquarter(Office o) {
                               ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:137: 错误: 找不到符号
    public Office getHeadquarter() {
           ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:141: 错误: 找不到符号
    public Employee getManager() {
           ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:145: 错误: 找不到符号
    public java.util.List<Office> getDepartmentsWithoutManager() {
                          ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:155: 错误: 找不到符号
    public java.util.List<Office> listDepartmentsWithoutManager() {
                          ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:163: 错误: 找不到符号
    public boolean deleteOffice(Office o) {
                                ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:174: 错误: 已在类 Department中定义了方法 hasManager()
    public boolean hasManager() {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:178: 错误: 找不到符号
    public java.util.List<Office> getDepartmentsWithoutManager() {
                          ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:188: 错误: 找不到符号
    public java.util.List<Office> listDepartmentsWithoutManager() {
                          ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:196: 错误: 找不到符号
    public boolean assignManager(Employee e, Department d) {
                                 ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:208: 错误: 已在类 Department中定义了方法 hasManager()
    public boolean hasManager() {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:89: 错误: 找不到符号
        if (e == null || !employees.contains(e)) {
                          ^
  符号:   变量 employees
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:92: 错误: 找不到符号
        employees.remove(e);
        ^
  符号:   变量 employees
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:109: 错误: 找不到符号
        for (Department d : departments) {
                            ^
  符号:   变量 departments
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:118: 错误: 对getDepartmentsWithoutManager的引用不明确
        List<Department> list = getDepartmentsWithoutManager();
                                ^
  Department 中的方法 getDepartmentsWithoutManager() 和 Department 中的方法 getDepartmentsWithoutManager() 都匹配
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:147: 错误: 找不到符号
        for (Department d : departments) {
                            ^
  符号:   变量 departments
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:156: 错误: 对getDepartmentsWithoutManager的引用不明确
        List<Department> list = getDepartmentsWithoutManager();
                                ^
  Department 中的方法 getDepartmentsWithoutManager() 和 Department 中的方法 getDepartmentsWithoutManager() 都匹配
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:180: 错误: 找不到符号
        for (Department d : departments) {
                            ^
  符号:   变量 departments
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:189: 错误: 对getDepartmentsWithoutManager的引用不明确
        List<Department> list = getDepartmentsWithoutManager();
                                ^
  Department 中的方法 getDepartmentsWithoutManager() 和 Department 中的方法 getDepartmentsWithoutManager() 都匹配
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:200: 错误: 找不到符号
        if (!employees.contains(e)) {
             ^
  符号:   变量 employees
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:204: 错误: 找不到符号
        employees.add(e);
        ^
  符号:   变量 employees
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:209: 错误: 找不到符号
        return departments.stream().anyMatch(d -> d.hasManager());
               ^
  符号:   变量 departments
  位置: 类 Department
39 个错误
=== END COMPILE LOG ===*/
