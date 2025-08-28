import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments;
    private List<Employee> employees;
    private List<Office> offices;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
        this.offices = new ArrayList<>();
    }

    public void addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        for (Office office : offices) {
            if (office.getHeadquarter() == department) {
                department.setHeadquarter(office);
                return true;
            }
        }
        return false;
    }

    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        for (Office office : department.getOffices()) {
            offices.remove(office);
        }
        if (department.getHeadquarter() != null) {
            offices.remove(department.getHeadquarter());
        }
        if (department.getManager() != null) {
            employees.remove(department.getManager());
        }
        return true;
    }

    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department d : departments) {
            if (d.getManager() == null) {
                result.add(d);
            }
        }
        return result.isEmpty() ? null : result;
    }

    public void addEmployee(Employee employee) {
        if (employees.contains(employee)) {
            return false;
        }
        employees.add(employee);
    }

    public boolean removeEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            return false;
        }
        employees.remove(employee);
        return true;
    }

    public void getDepartments() {
        return departments;
    }

    public void setDepartments(Iterable<Department> departments) {
        departments = (List<Department>) departments;
    }

    public void getEmployees() {
        return employees;
    }

    public void setEmployees(Iterable<Employee> employees) {
        employees = (List<Employee>) employees;
    }

    public void getOffices() {
        return offices;
    }

    public void setOffices(Iterable<Office> offices) {
        offices = (List<Office>) offices;
    }

    public Department getDepartmentByOffice(Office office) {
        return office.getHeadquarter();
    }

    public Office getOfficeByDepartment(Department department) {
        for (Office office : department.getOffices()) {
            return office;
        }
        return null;
    }

    public Employee getManager(Department department) {
        return department.getManager();
    }

    public void setManager(Department department, Employee employee) {
        department.setManager(employee);
    }

    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }
}

 class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    public Department() {
        this.offices = new ArrayList<>();
        this.headquarter = null;
        this.manager = null;
    }

    public void addOffice(Office office) {
        if (offices.contains(office)) {
            return false;
        }
        offices.add(office);
    }

    public boolean removeOffice(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        offices.remove(office);
        return true;
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public void setHeadquarter(Office office) {
        headquarter = office;
    }

    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(Iterable<Office> offices) {
        offices = (List<Office>) offices;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee employee) {
        manager = employee;
    }

    public boolean hasManager() {
        return manager != null;
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public void setHeadquarter(Office office) {
        headquarter = office;
    }
}

 class Office {
    private Department headquarter;

    public Office() {
    }

    public void setHeadquarter(Department department) {
        headquarter = department;
    }

    public Department getHeadquarter() {
        return headquarter;
    }

    public void removeHeadquarter(Department department) {
        if (headquarter != null && headquarter.getHeadquarter() == department) {
            headquarter = null;
        }
    }

    public boolean isHeadquarter(Department department) {
        return headquarter != null && headquarter.getHeadquarter() == department;
    }

    public void setHeadquarterNull() {
        headquarter = null;
    }

    public boolean isHeadquarterNull() {
        return headquarter == null;
    }

    public void getHeadquarters() {
        return headquarter;
    }

    public void setHeadquarters(Department department) {
        headquarter = department;
    }
}

 class Employee {
    private String name;
    private String email;

    public Employee() {
    }

    public void addString(String string) {
        if (name == null) {
            name = string;
        } else if (email == null) {
            email = string;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null) {
            name = "";
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null) {
            email = "";
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:08:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:173: 错误: 已在类 Department中定义了方法 getHeadquarter()
    public Office getHeadquarter() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:177: 错误: 已在类 Department中定义了方法 setHeadquarter(Office)
    public void setHeadquarter(Office office) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:17: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:23: 错误: 不兼容的类型: 意外的返回值
                return true;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:26: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:58: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:72: 错误: 不兼容的类型: 意外的返回值
        return departments;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:80: 错误: 不兼容的类型: 意外的返回值
        return employees;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:88: 错误: 不兼容的类型: 意外的返回值
        return offices;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:132: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:197: 错误: 不可比较的类型: Office和Department
        if (headquarter != null && headquarter.getHeadquarter() == department) {
                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:203: 错误: 不可比较的类型: Office和Department
        return headquarter != null && headquarter.getHeadquarter() == department;
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample10\src\FJC.java:215: 错误: 不兼容的类型: 意外的返回值
        return headquarter;
               ^
13 个错误
=== END COMPILE LOG ===*/
