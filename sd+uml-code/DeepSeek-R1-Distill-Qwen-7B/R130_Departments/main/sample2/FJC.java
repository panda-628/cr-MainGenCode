import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.utilSets.FSet;
import java.utilSets.streamFunctions;

 class Company {
    private final List<Department> departments;
    private final List<Employee> employees;

    public Company() {
        departments = new ArrayList<>();
        employees = new ArrayList<>();
    }

    @Precondition
    public boolean addDepartment(Department department) {
        if (department.getHeadquarters() != null) {
            return false;
        }
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    @Precondition
    public boolean deleteDepartment(Department department) {
        if (department == null || !departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        return true;
    }

    public boolean listDepartmentsWithoutManager() {
        List<Department> withoutManager = new ArrayList<>();
        for (Department d : departments) {
            if (d.getManager() == null) {
                withoutManager.add(d);
            }
        }
        return withoutManager != null ? withoutManager : null;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public boolean assignManager(Employee employee, Department department) {
        if (employee == null || department == null) {
            return false;
        }
        if (employees.contains(employee)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        employees.add(employee);
        return true;
    }

    public boolean hasManager() {
        return department.getManager() != null;
    }

    public List<Department> getDepartments() {
        return departments;
    }
}

 class Department {
    private final List<Office> offices;
    private final Office headquarter;

    public Department(Office headquarter, List<Office> offices) {
        this.headquarter = headquarter;
        this.offices = offices;
    }

    @Precondition
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (headquarter != null || offices.contains(office)) {
            return false;
        }
        if (offices.contains(office)) {
            return false;
        }
        offices.add(office);
        headquarter = office;
        return true;
    }

    public boolean hasManager() {
        return headquarter != null;
    }

    public void deleteEmployee(Employee employee) {
        if (manager == null) {
            return;
        }
        if (employees.contains(employee)) {
            employees.remove(employee);
        }
    }

    public void deleteOffice(Office office) {
        if (headquarter == null) {
            return;
        }
        if (offices.contains(office)) {
            offices.remove(office);
        }
    }

    public List<Office> getDepartments() {
        return offices;
    }
}

 class Office {
    private final Set<Department> departments;
    private final Department headquarter;

    public Office(Department headquarter) {
        this.headquarter = headquarter;
        this.departments.add(headquarter);
    }

    public boolean assignHeadquarter(Department newHeadquarter) {
        if (headquarter != null) {
            return false;
        }
        if (!headquarterSet.contains(newHeadquarter)) {
            return false;
        }
        if (headquarter != null && headquarterSet.contains(headquarter)) {
            headquarterSet.remove(headquarter);
        }
        headquarter = newHeadquarter;
        headquarterSet.add(headquarter);
        return true;
    }

    public Department getHeadquarters() {
        return headquarter != null ? headquarter : null;
    }

    public Set<Department> getDepartments() {
        return departments;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:08:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:4: 错误: 程序包java.utilSets不存在
import java.utilSets.FSet;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:5: 错误: 程序包java.utilSets不存在
import java.utilSets.streamFunctions;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:9: 错误: 找不到符号
    private final List<Employee> employees;
                       ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:47: 错误: 找不到符号
    public List<Employee> getEmployees() {
                ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:51: 错误: 找不到符号
    public boolean assignManager(Employee employee, Department department) {
                                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:101: 错误: 找不到符号
    public void deleteEmployee(Employee employee) {
                               ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:125: 错误: 找不到符号
    private final Set<Department> departments;
                  ^
  符号:   类 Set
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:152: 错误: 找不到符号
    public Set<Department> getDepartments() {
           ^
  符号:   类 Set
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:16: 错误: 找不到符号
    @Precondition
     ^
  符号:   类 Precondition
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:28: 错误: 找不到符号
    @Precondition
     ^
  符号:   类 Precondition
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:84: 错误: 找不到符号
    @Precondition
     ^
  符号:   类 Precondition
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:18: 错误: 找不到符号
        if (department.getHeadquarters() != null) {
                      ^
  符号:   方法 getHeadquarters()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:40: 错误: 找不到符号
            if (d.getManager() == null) {
                 ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 d
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:44: 错误: 不兼容的类型: 条件表达式中的类型错误
        return withoutManager != null ? withoutManager : null;
                                        ^
    List<Department>无法转换为boolean
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:44: 错误: 不兼容的类型: 条件表达式中的类型错误
        return withoutManager != null ? withoutManager : null;
                                                         ^
    <空值>无法转换为boolean
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:58: 错误: 找不到符号
        if (department.getManager() != null) {
                      ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:67: 错误: 找不到符号
        return department.getManager() != null;
               ^
  符号:   变量 department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:93: 错误: 无法为 final 变量 headquarter 分配值
        headquarter = office;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:102: 错误: 找不到符号
        if (manager == null) {
            ^
  符号:   变量 manager
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:105: 错误: 找不到符号
        if (employees.contains(employee)) {
            ^
  符号:   变量 employees
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:106: 错误: 找不到符号
            employees.remove(employee);
            ^
  符号:   变量 employees
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:137: 错误: 找不到符号
        if (!headquarterSet.contains(newHeadquarter)) {
             ^
  符号:   变量 headquarterSet
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:140: 错误: 找不到符号
        if (headquarter != null && headquarterSet.contains(headquarter)) {
                                   ^
  符号:   变量 headquarterSet
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:141: 错误: 找不到符号
            headquarterSet.remove(headquarter);
            ^
  符号:   变量 headquarterSet
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:143: 错误: 无法为 final 变量 headquarter 分配值
        headquarter = newHeadquarter;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:144: 错误: 找不到符号
        headquarterSet.add(headquarter);
        ^
  符号:   变量 headquarterSet
  位置: 类 Office
26 个错误
=== END COMPILE LOG ===*/
