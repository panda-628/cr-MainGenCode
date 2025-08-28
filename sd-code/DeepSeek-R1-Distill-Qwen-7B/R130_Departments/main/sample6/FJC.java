import java.util.ArrayList;
import java.util.List;

 interface CompanyInterface {
    List<Department> getDepartments();
    void addDepartment(Department department);
    void assignHQ(Office office, Department department);
    void assignManager(Employee employee, Department department);
    void deleteDepartment(Department department);
    boolean verifyManagerAssignment(Department department);
    List<Department> listDepartmentsWithoutManager();
}

 class Employee implements Comparable<Employee> {
    private String name;
    private Department department;

    public Employee(String name, Department department) {
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department.getName();
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public int compareTo(Employee other) {
        return Integer.compare(name.length(), other.getName().length());
    }
}

 class Office implements Comparable<Office> {
    private String name;
    private Department department;

    public Office(String name, Department department) {
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department.getName();
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public int compareTo(Office other) {
        return Integer.compare(name.length(), other.getName().length());
    }
}

 class Department implements Comparable<Department> {
    private String name;
    private Office headquarters;
    private Employee manager;
    private List<Office> offices;
    private Employee[] employees;

    public Department(String name) {
        this.name = name;
        this.offices = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public Office getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Office office) {
        this.headquarters = office;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee employee) {
        this.manager = employee;
    }

    public List<Office> getOffices() {
        return offices;
    }

    public void addOffice(Office office) {
        offices.add(office);
    }

    public void removeOffice(Office office) {
        offices.remove(office);
    }

    public void removeAllOffices() {
        offices.clear();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public void removeAllEmployees() {
        employees.clear();
    }

    @Override
public int compareTo(Department other) {
        return Integer.compare(name.length(), other.getName().length());
    }
}

 class Company implements CompanyInterface {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public boolean assignHQ(Office office, Department department) {
        if (office == null || department == null) {
            return false;
        }
        for (Department d : departments) {
            if (d.getHeadquarters() == office && d != department) {
                return false;
            }
        }
        if (department.getHeadquarters() != null && department.getHeadquarters() != office) {
            department.setHeadquarters(office);
            return true;
        }
        return false;
    }

    public boolean assignManager(Employee employee, Department department) {
        if (department == null || employee == null) {
            return false;
        }
        for (Department d : departments) {
            if (d.getManager() == employee && d != department) {
                return false;
            }
        }
        if (department.getManager() != null && department.getManager() != employee) {
            department.setManager(employee);
            return true;
        }
        return false;
    }

    public boolean deleteDepartment(Department department) {
        if (departments == null || department == null || departments.indexOf(department) == -1) {
            return false;
        }

        List<Office> officesToRemove = new ArrayList<>();
        for (Office office : this.employees.stream().filter(e -> e.getDepartment() == department).collect(Collectors.toList())) {
            if (office.getDepartment() == department) {
                officesToRemove.add(office);
            }
        }

        for (Office office : officesToRemove) {
            departments.remove(office.getDepartment());
            this.employees.remove(office);
        }

        department.setHeadquarters(null);
        departments.remove(department);

        if (department.getManager() != null) {
            List<Employee> employeesToRemove = new ArrayList<>();
            for (Employee employee : this.employees) {
                if (employee.getDepartment() == department) {
                    employeesToRemove.add(employee);
                }
            }
            for (Employee employee : employeesToRemove) {
                this.employees.remove(employee);
            }
        }

        return true;
    }

    public boolean verifyManagerAssignment(Department department) {
        return department.getManager() != null;
    }

    public List<Department> listDepartmentsWithoutManager() {
        return departments.stream().filter(d -> d.getManager() == null).collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:35:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:117: 错误: 找不到符号
        employees.add(employee);
                 ^
  符号:   方法 add(Employee)
  位置: 类型为Employee[]的变量 employees
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:121: 错误: 找不到符号
        employees.remove(employee);
                 ^
  符号:   方法 remove(Employee)
  位置: 类型为Employee[]的变量 employees
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:125: 错误: 找不到符号
        employees.clear();
                 ^
  符号:   方法 clear()
  位置: 类型为Employee[]的变量 employees
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:134: 错误: Company不是抽象的, 并且未覆盖CompanyInterface中的抽象方法deleteDepartment(Department)
 class Company implements CompanyInterface {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:183: 错误: Company中的deleteDepartment(Department)无法实现CompanyInterface中的deleteDepartment(Department)
public Company() {
    }
    public boolean deleteDepartment(Department department) {
                   ^
  返回类型boolean与void不兼容
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:167: 错误: Company中的assignManager(Employee,Department)无法实现CompanyInterface中的assignManager(Employee,Department)
    public boolean assignManager(Employee employee, Department department) {
                   ^
  返回类型boolean与void不兼容
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:151: 错误: Company中的assignHQ(Office,Department)无法实现CompanyInterface中的assignHQ(Office,Department)
    public boolean assignHQ(Office office, Department department) {
                   ^
  返回类型boolean与void不兼容
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:189: 错误: 不可比较的类型: String和Department
        for (Office office : this.employees.stream().filter(e -> e.getDepartment() == department).collect(Collectors.toList())) {
                                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:189: 错误: 找不到符号
        for (Office office : this.employees.stream().filter(e -> e.getDepartment() == department).collect(Collectors.toList())) {
                                                                                                          ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:190: 错误: 不可比较的类型: String和Department
            if (office.getDepartment() == department) {
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:206: 错误: 不可比较的类型: String和Department
                if (employee.getDepartment() == department) {
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:223: 错误: 找不到符号
        return departments.stream().filter(d -> d.getManager() == null).collect(Collectors.toList());
                                                                                ^
  符号:   变量 Collectors
  位置: 类 Company
12 个错误
=== END COMPILE LOG ===*/
