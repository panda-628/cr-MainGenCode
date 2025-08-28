import java.util.*;

 class Company {
    private final Map<String, Department> departments = new HashMap<>();
    private final Map<String, Office> offices = new HashMap<>();
    private final Map<String, Employee> employees = new HashMap<>();
    private final Set<String> allDepartments = new HashSet<>();

public Company() {
    }
    public void addDepartment(Department d) {
        departments.put(d.getName(), d);
        allDepartments.add(d.getName());
    }

    public void removeDepartment(Department d) {
        String name = d.getName();
        if (allDepartments.contains(name)) {
            allDepartments.remove(name);
            departments.remove(name);
            // Remove from offices if it was the HQ
            Office currentHq = getDepartments().get(name).getHQ();
            if (currentHq != null) {
                offices.remove(currentHq.getName());
            }
            // Remove all employees from this department
            for (Employee e : d.getManager().getEmployees()) {
                employees.remove(e.getName());
            }
        }
    }

    public boolean hasManager(Department d) {
        return departments.containsKey(d.getName()) && d.getManager() != null;
    }

    public List<Department> listUnmanagedDepartments() {
        List<Department> unmanaged = new ArrayList<>();
        for (Department d : departments.values()) {
            if (!hasManager(d)) {
                unmanaged.add(d);
            }
        }
        return unmanaged.isEmpty() ? null : unmanaged;
    }

    private Set<Office> getDepartments() {
        return departments.values();
    }

    private Set<Office> get Offices() {
        return offices.values();
    }

    public void addHQ.Office(Department d, Office o) {
        Set<Office> currentHq = getDepartments().stream().filter(Department::get).collect(Collectors.toSet());
        if (!currentHq.contains(o)) {
            currentHq.add(o);
        }
    }

    public boolean assignManager(Department d, Employee e) {
        if (employees.containsKey(e.getName()) && d.getManager() == null) {
            d.setManager(e);
            employees.remove(e.getName());
            return true;
        }
        return false;
    }

    public boolean deleteDepartment(Department d) {
        String name = d.getName();
        if (!departments.containsKey(name)) {
            return false;
        }
        departments.remove(name);
        // Remove HQ office if it exists
        Office currentHq = d.getHQ();
        if (currentHq != null) {
            offices.remove(currentHq.getName());
        }
        // Remove all employees
        for (Employee e : d.getManager().getEmployees()) {
            employees.remove(e.getName());
        }
        return true;
    }

    public Set<Office> get Offices() {
        return offices.values();
    }

    public Set<Department> get Departments() {
        return departments.values();
    }

    public Set<Employee> get Employees() {
        return employees.values();
    }

    // Getters and setters for individual fields
    public Department getDepartment(String name) {
        return departments.get(name);
    }

    public Office getHQ.Office(String name) {
        return offices.get(name);
    }

    public Employee getManager(String name) {
        return employees.get(name);
    }

    public void setHQ.Office(String name, Office office) {
        offices.put(name, office);
    }

    public void setManager(String name, Employee employee) {
        employees.put(name, employee);
    }
}

 class Department {
    private final String name;
    private final Set<Office> offices;
    private final Employee manager;

public Department() {
    }
    public Department(String name, Set<Office> offices, Employee manager) {
        this.name = name;
        this.offices = offices;
        this.manager = manager;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Office> getOffices() {
        return offices;
    }

    public void setOffices(Set<Office> offices) {
        this.offices = offices;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public boolean assignHQ.Office(Office office) {
        Set<Office> currentHq = getDepartments().stream().filter(Department::get).collect(Collectors.toSet());
        if (!currentHq.contains(office)) {
            currentHq.add(office);
        }
        return true;
    }

    public boolean assignManager(Employee e) {
        if (employees.containsKey(e.getName()) && getManager() == null) {
            setManager(e);
            employees.remove(e.getName());
            return true;
        }
        return false;
    }
}

 class Office {
    private final String name;
    private final String location;

public Office() {
    }
    public Office(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isHQ(Department d) {
        return name.equals(d.getName());
    }

    public void setHQ(Office office) {
        this.office = office;
    }
}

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

    public boolean exists(String name) {
        return true;
    }

    public void setExists(boolean exists) {
        this.name = (exists) ? name : "";
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:35:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:49: 错误: 需要';'
    private Set<Office> get Offices() {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:49: 错误: 方法声明无效; 需要返回类型
    private Set<Office> get Offices() {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:53: 错误: 需要'('
    public void addHQ.Office(Department d, Office o) {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:53: 错误: 方法声明无效; 需要返回类型
    public void addHQ.Office(Department d, Office o) {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:87: 错误: 需要';'
    public Set<Office> get Offices() {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:87: 错误: 方法声明无效; 需要返回类型
    public Set<Office> get Offices() {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:91: 错误: 需要';'
    public Set<Department> get Departments() {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:91: 错误: 方法声明无效; 需要返回类型
    public Set<Department> get Departments() {
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:95: 错误: 需要';'
    public Set<Employee> get Employees() {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:95: 错误: 方法声明无效; 需要返回类型
    public Set<Employee> get Employees() {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:104: 错误: 需要';'
    public Office getHQ.Office(String name) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:104: 错误: 方法声明无效; 需要返回类型
    public Office getHQ.Office(String name) {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:112: 错误: 需要'('
    public void setHQ.Office(String name, Office office) {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:112: 错误: 方法声明无效; 需要返回类型
    public void setHQ.Office(String name, Office office) {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:156: 错误: 需要';'
    public boolean assignHQ.Office(Office office) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample8\src\FJC.java:156: 错误: 方法声明无效; 需要返回类型
    public boolean assignHQ.Office(Office office) {
                            ^
16 个错误
=== END COMPILE LOG ===*/
