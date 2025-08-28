import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with departments, offices, and employees.
 */
 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return True if the department is successfully added, false otherwise.
     */
    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to delete.
     * @return True if the department is successfully deleted, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            department.deleteAllOffices();
            department.deleteManager();
            department.deleteAllEmployees();
            return true;
        }
        return false;
    }

    /**
     * Lists departments without managers.
     * @return A list of departments without managers, or null if all have managers.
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
     * Assigns an employee as the manager of a department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return True if the employee is successfully assigned as manager, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!department.hasManager() && employees.contains(employee)) {
            department.setManager(employee);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Retrieves all employees in the company.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }
}

/**
 * Represents a department within a company with offices, a manager, and offices.
 */
 class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    public Department() {
        this.offices = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarter of this department.
     * @param office The office to assign as headquarter.
     * @return True if the office is successfully assigned as headquarter, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office)) {
            headquarter = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if this department has a manager assigned.
     * @return True if this department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes the manager of this department if it exists.
     */
    public void deleteManager() {
        manager = null;
    }

    /**
     * Deletes all offices associated with this department.
     */
    public void deleteAllOffices() {
        offices.clear();
    }

    /**
     * Deletes an employee from this department.
     * @param employee The employee to delete.
     * @return True if the employee is successfully deleted, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        return employees.remove(employee);
    }

    /**
     * Retrieves all offices in this department.
     * @return A list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets an office as this department's headquarter.
     * @param office The office to set as headquarter.
     */
    public void setOffice(Office office) {
        this.offices.add(office);
    }

    /**
     * Retrieves the headquarter of this department.
     * @return The headquarter office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Retrieves the manager of this department.
     * @return The manager employee.
     */
    public Employee getManager() {
        return manager;
    }
}

/**
 * Represents an office within a department.
 */
 class Office {
    // No additional properties or methods are needed for this simple model.
}

/**
 * Represents an employee within a company.
 */
 class Employee {
    // No additional properties or methods are needed for this simple model.
}
/*=== COMPILE LOG ===
2025-06-28 21:27:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample9\src\FJC.java:39: 错误: 找不到符号
            department.deleteAllEmployees();
                      ^
  符号:   方法 deleteAllEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample9\src\FJC.java:67: 错误: 找不到符号
            department.setManager(employee);
                      ^
  符号:   方法 setManager(Employee)
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample9\src\FJC.java:143: 错误: 找不到符号
        return employees.remove(employee);
               ^
  符号:   变量 employees
  位置: 类 Department
3 个错误
=== END COMPILE LOG ===*/
