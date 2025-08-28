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
     * @return true if the department was added successfully, false otherwise.
     */
    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department from the company.
     * @param department The department to delete.
     * @return true if the department was deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            department.getEmployees().forEach(employees::remove); // Remove employees from the company
            department.getOffices().forEach(office -> office.setDepartment(null)); // Clear office references
            return true;
        }
        return false;
    }

    /**
     * Lists departments without a manager.
     * @return a list of departments without a manager, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> withoutManager = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                withoutManager.add(department);
            }
        }
        return withoutManager.isEmpty() ? null : withoutManager;
    }

    /**
     * Assigns an employee as the manager of a department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return true if the manager was assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && !department.hasManager()) {
            department.setManager(employee);
            return true;
        }
        return false;
    }

    /**
     * Retrieves a list of all departments.
     * @return a list of all departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Retrieves a list of all employees.
     * @return a list of all employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Adds an office to the department.
     * @param office The office to add.
     * @return true if the office was added successfully, false otherwise.
     */
    public boolean addOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
            office.setDepartment(this);
            return true;
        }
        return false;
    }

    /**
     * Assigns an office as the headquarter of the department.
     * @param office The office to assign as headquarter.
     * @return true if the office was assigned successfully, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office)) {
            if (headquarter != null) {
                headquarter.setHeadquarter(false);
            }
            headquarter = office;
            headquarter.setHeadquarter(true);
            return true;
        }
        return false;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return true if the employee was deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        if (employees.contains(employee)) {
            employees.remove(employee);
            return true;
        }
        return false;
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return true if the office was deleted successfully, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        if (offices.contains(office)) {
            offices.remove(office);
            office.setDepartment(null);
            if (headquarter == office) {
                headquarter = null;
            }
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager.
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Retrieves a list of all offices.
     * @return a list of all offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Retrieves the headquarter office.
     * @return the headquarter office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Retrieves the manager of the department.
     * @return the manager of the department.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Sets the manager of the department.
     * @param manager The manager to set.
     */
    public void setManager(Employee manager) {
        if (this.manager != null) {
            this.manager.setDepartment(null);
        }
        this.manager = manager;
        if (manager != null) {
            manager.setDepartment(this);
        }
    }
}

/**
 * Represents an office within a department.
 */
class Office {
    private Department department;
    private boolean headquarter;

    /**
     * Retrieves the department associated with the office.
     * @return the department associated with the office.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department associated with the office.
     * @param department The department to set.
     */
    public void setDepartment(Department department) {
        if (this.department != null) {
            this.department.deleteOffice(this);
        }
        this.department = department;
        if (department != null) {
            department.addOffice(this);
        }
    }

    /**
     * Checks if the office is the headquarter.
     * @return true if the office is the headquarter, false otherwise.
     */
    public boolean isHeadquarter() {
        return headquarter;
    }

    /**
     * Sets whether the office is the headquarter.
     * @param headquarter The headquarter status to set.
     */
    public void setHeadquarter(boolean headquarter) {
        this.headquarter = headquarter;
    }
}

/**
 * Represents an employee within a company.
 */
class Employee {
    private Department department;

    /**
     * Retrieves the department associated with the employee.
     * @return the department associated with the employee.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department associated with the employee.
     * @param department The department to set.
     */
    public void setDepartment(Department department) {
        if (this.department != null) {
            this.department.deleteEmployee(this);
        }
        this.department = department;
        if (department != null) {
            department.getEmployees().add(this);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:27:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample7\src\FJC.java:32: 错误: 找不到符号
            department.getEmployees().forEach(employees::remove); // Remove employees from the company
                      ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample7\src\FJC.java:129: 错误: 找不到符号
        if (employees.contains(employee)) {
            ^
  符号:   变量 employees
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample7\src\FJC.java:130: 错误: 找不到符号
            employees.remove(employee);
            ^
  符号:   变量 employees
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample7\src\FJC.java:270: 错误: 找不到符号
            department.getEmployees().add(this);
                      ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
4 个错误
=== END COMPILE LOG ===*/
