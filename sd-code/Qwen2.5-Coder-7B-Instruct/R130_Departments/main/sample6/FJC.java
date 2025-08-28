/**
 * Represents a company with departments, offices, and employees.
 */
 class Company {
    private List<Department> departments;
    private List<Office> offices;
    private List<Employee> employees;

    /**
     * Assigns an office as headquarters for a department.
     * @param department The department to assign the headquarters office.
     * @param office The office to assign as headquarters.
     * @return True if successful, false otherwise.
     */
public Company() {
    }
    public boolean assignHeadquarters(Department department, Office office) {
        if (!department.getOffices().contains(office) || department.getHeadquarters() != null) {
            return false;
        }
        department.setHeadquarters(office);
        return true;
    }

    /**
     * Assigns an employee as manager of a specified department.
     * @param department The department to assign the manager.
     * @param employee The employee to assign as manager.
     * @return True if successful, false otherwise.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (department.getManager() != null || !employees.contains(employee)) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Deletes a department.
     * @param department The department to delete.
     * @return True if successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        offices.remove(department.getHeadquarters());
        department.getEmployees().forEach(employees::remove);
        department.setEmployees(new ArrayList<>());
        department.setHeadquarters(null);
        department.setManager(null);
        return true;
    }

    /**
     * Verifies whether a department has a manager assigned.
     * @param department The department to check.
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManagerAssigned(Department department) {
        return department.getManager() != null;
    }

    /**
     * Lists the departments of the company that have not been assigned a manager.
     * @return List of departments without a manager, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = departments.stream()
                .filter(department -> department.getManager() == null)
                .toList();
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }

    // Getters and Setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private Office headquarters;
    private Employee manager;
    private List<Employee> employees;

    // Getters and Setters
public Department() {
    }
    public Office getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Represents an office within a department.
 */
 class Office {
    // No properties or methods needed as per the description
public Office() {
    }
}

/**
 * Represents an employee within a company.
 */
 class Employee {
    // No properties or methods needed as per the description
public Employee() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:27:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:5: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:6: 错误: 找不到符号
    private List<Office> offices;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:7: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:68: 错误: 找不到符号
    public List<Department> listDepartmentsWithoutManager() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:76: 错误: 找不到符号
    public List<Department> getDepartments() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:80: 错误: 找不到符号
    public void setDepartments(List<Department> departments) {
                               ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:84: 错误: 找不到符号
    public List<Office> getOffices() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:88: 错误: 找不到符号
    public void setOffices(List<Office> offices) {
                           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:92: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:96: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:107: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:126: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:130: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:16: 错误: 找不到符号
        if (!department.getOffices().contains(office) || department.getHeadquarters() != null) {
                       ^
  符号:   方法 getOffices()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:49: 错误: 找不到符号
        department.setEmployees(new ArrayList<>());
                                    ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:69: 错误: 找不到符号
        List<Department> departmentsWithoutManager = departments.stream()
        ^
  符号:   类 List
  位置: 类 Company
16 个错误
=== END COMPILE LOG ===*/
