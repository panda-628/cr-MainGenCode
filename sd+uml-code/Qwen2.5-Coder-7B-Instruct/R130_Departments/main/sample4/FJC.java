import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with departments, offices, and employees.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return true if the department is added successfully, false otherwise.
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    /**
     * Deletes a department from the company.
     * @param department The department to delete.
     * @return true if the department is deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        department.getEmployees().forEach(employees::remove);
        department.getOffices().forEach(office -> office.setDepartment(null));
        return true;
    }

    /**
     * Lists departments without managers.
     * @return A list of departments without managers, or null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                result.add(department);
            }
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Assigns an employee as a manager to a department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return true if the manager is assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || department.hasManager()) {
            return false;
        }
        department.setManager(employee);
        employee.setDepartment(department);
        return true;
    }

    /**
     * Returns a list of all employees in the company.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Returns a list of all departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }
}

/**
 * Represents a department within a company with offices and a manager.
 */
 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter = null;
    private Employee manager = null;

    /**
     * Assigns an office as the headquarters for the department.
     * @param office The office to assign as headquarters.
     * @return true if the office is assigned as headquarters successfully, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        if (headquarter != null) {
            headquarter.setDepartment(null);
        }
        headquarter = office;
        headquarter.setDepartment(this);
        return true;
    }

    /**
     * Checks if the department has a manager.
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return true if the employee is deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        return employees.remove(employee);
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return true if the office is deleted successfully, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        if (!offices.remove(office)) {
            return false;
        }
        if (headquarter == office) {
            headquarter = null;
        }
        office.setDepartment(null);
        return true;
    }

    /**
     * Returns a list of all offices in the department.
     * @return A list of offices.
     */
    public List<Office> getOffices() {
        return new ArrayList<>(offices);
    }

    /**
     * Sets an office as a regular office.
     * @param office The office to set.
     */
    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    /**
     * Returns the headquarter office.
     * @return The headquarter office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Sets the manager of the department.
     * @param manager The manager to set.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Returns the manager of the department.
     * @return The manager of the department.
     */
    public Employee getManager() {
        return manager;
    }
}

/**
 * Represents an office within a department.
 */
class Office {
    private Department department = null;

    /**
     * Returns the department associated with the office.
     * @return The department.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department associated with the office.
     * @param department The department.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents an employee within a company.
 */
class Employee {
    private Department department = null;

    /**
     * Returns the department associated with the employee.
     * @return The department.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department associated with the employee.
     * @param department The department.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:27:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample4\src\FJC.java:34: 错误: 找不到符号
        department.getEmployees().forEach(employees::remove);
                  ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample4\src\FJC.java:124: 错误: 找不到符号
        return employees.remove(employee);
               ^
  符号:   变量 employees
  位置: 类 Department
2 个错误
=== END COMPILE LOG ===*/
