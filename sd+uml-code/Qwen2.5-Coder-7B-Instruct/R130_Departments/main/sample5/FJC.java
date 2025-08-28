import java.util.*;

class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company if it doesn't already exist.
     * @param department The department to add.
     * @return true if the department was added successfully, false otherwise.
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    /**
     * Deletes a department, its offices, and employees from the company.
     * @param department The department to delete.
     * @return true if the department was deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        department.getOffices().clear();
        department.setOffice(null);
        department.setManager(null);
        employees.removeAll(department.getEmployees());
        return true;
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all have managers.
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
     * Assigns an employee as the manager of a department if the employee exists and the department does not already have a manager.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return true if the manager was assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || department.hasManager()) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Returns a list of all departments.
     * @return List of departments.
     */
    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    /**
     * Returns a list of all employees.
     * @return List of employees.
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public void setDepartments(List<Department> departments) {
        this.departments = new ArrayList<>(departments);
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = new ArrayList<>(employees);
    }
}

class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarter of the department if the office exists in the department.
     * @param office The office to assign as headquarter.
     * @return true if the office was assigned successfully, false otherwise.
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
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return true if the employee was deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            return false;
        }
        employees.remove(employee);
        return true;
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return true if the office was deleted successfully, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        offices.remove(office);
        if (headquarter == office) {
            headquarter = null;
        }
        return true;
    }

    /**
     * Returns a list of all offices.
     * @return List of offices.
     */
    public List<Office> getOffices() {
        return new ArrayList<>(offices);
    }

    /**
     * Sets a new office for the department.
     * @param office The new office.
     */
    public void setOffice(Office office) {
        if (offices.contains(office)) {
            this.offices.add(office);
        }
    }

    /**
     * Returns the headquarter office.
     * @return Headquarter office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Returns the manager of the department.
     * @return Manager of the department.
     */
    public Employee getManager() {
        return manager;
    }

    public void setHeadquarter(Office headquarter) {
        this.headquarter = headquarter;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public void setOffices(List<Office> offices) {
        this.offices = new ArrayList<>(offices);
    }
}

class Office {
    // No specific methods needed for the Office class
}

class Employee {
    // No specific methods needed for the Employee class
}
/*=== COMPILE LOG ===
2025-06-28 21:27:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample5\src\FJC.java:33: 错误: 找不到符号
        employees.removeAll(department.getEmployees());
                                      ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample5\src\FJC.java:122: 错误: 找不到符号
        if (!employees.contains(employee)) {
             ^
  符号:   变量 employees
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample5\src\FJC.java:125: 错误: 找不到符号
        employees.remove(employee);
        ^
  符号:   变量 employees
  位置: 类 Department
3 个错误
=== END COMPILE LOG ===*/
