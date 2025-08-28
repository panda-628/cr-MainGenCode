import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company consisting of departments and employees.
 */
 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    /**
     * Add a department to the company.
     * @param department The department to add.
     * @return True if the department is successfully added, false otherwise.
     */
    public boolean addDepartment(Department department) {
        // Method implementation
        return true;
    }

    /**
     * Delete a department from the company.
     * @param department The department to delete.
     * @return True if the department is successfully deleted, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        // Method implementation
        return true;
    }

    /**
     * List the departments of the company that have not been assigned a manager.
     * @return A list of departments without a manager, or null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        // Method implementation
        return new ArrayList<>();
    }

    /**
     * Get the list of employees in the company.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        // Method implementation
        return new ArrayList<>();
    }

    /**
     * Assign an employee as the manager of a department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return True if the employee is successfully assigned as manager, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        // Method implementation
        return true;
    }

    /**
     * Get the list of departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        // Method implementation
        return new ArrayList<>();
    }
}

/**
 * Represents a department in a company.
 */
class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    /**
     * Assign an office as the headquarter of the department.
     * @param office The office to assign as headquarter.
     * @return True if the office is successfully assigned as headquarter, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        // Method implementation
        return true;
    }

    /**
     * Check if the department has a manager assigned.
     * @return True if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        // Method implementation
        return true;
    }

    /**
     * Delete an employee from the department.
     * @param employee The employee to delete.
     * @return True if the employee is successfully deleted, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        // Method implementation
        return true;
    }

    /**
     * Delete an office from the department.
     * @param office The office to delete.
     * @return True if the office is successfully deleted, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        // Method implementation
        return true;
    }

    /**
     * Set the headquarter of the department.
     * @param office The office to set as headquarter.
     */
    public void setHeadquarter(Office office) {
        // Method implementation
    }

    /**
     * Get the list of offices in the department.
     * @return A list of offices.
     */
    public List<Office> getOffices() {
        // Method implementation
        return new ArrayList<>();
    }

    /**
     * Get the headquarter of the department.
     * @return The headquarter office.
     */
    public Office getHeadquarter() {
        // Method implementation
        return new Office();
    }

    /**
     * Get the manager of the department.
     * @return The manager employee.
     */
    public Employee getManager() {
        // Method implementation
        return new Employee();
    }
}

class Office {}

class Employee {}
/*=== COMPILE LOG ===
2025-06-29 04:26:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
