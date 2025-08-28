import java.util.ArrayList;
import java.util.List;

 class Headquarter {
    public Headquarter() {}
    public Headquarter(Headquarter headquarter) {}
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Headquarter that = (Headquarter) obj;
        return equals(that);
    }
    @Override
    public int hashCode() {
        int result = 17;
        result += getHeadquarter() != null ? getHeadquarter().hashCode() : 0;
        return result;
    }
}

 class Office implements Headquarter {
    private String name;
    private int buildingNumber;
    private int floor;
    private Headquarter headquarter;

    public Office() {
        this.name = "";
        this.buildingNumber = 0;
        this.floor = 0;
        this.headquarter = null;
    }

    public Office(String name, int buildingNumber, int floor) {
        this.name = name;
        this.buildingNumber = buildingNumber;
        this.floor = floor;
        this.headquarter = null;
    }

    public Headquarter getHeadquarter() {
        return headquarter;
    }

    public void setHeadquarter(Headquarter headquarter) {
        this.headquarter = headquarter;
    }

    public String getName() {
        return name;
    }

    public String getBuildingNumber() {
        return buildingNumber;
    }

    public int getFloor() {
        return floor;
    }
}

 class Employee {
    private String name;
    private String email;
    private List<Department> departmentsAssigned;

    public Employee() {
        this.name = "";
        this.email = "";
        this.departmentsAssigned = new ArrayList<>();
    }

    public Employee(String name, Headquarter headquarter) {
        this.name = name;
        this.email = "";
        this.headquarter = headquarter;
        this.departmentsAssigned.add(headquarter);
    }

    public Headquarter getHeadquarter() {
        return headquarter;
    }

    public void setHeadquarter(Headquarter headquarter) {
        if (headquarter == null) {
            return;
        }
        if (getHeadquarter() == headquarter) {
            return;
        }
        if (getHeadquarter() != null) {
            getHeadquarter().setHeadquarter(null);
        }
        setHeadquarter(headquarter);
    }

    public boolean hasManager() {
        return getHeadquarter() != null;
    }

    public void setManager(Employee manager) {
        if (manager == null) {
            return;
        }
        if (getManager() == manager) {
            return;
        }
        if (getManager() != null) {
            getManager().setManager(null);
        }
        setManager(manager);
    }

    public boolean delete() {
        return false;
    }

    public void removeFromDepartments() {
        for (Department department : getDepartmentsAssigned()) {
            department.removeAssigned(this);
        }
    }

    public List<Department> getDepartmentsAssigned() {
        return departmentsAssigned;
    }
}

 class Department {
    private List<Office> offices;
    private List<Employee> employees;
    private Headquarter headquarter;
    private Employee manager;

    public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
        this.headquarter = null;
        this.manager = null;
    }

    public Department(String name, Headquarter headquarter, List<Office> offices, List<Employee> employees) {
        this.name = name;
        this.headquarter = headquarter;
        this.employees = employees;
        this.offices = offices;
        this.manager = null;
    }

    public Headquarter getHeadquarter() {
        return headquarter;
    }

    public void setHeadquarter(Headquarter headquarter) {
        if (headquarter == null) {
            return;
        }
        if (getHeadquarter() == headquarter) {
            return;
        }
        if (getHeadquarter() != null) {
            getHeadquarter().setHeadquarter(null);
        }
        setHeadquarter(headquarter);
    }

    public boolean hasManager() {
        return manager != null;
    }

    public void assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office)) {
            if (getHeadquarter() != office) {
                setHeadquarter(office);
                return true;
            }
        }
        return false;
    }

    public boolean deleteOffice(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        if (getHeadquarter() == office) {
            setHeadquarter(null);
        }
        offices.remove(office);
        return true;
    }

    public boolean deleteEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            return false;
        }
        for (Employee e : getDepartmentsAssigned()) {
            if (e != manager) {
                e.getDepartmentsAssigned().removeAssigned(employee);
            }
        }
        employees.remove(employee);
        return true;
    }

    public boolean listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department d : departments) {
            if (d.getManager() == null) {
                result.add(d);
            }
        }
        return result.isEmpty() ? null : result;
    }

    public void removeManager(Employee employee) {
        for (Department d : departments) {
            if (d.getManager() == employee) {
                d.setManager(null);
                break;
            }
        }
    }
}

 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        departments = new ArrayList<>();
        employees = new ArrayList<>();
    }

    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }

        List<Office> officesToRemove = new ArrayList<>();
        for (Office office : department.getOffices()) {
            if (companies.getOffices().contains(office)) {
                officesToRemove.add(office);
            }
        }

        for (Office office : officesToRemove) {
            companies.getOffices().remove(office);
            office.setHeadquarter(null);
        }

        List<Employee> employeesToRemove = new ArrayList<>();
        if (department.getManager() != null) {
            employeesToRemove.addAll(department.getManager().getDepartmentsAssigned());
        }

        for (Employee employee : employeesToRemove) {
            if (companies.getEmployees().contains(employee)) {
                companies.getEmployees().remove(employee);
            }
            for (Department d : employee.getDepartmentsAssigned()) {
                d.removeAssigned(employee);
            }
        }

        departments.remove(department);
        return true;
    }

    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department d : departments) {
            if (d.getManager() == null) {
                result.add(d);
            }
        }
        return result;
    }

    public boolean getDepartmentsAssigned() {
        return departments;
    }

    public boolean setDepartmentsAssigned(List<Department> newDepartments) {
        departments = newDepartments;
        return true;
    }

    public boolean getEmployees() {
        return employees;
    }

    public boolean setEmployees(List<Employee> newEmployees) {
        employees = newEmployees;
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:08:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:22: 错误: 此处需要接口
 class Office implements Headquarter {
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:17: 错误: 找不到符号
        result += getHeadquarter() != null ? getHeadquarter().hashCode() : 0;
                  ^
  符号:   方法 getHeadquarter()
  位置: 类 Headquarter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:17: 错误: 找不到符号
        result += getHeadquarter() != null ? getHeadquarter().hashCode() : 0;
                                             ^
  符号:   方法 getHeadquarter()
  位置: 类 Headquarter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:55: 错误: 不兼容的类型: int无法转换为String
        return buildingNumber;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:77: 错误: 找不到符号
        this.headquarter = headquarter;
            ^
  符号: 变量 headquarter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:78: 错误: 不兼容的类型: Headquarter无法转换为Department
        this.departmentsAssigned.add(headquarter);
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:82: 错误: 找不到符号
        return headquarter;
               ^
  符号:   变量 headquarter
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:93: 错误: 找不到符号
            getHeadquarter().setHeadquarter(null);
                            ^
  符号:   方法 setHeadquarter(<空值>)
  位置: 类 Headquarter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:106: 错误: 找不到符号
        if (getManager() == manager) {
            ^
  符号:   方法 getManager()
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:109: 错误: 找不到符号
        if (getManager() != null) {
            ^
  符号:   方法 getManager()
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:110: 错误: 找不到符号
            getManager().setManager(null);
            ^
  符号:   方法 getManager()
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:121: 错误: 找不到符号
            department.removeAssigned(this);
                      ^
  符号:   方法 removeAssigned(Employee)
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:144: 错误: 找不到符号
        this.name = name;
            ^
  符号: 变量 name
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:163: 错误: 找不到符号
            getHeadquarter().setHeadquarter(null);
                            ^
  符号:   方法 setHeadquarter(<空值>)
  位置: 类 Headquarter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:174: 错误: 不可比较的类型: Headquarter和Office
            if (getHeadquarter() != office) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:175: 错误: 不兼容的类型: Office无法转换为Headquarter
                setHeadquarter(office);
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:176: 错误: 不兼容的类型: 意外的返回值
                return true;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:179: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:186: 错误: 不可比较的类型: Headquarter和Office
        if (getHeadquarter() == office) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:197: 错误: 找不到符号
        for (Employee e : getDepartmentsAssigned()) {
                          ^
  符号:   方法 getDepartmentsAssigned()
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:199: 错误: 找不到符号
                e.getDepartmentsAssigned().removeAssigned(employee);
                                          ^
  符号:   方法 removeAssigned(Employee)
  位置: 接口 List<Department>
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:208: 错误: 找不到符号
        for (Department d : departments) {
                            ^
  符号:   变量 departments
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:209: 错误: 找不到符号
            if (d.getManager() == null) {
                 ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 d
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:213: 错误: 不兼容的类型: 条件表达式中的类型错误
        return result.isEmpty() ? null : result;
                                  ^
    <空值>无法转换为boolean
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:213: 错误: 不兼容的类型: 条件表达式中的类型错误
        return result.isEmpty() ? null : result;
                                         ^
    List<Department>无法转换为boolean
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:217: 错误: 找不到符号
        for (Department d : departments) {
                            ^
  符号:   变量 departments
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:218: 错误: 找不到符号
            if (d.getManager() == employee) {
                 ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 d
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:219: 错误: 找不到符号
                d.setManager(null);
                 ^
  符号:   方法 setManager(<空值>)
  位置: 类型为Department的变量 d
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:249: 错误: 找不到符号
        for (Office office : department.getOffices()) {
                                       ^
  符号:   方法 getOffices()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:250: 错误: 找不到符号
            if (companies.getOffices().contains(office)) {
                ^
  符号:   变量 companies
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:256: 错误: 找不到符号
            companies.getOffices().remove(office);
            ^
  符号:   变量 companies
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:261: 错误: 找不到符号
        if (department.getManager() != null) {
                      ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:262: 错误: 找不到符号
            employeesToRemove.addAll(department.getManager().getDepartmentsAssigned());
                                               ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:266: 错误: 找不到符号
            if (companies.getEmployees().contains(employee)) {
                ^
  符号:   变量 companies
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:267: 错误: 找不到符号
                companies.getEmployees().remove(employee);
                ^
  符号:   变量 companies
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:270: 错误: 找不到符号
                d.removeAssigned(employee);
                 ^
  符号:   方法 removeAssigned(Employee)
  位置: 类型为Department的变量 d
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:281: 错误: 找不到符号
            if (d.getManager() == null) {
                 ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 d
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:289: 错误: 不兼容的类型: List<Department>无法转换为boolean
        return departments;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample4\src\FJC.java:298: 错误: 不兼容的类型: List<Employee>无法转换为boolean
        return employees;
               ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
39 个错误
=== END COMPILE LOG ===*/
