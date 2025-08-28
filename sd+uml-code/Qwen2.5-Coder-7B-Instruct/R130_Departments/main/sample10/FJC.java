import java.util.ArrayList;
import java.util.List;

/**
 * A company consists of departments. Departments are located in one or more offices. One office acts as a headquarter. Each department has a manager who is recruited from the set of employees.
 */
 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    /**
     * Constructs a new Company.
     */
    public Company() {
        departments = new ArrayList<>();
        employees = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return True if the department is added successfully, false otherwise.
     */
    public boolean addDepartment(Department department) {
        return departments.add(department);
    }

    /**
     * Deletes a department from the company and removes its offices and employees.
     * @param department The department to delete.
     * @return True if the department is deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.remove(department)) {
            return false;
        }
        department.getOffices().forEach(office -> office.setHeadquarter(null));
        department.getOffices().clear();
        department.getEmployees().clear();
        return true;
    }

    /**
     * Lists departments without a manager.
     * @return A list of departments without a manager, or null if all departments have a manager.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                departmentsWithoutManager.add(department);
            }
        }
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }

    /**
     * Gets all employees in the company.
     * @return A list of all employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return True if the manager is assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (department.hasManager() || !employees.contains(employee)) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Gets all departments in the company.
     * @return A list of all departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }
}

/**
 * A department in the company.
 */
class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    /**
     * Constructs a new Department.
     */
    public Department() {
        offices = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarter for the department.
     * @param office The office to assign as headquarter.
     * @return True if the office is assigned as headquarter successfully, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        headquarter = office;
        return true;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return True if the department has a manager assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return True if the employee is deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        return getEmployees().remove(employee);
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return True if the office is deleted successfully, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        if (!offices.remove(office)) {
            return false;
        }
        office.setHeadquarter(null);
        return true;
    }

    /**
     * Gets all offices in the department.
     * @return A list of all offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets an office as the headquarter for the department.
     * @param office The office to set as headquarter.
     */
    public void setOffice(Office office) {
        offices.add(office);
    }

    /**
     * Gets the headquarter office of the department.
     * @return The headquarter office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Gets the manager of the department.
     * @return The manager of the department.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Sets the manager of the department.
     * @param manager The manager to set.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

/**
 * An office in the company.
 */
class Office {
    private Department department;
    private List<Department> departmentsWithHeadquarter;

    /**
     * Constructs a new Office.
     */
    public Office() {
        departmentsWithHeadquarter = new ArrayList<>();
    }

    /**
     * Assigns this office as the headquarter for a department.
     * @param department The department to assign as headquarter.
     */
    public void setHeadquarter(Department department) {
        this.department = department;
        departmentsWithHeadquarter.add(department);
    }

    /**
     * Gets the department associated with this office as headquarter.
     * @return The department associated with this office as headquarter.
     */
    public Department getHeadquarter() {
        return department;
    }

    /**
     * Gets all departments that have this office as headquarter.
     * @return A list of all departments that have this office as headquarter.
     */
    public List<Department> getDepartmentsWithHeadquarter() {
        return departmentsWithHeadquarter;
    }
}

/**
 * An employee in the company.
 */
class Employee {
    private String name;

    /**
     * Constructs a new Employee.
     * @param name The name of the employee.
     */
    public Employee(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:27:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample10\src\FJC.java:39: 错误: 找不到符号
        department.getEmployees().clear();
                  ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample10\src\FJC.java:130: 错误: 找不到符号
        return getEmployees().remove(employee);
               ^
  符号:   方法 getEmployees()
  位置: 类 Department
2 个错误
=== END COMPILE LOG ===*/
