import java.util.ArrayList;
import java.util.List;
import java.util.Set;

 class Employee {
    private final String name;

public Employee() {
    }
    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class Office {
    private final String name;
    private final List<Employee> employees;
    private final Department department;

public Office() {
        this.department = null;
        this.employees = new ArrayList<>();
    }
    public Office(String name) {
        this.name = name;
        this.department = null;
        this.employees = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setManager(Employee manager) {
        employees.add(manager);
    }

    public boolean hasManager() {
        return !employees.isEmpty();
    }
}

 class Department {
    private final String name;
    private Employee manager;
    private final List<Office> offices;

public Department() {
        this.manager = null;
        this.offices = new ArrayList<>();
    }
    public Department(String name) {
        this.name = name;
        this.manager = null;
        this.offices = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Employee> getManagers() {
        return Collections.singleton(manager);
    }

    public void setManager(Employee manager) {
        if (manager != null && manager.getDepartment() == this) {
            if (getOffices().contains(manager)) {
                getOffices().remove(manager);
            }
            manager.setDepartment(null);
            getOffices().add(manager);
        }
        this.manager = manager;
    }

    public boolean hasManager() {
        return manager != null;
    }
}

 class Company {
    private final Set<Department> departments;
    private final Set<Employee> employees;
    private final List<Office> offices;

    public Company() {
        this.departments = new HashSet<>();
        this.employees = new HashSet<>();
        this.offices = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public void addOffice(Office office) {
        offices.add(office);
    }

    public void removeOffice(Office office) {
        offices.remove(office);
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public boolean delete(Department department) {
        if (!departments.contains(department)) {
            return false;
        }

        for (Office office : department.getOffices()) {
            if (!offices.contains(office)) {
                return false;
            }
            offices.remove(office);
            for (Employee employee : office.getEmployees()) {
                if (employees.contains(employee)) {
                    employees.remove(employee);
                }
            }
        }

        if (department.getManager() != null) {
            employees.removeIfContains(department.getManager());
        }

        return true;
    }

    public boolean assignManager(Department department, Employee employee) {
        if (department.getManager() == null) {
            return employees.contains(employee);
        }
        return false;
    }

    public boolean assignHeadquarters(Department department, Office office) {
        if (office.getDepartment() != department) {
            return false;
        }

        if (department.getOfficeList().contains(office)) {
            department.getOfficeList().remove(office);
        }

        return true;
    }

    public boolean verifyManager(Department department) {
        return department.getManager() != null;
    }

    public List<Department> listUnmanagedDepartments() {
        List<Department> unmanaged = new ArrayList<>();
        for (Department d : departments) {
            if (d.getManager() == null) {
                unmanaged.add(d);
            }
        }
        return unmanaged;
    }

    private final Set<Department> departmentsSet;
    private final Set<Office> officesSet;
    private final Set<Employee> employeesSet;

    public Company() {
        this.departmentsSet = new HashSet<>();
        this.officesSet = new ArrayList<>();
        this.employeesSet = new HashSet<>();
    }

    public void addEmployee.Employee(employee) {
        employeesSet.add(employee);
    }

    public void removeEmployee.Employee(employee) {
        employeesSet.remove(employee);
    }

    public void addOffice.Office(office) {
        officesSet.add(office);
    }

    public void removeOffice.Office(office) {
        officesSet.remove(office);
    }

    public void addDepartment.Department(department) {
        departmentsSet.add(department);
    }

    public void removeDepartment.Department(department) {
        departmentsSet.remove(department);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:35:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:202: 错误: 需要'('
    public void addEmployee.Employee(employee) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:202: 错误: 方法声明无效; 需要返回类型
    public void addEmployee.Employee(employee) {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:202: 错误: 需要<标识符>
    public void addEmployee.Employee(employee) {
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:206: 错误: 需要'('
    public void removeEmployee.Employee(employee) {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:206: 错误: 方法声明无效; 需要返回类型
    public void removeEmployee.Employee(employee) {
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:206: 错误: 需要<标识符>
    public void removeEmployee.Employee(employee) {
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:210: 错误: 需要'('
    public void addOffice.Office(office) {
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:210: 错误: 方法声明无效; 需要返回类型
    public void addOffice.Office(office) {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:210: 错误: 需要<标识符>
    public void addOffice.Office(office) {
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:214: 错误: 需要'('
    public void removeOffice.Office(office) {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:214: 错误: 方法声明无效; 需要返回类型
    public void removeOffice.Office(office) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:214: 错误: 需要<标识符>
    public void removeOffice.Office(office) {
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:218: 错误: 需要'('
    public void addDepartment.Department(department) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:218: 错误: 方法声明无效; 需要返回类型
    public void addDepartment.Department(department) {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:218: 错误: 需要<标识符>
    public void addDepartment.Department(department) {
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:222: 错误: 需要'('
    public void removeDepartment.Department(department) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:222: 错误: 方法声明无效; 需要返回类型
    public void removeDepartment.Department(department) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:222: 错误: 需要<标识符>
    public void removeDepartment.Department(department) {
                                                      ^
18 个错误
=== END COMPILE LOG ===*/
