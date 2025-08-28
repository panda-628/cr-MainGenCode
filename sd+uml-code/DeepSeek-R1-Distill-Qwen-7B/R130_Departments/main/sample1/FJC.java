import java.util.ArrayList;
import java.util.List;

/**
 * Manages departments within a company.
 */
 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        departments = new ArrayList<>();
        employees = new ArrayList<>();
    }

    /**
     * Adds a new department to the company.
     * @param department The department to add.
     * @return true if successful, false otherwise.
     */
    public boolean addDepartment(Department department) {
        if (department == null) {
            return false;
        }
        departments.add(department);
        for (Employee employee : department.getEmployees()) {
            employees.add(employee);
        }
        return true;
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to delete.
     * @return true if successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        List<Department> newDepartments = new ArrayList<>();
        for (Department dep : departments) {
            if (!dep.equals(department)) {
                newDepartments.add(dep);
            }
        }
        departments = newDepartments;

        if (department.getHeadquarter() != null) {
            employees.removeIf(e -> e.equals(department.getHeadquarter()));
        }

        for (Employee e : department.getEmployees()) {
            employees.removeIf(e -> e.equals(e));
        }

        return true;
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without a manager, or null if none exist.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dep : departments) {
            if (dep.getManager() == null) {
                result.add(dep);
            }
        }
        return result;
    }

    /**
     * Assigns a manager to a department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return true if successful, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Assigns a headquarter office to a department.
     * @param office The office to assign as headquarter.
     * @param department The department to assign the office to.
     * @return true if successful, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office, Department department) {
        Office current = department.getHeadquarter();
        if (current != null && current.equals(office)) {
            return false;
        }
        department.setHeadquarter(office);
        return true;
    }

    /**
     * Gets the headquarter office of a department.
     * @param department The department to get the headquarter office from.
     * @return The headquarter office or null.
     */
    public Office getHeadquarter(Department department) {
        return department.getHeadquarter();
    }

    /**
     * Gets the manager of a department.
     * @param department The department to get the manager from.
     * @return The manager or null.
     */
    public Employee getManager(Department department) {
        return department.getManager();
    }

    /**
     * Sets the headquarter office of a department.
     * @param office The office to set as headquarter.
     * @param department The department to set the office as headquarter.
     */
    public void setHeadquarter(Office office, Department department) {
        department.setHeadquarter(office);
    }

    /**
     * Gets the list of employees in the company.
     * @param company The company to get the employees from.
     * @return The list of employees or null.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     * @param company The company to add the employee to.
     */
    public void addEmployee(Employee employee, Company company) {
        employees.add(employee);
        company.addDepartment(employee.getDepartment());
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:08:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:8: 错误: 找不到符号
    private List<Department> departments;
                 ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:9: 错误: 找不到符号
    private List<Employee> employees;
                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:21: 错误: 找不到符号
    public boolean addDepartment(Department department) {
                                 ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:37: 错误: 找不到符号
    public boolean deleteDepartment(Department department) {
                                    ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:61: 错误: 找不到符号
    public List<Department> listDepartmentsWithoutManager() {
                ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:77: 错误: 找不到符号
    public boolean assignManager(Employee employee, Department department) {
                                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:77: 错误: 找不到符号
    public boolean assignManager(Employee employee, Department department) {
                                                    ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:91: 错误: 找不到符号
    public boolean assignOfficeAsHeadquarter(Office office, Department department) {
                                             ^
  符号:   类 Office
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:91: 错误: 找不到符号
    public boolean assignOfficeAsHeadquarter(Office office, Department department) {
                                                            ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:105: 错误: 找不到符号
    public Office getHeadquarter(Department department) {
                                 ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:105: 错误: 找不到符号
    public Office getHeadquarter(Department department) {
           ^
  符号:   类 Office
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:114: 错误: 找不到符号
    public Employee getManager(Department department) {
                               ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:114: 错误: 找不到符号
    public Employee getManager(Department department) {
           ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:123: 错误: 找不到符号
    public void setHeadquarter(Office office, Department department) {
                               ^
  符号:   类 Office
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:123: 错误: 找不到符号
    public void setHeadquarter(Office office, Department department) {
                                              ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:132: 错误: 找不到符号
    public List<Employee> getEmployees() {
                ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:141: 错误: 找不到符号
    public void addEmployee(Employee employee, Company company) {
                            ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:26: 错误: 找不到符号
        for (Employee employee : department.getEmployees()) {
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:38: 错误: 找不到符号
        List<Department> newDepartments = new ArrayList<>();
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:39: 错误: 找不到符号
        for (Department dep : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:50: 错误: 找不到符号
        for (Employee e : department.getEmployees()) {
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:62: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:63: 错误: 找不到符号
        for (Department dep : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample1\src\FJC.java:92: 错误: 找不到符号
        Office current = department.getHeadquarter();
        ^
  符号:   类 Office
  位置: 类 Company
24 个错误
=== END COMPILE LOG ===*/
