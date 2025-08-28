import java.util.*;

/**
 * Represents a company with departments and employees.
 */
 class Company {
    private List<Department> departments;
    private Map<Employee, Employee> employeeManagerMap;

    public Company() {
        departments = new ArrayList<>();
        employeeManagerMap = new HashMap<>();
    }

    /**
     * Assigns an office as the headquarters of a department.
     * @param department The department to assign the office to.
     * @param office The office to assign as headquarters.
     * @return true if successful, false otherwise.
     */
    public boolean assignOfficeAsHeadquarters(Department department, Office office) {
        if (!department.getOffices().contains(office)) {
            return false;
        }
        department.setHeadquarters(office);
        return true;
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param department The department to assign the manager to.
     * @param employee The employee to assign as manager.
     * @return true if successful, false otherwise.
     */
    public boolean assignEmployeeAsManager(Department department, Employee employee) {
        if (employeeManagerMap.containsKey(employee)) {
            return false;
        }
        department.setManager(employee);
        employeeManagerMap.put(employee, employee);
        return true;
    }

    /**
     * Deletes a department along with its offices and employees.
     * @param department The department to delete.
     * @return true if successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        for (Office office : department.getOffices()) {
            office.removeDepartment(department);
        }
        for (Employee employee : department.getEmployees()) {
            employeeManagerMap.remove(employee);
        }
        return true;
    }

    /**
     * Checks if a specified department has a manager assigned.
     * @param department The department to check.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManagerAssigned(Department department) {
        return department.getManager() != null;
    }

    /**
     * Returns a list of departments without a manager.
     * @return A list of departments without a manager, or null if all have managers.
     */
    public List<Department> getDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = new ArrayList<>();
        for (Department department : departments) {
            if (!hasManagerAssigned(department)) {
                departmentsWithoutManager.add(department);
            }
        }
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }

    // Getters and Setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public Map<Employee, Employee> getEmployeeManagerMap() {
        return employeeManagerMap;
    }

    public void setEmployeeManagerMap(Map<Employee, Employee> employeeManagerMap) {
        this.employeeManagerMap = employeeManagerMap;
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private List<Office> offices;
    private Employee manager;
    private Office headquarters;

    public Department() {
        offices = new ArrayList<>();
    }

    /**
     * Adds an office to the department.
     * @param office The office to add.
     */
    public void addOffice(Office office) {
        offices.add(office);
    }

    /**
     * Removes an office from the department.
     * @param office The office to remove.
     */
    public void removeOffice(Office office) {
        offices.remove(office);
    }

    /**
     * Sets a manager for the department.
     * @param manager The manager to set.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Returns the office designated as headquarters.
     * @return The headquarters office.
     */
    public Office getHeadquarters() {
        return headquarters;
    }

    /**
     * Sets the office designated as headquarters.
     * @param headquarters The headquarters office.
     */
    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }

    /**
     * Returns the manager of the department.
     * @return The manager of the department.
     */
    public Employee getManager() {
        return manager;
    }

    // Getters and Setters
    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public Office getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }
}

/**
 * Represents an office within a company.
 */
 class Office {
    private List<Department> departments;

    public Office() {
        departments = new ArrayList<>();
    }

    /**
     * Adds a department to the office.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Removes a department from the office.
     * @param department The department to remove.
     */
    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    // Getters and Setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}

/**
 * Represents an employee within a company.
 */
 class Employee {
    private Department department;

    public Employee() {
    }

    /**
     * Sets the department of the employee.
     * @param department The department of the employee.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }

    /**
     * Returns the department of the employee.
     * @return The department of the employee.
     */
    public Department getDepartment() {
        return department;
    }

    // Getters and Setters
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:27:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample5\src\FJC.java:252: 错误: 已在类 Employee中定义了方法 getDepartment()
    public Department getDepartment() {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample5\src\FJC.java:256: 错误: 已在类 Employee中定义了方法 setDepartment(Department)
    public void setDepartment(Department department) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample5\src\FJC.java:173: 错误: 已在类 Department中定义了方法 getManager()
    public Employee getManager() {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample5\src\FJC.java:177: 错误: 已在类 Department中定义了方法 setManager(Employee)
    public void setManager(Employee manager) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample5\src\FJC.java:181: 错误: 已在类 Department中定义了方法 getHeadquarters()
    public Office getHeadquarters() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample5\src\FJC.java:185: 错误: 已在类 Department中定义了方法 setHeadquarters(Office)
    public void setHeadquarters(Office headquarters) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample5\src\FJC.java:57: 错误: 找不到符号
        for (Employee employee : department.getEmployees()) {
                                           ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
7 个错误
=== END COMPILE LOG ===*/
