import java.util.ArrayList;
import java.util.List;
import java.util.Set;

 interface ComputationalRequirements {
    boolean assignHQ(Department, Office);
    boolean assignManager(Department, Employee);
    boolean deleteDept(Department);
    boolean checkManager(Department);
    List<Department> listUnmanagedDepartments();
}

 class Company implements ComputationalRequirements {
    private List<Department> departments;
    private Set<Employee> employees;
    private Map<Office, Department> officeToDepartment = new HashMap<>();

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new HashSet<>();
    }

    public boolean assignHQ(Department department, Office office) {
        if (department == null || !departments.contains(department)) {
            return false;
        }
        if (office == null || !officeToDepartment.containsKey(office)) {
            return false;
        }
        if (department.getHQ() != null) {
            return false;
        }
        department.setHQ(office);
        officeToDepartment.put(office, department);
        return true;
    }

    public boolean assignManager(Department department, Employee employee) {
        if (employee == null || !employees.contains(employee)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    public boolean deleteDept(Department department) {
        if (department == null || !departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        officeToDepartment.remove(department);
        for (Office office : department.getOffices()) {
            for (Employee e : office.getEmployees()) {
                employees.remove(e);
            }
        }
        return true;
    }

    public boolean checkManager(Department department) {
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
}
/*=== COMPILE LOG ===
2025-06-29 17:34:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:6: 错误: 需要<标识符>
    boolean assignHQ(Department, Office);
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:6: 错误: 需要<标识符>
    boolean assignHQ(Department, Office);
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:7: 错误: 需要<标识符>
    boolean assignManager(Department, Employee);
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:7: 错误: 需要<标识符>
    boolean assignManager(Department, Employee);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:8: 错误: 需要<标识符>
    boolean deleteDept(Department);
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample2\src\FJC.java:9: 错误: 需要<标识符>
    boolean checkManager(Department);
                                   ^
6 个错误
=== END COMPILE LOG ===*/
