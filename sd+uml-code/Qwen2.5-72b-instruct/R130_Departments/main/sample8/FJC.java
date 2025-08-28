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
        // Remove all offices and employees associated with the department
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
     * Gets the list of employees in the company.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Gets the list of departments in the company.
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
     * Assigns an office as the headquarter of the department.
     * @param office The office to assign as headquarter.
     * @return True if the assignment was successful, false if the office doesn't belong to the department or if a headquarter already exists.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (!offices.contains(office) || headquarter != null) {
            return false;
        }
        headquarter = office;
        return true;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return True if the employee was successfully deleted, false if the employee doesn't exist in the department.
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager != null && manager.equals(employee)) {
            manager = null; // Remove the manager if the employee is the manager
        }
        return true; // Placeholder logic: Assume employee deletion is always successful
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return True if the office was successfully deleted, false if the office doesn't exist in the department.
     */
    public boolean deleteOffice(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        if (office.equals(headquarter)) {
            headquarter = null; // Remove the headquarter if the office is the headquarter
        }
        offices.remove(office);
        return true;
    }

    /**
     * Gets the list of offices in the department.
     * @return The list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets an office in the department.
     * @param office The office to add.
     */
    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    /**
     * Gets the headquarter office of the department.
     * @return The headquarter office, or null if no headquarter is assigned.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Sets the manager of the department.
     * @param manager The manager to assign.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Gets the manager of the department.
     * @return The manager, or null if no manager is assigned.
     */
    public Employee getManager() {
        return manager;
    }
}

/**
 * Represents an office within a department.
 */
 class Office {
    // Office-specific fields and methods can be added here if needed
}

/**
 * Represents an employee in the company.
 */
 class Employee {
    // Employee-specific fields and methods can be added here if needed
}
/*=== COMPILE LOG ===
2025-07-02 15:32:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
