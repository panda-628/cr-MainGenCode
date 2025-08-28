import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a company with departments and employees.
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
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    /**
     * Deletes a department from the company.
     * @param department The department to delete.
     * @return true if the department was deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        // Remove employees from the department
        department.getEmployees().forEach(employees::remove);
        // Remove offices from the department
        department.getOffices().forEach(department::deleteOffice);
        departments.remove(department);
        return true;
    }

    /**
     * Lists departments without a manager.
     * @return A list of departments without a manager, or null if all departments have a manager.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = departments.stream()
                .filter(department -> department.getManager() == null)
                .toList();
        return result.isEmpty() ? null : result;
    }

    /**
     * Returns a list of employees in the company.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Assigns an employee as the manager of a department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return true if the manager was assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (department.getManager() != null || !employees.contains(employee)) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Returns a list of departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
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
     * Assigns an office as the headquarters of the department.
     * @param office The office to assign as headquarters.
     * @return true if the office was assigned as headquarters successfully, false otherwise.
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
     * @return true if the department has a manager, false otherwise.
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
        return employees.remove(employee);
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     */
    public void deleteOffice(Office office) {
        offices.remove(office);
    }

    /**
     * Returns a list of offices in the department.
     * @return A list of offices.
     */
    public List<Office> getOffices() {
        return new ArrayList<>(offices);
    }

    /**
     * Sets an office for the department.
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
     * Returns the manager of the department.
     * @return The manager of the department.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Sets the manager of the department.
     * @param manager The manager of the department.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Returns a list of employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>();
    }
}

/**
 * Represents an office.
 */
class Office {
    // No specific properties or methods
}

/**
 * Represents an employee.
 */
class Employee {
    // No specific properties or methods
}
/*=== COMPILE LOG ===
2025-06-28 21:27:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample3\src\FJC.java:119: 错误: 找不到符号
        return employees.remove(employee);
               ^
  符号:   变量 employees
  位置: 类 Department
1 个错误
=== END COMPILE LOG ===*/
