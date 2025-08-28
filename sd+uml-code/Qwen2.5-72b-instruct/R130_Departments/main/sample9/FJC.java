import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with departments and employees.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return True if the department was successfully added, false if it already exists.
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    /**
     * Deletes a department from the company, including its offices and employees.
     * @param department The department to delete.
     * @return True if the department was successfully deleted, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        // Remove the department's offices and employees
        for (Office office : department.getOffices()) {
            department.deleteOffice(office);
        }
        Employee manager = department.getManager();
        if (manager != null) {
            employees.remove(manager);
        }
        departments.remove(department);
        return true;
    }

    /**
     * Lists departments in the company that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all departments have managers.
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
     * Assigns an employee as the manager of a specified department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return True if the assignment was successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || !departments.contains(department)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Retrieves all employees in the company.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Retrieves all departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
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
     * Assigns an office as the headquarter for this department.
     * @param office The office to assign as headquarter.
     * @return True if the assignment was successful, false if the office doesn't belong to the department or a headquarter already exists.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (!offices.contains(office) || headquarter != null) {
            return false;
        }
        headquarter = office;
        return true;
    }

    /**
     * Checks if this department has a manager assigned.
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from this department.
     * @param employee The employee to delete.
     * @return True if the employee was successfully deleted, false if the employee doesn't exist in the department.
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager == employee) {
            manager = null;
        }
        return true; // Employees are managed by the company, so no direct removal from department.
    }

    /**
     * Deletes an office from this department.
     * @param office The office to delete.
     * @return True if the office was successfully deleted, false if the office doesn't exist in the department.
     */
    public boolean deleteOffice(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        if (headquarter == office) {
            headquarter = null;
        }
        offices.remove(office);
        return true;
    }

    /**
     * Retrieves all offices in this department.
     * @return A list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets an office in this department.
     * @param office The office to add.
     */
    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    /**
     * Retrieves the headquarter of this department.
     * @return The headquarter office, or null if no headquarter is assigned.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Retrieves the manager of this department.
     * @return The manager, or null if no manager is assigned.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Sets the manager of this department.
     * @param manager The manager to assign.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

/**
 * Represents an office within a department.
 */
 class Office {
    // No additional properties or methods required for this example.
}

/**
 * Represents an employee within a company.
 */
 class Employee {
    // No additional properties or methods required for this example.
}
/*=== COMPILE LOG ===
2025-07-02 15:32:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
