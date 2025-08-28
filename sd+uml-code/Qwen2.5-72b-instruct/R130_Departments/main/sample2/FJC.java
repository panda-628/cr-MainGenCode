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
     * Deletes a department and its associated offices and employees.
     * @param department The department to delete.
     * @return True if the department was successfully deleted, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        // Remove all employees associated with the department
        employees.removeIf(employee -> employee.getDepartment() == department);
        return true;
    }

    /**
     * Lists departments that do not have a manager assigned.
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
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || !departments.contains(department)) {
            return false;
        }
        if (department.getManager() != null) {
            return false; // Department already has a manager
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Retrieves the list of employees in the company.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Retrieves the list of departments in the company.
     * @return The list of departments.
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
     * Assigns an office as the headquarters for this department.
     * @param office The office to assign as headquarters.
     * @return True if the assignment was successful, false otherwise.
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
     * @return True if the employee was successfully deleted, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        if (employee == manager) {
            manager = null;
        }
        return true;
    }

    /**
     * Deletes an office from this department.
     * @param office The office to delete.
     * @return True if the office was successfully deleted, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        if (office == headquarter) {
            headquarter = null;
        }
        return offices.remove(office);
    }

    /**
     * Retrieves the list of offices in this department.
     * @return The list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets an office for this department.
     * @param office The office to add.
     */
    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    /**
     * Retrieves the headquarters of this department.
     * @return The headquarters office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Retrieves the manager of this department.
     * @return The manager.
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
    // No additional fields or methods required for this example
}

/**
 * Represents an employee within a company.
 */
 class Employee {
    private Department department;

    /**
     * Retrieves the department this employee belongs to.
     * @return The department.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department this employee belongs to.
     * @param department The department to assign.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:33:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
